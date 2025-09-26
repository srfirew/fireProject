package br.fireww.fireProject.commands;

import br.fireww.fireProject.manager.permissionManager;
import br.fireww.fireProject.manager.playerManager;
import net.md_5.bungee.api.ChatMessageType;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import javax.annotation.Nonnull;

public class saciar implements CommandExecutor {


    public boolean onCommand(@Nonnull CommandSender sender, @Nonnull Command cmd, @Nonnull String label, @Nonnull String[] args) {

        if(sender instanceof Player p){

            if(!permissionManager.hasPermission(p, "fireProject.saciar")){
                return true;
            }

            if(args.length == 0){

                if(p.getFoodLevel() == 20){

                    p.sendMessage("§cVocê já está com a barra de fome cheia.");
                    return true;

                }

                int fomeAumentada = p.getFoodLevel() - 20;
                p.setFoodLevel(20);

                p.spigot().sendMessage(ChatMessageType.ACTION_BAR, TextComponent.fromLegacy("§c# +" + String.format("%.1f", fomeAumentada)));

            }

            if(args.length == 1){

                String pTn = args[0];

                if(!playerManager.hasPlayer(p, pTn)){
                    return true;
                }

                Player pT = Bukkit.getPlayerExact(args[0]);

                if(pT.getFoodLevel() == 20){

                    p.sendMessage("§cO jogador §e" + pT.getName() + " §cjá está com a barra de fome cheia.");
                    return true;

                }

                int fomeAumentada = pT.getFoodLevel() - 20;
                pT.setFoodLevel(20);

                p.sendMessage("§aVocê saciou o jogador §e" + pT.getName());
                pT.spigot().sendMessage(ChatMessageType.ACTION_BAR, TextComponent.fromLegacy("§c# +" + String.format("%.1f", fomeAumentada)));

            }

            if(args.length > 1){

                p.sendMessage("§cUso correto: /saciar ou /saciar <jogador>");

            }

        }

        return  true;

    }

}
