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

public class voar implements CommandExecutor {

    public boolean onCommand(@Nonnull CommandSender sender, @Nonnull Command cmd, @Nonnull String label, @Nonnull String[] args) {

        if(sender instanceof Player p){

            if(!permissionManager.hasPermission(p, "fireProject.voar")) {
                return true;
            }

            if(args.length == 0) {

                if(!p.isFlying()){

                    p.setAllowFlight(true);
                    p.setFlying(true);
                    p.spigot().sendMessage(ChatMessageType.ACTION_BAR, TextComponent.fromLegacy("§eModo voar: §a§lATIVADO"));

                }else{

                    p.setAllowFlight(false);
                    p.setFlying(false);
                    p.spigot().sendMessage(ChatMessageType.ACTION_BAR, TextComponent.fromLegacy("§eModo voar: §c§lDESATIVADO"));

                }

            }

            if(args.length == 1){

                String pTn = args[0];

                if(!playerManager.hasPlayer(p, pTn)){
                    return true;
                }

                Player pT = Bukkit.getPlayerExact(args[0]);

                if(!pT.isFlying()){

                    pT.setAllowFlight(true);
                    pT.setFlying(true);
                    p.sendMessage("§aVocê ativou o modo voar para o jogador §e" + pT.getName());
                    pT.spigot().sendMessage(ChatMessageType.ACTION_BAR, TextComponent.fromLegacy("§eModo voar: §a§lATIVADO §e- por " + p.getName()));

                }else{

                    pT.setAllowFlight(false);
                    pT.setFlying(false);
                    p.sendMessage("§cVocê desativou o modo voar para o jogador §e" + pT.getName());
                    pT.spigot().sendMessage(ChatMessageType.ACTION_BAR, TextComponent.fromLegacy("§eModo voar: §c§lDESATIVADO §e- por " + p.getName()));

                }

            }

            if(args.length > 1){

                p.sendMessage("§cUso correto: /voar ou /voar <jogador>");

            }


        }

        return true;
    }

}
