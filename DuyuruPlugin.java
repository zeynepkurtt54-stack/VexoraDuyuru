package com.yusuf.vexoraduyuru;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Commmnd;
import org.bukkit.command.CommandSender;
import org.bukkit.plugin.java.JavaPlugin;

public class DuyuruPlugin extends JavaPlugin {

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!command.getName().equalsIgnoreCase("duyuru")) {
            return false;
        }

        if (!sender.hasPermission("vexora.duyuru")) {
            sender.sendMessage(ChatColor.RED + "Bu komutu kullanma yetkin yok.");
            return true;
        }

        if (args.length == 0) {
            sender.sendMessage(ChatColor.BLUE + "Kullanim: /duyuru <mesaj>");
            return true;
        }

        String mesaj = String.join(" ", args);
        String baslik = ChatColor.BLUE + "" + ChatColor.BOLD + "Vexora SMP";
        String icerik = ChatColor.AQUA + mesaj;

        Bukkit.broadcastMessage("");
        Bukkit.broadcastMessage(baslik);
        Bukkit.broadcastMessage(icerik);
        Bukkit.broadcastMessage("");
        return true;
    }
}
