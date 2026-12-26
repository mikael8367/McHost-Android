package dev.onyxstudios.cca.api.v3.component.sync;

import com.demonwav.mcdev.annotations.CheckEnv;
import com.demonwav.mcdev.annotations.Env;
import dev.onyxstudios.cca.api.v3.component.Component;
import net.minecraft.class_2487;
import net.minecraft.class_2540;
import net.minecraft.class_3222;
import org.jetbrains.annotations.Contract;

/* JADX WARN: Classes with same name are omitted, all sources:
  base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/api/v3/component/sync/AutoSyncedComponent.class
  base.apk:mchost-compat/stacc-153-original-field-annotation.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/api/v3/component/sync/AutoSyncedComponent.class
 */
/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/api/v3/component/sync/AutoSyncedComponent.class */
public interface AutoSyncedComponent extends Component, ComponentPacketWriter, PlayerSyncPredicate {
    @Override // dev.onyxstudios.cca.api.v3.component.sync.PlayerSyncPredicate
    default boolean shouldSyncWith(class_3222 player) {
        return true;
    }

    @Override // dev.onyxstudios.cca.api.v3.component.sync.ComponentPacketWriter
    @Contract(mutates = "param1")
    default void writeSyncPacket(class_2540 buf, class_3222 recipient) {
        class_2487 tag = new class_2487();
        writeToNbt(tag);
        buf.method_10794(tag);
    }

    @CheckEnv(Env.CLIENT)
    default void applySyncPacket(class_2540 buf) {
        class_2487 tag = buf.method_10798();
        if (tag != null) {
            readFromNbt(tag);
        }
    }
}
