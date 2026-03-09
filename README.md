# EmperorSpawn

A lightweight spawn plugin for Paper/Spigot 1.18+ that overrides all other spawnpoints. Set a single server spawn and force players there on join, respawn, or via command.

## Features

- **Set spawn** with `/setspawn` — saves your exact location, direction, and world
- **Teleport to spawn** with `/spawn` — always works, even in disabled worlds
- **Delete spawn** with `/delspawn` — removes the set spawn point
- **Spawn on join** — teleport players to spawn when they join the server
- **Override respawn** — overrides bed, respawn anchor, and default world spawn on death
- **Disabled worlds** — skip automatic teleport in specific worlds
- **Fully configurable messages** with `&` color code support

## Commands

| Command | Description | Permission | Default |
|-----------|--------------------------------------|--------------------------|---------|
| `/setspawn` | Set the server spawn to your location | `emperorspawn.setspawn` | op |
| `/spawn` | Teleport to the server spawn | `emperorspawn.spawn` | true |
| `/delspawn` | Delete the server spawn | `emperorspawn.delspawn` | op |

## Configuration

```yaml
# Teleport players to spawn when they join the server
spawn-on-join: true

# Worlds where the spawn plugin is disabled
# Players in these worlds won't be teleported to spawn on join/respawn
disabled-worlds:
  - "example_world_nether"
  - "example_world_the_end"

# Messages (supports & color codes)
messages:
  spawn-set: "&aSpawn has been set to your current location!"
  teleported: "&aTeleported to spawn!"
  no-spawn: "&cSpawn has not been set yet!"
  no-permission: "&cYou don't have permission to do that!"
  disabled-world: "&cSpawn is disabled in this world!"
  spawn-deleted: "&aSpawn has been deleted!"
```

## Building

```
./gradlew build
```

The output jar will be at `build/libs/EmperorSpawn-1.0.0.jar`.

## Requirements

- Paper or Spigot 1.18+
- Java 17+
