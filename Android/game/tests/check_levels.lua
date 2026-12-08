-- Offline checks, run with the LuaJIT bundled in Defold (see tests/run_tests.ps1):
--   luajit tests/check_levels.lua <project root>
-- 1) every level is solvable (door / all boss buttons reachable) and nothing sits inside a wall
-- 2) the player physics behave (land, walk, wall stop, climb up/down, jump crate, hide at desk)
local root = arg[1] or "."
package.path = root .. "/?.lua;" .. package.path

local C = require "modules.const"
local G = require "modules.grid"
local Lv = require "modules.levels"
local S = require "modules.sim"

local fails = 0
local function check(cond, msg)
	if not cond then fails = fails + 1; print("FAIL: " .. msg) end
end

-- ---------------------------------------------------------------- levels
for i = 1, Lv.COUNT do
	local L = Lv.build(i)
	local g = L.grid
	local name = ("L%d %s"):format(i, L.spec.name)
	local function room0(f) return C.slab_row(f) + 1 end
	local function k(c, r) return L.kind[(r - 1) * L.cols + c] end
	local function blocked(f, c)          -- full-height wall (or level edge)
		if c < 1 or c > L.cols then return true end
		return k(c, room0(f)) == "wall"
	end
	local function free(f, c)             -- nothing solid at floor level
		return c >= 1 and c <= L.cols and not g:solid(c, room0(f))
	end
	-- BFS over (floor, column)
	local seen, q = {}, { { L.start.f, L.start.c } }
	seen[L.start.f .. ":" .. L.start.c] = true
	local lad = {}
	for _, l in ipairs(L.ladders) do lad[l.f .. ":" .. l.c] = l.f + 1; lad[(l.f + 1) .. ":" .. l.c .. "d"] = l.f end
	while #q > 0 do
		local f, c = q[1][1], q[1][2]
		table.remove(q, 1)
		local nexts = { { f, c - 1 }, { f, c + 1 } }
		if lad[f .. ":" .. c] then nexts[#nexts + 1] = { lad[f .. ":" .. c], c } end
		if lad[f .. ":" .. c .. "d"] then nexts[#nexts + 1] = { lad[f .. ":" .. c .. "d"], c } end
		for _, n in ipairs(nexts) do
			local key = n[1] .. ":" .. n[2]
			if not seen[key] and not blocked(n[1], n[2]) then
				-- crates of height <= 2 can be jumped
				local kk = k(n[2], room0(n[1]))
				local ok = kk ~= "crate" or not g:solid(n[2], room0(n[1]) + 2)
				if ok then
					seen[key] = true
					q[#q + 1] = n
				end
			end
		end
	end
	local function reach(e) return seen[e.f .. ":" .. e.c] end
	check(free(L.start.f, L.start.c), name .. ": start inside something")
	if L.door then
		check(free(L.door.f, L.door.c), name .. ": door inside something")
		check(reach(L.door), name .. ": door NOT reachable")
	end
	if L.boss then
		check(#L.buttons >= Lv.PRESSES, name .. ": not enough buttons")
		for bi, b in ipairs(L.buttons) do
			check(free(b.f, b.c), name .. ": button " .. bi .. " inside something")
			check(reach(b), name .. ": button " .. bi .. " NOT reachable")
		end
		for pi, p in ipairs(L.pads) do check(free(p.f, p.c), name .. ": pad " .. pi .. " inside something") end
	end
	for _, d in ipairs(L.desks) do
		local c = d.x / C.T
		check(free(d.f, c) and free(d.f, c + 1), name .. ": desk at " .. d.f .. "," .. c .. " overlaps a solid")
		check(not g:ladder(c, room0(d.f)) and not g:ladder(c + 1, room0(d.f)), name .. ": desk on a ladder " .. c)
	end
	for _, v in ipairs(L.villains) do check(free(v.f, v.c), name .. ": villain inside something at " .. v.c) end
	for _, b in ipairs(L.bystanders) do check(free(b.f, b.c), name .. ": bystander inside something at " .. b.c) end
	for _, l in ipairs(L.ladders) do
		check(free(l.f, l.c) and free(l.f + 1, l.c), name .. ": ladder blocked at " .. l.f .. "," .. l.c)
	end
	for _, r in ipairs(L.robots) do check(free(r.f, r.c), name .. ": robot inside something at " .. r.f .. "," .. r.c) end
	if L.boss then check(L.presses <= #L.buttons, name .. ": more presses than buttons") end
	-- bonus boxes: the requested letters, each on a free reachable cell, off ladders and desks
	local want = L.spec.bonuses or (L.boss and "CT" or "GCT")
	local got = ""
	for _, b in ipairs(L.bonuses) do
		got = got .. b.kind
		check(free(b.f, b.c), name .. ": bonus " .. b.kind .. " inside something at " .. b.f .. "," .. b.c)
		check(reach(b), name .. ": bonus " .. b.kind .. " NOT reachable at " .. b.f .. "," .. b.c)
		check(not g:ladder(b.c, room0(b.f)), name .. ": bonus on a ladder at " .. b.f .. "," .. b.c)
		for _, d in ipairs(L.desks) do
			local dc = d.x / C.T
			check(not (d.f == b.f and (b.c == dc or b.c == dc + 1)), name .. ": bonus under a desk at " .. b.f .. "," .. b.c)
		end
	end
	check(got == want, name .. ": bonuses " .. got .. " instead of " .. want)
	print(("      bonuses %s"):format(table.concat((function() local t = {} for _, b in ipairs(L.bonuses) do t[#t + 1] = b.kind .. "@" .. b.f .. "," .. b.c end return t end)(), " ")))

	-- time budget: shortest walking/climbing time (Dijkstra over the same graph) must leave slack in 100 s
	local function times_from(f0, c0)
		local dist, done = { [f0 .. ":" .. c0] = 0 }, {}
		local cells = { { f0, c0 } }
		while true do
			local best, bk, bf, bc
			for _, cell in ipairs(cells) do
				local key = cell[1] .. ":" .. cell[2]
				if not done[key] and (not best or dist[key] < best) then best, bk, bf, bc = dist[key], key, cell[1], cell[2] end
			end
			if not best then break end
			done[bk] = true
			local nexts = { { bf, bc - 1, C.T / C.RUN }, { bf, bc + 1, C.T / C.RUN } }
			if lad[bf .. ":" .. bc] then nexts[#nexts + 1] = { lad[bf .. ":" .. bc], bc, C.FLOOR_STRIDE * C.T / C.CLIMB } end
			if lad[bf .. ":" .. bc .. "d"] then nexts[#nexts + 1] = { lad[bf .. ":" .. bc .. "d"], bc, C.FLOOR_STRIDE * C.T / C.CLIMB } end
			for _, n in ipairs(nexts) do
				local key = n[1] .. ":" .. n[2]
				if seen[key] then
					local d = best + n[3]
					if not dist[key] or d < dist[key] then
						if not dist[key] then cells[#cells + 1] = { n[1], n[2] } end
						dist[key] = d
					end
				end
			end
		end
		return dist
	end
	if L.door then
		local t = times_from(L.start.f, L.start.c)[L.door.f .. ":" .. L.door.c] or 999
		check(t < 60, name .. (": door takes %.1f s of pure movement"):format(t))
		print(("      door in %.1f s of movement (limit %d s)"):format(t, C.LEVEL_TIME))
	elseif L.boss then
		local worst = 0
		for _, a in ipairs(L.buttons) do
			local d = times_from(a.f, a.c)
			for _, b in ipairs(L.buttons) do worst = math.max(worst, d[b.f .. ":" .. b.c] or 999) end
		end
		check(worst * L.presses < 75, name .. (": %d presses x %.1f s worst button hop"):format(L.presses, worst))
		print(("      %d presses, worst button hop %.1f s"):format(L.presses, worst))
	end
	print(("%-40s ok-check  reachable cells=%d"):format(name, (function() local n = 0 for _ in pairs(seen) do n = n + 1 end return n end)()))
end

-- ---------------------------------------------------------------- physics
local function run(p, inp, secs, g, desks)
	local dt = 1 / 60
	for _ = 1, math.floor(secs * 60 + 0.5) do
		S.update(p, inp, dt, g, desks)
		inp.jump = false
	end
end
local L = Lv.build(1)
local g = L.grid
local p = S.new_player(L.start.x, L.start.y + 30)
run(p, {}, 0.5, g)
check(p.grounded and math.abs(p.y - C.floor_y(1)) < 0.01, "player lands on floor 1 (y=" .. p.y .. ")")
-- walk right into the wall at column 26 on floor 1
p = S.new_player(C.col_x(24), C.floor_y(1))
run(p, { right = true }, 2, g)
check(p.x < 25 * C.T and p.x > 24 * C.T, "wall stops player (x=" .. p.x .. ")")
-- jump over the crate at column 14
p = S.new_player(C.col_x(12), C.floor_y(1))
local inp = { right = true, jump = false }
for t = 1, 120 do
	if t == 10 then inp.jump = true end
	S.update(p, inp, 1 / 60, g, nil); inp.jump = false
end
check(p.x > C.col_x(15), "jumped over crate (x=" .. p.x .. ")")
-- without jumping the crate blocks
p = S.new_player(C.col_x(12), C.floor_y(1))
run(p, { right = true }, 1.5, g)
check(p.x < 13 * C.T, "crate blocks walking (x=" .. p.x .. ")")
-- climb ladder at column 22 from floor 1 to floor 2
p = S.new_player(C.col_x(22) + 6, C.floor_y(1))
run(p, { up = true }, 2.5, g)
check(not p.climbing and math.abs(p.y - C.floor_y(2)) < 0.01, "climbed to floor 2 (y=" .. p.y .. ")")
-- stand on the ladder top, then walk away on floor 2
run(p, {}, 0.5, g)
check(math.abs(p.y - C.floor_y(2)) < 0.01, "stands on ladder top")
run(p, { right = true }, 0.5, g)
check(math.abs(p.y - C.floor_y(2)) < 0.01 and p.x > C.col_x(23), "walks off ladder top on floor 2")
-- climb back down
p = S.new_player(C.col_x(22), C.floor_y(2))
run(p, { down = true }, 2.5, g)
check(math.abs(p.y - C.floor_y(1)) < 0.01 and not p.climbing, "climbed down to floor 1 (y=" .. p.y .. ")")
-- walking across a ladder hole on floor 2 does not fall through
p = S.new_player(C.col_x(20), C.floor_y(2))
run(p, { right = true }, 0.8, g)
check(math.abs(p.y - C.floor_y(2)) < 0.01, "walk across ladder hole (y=" .. p.y .. ")")
-- hide behind the desk on floor 1 (columns 6-7)
p = S.new_player(6 * C.T, C.floor_y(1))
run(p, { down = true }, 0.2, g, L.desks)
check(p.hidden and p.ducking, "hidden behind desk")
p = S.new_player(C.col_x(10), C.floor_y(1))
run(p, { down = true }, 0.2, g, L.desks)
check(p.ducking and not p.hidden, "ducking in the open is not hidden")
-- jump height clears a bullet at BULLET_Y
p = S.new_player(C.col_x(3), C.floor_y(1))
local apex = 0
inp = { jump = true }
for _ = 1, 60 do S.update(p, inp, 1 / 60, g); inp.jump = false; apex = math.max(apex, p.y - C.floor_y(1)) end
check(apex > C.BULLET_Y + C.BULLET_H, "jump apex " .. apex .. " clears bullets")

-- shield: slower walk, no ducking/hiding while shielding
p = S.new_player(C.col_x(3), C.floor_y(1))
run(p, { right = true, shield = true }, 0.5, g)
check(p.shielding and math.abs(p.x - (C.col_x(3) + C.RUN * C.SHIELD_SPEED * 0.5)) < 3, "shield walk is slow (x=" .. p.x .. ")")
p = S.new_player(C.col_x(3), C.floor_y(1))
S.update(p, { shield = true, down = true }, 1 / 60, g)
check(p.ducking and not p.shielding, "ducking drops the shield")
-- kick: fires once, plants the feet, has a cooldown
p = S.new_player(C.col_x(3), C.floor_y(1))
S.update(p, { kick = true, right = true }, 1 / 60, g)
check(p.kicked and p.kick > 0 and p.vx == 0, "kick lands and plants the feet")
S.update(p, { kick = true }, 1 / 60, g)
check(not p.kicked, "kick has a cooldown")
run(p, {}, C.KICK_COOLDOWN + 0.05, g)
S.update(p, { kick = true }, 1 / 60, g)
check(p.kicked, "can kick again after the cooldown")
-- kick a single crate (level 1, floor 1, column 14) -> destroyed, then the way is open
p = S.new_player(C.col_x(12), C.floor_y(1))
run(p, { right = true }, 1.0, g)
local kc, kr = S.kick_crate(p, g, L.kind, L.cols)
check(kc == 14 and kr == C.slab_row(1) + 1, "kick finds the single crate (" .. tostring(kc) .. "," .. tostring(kr) .. ")")
S.break_crate(g, L.kind, L.cols, kc, kr)
check(S.kick_crate(p, g, L.kind, L.cols) == nil, "nothing left to kick")
run(p, { right = true }, 0.6, g)
check(p.x > C.col_x(15), "walks through where the crate was (x=" .. p.x .. ")")
-- kick a stack of 2 (level 3, floor 2, column 50) -> only the TOP crate breaks
local L3 = Lv.build(3)
p = S.new_player(C.col_x(48), C.floor_y(2))
run(p, { right = true }, 1.0, L3.grid)
local r0 = C.slab_row(2) + 1
kc, kr = S.kick_crate(p, L3.grid, L3.kind, L3.cols)
check(kc == 50 and kr == r0 + 1, "kick picks the top crate of a stack (" .. tostring(kc) .. "," .. tostring(kr) .. ")")
S.break_crate(L3.grid, L3.kind, L3.cols, kc, kr)
check(L3.grid:solid(50, r0) and not L3.grid:solid(50, r0 + 1), "bottom crate stays")
kc, kr = S.kick_crate(p, L3.grid, L3.kind, L3.cols)
check(kc == 50 and kr == r0, "second kick finds the remaining crate")
-- walls are not kickable
p = S.new_player(C.col_x(24), C.floor_y(1))
run(p, { right = true }, 1.0, g)
check(S.kick_crate(p, g, L.kind, L.cols) == nil, "walls cannot be kicked")
-- kick reach (people)
p = S.new_player(C.col_x(10), C.floor_y(1))
check(S.in_kick_reach(p, p.x + 40) and not S.in_kick_reach(p, p.x + 80) and not S.in_kick_reach(p, p.x - 40),
	"kick reach is in front only")

-- fire: only with ammo, only once per cooldown, not while ducking
p = S.new_player(C.col_x(3), C.floor_y(1))
S.update(p, { fire = true }, 1 / 60, g)
check(not p.fired, "no ammo: cannot fire")
S.update(p, { fire = true, armed = true }, 1 / 60, g)
check(p.fired and p.shoot > 0, "fires with ammo")
S.update(p, { fire = true, armed = true }, 1 / 60, g)
check(not p.fired, "fire has a cooldown")
p = S.new_player(C.col_x(3), C.floor_y(1))
S.update(p, { fire = true, armed = true, down = true }, 1 / 60, g)
check(not p.fired, "cannot fire while ducking")

-- grenades: a throw lands on the floor near the target; the blast ignores the shield
p = S.new_player(C.col_x(10), C.floor_y(1))
local gx0, gy0 = C.col_x(4), C.floor_y(1) + 50
local gr = { x = gx0, y = gy0 }
gr.vx, gr.vy = S.grenade_launch(gx0, gy0, p.x, C.floor_y(1))
local landed_at
for i = 1, 180 do
	if S.grenade_step(gr, 1 / 60, g) then landed_at = i; break end
end
check(landed_at and math.abs(gr.y - C.floor_y(1)) < 0.01, "grenade lands on floor 1 (y=" .. gr.y .. ")")
check(math.abs(gr.x - p.x) < 20, "grenade lands near the target (dx=" .. (gr.x - p.x) .. ")")
check(S.in_blast(p, gr.x, gr.y), "player in the blast")
p.shielding = true
check(S.in_blast(p, gr.x, gr.y), "shield does not protect from the blast")
check(not S.in_blast(p, gr.x + 3 * C.T, gr.y), "3 tiles away is safe")
check(not S.in_blast(S.new_player(p.x, C.floor_y(2)), gr.x, gr.y), "other floor is safe")
-- a grenade thrown at the ceiling does not fly through the slab
gr = { x = C.col_x(30), y = C.floor_y(1) + 50, vx = 0, vy = 900 }
for _ = 1, 120 do if S.grenade_step(gr, 1 / 60, g) then break end end
check(gr.landed and math.abs(gr.y - C.floor_y(1)) < 0.01, "grenade bounces off the ceiling")

-- robots: roll, turn at a wall (level 7, floor 1, wall at column 17), turn at a crate
local L9 = Lv.build(9)
local rb = { x = C.col_x(13), y = C.floor_y(1), dir = 1 }
local turned = false
for _ = 1, 240 do if S.robot_step(rb, 1 / 60, L9.grid) then turned = true; break end end
check(turned and rb.dir == -1 and rb.x < 16 * C.T, "robot turns at a wall (x=" .. rb.x .. ")")
rb = { x = C.col_x(11), y = C.floor_y(1), dir = -1 }
turned = false
for _ = 1, 240 do if S.robot_step(rb, 1 / 60, L9.grid) then turned = true; break end end
check(turned and rb.x > 8 * C.T, "robot turns at a crate (x=" .. rb.x .. ")")
-- robot contact: front shield / body / jumped over
p = S.new_player(C.col_x(10), C.floor_y(1))
rb = { x = p.x + 40, y = C.floor_y(1), dir = -1 }
check(S.robot_touch(p, rb) == nil, "robot 40 px away does not touch the body")
p.shielding = true
check(S.robot_touch(p, rb) == "shield", "robot hits the raised shield first")
rb.x = p.x + 25
p.shielding = false
check(S.robot_touch(p, rb) == "body", "robot touches the body")
p.shielding = true
check(S.robot_touch(p, rb) == "shield", "shield in front protects up close")
p.facing = -1
check(S.robot_touch(p, rb) == "body", "shield facing away does not protect")
p.shielding, p.facing = false, 1
p.y = C.floor_y(1) + C.ROBOT_H + 2
check(S.robot_touch(p, rb) == nil, "jumping over the robot")
p.y = C.floor_y(1)
rb.x = p.x + 120
check(S.robot_touch(p, rb) == nil, "robot far away")

-- ---------------------------------------------------------------- translations
local I = require "modules.i18n"
local keys = {}
for _, row in ipairs(I.ROWS) do
	check(#row == 4, "translation row has 4 languages: " .. tostring(row[1]))
	for li = 2, 4 do
		check(type(row[li]) == "string" and row[li] ~= "", ("%s: empty %s"):format(row[1], I.LANGS[li]))
		local function count(s, pat) local _, n = s:gsub(pat, "") return n end
		if type(row[li]) == "string" then
			check(count(row[1], "%%[ds]") == count(row[li], "%%[ds]"), ("%s: %s has different %%d/%%s"):format(row[1], I.LANGS[li]))
		end
	end
	check(not keys[row[1]], "duplicate translation key " .. row[1])
	keys[row[1]] = true
end
for i = 1, Lv.COUNT do check(keys[Lv.list[i].name], "level name not translated: " .. Lv.list[i].name) end
-- every literal key the scripts translate
local function read(rel)
	local f = io.open(root .. "/" .. rel, "rb"); local s = f:read("*a"); f:close(); return s
end
local A = { names = {}, labels = {} }
do
	local src = read("modules/appearance.lua")
	for list in src:gmatch("names = (%b{})") do
		for name in list:gmatch('"([^"]+)"') do if not name:match("^%d$") then A.names[#A.names + 1] = name end end
	end
	for label in src:gmatch('label = "([^"]+)"') do A.labels[#A.labels + 1] = label end
end
for _, k in ipairs(A.names) do check(keys[k], "designer value not translated: " .. k) end
for _, k in ipairs(A.labels) do check(keys[k], "designer label not translated: " .. k) end
for _, rel in ipairs({ "game/game.script", "ui/menu.gui_script", "ui/overlay.gui_script", "ui/hud.gui_script", "ui/designer.gui_script" }) do
	local src = read(rel)
	for k in src:gmatch('I%.t%("([^"]+)"') do check(keys[k], rel .. ": not translated: " .. k) end
	for k in src:gmatch('{ "CHIEF", "([^"]+)" }') do check(keys[k], rel .. ": dialogue not translated: " .. k) end
	for k in src:gmatch('{ "NETTA", "([^"]+)" }') do check(keys[k], rel .. ": dialogue not translated: " .. k) end
	for k in src:gmatch('{ "([A-Z][A-Z\' !]+)", "[%l_]+" }') do check(keys[k], rel .. ": button not translated: " .. k) end
	for k in src:gmatch('{ "([^"]+)", [%d.]+') do check(keys[k], rel .. ": credits line not translated: " .. k) end
	for k in src:gmatch('title = "([^"]+)"') do check(keys[k], rel .. ": title not translated: " .. k) end
	for k in src:gmatch('subtitle = "([^"]+)"') do check(keys[k], rel .. ": subtitle not translated: " .. k) end
end
-- right-to-left display order
I.set("en")
check(I.t("NEW GAME") == "NEW GAME" and I.visual("שלב 3") == "שלב 3", "English is left alone")
I.set("it")
check(I.t("CONTINUE  (LEVEL %d/%d)", 4, 17) == "CONTINUA  (LIVELLO 4/17)", "Italian with numbers")
I.set("he")
check(I.visual("שלב 3/17") == "3/17 בלש", "Hebrew word + number: " .. I.visual("שלב 3/17"))
check(I.visual("(בסך הכול 4)") == "(4 לוכה ךסב)", "Hebrew brackets mirrored: " .. I.visual("(בסך הכול 4)"))
check(I.visual("ABC") == "ABC", "pure Latin stays")
check(I.visual("מקש E מגן") == "ןגמ E שקמ", "Latin letter inside Hebrew: " .. I.visual("מקש E מגן"))
check(I.visual("כפתורים  2 / 5") == "2 / 5  םירותפכ", "counter: " .. I.visual("כפתורים  2 / 5"))
check(I.visual("אב\nגד") == "בא\nדג", "each line on its own")
check(I.wrap("aaa bbb ccc", 7) == "aaa bbb\nccc", "wrap")
check(I.len("שלום") == 4, "utf-8 length")
I.set("en")

print(fails == 0 and "ALL CHECKS PASSED" or (fails .. " CHECK(S) FAILED"))
os.exit(fails == 0 and 0 or 1)
