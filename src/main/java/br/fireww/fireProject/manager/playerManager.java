package br.fireww.fireProject.manager;

import br.fireww.fireProject.manager.blockManager;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;

public class playerManager{

    public static boolean hasPlayer(Player player, String pTn){

        OfflinePlayer offline_player = Bukkit.getOfflinePlayer(pTn);

        if(!offline_player.hasPlayedBefore() && !offline_player.isOnline()){

            player.sendMessage("§cO jogador §e" + pTn + " §cnunca entrou no servidor.");

            return false;

        }

        if(!offline_player.isOnline()){

            player.sendMessage("§cO jogador §e" + pTn + " §cestá offline.");

            return false;

        }

        return true;

    }

}
