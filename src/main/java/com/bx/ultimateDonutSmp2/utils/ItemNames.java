package com.bx.ultimateDonutSmp2.utils;

import org.bukkit.Material;

import java.util.Locale;

/** Material/enum display-name prettifying (formerly WorthManager.prettifyMaterial). */
public final class ItemNames {
    private ItemNames() {
    }

    public static String prettify(Material material) {
        if (material == null) {
            return "unknown";
        }
        String[] tokens = material.name().toLowerCase(Locale.US).split("_");
        StringBuilder builder = new StringBuilder();
        for (String token : tokens) {
            if (token.isEmpty()) {
                continue;
            }
            if (!builder.isEmpty()) {
                builder.append(' ');
            }
            builder.append(Character.toUpperCase(token.charAt(0))).append(token.substring(1));
        }
        return builder.toString();
    }
}
