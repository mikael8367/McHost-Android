package dev.onyxstudios.cca.api.v3.entity;

import dev.onyxstudios.cca.api.v3.component.Component;
import dev.onyxstudios.cca.api.v3.component.ComponentKey;
import dev.onyxstudios.cca.api.v3.component.CopyableComponent;
import dev.onyxstudios.cca.internal.entity.CardinalEntityInternals;
import net.minecraft.class_2487;

/* JADX WARN: Classes with same name are omitted, all sources:
  base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-entity-5.2.1.jar:dev/onyxstudios/cca/api/v3/entity/RespawnCopyStrategy.class
  base.apk:mchost-compat/stacc-153-original-field-annotation.jar:META-INF/jars/cardinal-components-entity-5.2.1.jar:dev/onyxstudios/cca/api/v3/entity/RespawnCopyStrategy.class
 */
/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-entity-5.2.1.jar:dev/onyxstudios/cca/api/v3/entity/RespawnCopyStrategy.class */
@FunctionalInterface
public interface RespawnCopyStrategy<C extends Component> {
    public static final RespawnCopyStrategy<Component> ALWAYS_COPY = (from, to, lossless, keepInventory, sameCharacter) -> {
        copy(from, to);
    };
    public static final RespawnCopyStrategy<Component> CHARACTER = (from, to, lossless, keepInventory, sameCharacter) -> {
        if (sameCharacter) {
            copy(from, to);
        }
    };
    public static final RespawnCopyStrategy<Component> INVENTORY = (from, to, lossless, keepInventory, sameCharacter) -> {
        if (lossless || keepInventory) {
            copy(from, to);
        }
    };
    public static final RespawnCopyStrategy<Component> LOSSLESS_ONLY = (from, to, lossless, keepInventory, sameCharacter) -> {
        if (lossless) {
            copy(from, to);
        }
    };
    public static final RespawnCopyStrategy<Component> NEVER_COPY = (from, to, lossless, keepInventory, sameCharacter) -> {
    };

    void copyForRespawn(C c10, C c11, boolean z2, boolean z8, boolean z10);

    static <C extends Component> RespawnCopyStrategy<? super C> get(ComponentKey<C> key) {
        return CardinalEntityInternals.getRespawnCopyStrategy(key);
    }

    static <C extends Component> void copy(C from, C to) {
        if (to instanceof CopyableComponent) {
            CardinalEntityInternals.copyAsCopyable(from, (CopyableComponent) to);
            return;
        }
        class_2487 tag = new class_2487();
        from.writeToNbt(tag);
        to.readFromNbt(tag);
    }
}
