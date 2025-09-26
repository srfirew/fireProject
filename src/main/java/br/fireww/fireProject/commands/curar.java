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

public class curar implements CommandExecutor {


    public boolean onCommand(@Nonnull CommandSender sender, @Nonnull Command cmd, @Nonnull String label, @Nonnull String[] args) {

        if(sender instanceof Player p){

            if(!permissionManager.hasPermission(p, "fireProject.curar")){
                return true;
            }

            if(args.length == 0){

                if(p.getHealth() == p.getMaxHealth()){

                    p.sendMessage("§cVocê já está com a vida cheia.");
                    return true;

                }

                double vidaAumentada = p.getHealthScale() - p.getHealth();
                p.setHealth(p.getMaxHealth());

                p.spigot().sendMessage(ChatMessageType.ACTION_BAR, TextComponent.fromLegacy("§c❤ +" + String.format("%.1f", vidaAumentada)));

            }

            if(args.length == 1){

                String pTn = args[0];

                if(!playerManager.hasPlayer(p, pTn)){
                    return true;
                }

                Player pT = Bukkit.getPlayerExact(args[0]);

                if(pT.getHealth() == pT.getMaxHealth()){

                    p.sendMessage("§cO jogador §e" + pT.getName() + " §cjá está com a vida cheia.");
                    return true;

                }

                double vidaAumentada = pT.getHealthScale() - pT.getHealth();
                pT.setHealth(pT.getMaxHealth());

                p.sendMessage("§aVocê curou o jogador §e" + pT.getName());
                pT.spigot().sendMessage(ChatMessageType.ACTION_BAR, TextComponent.fromLegacy("§c❤ +" + String.format("%.1f", vidaAumentada)));

            }

            if(args.length > 1){

                p.sendMessage("§cUso correto: /curar ou /curar <jogador>");

            }

        }

        return  true;

    }

}
