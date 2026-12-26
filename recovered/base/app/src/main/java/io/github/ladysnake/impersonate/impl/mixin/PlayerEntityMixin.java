package io.github.ladysnake.impersonate.impl.mixin;

import com.mojang.authlib.GameProfile;
import io.github.ladysnake.impersonate.Impersonator;
import io.github.ladysnake.impersonate.impl.ImpersonateTextContent;
import io.github.ladysnake.impersonate.impl.PlayerEntityExtensions;
import net.minecraft.class_1299;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1937;
import net.minecraft.class_2561;
import net.minecraft.class_2940;
import net.minecraft.class_2945;
import net.minecraft.class_5250;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:io/github/ladysnake/impersonate/impl/mixin/PlayerEntityMixin.class */
@Mixin({class_1657.class})
public abstract class PlayerEntityMixin extends class_1309 implements PlayerEntityExtensions {

    @Shadow
    @Final
    private GameProfile field_7507;

    @Shadow
    @Final
    protected static class_2940<Byte> field_7518;

    @Unique
    private boolean wantsCapeDisplay;

    protected PlayerEntityMixin(class_1299<? extends class_1309> type, class_1937 world) {
        super(type, world);
    }

    @Override // io.github.ladysnake.impersonate.impl.PlayerEntityExtensions
    public GameProfile impersonate_getActualGameProfile() {
        return this.field_7507;
    }

    @Override // io.github.ladysnake.impersonate.impl.PlayerEntityExtensions
    public void impersonate_resetCape() {
        if (this.wantsCapeDisplay) {
            class_2945 dataTracker = method_5841();
            byte modelMask = ((Byte) dataTracker.method_12789(field_7518)).byteValue();
            byte newModelMask = (byte) (modelMask | 1);
            dataTracker.method_12778(field_7518, Byte.valueOf(newModelMask));
        }
    }

    @Override // io.github.ladysnake.impersonate.impl.PlayerEntityExtensions
    public void impersonate_disableCape() {
        class_2945 dataTracker = method_5841();
        byte modelMask = ((Byte) dataTracker.method_12789(field_7518)).byteValue();
        this.wantsCapeDisplay = (modelMask & 1) != 0;
        byte newModelMask = (byte) (modelMask & (-2));
        dataTracker.method_12778(field_7518, Byte.valueOf(newModelMask));
    }

    @Inject(method = {"getName"}, at = {@At("RETURN")}, cancellable = true)
    private void fakeName(CallbackInfoReturnable<class_2561> cir) {
        class_1657 self = (class_1657) this;
        if (Impersonator.get(self).isImpersonating()) {
            cir.setReturnValue(class_5250.method_43477(ImpersonateTextContent.get(self, method_37908().field_9236)));
        }
    }
}
