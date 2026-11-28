-- Player movement + collision against the tile grid (pure Lua, no Defold API).
local C = require "modules.const"
local G = require "modules.grid"

local M = {}
local T = C.T
local HALF = C.PW / 2

local function row(y) return math.floor(y / T) + 1 end
local function col(x) return math.floor(x / T) + 1 end

function M.new_player(x, y)
	return { x = x, y = y, vx = 0, vy = 0, grounded = true, climbing = false, moving = false,
		facing = 1, ducking = false, hidden = false, climb_dir = 0,
		shielding = false, kick = 0, kick_cd = 0, kicked = false, shoot = 0, fire_cd = 0, fired = false }
end

-- feet resting on a solid cell or a ladder top at column lc?
local function on_support(g, p, lc)
	local rb = row(p.y - 1)
	if math.abs(p.y - rb * T) > 1 then return false end
	return g:solid(lc, rb) or g:ladder_top(lc, rb)
end

local function near_ladder(g, p, dy)
	local lc = col(p.x)
	if math.abs(p.x - C.col_x(lc)) > 18 then return nil end
	if g:ladder(lc, row(p.y + dy)) then return lc end
	return nil
end

local function start_climb(p, lc)
	p.climbing = true
	p.x = C.col_x(lc)
	p.vx, p.vy = 0, 0
	p.grounded = false
end

local function update_climb(p, inp, dt, g)
	local lc = col(p.x)
	local want = (inp.right and 1 or 0) - (inp.left and 1 or 0)
	local dir = (inp.up and 1 or 0) - (inp.down and 1 or 0)
	p.climb_dir = dir
	p.moving = dir ~= 0
	if inp.jump then
		p.climbing = false
		p.vy = C.JUMP_V * 0.55
		p.vx = want * C.RUN
		return
	end
	if want ~= 0 and dir == 0 and on_support(g, p, lc) then
		p.climbing = false
		p.grounded = true
		return
	end
	if dir > 0 then
		local top = g:ladder_run_top(lc, row(p.y + 1))
		if not g:ladder(lc, row(p.y + 1)) then top = p.y end
		p.y = p.y + C.CLIMB * dt
		if p.y >= top then
			p.y = top
			p.climbing = false
			p.grounded = true
		end
	elseif dir < 0 then
		local ny = p.y - C.CLIMB * dt
		local rb = row(ny)
		if g:solid(lc, rb) then
			p.y = rb * T
			p.climbing = false
			p.grounded = true
		else
			p.y = ny
		end
	end
	if p.climbing and not g:ladder(lc, row(p.y + 1)) and not g:ladder(lc, row(p.y - 1)) then
		p.climbing = false      -- slipped off the ladder somehow: fall
	end
end

-- inp: { left, right, up, down, shield (held), jump / kick / fire (pressed this frame), armed (has ammo) }
-- desks: list of { f, x }
-- After the call p.kicked is true on the frame a kick lands and p.fired on the frame Netta shoots
-- (game.script resolves what they hit).
function M.update(p, inp, dt, g, desks)
	if dt > 1 / 30 then dt = 1 / 30 end
	p.ducking = false
	p.hidden = false
	p.moving = false
	p.shielding = false
	p.kicked = false
	p.fired = false
	if p.kick > 0 then p.kick = p.kick - dt end
	if p.kick_cd > 0 then p.kick_cd = p.kick_cd - dt end
	if p.shoot > 0 then p.shoot = p.shoot - dt end
	if p.fire_cd > 0 then p.fire_cd = p.fire_cd - dt end

	if not p.climbing then
		if inp.up then
			local lc = near_ladder(g, p, 8)
			if lc and p.grounded then start_climb(p, lc) end
		elseif inp.down and p.grounded then
			local lc = near_ladder(g, p, -8)
			if lc then start_climb(p, lc) end
		end
	end
	if p.climbing then
		p.kick = 0
		p.shoot = 0
		update_climb(p, inp, dt, g)
		return
	end

	local want = (inp.right and 1 or 0) - (inp.left and 1 or 0)
	if want ~= 0 and p.kick <= 0 then p.facing = want end
	local speed = C.RUN
	if p.grounded and inp.down then
		p.ducking = true
		want = 0
	elseif inp.kick and p.kick_cd <= 0 then
		p.kick = C.KICK_TIME
		p.kick_cd = C.KICK_COOLDOWN
		p.kicked = true
	elseif inp.fire and inp.armed and p.fire_cd <= 0 and p.kick <= 0 then
		p.shoot = C.FIRE_TIME
		p.fire_cd = C.FIRE_COOLDOWN
		p.fired = true
	end
	if p.kick > 0 then
		if p.grounded then want = 0 end        -- plant the feet for a kick (keep momentum in the air)
	elseif inp.shield and not p.ducking then
		p.shielding = true
		speed = C.RUN * C.SHIELD_SPEED
	end
	if p.kick > 0 and not p.grounded then
		want = p.vx > 0 and 1 or (p.vx < 0 and -1 or 0)
	end
	p.vx = want * speed
	p.moving = want ~= 0
	if inp.jump and p.grounded then
		p.vy = C.JUMP_V
		p.grounded = false
	end
	p.vy = math.max(p.vy - C.GRAVITY * dt, -C.MAX_FALL)

	-- horizontal
	local nx = p.x + p.vx * dt
	if p.vx ~= 0 then
		local hit = g:box_solid(nx - HALF, p.y + 1, nx + HALF, p.y + C.PH - 1)
		if hit then
			if p.vx > 0 then
				nx = (col(nx + HALF) - 1) * T - HALF - 0.01
			else
				nx = col(nx - HALF) * T + HALF + 0.01
			end
			p.moving = false
		end
	end
	p.x = nx

	-- vertical
	local ny = p.y + p.vy * dt
	local c0, c1 = col(p.x - HALF), col(p.x + HALF)
	local landed = false
	if p.vy <= 0 then
		local r = row(ny)
		for c = c0, c1 do
			if g:solid(c, r) or (g:ladder_top(c, r) and p.y >= r * T - 0.01) then
				ny = r * T
				p.vy = 0
				landed = true
				break
			end
		end
	else
		local r = row(ny + C.PH)
		for c = c0, c1 do
			if g:solid(c, r) then
				ny = (r - 1) * T - C.PH - 0.01
				p.vy = 0
				break
			end
		end
	end
	p.y = ny
	p.grounded = landed

	if p.ducking then
		local f = C.floor_of(p.y)
		for _, d in ipairs(desks or {}) do
			if d.f == f and math.abs(p.x - d.x) < 40 then
				p.hidden = true
				break
			end
		end
	end
end

-- Kick vs crates: the crate stack right in front of the player at body height.
-- Returns the column and the row of the TOP crate of that stack (that is the one that breaks), or nil.
function M.kick_crate(p, g, kind, cols)
	local c = col(p.x + p.facing * (HALF + C.KICK_REACH * 0.5))
	if c < 1 or c > cols then return nil end
	local function crate(r) return g:solid(c, r) and kind[(r - 1) * cols + c] == "crate" end
	for r = row(p.y + 1), row(p.y + C.PH - 1) do
		if crate(r) then
			while crate(r + 1) do r = r + 1 end
			return c, r
		end
	end
	return nil
end

function M.break_crate(g, kind, cols, c, r)
	g:set(c, r, G.EMPTY)
	kind[(r - 1) * cols + c] = nil
end

-- is a person standing at x on the player's floor inside the kick's reach?
function M.in_kick_reach(p, x)
	local d = (x - p.x) * p.facing
	return d > -10 and d < HALF + C.KICK_REACH
end

-- ------------------------------------------------------------------ grenades
-- launch velocity for a grenade thrown from (x, y) that lands at (tx, ty) after `flight` seconds
function M.grenade_launch(x, y, tx, ty, flight)
	flight = flight or C.GRENADE_FLIGHT
	return (tx - x) / flight, (ty - y) / flight + 0.5 * C.GRENADE_GRAVITY * flight
end

-- gr: { x, y, vx, vy, landed }. Flies with gravity, bounces off walls/ceilings, lands on a slab.
-- Returns true on the step it lands.
function M.grenade_step(gr, dt, g)
	if gr.landed then return false end
	if dt > 1 / 30 then dt = 1 / 30 end
	gr.vy = gr.vy - C.GRENADE_GRAVITY * dt
	local nx = gr.x + gr.vx * dt
	if g:solid(col(nx), row(gr.y + 4)) then
		gr.vx = -gr.vx * 0.35
	else
		gr.x = nx
	end
	local ny = gr.y + gr.vy * dt
	if gr.vy <= 0 then
		local r = row(ny)
		if g:solid(col(gr.x), r) then
			gr.y = r * T
			gr.vx, gr.vy = 0, 0
			gr.landed = true
			return true
		end
	elseif g:solid(col(gr.x), row(ny + 8)) then
		gr.vy = 0
		return false
	end
	gr.y = ny
	return false
end

-- is the player inside the blast of a grenade that exploded at (gx, gy)? The shield does not help.
function M.in_blast(p, gx, gy, r)
	r = r or C.BLAST_R
	if p.y + C.PH < gy - 10 or p.y > gy + r then return false end
	return math.abs(p.x - gx) < r + HALF
end

-- ------------------------------------------------------------------ robots
-- r: { x, y, dir }. Rolls along its floor and turns around at any solid block or the level edge.
-- Returns true when it turned this step.
function M.robot_step(r, dt, g)
	if dt > 1 / 30 then dt = 1 / 30 end
	local nx = r.x + r.dir * C.ROBOT_SPEED * dt
	local front = nx + r.dir * C.ROBOT_W / 2
	if g:box_solid(front, r.y + 4, front, r.y + C.ROBOT_H - 4) then
		r.dir = -r.dir
		return true
	end
	r.x = nx
	return false
end

-- does the robot touch the player? Returns nil, "shield" (hits the raised shield from the front) or "body".
function M.robot_touch(p, r)
	if p.y >= r.y + C.ROBOT_H or p.y + C.PH <= r.y then return nil end
	local d = (r.x - p.x) * p.facing          -- > 0: robot is in front of Netta
	local reach = C.ROBOT_W / 2 + HALF
	if p.shielding and d > 0 and d < C.ROBOT_W / 2 + 36 then return "shield" end
	if math.abs(r.x - p.x) < reach then return "body" end
	return nil
end

-- AABB of the player's hit box
function M.hitbox(p)
	return p.x - HALF, p.y, p.x + HALF, p.y + C.PH
end

return M
