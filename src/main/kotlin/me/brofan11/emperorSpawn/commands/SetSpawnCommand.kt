package me.brofan11.emperorSpawn.commands

import me.brofan11.emperorSpawn.EmperorSpawn
import org.bukkit.command.Command
import org.bukkit.command.CommandExecutor
import org.bukkit.command.CommandSender
import org.bukkit.entity.Player

class SetSpawnCommand : CommandExecutor {

    override fun onCommand(sender: CommandSender, command: Command, label: String, args: Array<out String>): Boolean {
        if (sender !is Player) {
            sender.sendMessage("This command can only be used by players!")
            return true
        }

        if (!sender.hasPermission("emperorspawn.setspawn")) {
            sender.sendMessage(EmperorSpawn.instance.getMessage("no-permission"))
            return true
        }

        EmperorSpawn.instance.setSpawn(sender.location)
        sender.sendMessage(EmperorSpawn.instance.getMessage("spawn-set"))
        return true
    }
}
