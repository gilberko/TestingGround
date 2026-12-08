-- Shared game state between game.script and the GUI scripts (one Lua state per app).
local I = require "modules.i18n"
local M = {}

M.mode = "menu"          -- menu | designer | playing | paused | dialog | complete | failed | victory | credits
M.level = 1
M.unlocked = 1
M.hearts = 3
M.level_name = ""
M.boss = false
M.presses = 0
M.presses_needed = 5
M.time_left = 100
M.ammo = 0
M.cloaks = 0            -- cloaking devices picked up (C boxes)
M.cloak_t = 0           -- seconds of invisibility left
M.time_flash = 0        -- HUD clock flash after a T box

-- held controls written by the HUD (touch) and keyboard; jump, kick, fire and cloak are also edge flags
M.touch = { left = false, right = false, up = false, down = false, jump = false, shield = false, kick = false, fire = false, cloak = false }
M.keys = { left = false, right = false, up = false, down = false, jump = false, shield = false, kick = false, fire = false, cloak = false }
M.jump_pressed = false
M.kick_pressed = false
M.fire_pressed = false
M.cloak_pressed = false

function M.input()
	local t, k = M.touch, M.keys
	return {
		left = t.left or k.left, right = t.right or k.right,
		up = t.up or k.up, down = t.down or k.down,
		shield = t.shield or k.shield,
	}
end

function M.clear_input()
	for k in pairs(M.touch) do M.touch[k] = false end
	for k in pairs(M.keys) do M.keys[k] = false end
	M.jump_pressed = false
	M.kick_pressed = false
	M.fire_pressed = false
	M.cloak_pressed = false
end

-- store upgrades (bought after each boss; saved with the progress, reset by NEW GAME)
M.max_hearts = 3        -- life capacity
M.gun_bonus = 0         -- extra bullets every time Netta picks up a gun
M.start_gun = false     -- the next level starts with a gun ...
M.start_cloak = false   -- ... and / or a cloaking device
M.perk_level = 0        -- the level those two apply to (also when it is restarted)

function M.reset_upgrades()
	M.max_hearts, M.gun_bonus = 3, 0
	M.start_gun, M.start_cloak, M.perk_level = false, false, 0
end

local function path() return sys.get_save_file("NettaSuperAgent", "progress") end

function M.load()
	local t = sys.load(path())
	if not t then return end
	if t.unlocked then M.unlocked = t.unlocked end
	if t.lang then I.set(t.lang) end
	M.max_hearts = t.max_hearts or 3
	M.gun_bonus = t.gun_bonus or 0
	M.start_gun = t.start_gun or false
	M.start_cloak = t.start_cloak or false
	M.perk_level = t.perk_level or 0
end

M.nosave = false        -- autotest / soak runs never touch the real save

function M.save()
	if M.nosave then return end
	sys.save(path(), { unlocked = M.unlocked, lang = I.lang, max_hearts = M.max_hearts, gun_bonus = M.gun_bonus,
		start_gun = M.start_gun, start_cloak = M.start_cloak, perk_level = M.perk_level })
end

return M
