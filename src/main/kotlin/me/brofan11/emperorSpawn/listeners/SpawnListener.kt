package me.brofan11.emperorSpawn.listeners

import me.brofan11.emperorSpawn.EmperorSpawn
import org.bukkit.event.EventHandler
import org.bukkit.event.EventPriority
import org.bukkit.event.Listener
import org.bukkit.event.player.PlayerJoinEvent
import org.bukkit.event.player.PlayerRespawnEvent

class SpawnListener : Listener {

    @EventHandler(priority = EventPriority.HIGHEST)
    fun onPlayerJoin(event: PlayerJoinEvent) {
        val plugin = EmperorSpawn.instance

        if (!plugin.config.getBoolean("spawn-on-join", true)) return

        val player = event.player

        if (plugin.isDisabledWorld(player.world.name)) return

        val spawn = plugin.getSpawn() ?: return

        player.teleport(spawn)
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    fun onPlayerRespawn(event: PlayerRespawnEvent) {
        val plugin = EmperorSpawn.instance
        val player = event.player

        if (plugin.isDisabledWorld(player.world.name)) return

        val spawn = plugin.getSpawn() ?: return

        // Override bed/anchor spawn and any other respawn point
        event.respawnLocation = spawn
    }
}
