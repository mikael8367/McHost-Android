package eu.midnightdust.lib.util.screen;

import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_332;
import net.minecraft.class_344;
import net.minecraft.class_4185;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/midnightlib-1.4.1-fabric.jar:eu/midnightdust/lib/util/screen/TexturedOverlayButtonWidget.class */
public class TexturedOverlayButtonWidget extends class_344 {
    public TexturedOverlayButtonWidget(int x3, int y2, int width, int height, int u4, int v2, class_2960 texture, class_4185.class_4241 pressAction) {
        super(x3, y2, width, height, u4, v2, texture, pressAction);
    }

    public TexturedOverlayButtonWidget(int x3, int y2, int width, int height, int u4, int v2, int hoveredVOffset, class_2960 texture, class_4185.class_4241 pressAction) {
        super(x3, y2, width, height, u4, v2, hoveredVOffset, texture, pressAction);
    }

    public TexturedOverlayButtonWidget(int x3, int y2, int width, int height, int u4, int v2, int hoveredVOffset, class_2960 texture, int textureWidth, int textureHeight, class_4185.class_4241 pressAction) {
        super(x3, y2, width, height, u4, v2, hoveredVOffset, texture, textureWidth, textureHeight, pressAction);
    }

    public TexturedOverlayButtonWidget(int x3, int y2, int width, int height, int u4, int v2, int hoveredVOffset, class_2960 texture, int textureWidth, int textureHeight, class_4185.class_4241 pressAction, class_2561 text) {
        super(x3, y2, width, height, u4, v2, hoveredVOffset, texture, textureWidth, textureHeight, pressAction, text);
    }

    public void method_48579(class_332 context, int mouseX, int mouseY, float delta) {
        int i4 = 66;
        if (!method_37303()) {
            i4 = 66 + (this.field_19079 * 2);
        } else if (method_25367()) {
            i4 = 66 + this.field_19079;
        }
        context.method_48586(field_22757, method_46426(), method_46427(), this.field_22758, this.field_22759, 4, 200, 20, 0, i4);
        super.method_48579(context, mouseX, mouseY, delta);
    }
}
