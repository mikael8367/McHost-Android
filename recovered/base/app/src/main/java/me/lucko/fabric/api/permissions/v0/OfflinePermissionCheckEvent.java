package me.lucko.fabric.api.permissions.v0;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.function.Function;
import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.fabricmc.fabric.api.util.TriState;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/fabric-permissions-api-0.2-SNAPSHOT.jar:me/lucko/fabric/api/permissions/v0/OfflinePermissionCheckEvent.class */
public interface OfflinePermissionCheckEvent {
    public static final Event<OfflinePermissionCheckEvent> EVENT = EventFactory.createArrayBacked(OfflinePermissionCheckEvent.class, callbacks -> {
        return (uuid, permission) -> {
            CompletableFuture<TriState> res = CompletableFuture.completedFuture(TriState.DEFAULT);
            for (OfflinePermissionCheckEvent callback : callbacks) {
                res = res.thenCompose((Function<? super TriState, ? extends CompletionStage<U>>) triState -> {
                    if (triState != TriState.DEFAULT) {
                        return CompletableFuture.completedFuture(triState);
                    }
                    return callback.onPermissionCheck(uuid, permission);
                });
            }
            return res;
        };
    });

    @NotNull
    CompletableFuture<TriState> onPermissionCheck(@NotNull UUID uuid, @NotNull String str);
}
