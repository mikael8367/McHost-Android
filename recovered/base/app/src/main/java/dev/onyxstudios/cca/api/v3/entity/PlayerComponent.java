package dev.onyxstudios.cca.api.v3.entity;

import dev.onyxstudios.cca.api.v3.component.Component;
import dev.onyxstudios.cca.api.v3.component.CopyableComponent;
import net.minecraft.class_2487;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Contract;

/* JADX WARN: Classes with same name are omitted, all sources:
  base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-entity-5.2.1.jar:dev/onyxstudios/cca/api/v3/entity/PlayerComponent.class
  base.apk:mchost-compat/stacc-153-original-field-annotation.jar:META-INF/jars/cardinal-components-entity-5.2.1.jar:dev/onyxstudios/cca/api/v3/entity/PlayerComponent.class
 */
/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-entity-5.2.1.jar:dev/onyxstudios/cca/api/v3/entity/PlayerComponent.class */
@ApiStatus.Experimental
public interface PlayerComponent<C extends Component> extends Component, CopyableComponent<C> {
    @Contract(pure = true)
    default boolean shouldCopyForRespawn(boolean lossless, boolean keepInventory, boolean sameCharacter) {
        return lossless;
    }

    default void copyForRespawn(C original, boolean lossless, boolean keepInventory, boolean sameCharacter) {
        copyFrom(original);
    }

    @Override // dev.onyxstudios.cca.api.v3.component.CopyableComponent
    default void copyFrom(C other) {
        class_2487 tag = new class_2487();
        other.writeToNbt(tag);
        readFromNbt(tag);
    }
}
