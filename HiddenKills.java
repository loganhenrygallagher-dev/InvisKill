
package me.hiddenkills;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.plugin.java.JavaPlugin;

public class HiddenKills extends JavaPlugin implements Listener {

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(this, this);
        getLogger().info("HiddenKills enabled!");
    }

    @EventHandler
    public void onPlayerDeath(PlayerDeathEvent event) {
        Player victim = event.getEntity();

        if (victim.getKiller() != null) {
            Player killer = victim.getKiller();

            if (killer.hasPotionEffect(
                    org.bukkit.potion.PotionEffectType.INVISIBILITY)) {

                event.setDeathMessage(
                    victim.getName() + " was slain"
                );
            }
        }
    }
}
