package eu.midnightdust.lib.util;

import com.unity3d.services.UnityAdsConstants;
import java.awt.Color;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/midnightlib-1.4.1-fabric.jar:eu/midnightdust/lib/util/MidnightColorUtil.class */
public class MidnightColorUtil {
    public static float hue;

    public static void tick() {
        if (hue > 1.0f) {
            hue = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
        hue += 0.01f;
    }

    public static Color hex2Rgb(String colorStr) {
        try {
            return Color.decode("#" + colorStr.replace("#", ""));
        } catch (Exception e10) {
            return Color.BLACK;
        }
    }

    public static Color radialRainbow(float saturation, float brightness) {
        return Color.getHSBColor(hue, saturation, brightness);
    }
}
