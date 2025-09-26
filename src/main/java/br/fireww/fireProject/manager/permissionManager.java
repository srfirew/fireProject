package br.fireww.fireProject.manager;

import net.md_5.bungee.api.ChatMessageType;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class permissionManager {

    public static boolean hasPermission(CommandSender sender, String perm){

        if(sender.hasPermission(perm)){

            return true;

        }else{

            if(sender instanceof Player p){

                p.spigot().sendMessage(ChatMessageType.ACTION_BAR, TextComponent.fromLegacy("§c§lEi! §cVocê não tem permissão para isso."));

                return false;

            }

        }

        return true;

    }

}
