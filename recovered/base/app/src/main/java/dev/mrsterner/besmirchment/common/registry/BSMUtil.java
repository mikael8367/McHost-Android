package dev.mrsterner.besmirchment.common.registry;

import com.unity3d.services.UnityAdsConstants;
import dev.mrsterner.besmirchment.common.Besmirchment;
import java.util.function.Predicate;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1675;
import net.minecraft.class_1747;
import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_2378;
import net.minecraft.class_243;
import net.minecraft.class_3966;
import net.minecraft.class_7923;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:dev/mrsterner/besmirchment/common/registry/BSMUtil.class */
public class BSMUtil {
    public static <T> T register(class_2378<? super T> class_2378Var, String str, T t10) {
        return (T) class_2378.method_10230(class_2378Var, Besmirchment.id(str), t10);
    }

    public static class_2248 registerBlock(String name, class_2248 entry) {
        class_2378.method_10230(class_7923.field_41178, Besmirchment.id(name), new class_1747(entry, new FabricItemSettings()));
        return (class_2248) class_2378.method_10230(class_7923.field_41175, Besmirchment.id(name), entry);
    }

    public static class_3966 hitscanEntity(class_1937 world, class_1309 user, double distance, Predicate<class_1297> targetPredicate) {
        class_243 vec3d = user.method_5836(1.0f);
        class_243 vec3d2 = user.method_5828(1.0f);
        class_243 vec3d3 = vec3d.method_1031(vec3d2.field_1352 * 16.0d, vec3d2.field_1351 * 16.0d, vec3d2.field_1350 * 16.0d);
        double squareDistance = Math.pow(distance, 2.0d);
        return class_1675.method_18077(world, user, vec3d, vec3d3, user.method_5829().method_18804(vec3d2.method_1021(squareDistance)).method_1009(1.0d, 1.0d, 1.0d), targetPredicate);
    }

    public static int HSBtoRGB(float hue, float saturation, float brightness) {
        int r7 = 0;
        int g3 = 0;
        int b10 = 0;
        if (saturation == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            int i4 = (int) ((brightness * 255.0f) + 0.5f);
            b10 = i4;
            g3 = i4;
            r7 = i4;
        } else {
            float h7 = (hue - ((float) Math.floor(hue))) * 6.0f;
            float f10 = h7 - ((float) Math.floor(h7));
            float p10 = brightness * (1.0f - saturation);
            float q10 = brightness * (1.0f - (saturation * f10));
            float t10 = brightness * (1.0f - (saturation * (1.0f - f10)));
            switch ((int) h7) {
                case 0:
                    r7 = (int) ((brightness * 255.0f) + 0.5f);
                    g3 = (int) ((t10 * 255.0f) + 0.5f);
                    b10 = (int) ((p10 * 255.0f) + 0.5f);
                    break;
                case 1:
                    r7 = (int) ((q10 * 255.0f) + 0.5f);
                    g3 = (int) ((brightness * 255.0f) + 0.5f);
                    b10 = (int) ((p10 * 255.0f) + 0.5f);
                    break;
                case 2:
                    r7 = (int) ((p10 * 255.0f) + 0.5f);
                    g3 = (int) ((brightness * 255.0f) + 0.5f);
                    b10 = (int) ((t10 * 255.0f) + 0.5f);
                    break;
                case 3:
                    r7 = (int) ((p10 * 255.0f) + 0.5f);
                    g3 = (int) ((q10 * 255.0f) + 0.5f);
                    b10 = (int) ((brightness * 255.0f) + 0.5f);
                    break;
                case 4:
                    r7 = (int) ((t10 * 255.0f) + 0.5f);
                    g3 = (int) ((p10 * 255.0f) + 0.5f);
                    b10 = (int) ((brightness * 255.0f) + 0.5f);
                    break;
                case 5:
                    r7 = (int) ((brightness * 255.0f) + 0.5f);
                    g3 = (int) ((p10 * 255.0f) + 0.5f);
                    b10 = (int) ((q10 * 255.0f) + 0.5f);
                    break;
            }
        }
        return (-16777216) | (r7 << 16) | (g3 << 8) | (b10 << 0);
    }
}
