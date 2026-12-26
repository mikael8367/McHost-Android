package net.devtech.stacc.mixin;

import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_124;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1836;
import net.minecraft.class_2487;
import net.minecraft.class_2561;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:META-INF/jars/stacc-1.5.3-pre.1.jar:net/devtech/stacc/mixin/SerializationFixin.class */
@Mixin({class_1799.class})
public abstract class SerializationFixin {
    private static final NumberFormat FORMAT = NumberFormat.getNumberInstance(Locale.US);

    @Shadow
    private int field_8031;

    @Shadow
    public abstract int method_7947();

    @Inject(at = {@At("TAIL")}, method = {"<init>(Lnet/minecraft/nbt/NbtCompound;)V"})
    void onDeserialization(class_2487 tag, CallbackInfo callbackInformation) {
        if (tag.method_10545("countInteger")) {
            this.field_8031 = tag.method_10550("countInteger");
        }
    }

    @Inject(at = {@At("TAIL")}, method = {"writeNbt"})
    void onSerialization(class_2487 tag, CallbackInfoReturnable<class_2487> callbackInformationReturnable) {
        if (this.field_8031 > 127) {
            tag.method_10569("countInteger", this.field_8031);
            tag.method_10567("Count", (byte) 127);
        }
    }

    @Environment(EnvType.CLIENT)
    @Inject(method = {"getTooltip"}, at = {@At("RETURN")}, cancellable = true)
    private void addOverflowTooltip(class_1657 player, class_1836 context, CallbackInfoReturnable<List<class_2561>> cir) {
        if (method_7947() > 1000) {
            List<class_2561> texts = (List) cir.getReturnValue();
            texts.add(1, class_2561.method_43470(FORMAT.format(method_7947())).method_27692(class_124.field_1080));
        }
    }
}
