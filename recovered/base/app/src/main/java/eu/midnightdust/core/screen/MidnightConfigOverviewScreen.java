package eu.midnightdust.core.screen;

import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import eu.midnightdust.core.MidnightLibClient;
import eu.midnightdust.lib.config.MidnightConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_339;
import net.minecraft.class_364;
import net.minecraft.class_4185;
import net.minecraft.class_4265;
import net.minecraft.class_437;
import net.minecraft.class_5244;
import net.minecraft.class_6379;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/midnightlib-1.4.1-fabric.jar:eu/midnightdust/core/screen/MidnightConfigOverviewScreen.class */
@Environment(EnvType.CLIENT)
public class MidnightConfigOverviewScreen extends class_437 {
    private final class_437 parent;
    private MidnightOverviewListWidget list;

    public MidnightConfigOverviewScreen(class_437 parent) {
        super(class_2561.method_43471("midnightlib.overview.title"));
        this.parent = parent;
    }

    protected void method_25426() {
        method_37063(class_4185.method_46430(class_5244.field_24334, button -> {
            ((class_310) Objects.requireNonNull(this.field_22787)).method_1507(this.parent);
        }).method_46434((this.field_22789 / 2) - 100, this.field_22790 - 28, 200, 20).method_46431());
        this.list = new MidnightOverviewListWidget(this.field_22787, this.field_22789, this.field_22790, 32, this.field_22790 - 32, 25);
        if (this.field_22787 != null && this.field_22787.field_1687 != null) {
            this.list.method_31322(false);
        }
        method_25429(this.list);
        List<String> sortedMods = new ArrayList<>(MidnightConfig.configClass.keySet());
        Collections.sort(sortedMods);
        sortedMods.forEach(modid -> {
            if (!MidnightLibClient.hiddenMods.contains(modid)) {
                this.list.addButton(class_4185.method_46430(class_2561.method_43471(modid + ".midnightconfig.title"), button2 -> {
                    ((class_310) Objects.requireNonNull(this.field_22787)).method_1507(MidnightConfig.getScreen(this, modid));
                }).method_46434((this.field_22789 / 2) - 125, this.field_22790 - 28, 250, 20).method_46431());
            }
        });
        super.method_25426();
    }

    public void method_25394(class_332 context, int mouseX, int mouseY, float delta) {
        method_25420(context);
        this.list.method_25394(context, mouseX, mouseY, delta);
        context.method_27534(this.field_22793, this.field_22785, this.field_22789 / 2, 15, 16777215);
        super.method_25394(context, mouseX, mouseY, delta);
    }

    /* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/midnightlib-1.4.1-fabric.jar:eu/midnightdust/core/screen/MidnightConfigOverviewScreen$MidnightOverviewListWidget.class */
    @Environment(EnvType.CLIENT)
    public static class MidnightOverviewListWidget extends class_4265<OverviewButtonEntry> {
        class_327 textRenderer;

        @Nullable
        public /* bridge */ /* synthetic */ class_364 method_25399() {
            return super.method_25336();
        }

        public MidnightOverviewListWidget(class_310 minecraftClient, int i4, int j, int k10, int l10, int m8) {
            super(minecraftClient, i4, j, k10, l10, m8);
            this.field_22744 = false;
            this.textRenderer = minecraftClient.field_1772;
        }

        public int method_25329() {
            return this.field_22742 - 7;
        }

        public void addButton(class_339 button) {
            method_25321(OverviewButtonEntry.create(button));
        }

        public int method_25322() {
            return CommonGatewayClient.CODE_400;
        }
    }

    /* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/midnightlib-1.4.1-fabric.jar:eu/midnightdust/core/screen/MidnightConfigOverviewScreen$OverviewButtonEntry.class */
    public static class OverviewButtonEntry extends class_4265.class_4266<OverviewButtonEntry> {
        private final class_339 button;
        private final List<class_339> buttonList = new ArrayList();

        private OverviewButtonEntry(class_339 button) {
            this.button = button;
            this.buttonList.add(button);
        }

        public static OverviewButtonEntry create(class_339 button) {
            return new OverviewButtonEntry(button);
        }

        public void method_25343(class_332 context, int index, int y2, int x3, int entryWidth, int entryHeight, int mouseX, int mouseY, boolean hovered, float tickDelta) {
            this.button.method_46419(y2);
            this.button.method_25394(context, mouseX, mouseY, tickDelta);
        }

        public List<? extends class_364> method_25396() {
            return this.buttonList;
        }

        public List<? extends class_6379> method_37025() {
            return this.buttonList;
        }
    }
}
