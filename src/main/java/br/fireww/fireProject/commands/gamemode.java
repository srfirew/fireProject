package br.fireww.fireProject.commands;

import br.fireww.fireProject.manager.permissionManager;
import br.fireww.fireProject.manager.playerManager;

import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class gamemode implements CommandExecutor{

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command cmd, @NotNull String label, @NotNull String[] args) {

        if(sender instanceof Player p){

            if(!permissionManager.hasPermission(p, "fireProject.gamemode")){
                return true;
            }

            if(args.length == 0 || args.length > 2){

                p.sendMessage("§cUso correto: /gm <modo> ou /gm <modo> <jogador>");

            }

            //getLastGamemode -> implementar

            if(args.length == 1){

                if(args[0].equalsIgnoreCase("0") ||  args[0].equalsIgnoreCase("survival")){

                    p.setGameMode(GameMode.SURVIVAL);
                    p.sendMessage("§aVocê entrou no modo de jogo sobrevivência.");

                }

                if(args[0].equalsIgnoreCase("1") ||  args[0].equalsIgnoreCase("creative")){

                    p.setGameMode(GameMode.CREATIVE);
                    p.sendMessage("§aVocê entrou no modo de jogo criativo.");

                }

                if(args[0].equalsIgnoreCase("2") ||  args[0].equalsIgnoreCase("spectator")){

                    p.setGameMode(GameMode.SPECTATOR);
                    p.sendMessage("§aVocê entrou no modo de jogo espectador.");

                }

                if(args[0].equalsIgnoreCase("3") ||  args[0].equalsIgnoreCase("adventure")){

                    p.setGameMode(GameMode.ADVENTURE);
                    p.sendMessage("§aVocê entrou no modo de jogo aventura.");

                }

            }

            if(args.length == 2){

                String pTn = args[1];

                if(!playerManager.hasPlayer(p, pTn)){
                    return true;
                }

                Player pT = Bukkit.getPlayerExact(args[1]);

                if(args[0].equalsIgnoreCase("0") ||  args[0].equalsIgnoreCase("survival")){

                    pT.setGameMode(GameMode.SURVIVAL);
                    p.sendMessage("§aVocê definiu o modo de jogo do jogador §e" + pT.getName() + " §acomo §esobrevivência.");
                    pT.sendMessage("§aVocê entrou no modo de jogo sobrevivência.");

                }

                if(args[0].equalsIgnoreCase("1") ||  args[0].equalsIgnoreCase("creative")){

                    pT.setGameMode(GameMode.CREATIVE);
                    p.sendMessage("§aVocê definiu o modo de jogo do jogador §e" + pT.getName() + " §acomo §ecriativo.");
                    pT.sendMessage("§aVocê entrou no modo de jogo criativo.");


                }

                if(args[0].equalsIgnoreCase("2") ||  args[0].equalsIgnoreCase("spectator")){

                    pT.setGameMode(GameMode.SPECTATOR);
                    p.sendMessage("§aVocê definiu o modo de jogo do jogador §e" + pT.getName() + " §acomo §eespectador.");
                    pT.sendMessage("§aVocê entrou no modo de jogo espectador.");


                }

                if(args[0].equalsIgnoreCase("3") ||  args[0].equalsIgnoreCase("adventure")){

                    pT.setGameMode(GameMode.ADVENTURE);
                    p.sendMessage("§aVocê definiu o modo de jogo do jogador §e" + pT.getName() + " §acomo §eaventura.");
                    pT.sendMessage("§aVocê entrou no modo de jogo aventura.");


                }

            }

        }

        return false;
    }
}
