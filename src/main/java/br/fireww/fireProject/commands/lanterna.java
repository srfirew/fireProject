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
import org.bukkit.potion.PotionEffectType;

import javax.annotation.Nonnull;

public class lanterna implements CommandExecutor {

    public boolean onCommand(@Nonnull CommandSender sender, @Nonnull Command cmd, @Nonnull String label, @Nonnull String[] args) {

        if(sender instanceof Player p){

            if(!permissionManager.hasPermission(p, "fireProject.lanterna")){
                return true;
            }

            if(args.length == 0){

                    if(p.getPotionEffect(PotionEffectType.NIGHT_VISION) == null){

                        p.addPotionEffect(PotionEffectType.NIGHT_VISION.createEffect(999999999, 0), true);
                        p.spigot().sendMessage(ChatMessageType.ACTION_BAR, TextComponent.fromLegacy("§eModo lanterna: §a§lATIVADO"));

                    }else{

                        p.removePotionEffect(PotionEffectType.NIGHT_VISION);
                        p.spigot().sendMessage(ChatMessageType.ACTION_BAR, TextComponent.fromLegacy("§eModo lanterna: §c§lDESATIVADO"));

                    }

            }

            if(args.length == 1){

                String pTn = args[0];

                if(!playerManager.hasPlayer(p, pTn)){
                    return true;
                }

                Player pT = Bukkit.getPlayerExact(args[0]);

                if(p.getPotionEffect(PotionEffectType.NIGHT_VISION) == null){

                    pT.addPotionEffect(PotionEffectType.NIGHT_VISION.createEffect(999999999, 0), true);
                    p.sendMessage("§aVocê ativou o modo lanterna para o jogador §e" + pT.getName());
                    pT.spigot().sendMessage(ChatMessageType.ACTION_BAR, TextComponent.fromLegacy("§eModo lanterna: §a§lATIVADO §e- por " + p.getName()));

                }else{

                    pT.removePotionEffect(PotionEffectType.NIGHT_VISION);
                    p.sendMessage("§cVocê desativou o modo lanterna para o jogador §e" + pT.getName());
                    pT.spigot().sendMessage(ChatMessageType.ACTION_BAR, TextComponent.fromLegacy("§eModo lanterna: §c§lDESATIVADO §e- por " + p.getName()));


                }

            }

            if(args.length > 1){

                p.sendMessage("§cUso correto: /voar ou /voar <jogador>");

            }

        }

        return true;

    }

}
