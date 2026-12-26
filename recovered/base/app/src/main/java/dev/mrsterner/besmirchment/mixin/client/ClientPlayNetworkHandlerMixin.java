package dev.mrsterner.besmirchment.mixin.client;

import com.llamalad7.mixinextras.injector.ModifyReceiver;
import dev.mrsterner.besmirchment.common.entity.FinalBroomEntity;
import dev.mrsterner.besmirchment.common.entity.InfectiousSpitEntity;
import dev.mrsterner.besmirchment.common.entity.WitchyDyeEntity;
import dev.mrsterner.besmirchment.common.registry.BSMEntityTypes;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1937;
import net.minecraft.class_2604;
import net.minecraft.class_3857;
import net.minecraft.class_634;
import net.minecraft.class_638;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:dev/mrsterner/besmirchment/mixin/client/ClientPlayNetworkHandlerMixin.class */
@Mixin({class_634.class})
@Environment(EnvType.CLIENT)
public class ClientPlayNetworkHandlerMixin {

    @Shadow
    private class_638 field_3699;

    @ModifyReceiver(method = {"onEntitySpawn"}, at = {@At(value = "INVOKE", target = "Lnet/minecraft/network/packet/s2c/play/EntitySpawnS2CPacket;getEntityType()Lnet/minecraft/entity/EntityType;")})
    private class_2604 onEntitySpawn(class_2604 packet, class_2604 packet2) {
        double x3 = packet.method_11175();
        double y2 = packet.method_11174();
        double z2 = packet.method_11176();
        class_1297 entity = null;
        if (packet2.method_11169() == BSMEntityTypes.FINAL_BROOM) {
            entity = new FinalBroomEntity(BSMEntityTypes.FINAL_BROOM, this.field_3699);
        } else if (packet2.method_11169() == BSMEntityTypes.WITCHY_DYE) {
            entity = new WitchyDyeEntity((class_1299<? extends class_3857>) BSMEntityTypes.WITCHY_DYE, (class_1937) this.field_3699);
        } else if (packet2.method_11169() == BSMEntityTypes.INFECTIOUS_SPIT) {
            entity = new InfectiousSpitEntity(this.field_3699, x3, y2, z2, packet.method_11170(), packet.method_11172(), packet.method_11173());
        }
        if (entity != null) {
            int id2 = packet.method_11167();
            entity.method_43391(x3, y2, z2);
            entity.method_24203(x3, y2, z2);
            entity.method_36457((packet.method_11171() * 360.0f) / 256.0f);
            entity.method_36456((packet.method_11168() * 360.0f) / 256.0f);
            entity.method_5838(id2);
            entity.method_5826(packet.method_11164());
            this.field_3699.method_2942(id2, entity);
        }
        return packet;
    }
}
