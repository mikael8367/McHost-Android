package dev.onyxstudios.cca.api.v3.component.sync;

import net.minecraft.class_1657;
import net.minecraft.class_3222;
import org.jetbrains.annotations.Contract;

/* JADX WARN: Classes with same name are omitted, all sources:
  base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/api/v3/component/sync/PlayerSyncPredicate.class
  base.apk:mchost-compat/stacc-153-original-field-annotation.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/api/v3/component/sync/PlayerSyncPredicate.class
 */
/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/api/v3/component/sync/PlayerSyncPredicate.class */
public interface PlayerSyncPredicate {
    @Contract(pure = true)
    boolean shouldSyncWith(class_3222 class_3222Var);

    static PlayerSyncPredicate all() {
        return p10 -> {
            return true;
        };
    }

    static PlayerSyncPredicate only(class_1657 player) {
        return p10 -> {
            return p10 == player;
        };
    }
}
