package br.fireww.fireProject;

import br.fireww.fireProject.commands.*;
import org.bukkit.plugin.java.JavaPlugin;
import org.checkerframework.checker.nullness.qual.NonNull;
import net.kyori.adventure.platform.bukkit.BukkitAudiences;

public final class FireProject extends JavaPlugin {

    private static FireProject instance;
    private BukkitAudiences adventure;

    //FireProject fp = FireProject.getInstance(); -> instanciar FireProject em outra classe

    public static FireProject getInstance() {
        return instance;
    }

    public @NonNull BukkitAudiences adventure() {
        if(this.adventure == null) {
            throw new IllegalStateException("Tried to access Adventure when the plugin was disabled!");
        }
        return this.adventure;
    }

    @Override
    public void onEnable() {

        System.out.println("[FireProject] Plugin ativado com sucesso!");

        instance = this;
        this.adventure = BukkitAudiences.create(this);

        getCommand("curar").setExecutor(new curar());
        getCommand("saciar").setExecutor(new saciar());
        getCommand("voltar").setExecutor(new voltar());
        getCommand("gm").setExecutor(new gamemode());
        getCommand("lanterna").setExecutor(new lanterna());
        getCommand("voar").setExecutor(new voar());


    }

}
