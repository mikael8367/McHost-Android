package me.lucko.fabric.api.permissions.v0;

import java.util.Objects;
import java.util.Optional;
import java.util.function.Function;
import net.minecraft.class_1297;
import net.minecraft.class_2172;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/fabric-permissions-api-0.2-SNAPSHOT.jar:me/lucko/fabric/api/permissions/v0/Options.class */
public interface Options {
    @NotNull
    static Optional<String> get(@NotNull class_2172 source, @NotNull String key) {
        Objects.requireNonNull(source, "source");
        Objects.requireNonNull(key, "key");
        return ((OptionRequestEvent) OptionRequestEvent.EVENT.invoker()).onOptionRequest(source, key);
    }

    @Contract("_, _, !null -> !null")
    static String get(@NotNull class_2172 source, @NotNull String key, String defaultValue) {
        return get(source, key).orElse(defaultValue);
    }

    @NotNull
    static <T> Optional<T> get(@NotNull class_2172 class_2172Var, @NotNull String str, @NotNull Function<String, ? extends T> function) {
        return (Optional<T>) get(class_2172Var, str).flatMap(value -> {
            try {
                return Optional.ofNullable(function.apply(value));
            } catch (IllegalArgumentException e10) {
                return Optional.empty();
            }
        });
    }

    @Contract("_, _, !null, _ -> !null")
    static <T> T get(@NotNull class_2172 class_2172Var, @NotNull String str, T t10, @NotNull Function<String, ? extends T> function) {
        return (T) get(class_2172Var, str, function).orElse(t10);
    }

    @NotNull
    static Optional<String> get(@NotNull class_1297 entity, @NotNull String key) {
        Objects.requireNonNull(entity, "entity");
        return get((class_2172) entity.method_5671(), key);
    }

    @Contract("_, _, !null -> !null")
    static String get(@NotNull class_1297 entity, @NotNull String key, String defaultValue) {
        Objects.requireNonNull(entity, "entity");
        return get((class_2172) entity.method_5671(), key, defaultValue);
    }

    @NotNull
    static <T> Optional<T> get(@NotNull class_1297 entity, @NotNull String key, @NotNull Function<String, ? extends T> valueTransformer) {
        Objects.requireNonNull(entity, "entity");
        return get((class_2172) entity.method_5671(), key, (Function) valueTransformer);
    }

    @Contract("_, _, !null, _ -> !null")
    static <T> T get(@NotNull class_1297 class_1297Var, @NotNull String str, T t10, @NotNull Function<String, ? extends T> function) {
        Objects.requireNonNull(class_1297Var, "entity");
        return (T) get((class_2172) class_1297Var.method_5671(), str, (Object) t10, (Function) function);
    }
}
