-- Shared constants (pure Lua, no Defold API: safe for offline tests)
local M = {}

M.T = 48                 -- tile size in world pixels
M.FLOORS = 3             -- floors per building
M.ROWS = 13              -- grid rows: slab, 3 room rows, slab, ... roof
M.FLOOR_STRIDE = 4       -- rows per floor (1 slab + 3 room)

-- player physics
M.GRAVITY = 2300
M.JUMP_V = 760
M.RUN = 270
M.CLIMB = 190
M.MAX_FALL = 1100
M.PW = 26                -- player box width
M.PH = 64                -- player box height (standing)
M.HEARTS = 3
M.INVULN = 3.0              -- after a hit Netta cannot be hurt again for 3 s (she blinks)
M.SHIELD_SPEED = 0.4     -- walking speed while holding the shield (fraction of RUN)
M.KICK_TIME = 0.3        -- kick pose duration
M.KICK_COOLDOWN = 0.45
M.KICK_REACH = 40        -- how far past the player's box a kick reaches

-- enemies
M.BULLET_Y = 46          -- bullet height above the shooter's feet
M.BULLET_LOW_Y = 14      -- low boss shots (jump over them)
M.BULLET_W = 16
M.BULLET_H = 6
M.SIGHT = 11 * 48        -- villain sight range (same floor)
M.TURN_RANGE = 7 * 48    -- disguised bystander reveal range
M.BOSS_JUMP_TIME = 0.85  -- boss leap between floors

-- level timer
M.LEVEL_TIME = 100       -- seconds to finish every level

-- Netta's gun (picked up from a knocked-out bad guy)
M.AMMO_PER_GUN = 3
M.FIRE_COOLDOWN = 0.35
M.FIRE_TIME = 0.25       -- shoot pose duration
M.PLAYER_BULLET_SPEED = 620
M.PICKUP_RANGE = 26

-- bonus boxes: G = gun (3 bullets), C = cloaking device, T = +10 seconds
M.BONUS_TIME = 10
M.BONUS_RANGE = 30
M.CLOAK_TIME = 5         -- seconds of invisibility (robots still hurt)

-- grenades
M.GRENADE_GRAVITY = 1500
M.GRENADE_FLIGHT = 0.7   -- seconds in the air (low arc: rooms are 3 tiles high)
M.FUSE_MIN = 1.5         -- explodes 1.5 - 3 s after landing
M.FUSE_MAX = 3.0
M.BLAST_R = 82           -- blast radius (the shield does NOT protect)

-- electric robots
M.ROBOT_SPEED = 90
M.ROBOT_W = 50
M.ROBOT_H = 56
M.ZAP_OFF_MIN = 4.0      -- time between zaps
M.ZAP_OFF_MAX = 7.0
M.ZAP_WARN = 0.6         -- flicker before the electricity comes on
M.ZAP_ON = 2.5

-- floor k (1-based) -> grid row of the slab the floor stands on (1-based rows from the bottom)
function M.slab_row(k) return 1 + (k - 1) * M.FLOOR_STRIDE end
-- y of the walking surface of floor k
function M.floor_y(k) return M.slab_row(k) * M.T end
-- floor number from a feet y (rounded to the nearest floor below)
function M.floor_of(y)
	local k = math.floor((y - M.T + 4) / (M.FLOOR_STRIDE * M.T)) + 1
	if k < 1 then k = 1 end
	if k > M.FLOORS then k = M.FLOORS end
	return k
end
-- x of the centre of column c
function M.col_x(c) return (c - 0.5) * M.T end

return M
