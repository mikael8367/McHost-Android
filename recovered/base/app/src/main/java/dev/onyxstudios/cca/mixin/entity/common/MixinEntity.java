package dev.onyxstudios.cca.mixin.entity.common;

import dev.onyxstudios.cca.api.v3.component.ComponentContainer;
import dev.onyxstudios.cca.api.v3.component.ComponentKey;
import dev.onyxstudios.cca.api.v3.component.ComponentProvider;
import dev.onyxstudios.cca.api.v3.component.sync.AutoSyncedComponent;
import dev.onyxstudios.cca.api.v3.component.sync.ComponentPacketWriter;
import dev.onyxstudios.cca.internal.entity.CardinalComponentsEntity;
import dev.onyxstudios.cca.internal.entity.CardinalEntityInternals;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Deque;
import java.util.List;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.PlayerLookup;
import net.minecraft.class_1297;
import net.minecraft.class_1937;
import net.minecraft.class_2487;
import net.minecraft.class_2540;
import net.minecraft.class_2658;
import net.minecraft.class_3222;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/* JADX WARN: Classes with same name are omitted, all sources:
  base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-entity-5.2.1.jar:dev/onyxstudios/cca/mixin/entity/common/MixinEntity.class
  base.apk:mchost-compat/stacc-153-original-field-annotation.jar:META-INF/jars/cardinal-components-entity-5.2.1.jar:dev/onyxstudios/cca/mixin/entity/common/MixinEntity.class
 */
/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-entity-5.2.1.jar:dev/onyxstudios/cca/mixin/entity/common/MixinEntity.class */
@Mixin({class_1297.class})
public abstract class MixinEntity implements ComponentProvider {

    @Unique
    private ComponentContainer components;

    @Shadow
    public class_1937 field_6002;

    @Shadow
    public abstract int method_5628();

    @Inject(method = {"<init>*"}, at = {@At("RETURN")})
    private void initDataTracker(CallbackInfo ci2) {
        this.components = CardinalEntityInternals.createEntityComponentContainer((class_1297) this);
    }

    @Inject(method = {"writeNbt"}, at = {@At("RETURN")})
    private void toTag(class_2487 inputTag, CallbackInfoReturnable<class_2487> cir) {
        this.components.toTag((class_2487) cir.getReturnValue());
    }

    @Inject(method = {"readNbt"}, at = {@At(value = "INVOKE", target = "Lnet/minecraft/entity/Entity;readCustomDataFromNbt(Lnet/minecraft/nbt/NbtCompound;)V", shift = At.Shift.AFTER)})
    private void fromTag(class_2487 tag, CallbackInfo ci2) {
        this.components.fromTag(tag);
    }

    @Override // dev.onyxstudios.cca.api.v3.component.ComponentProvider
    @Nonnull
    public ComponentContainer getComponentContainer() {
        return this.components;
    }

    @Override // dev.onyxstudios.cca.api.v3.component.ComponentProvider
    public Iterable<class_3222> getRecipientsForComponentSync() {
        class_3222 class_3222Var = (class_1297) this;
        if (!this.field_6002.field_9236) {
            Deque<class_3222> watchers = new ArrayDeque<>((Collection<? extends class_3222>) PlayerLookup.tracking(class_3222Var));
            if (class_3222Var instanceof class_3222) {
                class_3222 player = class_3222Var;
                if (player.field_13987 != null) {
                    watchers.addFirst(player);
                }
            }
            return watchers;
        }
        return List.of();
    }

    @Override // dev.onyxstudios.cca.api.v3.component.ComponentProvider
    @Nullable
    public <C extends AutoSyncedComponent> class_2658 toComponentPacket(ComponentKey<? super C> key, ComponentPacketWriter writer, class_3222 recipient) {
        class_2540 buf = PacketByteBufs.create();
        buf.writeInt(method_5628());
        buf.method_10812(key.getId());
        writer.writeSyncPacket(buf, recipient);
        return new class_2658(CardinalComponentsEntity.PACKET_ID, buf);
    }
}
