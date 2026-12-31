package com.shark.battleroyale;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.Arrays;

public class SharkBattleRoyale extends JavaPlugin implements Listener {

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(this, this);
        getLogger().info("Shark Battle Royale aktif! Author: DeepSeek");
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        Player p = event.getPlayer();

        // Teleport ke spawn lobby
        Location lobby = p.getWorld().getSpawnLocation();
        p.teleport(lobby);

        // Buka GUI otomatis setelah 10 tick (0.5 detik)
        Bukkit.getScheduler().runTaskLater(this, () -> {
            if (p.isOnline()) {
                p.openInventory(buildMenu());
            }
        }, 10L);
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (command.getName().equalsIgnoreCase("buildlobby")) {
            new LobbyBuilder(Bukkit.getWorlds().get(0)).build();
            sender.sendMessage(ChatColor.GREEN + "[SharkBR] Struktur lobby berhasil dibuat di sekitar spawn.");
            return true;
        }
        return false;
    }

    private Inventory buildMenu() {
        Inventory inv = Bukkit.createInventory(null, 27,
                ChatColor.DARK_GRAY + "⚔ Shark Battle Royale");

        ItemStack join = new ItemStack(Material.ORANGE_DYE);
        ItemMeta jm = join.getItemMeta();
        jm.setDisplayName(ChatColor.GOLD + "" + ChatColor.BOLD + "Gabung room");
        jm.setLore(Arrays.asList(
                ChatColor.GRAY + "Klik untuk masuk ke room yang tersedia",
                ChatColor.YELLOW + "Mode: Solo"
        ));
        join.setItemMeta(jm);
        inv.setItem(11, join);

        ItemStack create = new ItemStack(Material.YELLOW_DYE);
        ItemMeta cm = create.getItemMeta();
        cm.setDisplayName(ChatColor.YELLOW + "" + ChatColor.BOLD + "Buat room");
        cm.setLore(Arrays.asList(
                ChatColor.GRAY + "Klik untuk membuat room baru",
                ChatColor.YELLOW + "Mode: Solo"
        ));
        create.setItemMeta(cm);
        inv.setItem(15, create);

        ItemStack info = new ItemStack(Material.COMPASS);
        ItemMeta im = info.getItemMeta();
        im.setDisplayName(ChatColor.AQUA + "Battle Royale Solo");
        im.setLore(Arrays.asList(
                ChatColor.GRAY + "Last man standing",
                ChatColor.DARK_GRAY + "v1.0"
        ));
        info.setItemMeta(im);
        inv.setItem(13, info);

        return inv;
    }
}
