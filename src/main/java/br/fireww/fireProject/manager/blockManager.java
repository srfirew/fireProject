package br.fireww.fireProject.manager;

import org.bukkit.Material;

public class blockManager{

    public static boolean isHarmfulBlock(Material material){

        return switch (material) {
            case LAVA, FIRE, SOUL_FIRE, MAGMA_BLOCK, WITHER_ROSE, POINTED_DRIPSTONE -> true;
            default -> false;
        };

    }

}
