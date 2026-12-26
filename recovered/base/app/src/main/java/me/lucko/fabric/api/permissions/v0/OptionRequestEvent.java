package me.lucko.fabric.api.permissions.v0;

import java.util.Optional;
import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.class_2172;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/fabric-permissions-api-0.2-SNAPSHOT.jar:me/lucko/fabric/api/permissions/v0/OptionRequestEvent.class */
public interface OptionRequestEvent {
    public static final Event<OptionRequestEvent> EVENT = EventFactory.createArrayBacked(OptionRequestEvent.class, callbacks -> {
        return (source, key) -> {
            for (OptionRequestEvent callback : callbacks) {
                Optional<String> value = callback.onOptionRequest(source, key);
                if (value.isPresent()) {
                    return value;
                }
            }
            return Optional.empty();
        };
    });

    @NotNull
    Optional<String> onOptionRequest(@NotNull class_2172 class_2172Var, @NotNull String str);
}
