package com.bx.ultimateDonutSmp2.commands;

import com.bx.ultimateDonutSmp2.utils.PermissionUtils;

import com.bx.ultimateDonutSmp2.UltimateDonutSmp2;
import com.bx.ultimateDonutSmp2.utils.ColorUtils;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class StaffChatCommand implements CommandExecutor {

    private static final String PERMISSION = "ultimatedonutsmp2.staff.chat.use";

    private final UltimateDonutSmp2 plugin;

    public StaffChatCommand(UltimateDonutSmp2 plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (sender instanceof Player player && !PermissionUtils.has(player, PERMISSION)) {
            player.sendMessage(ColorUtils.toComponent(
                    plugin.getConfigManager().getMessageOrDefault("STAFFCHAT.NO_PERMISSION", "&cYou do not have permission to use staff chat.")
            ));
            return true;
        }

        if (args.length == 0) {
            sender.sendMessage(ColorUtils.toComponent(
                    plugin.getConfigManager().getMessageOrDefault("STAFFCHAT.USAGE", "&cUsage: /staffchat <message>")
            ));
            return true;
        }

        String message = String.join(" ", args);
        String senderName = sender instanceof Player player ? player.getName() : sender.getName();
        String formatted = plugin.getConfigManager().getMessageOrDefault(
                "STAFFCHAT.MESSAGE", "&8[&cStaff&8] &f{sender}&7: {message}",
                "{sender}", senderName, "{message}", message);
        for (Player online : org.bukkit.Bukkit.getOnlinePlayers()) {
            if (PermissionUtils.has(online, PERMISSION)) {
                online.sendMessage(ColorUtils.toComponent(formatted));
            }
        }
        return true;
    }
}
