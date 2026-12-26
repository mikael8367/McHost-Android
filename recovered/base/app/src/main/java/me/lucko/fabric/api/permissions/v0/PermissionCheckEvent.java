package me.lucko.fabric.api.permissions.v0;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.fabricmc.fabric.api.util.TriState;
import net.minecraft.class_2172;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Classes with same name are omitted, all sources:
  base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/fabric-permissions-api-0.1-SNAPSHOT.jar:me/lucko/fabric/api/permissions/v0/PermissionCheckEvent.class
  base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/fabric-permissions-api-0.2-SNAPSHOT.jar:me/lucko/fabric/api/permissions/v0/PermissionCheckEvent.class
 */
/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/fabric-permissions-api-0.1-SNAPSHOT.jar:me/lucko/fabric/api/permissions/v0/PermissionCheckEvent.class */
public interface PermissionCheckEvent {
    public static final Event<PermissionCheckEvent> EVENT = EventFactory.createArrayBacked(PermissionCheckEvent.class, callbacks -> {
        return (source, permission) -> {
            for (PermissionCheckEvent callback : callbacks) {
                TriState state = callback.onPermissionCheck(source, permission);
                if (state != TriState.DEFAULT) {
                    return state;
                }
            }
            return TriState.DEFAULT;
        };
    });

    @NotNull
    TriState onPermissionCheck(@NotNull class_2172 class_2172Var, @NotNull String str);
}
