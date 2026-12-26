package dev.onyxstudios.cca.internal.entity;

import dev.onyxstudios.cca.api.v3.component.Component;
import dev.onyxstudios.cca.api.v3.component.ComponentKey;
import dev.onyxstudios.cca.api.v3.component.ComponentProvider;
import dev.onyxstudios.cca.api.v3.entity.PlayerCopyCallback;
import dev.onyxstudios.cca.api.v3.entity.PlayerSyncCallback;
import dev.onyxstudios.cca.api.v3.entity.RespawnCopyStrategy;
import dev.onyxstudios.cca.api.v3.entity.TrackingStartCallback;
import java.util.Set;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.class_1297;
import net.minecraft.class_1928;
import net.minecraft.class_2960;
import net.minecraft.class_3222;

/* JADX WARN: Classes with same name are omitted, all sources:
  base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-entity-5.2.1.jar:dev/onyxstudios/cca/internal/entity/CardinalComponentsEntity.class
  base.apk:mchost-compat/stacc-153-original-field-annotation.jar:META-INF/jars/cardinal-components-entity-5.2.1.jar:dev/onyxstudios/cca/internal/entity/CardinalComponentsEntity.class
 */
/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-entity-5.2.1.jar:dev/onyxstudios/cca/internal/entity/CardinalComponentsEntity.class */
public final class CardinalComponentsEntity {
    public static final class_2960 PACKET_ID = new class_2960("cardinal-components", "entity_sync");

    public static void init() {
        if (FabricLoader.getInstance().isModLoaded("fabric-networking-api-v1")) {
            PlayerSyncCallback.EVENT.register(player -> {
                syncEntityComponents(player, player);
            });
            TrackingStartCallback.EVENT.register(CardinalComponentsEntity::syncEntityComponents);
        }
        PlayerCopyCallback.EVENT.register(CardinalComponentsEntity::copyData);
    }

    private static void copyData(class_3222 original, class_3222 clone, boolean lossless) {
        boolean keepInventory = original.method_37908().method_8450().method_8355(class_1928.field_19389) || clone.method_7325();
        Set<ComponentKey<?>> keys = ((ComponentProvider) original).getComponentContainer().keys();
        for (ComponentKey<?> key : keys) {
            copyData(original, clone, lossless, keepInventory, key, !((SwitchablePlayerEntity) original).cca$isSwitchingCharacter());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <C extends Component> void copyData(class_3222 original, class_3222 clone, boolean lossless, boolean keepInventory, ComponentKey<C> key, boolean sameCharacter) {
        RespawnCopyStrategy.get(key).copyForRespawn(key.get(original), key.get(clone), lossless, keepInventory, sameCharacter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void syncEntityComponents(class_3222 player, class_1297 tracked) {
        ComponentProvider provider = (ComponentProvider) tracked;
        for (ComponentKey<?> key : provider.getComponentContainer().keys()) {
            key.syncWith(player, provider);
        }
    }
}
