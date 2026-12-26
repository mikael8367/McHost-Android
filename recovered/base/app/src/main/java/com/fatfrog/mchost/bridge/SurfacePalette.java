package com.fatfrog.mchost.bridge;

import java.util.Locale;

/* JADX INFO: loaded from: base.apk:assets/live-map/McHostBridge.jar:com/fatfrog/mchost/bridge/SurfacePalette.class */
public final class SurfacePalette {
    private SurfacePalette() {
    }

    public static int block(String identifier) {
        String s3 = identifier.toLowerCase(Locale.ROOT);
        if (s3.endsWith("air")) {
            return 0;
        }
        if (s3.contains("water") || s3.contains("bubble_column")) {
            return -13010242;
        }
        if (s3.contains("lava")) {
            return -1870814;
        }
        if (s3.contains("snow") || s3.contains("quartz")) {
            return -1642775;
        }
        if (s3.contains("ice")) {
            return -5841946;
        }
        if (s3.contains("sand")) {
            return s3.contains("red") ? -4492218 : -2701427;
        }
        if (s3.contains("leaves")) {
            return -13074617;
        }
        if (s3.contains("grass") || s3.contains("moss")) {
            return -8869558;
        }
        if (s3.contains("dirt") || s3.contains("mud") || s3.contains("farmland")) {
            return -8363196;
        }
        if (s3.contains("log") || s3.contains("wood") || s3.contains("planks")) {
            return -6522545;
        }
        if (s3.contains("stone") || s3.contains("gravel") || s3.contains("andesite")) {
            return -7828346;
        }
        if (s3.contains("deepslate") || s3.contains("blackstone")) {
            return -11643557;
        }
        if (s3.contains("brick")) {
            return -6462895;
        }
        String[] names = {"white", "orange", "magenta", "light_blue", "yellow", "lime", "pink", "gray", "cyan", "purple", "blue", "brown", "green", "red", "black"};
        int[] colors = {15263452, 14320694, 11424951, 7056336, 14664256, 9026881, 14192548, 7304055, 4101790, 8737959, 4614320, 7690561, 5339206, 11355456, 3159099};
        for (int i4 = 0; i4 < names.length; i4++) {
            if (s3.startsWith(names[i4] + "_") || s3.contains(":" + names[i4] + "_")) {
                return (-16777216) | colors[i4];
            }
        }
        int hash = s3.hashCode();
        return (-16777216) | ((80 + (hash & 95)) << 16) | ((80 + ((hash >>> 8) & 95)) << 8) | (80 + ((hash >>> 16) & 95));
    }

    public static int biome(String identifier) {
        String s3 = identifier.toLowerCase(Locale.ROOT);
        if (s3.contains("ocean")) {
            return -13541990;
        }
        if (s3.contains("river")) {
            return -11822650;
        }
        if (s3.contains("desert") || s3.contains("beach")) {
            return -2440061;
        }
        if (s3.contains("snow") || s3.contains("frozen") || s3.contains("ice")) {
            return -2495507;
        }
        if (s3.contains("jungle")) {
            return -14451895;
        }
        if (s3.contains("forest") || s3.contains("taiga")) {
            return -12351392;
        }
        if (s3.contains("swamp")) {
            return -8944821;
        }
        if (s3.contains("badlands")) {
            return -4228787;
        }
        if (s3.contains("plains") || s3.contains("meadow")) {
            return -7226783;
        }
        if (s3.contains("mountain") || s3.contains("peak")) {
            return -7365735;
        }
        return block(s3);
    }
}
