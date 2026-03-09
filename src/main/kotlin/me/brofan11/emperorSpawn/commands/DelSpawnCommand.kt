package me.brofan11.emperorSpawn.commands

import me.brofan11.emperorSpawn.EmperorSpawn
import org.bukkit.command.Command
import org.bukkit.command.CommandExecutor
import org.bukkit.command.CommandSender
import org.bukkit.entity.Player

class DelSpawnCommand : CommandExecutor {

    override fun onCommand(sender: CommandSender, command: Command, label: String, args: Array<out String>): Boolean {
        if (sender !is Player) {
            sender.sendMessage("This command can only be used by players!")
            return true
        }

        if (!sender.hasPermission("emperorspawn.delspawn")) {
            sender.sendMessage(EmperorSpawn.instance.getMessage("no-permission"))
            return true
        }

        val plugin = EmperorSpawn.instance

        if (plugin.getSpawn() == null) {
            sender.sendMessage(plugin.getMessage("no-spawn"))
            return true
        }

        plugin.delSpawn()
        sender.sendMessage(plugin.getMessage("spawn-deleted"))
        return true
    }
}
