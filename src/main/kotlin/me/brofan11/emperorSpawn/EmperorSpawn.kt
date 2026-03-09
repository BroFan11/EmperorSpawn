package me.brofan11.emperorSpawn

import me.brofan11.emperorSpawn.commands.DelSpawnCommand
import me.brofan11.emperorSpawn.commands.SetSpawnCommand
import me.brofan11.emperorSpawn.commands.SpawnCommand
import me.brofan11.emperorSpawn.listeners.SpawnListener
import org.bukkit.Bukkit
import org.bukkit.Location
import org.bukkit.ChatColor
import org.bukkit.plugin.java.JavaPlugin

class EmperorSpawn : JavaPlugin() {

    companion object {
        lateinit var instance: EmperorSpawn
            private set
    }

    override fun onEnable() {
        instance = this
        saveDefaultConfig()

        getCommand("setspawn")?.setExecutor(SetSpawnCommand())
        getCommand("spawn")?.setExecutor(SpawnCommand())
        getCommand("delspawn")?.setExecutor(DelSpawnCommand())

        server.pluginManager.registerEvents(SpawnListener(), this)

        logger.info("EmperorSpawn has been enabled!")
    }

    override fun onDisable() {
        logger.info("EmperorSpawn has been disabled!")
    }

    fun setSpawn(location: Location) {
        config.set("spawn.world", location.world?.name)
        config.set("spawn.x", location.x)
        config.set("spawn.y", location.y)
        config.set("spawn.z", location.z)
        config.set("spawn.yaw", location.yaw.toDouble())
        config.set("spawn.pitch", location.pitch.toDouble())
        saveConfig()
    }

    fun delSpawn() {
        config.set("spawn", null)
        saveConfig()
    }

    fun getSpawn(): Location? {
        if (!config.contains("spawn.world")) return null
        val worldName = config.getString("spawn.world") ?: return null
        val world = Bukkit.getWorld(worldName) ?: return null
        return Location(
            world,
            config.getDouble("spawn.x"),
            config.getDouble("spawn.y"),
            config.getDouble("spawn.z"),
            config.getDouble("spawn.yaw").toFloat(),
            config.getDouble("spawn.pitch").toFloat()
        )
    }

    fun isDisabledWorld(worldName: String): Boolean {
        return config.getStringList("disabled-worlds").contains(worldName)
    }

    fun colorize(message: String): String {
        return ChatColor.translateAlternateColorCodes('&', message)
    }

    fun getMessage(key: String): String {
        return colorize(config.getString("messages.$key") ?: "&cMessage not found: $key")
    }
}
