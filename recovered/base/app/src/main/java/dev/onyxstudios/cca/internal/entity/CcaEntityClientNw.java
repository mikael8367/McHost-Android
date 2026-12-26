package dev.onyxstudios.cca.internal.entity;

import dev.onyxstudios.cca.api.v3.component.ComponentKey;
import dev.onyxstudios.cca.api.v3.component.ComponentRegistry;
import dev.onyxstudios.cca.api.v3.component.sync.AutoSyncedComponent;
import dev.onyxstudios.cca.internal.base.ComponentsInternals;
import java.util.Objects;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.class_2540;
import net.minecraft.class_2960;
import net.minecraft.class_638;

/* JADX WARN: Classes with same name are omitted, all sources:
  base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-entity-5.2.1.jar:dev/onyxstudios/cca/internal/entity/CcaEntityClientNw.class
  base.apk:mchost-compat/stacc-153-original-field-annotation.jar:META-INF/jars/cardinal-components-entity-5.2.1.jar:dev/onyxstudios/cca/internal/entity/CcaEntityClientNw.class
 */
/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-entity-5.2.1.jar:dev/onyxstudios/cca/internal/entity/CcaEntityClientNw.class */
public final class CcaEntityClientNw {
    public static void initClient() {
        if (FabricLoader.getInstance().isModLoaded("fabric-networking-api-v1")) {
            ClientPlayNetworking.registerGlobalReceiver(CardinalComponentsEntity.PACKET_ID, (client, handler, buffer, res) -> {
                try {
                    int entityId = buffer.readInt();
                    class_2960 componentTypeId = buffer.method_10810();
                    ComponentKey<?> componentType = ComponentRegistry.get(componentTypeId);
                    if (componentType == null) {
                        return;
                    }
                    class_2540 copy = new class_2540(buffer.copy());
                    client.execute(() -> {
                        try {
                            componentType.maybeGet(((class_638) Objects.requireNonNull(client.field_1687)).method_8469(entityId)).filter(c10 -> {
                                return c10 instanceof AutoSyncedComponent;
                            }).ifPresent(c11 -> {
                                ((AutoSyncedComponent) c11).applySyncPacket(copy);
                            });
                        } finally {
                            copy.release();
                        }
                    });
                } catch (Exception e10) {
                    ComponentsInternals.LOGGER.error("Error while reading entity components from network", e10);
                    throw e10;
                }
            });
        }
    }
}
