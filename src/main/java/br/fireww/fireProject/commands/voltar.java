package br.fireww.fireProject.commands;

import br.fireww.fireProject.manager.permissionManager;
import br.fireww.fireProject.manager.blockManager;

import org.bukkit.*;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import javax.annotation.Nonnull;

public class voltar implements CommandExecutor {

    public boolean onCommand(@Nonnull CommandSender sender, @Nonnull Command cmd, @Nonnull String label, @Nonnull String[] args) {

        if(sender instanceof Player p){

            if(!permissionManager.hasPermission(p, "fireProject.voltar")){
                return true;
            }

            Location lastDeath = p.getLastDeathLocation();

            if(lastDeath != null){

                World world_lastDeath = lastDeath.getWorld();
                if(world_lastDeath.getEnvironment() == World.Environment.NETHER || world_lastDeath.getEnvironment() == World.Environment.THE_END){

                    p.sendMessage("§cVocê só pode voltar para o seu último local de morte no mundo normal.");
                    return true;
                }

                Location belowBlock_lastDeath = lastDeath.add(0, -1, 0);
                if(blockManager.isHarmfulBlock(belowBlock_lastDeath.getBlock().getType())){

                    p.sendMessage("§cO bloco abaixo de onde você morreu é perigoso(lava, fogo, espinho)...! Você não pode voltar. ");
                    return true;

                }

                p.teleport(lastDeath);
                p.sendMessage("§eTeletransportado para o último local de morte.");

            }else{

                p.sendMessage("§cVocê não tem nenhum último local de morte registrado.");

            }

        }

        return true;

    }

}
