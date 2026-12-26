package net.devtech.stacc.mixin;

import io.netty.buffer.ByteBuf;
import net.minecraft.class_1799;
import net.minecraft.class_2540;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:META-INF/jars/stacc-1.5.3-pre.1.jar:net/devtech/stacc/mixin/DesyncFixin.class */
@Mixin({class_2540.class})
public abstract class DesyncFixin {
    @Shadow
    public abstract ByteBuf writeInt(int i4);

    @Shadow
    public abstract int readInt();

    @Inject(method = {"writeItemStack(Lnet/minecraft/item/ItemStack;)Lnet/minecraft/network/PacketByteBuf;"}, at = {@At(value = "INVOKE", target = "Lnet/minecraft/network/PacketByteBuf;writeNbt(Lnet/minecraft/nbt/NbtCompound;)Lnet/minecraft/network/PacketByteBuf;")})
    private void write(class_1799 itemStack, CallbackInfoReturnable<class_2540> cir) {
        writeInt(itemStack.method_7947());
    }

    @ModifyArg(method = {"readItemStack"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/item/ItemStack;<init>(Lnet/minecraft/item/ItemConvertible;I)V"), index = 1)
    private int doThing(int amount) {
        return readInt();
    }
}
