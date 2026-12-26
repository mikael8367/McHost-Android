package com.glisco.numismaticoverhaul.client.gui;

import com.glisco.numismaticoverhaul.NumismaticOverhaul;
import com.glisco.numismaticoverhaul.block.PiggyBankScreenHandler;
import io.wispforest.owo.ui.base.BaseUIModelHandledScreen;
import io.wispforest.owo.ui.component.TextureComponent;
import io.wispforest.owo.ui.container.FlowLayout;
import io.wispforest.owo.ui.core.Sizing;
import net.minecraft.class_1661;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_332;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/client/gui/PiggyBankScreen.class */
public class PiggyBankScreen extends BaseUIModelHandledScreen<FlowLayout, PiggyBankScreenHandler> {
    private TextureComponent bronzeHint;
    private TextureComponent silverHint;
    private TextureComponent goldHint;

    public PiggyBankScreen(PiggyBankScreenHandler handler, class_1661 inventory, class_2561 title) {
        super(handler, inventory, title, FlowLayout.class, NumismaticOverhaul.id("piggy_bank"));
        this.field_2779 = 145;
        this.field_25270 = this.field_2779 - 94;
        this.field_25267 = (this.field_2792 - class_310.method_1551().field_1772.method_27525(title)) / 2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void build(FlowLayout rootComponent) {
        this.bronzeHint = this.uiAdapter.rootComponent.childById(TextureComponent.class, "bronze-hint");
        this.silverHint = this.uiAdapter.rootComponent.childById(TextureComponent.class, "silver-hint");
        this.goldHint = this.uiAdapter.rootComponent.childById(TextureComponent.class, "gold-hint");
    }

    public void method_25394(class_332 context, int mouseX, int mouseY, float delta) {
        super.method_25394(context, mouseX, mouseY, delta);
        this.bronzeHint.sizing(((PiggyBankScreenHandler) this.field_2797).method_7611(0).method_7681() ? Sizing.fixed(0) : Sizing.fixed(16));
        this.silverHint.sizing(((PiggyBankScreenHandler) this.field_2797).method_7611(1).method_7681() ? Sizing.fixed(0) : Sizing.fixed(16));
        this.goldHint.sizing(((PiggyBankScreenHandler) this.field_2797).method_7611(2).method_7681() ? Sizing.fixed(0) : Sizing.fixed(16));
    }
}
