package com.qhf.leftsb;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.neoforged.fml.ModList;

public class SBCompat {
    private static Class<?> slashBladeClass = null;

    static {
        if (ModList.get().isLoaded("slashblade")) {
            try {
                slashBladeClass = Class.forName("mods.flammpfeil.slashblade.item.ItemSlashBlade");
            } catch (Exception ignored) {}
        }
    }

    public static boolean isSlashBlade(Player player) {
        Item item = player.getMainHandItem().getItem();

        // 如果成功加载到类，就用 instanceof
        if (slashBladeClass != null) {
            return slashBladeClass.isInstance(item);
        }

        // 否则退回你原来的逻辑
        return item.getClass().getSimpleName().toLowerCase().contains("slashblade");
    }

    public static boolean containsWord(Class<?> clazz, String word) {
        String className = clazz.getSimpleName().toLowerCase();
        String searchWord = word.toLowerCase();
        return className.contains(searchWord);
    }
}
