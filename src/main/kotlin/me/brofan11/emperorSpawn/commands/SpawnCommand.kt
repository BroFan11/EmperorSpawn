package me.brofan11.emperorSpawn.commands

import me.brofan11.emperorSpawn.EmperorSpawn
import org.bukkit.command.Command
import org.bukkit.command.CommandExecutor
import org.bukkit.command.CommandSender
import org.bukkit.entity.Player

class SpawnCommand : CommandExecutor {

    override fun onCommand(sender: CommandSender, command: Command, label: String, args: Array<out String>): Boolean {
        if (sender !is Player) {
            sender.sendMessage("This command can only be used by players!")
            return true
        }

        if (!sender.hasPermission("emperorspawn.spawn")) {
            sender.sendMessage(EmperorSpawn.instance.getMessage("no-permission"))
            return true
        }

        val plugin = EmperorSpawn.instance
        val spawn = plugin.getSpawn()

        if (spawn == null) {
            sender.sendMessage(plugin.getMessage("no-spawn"))
            return true
        }

        // /spawn always teleports regardless of disabled worlds
        sender.teleport(spawn)
        sender.sendMessage(plugin.getMessage("teleported"))
        return true
    }
}
