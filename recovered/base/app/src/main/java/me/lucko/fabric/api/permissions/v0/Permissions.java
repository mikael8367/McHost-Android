package me.lucko.fabric.api.permissions.v0;

import java.util.Objects;
import java.util.function.Predicate;
import net.fabricmc.fabric.api.util.TriState;
import net.minecraft.class_1297;
import net.minecraft.class_2168;
import net.minecraft.class_2172;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Classes with same name are omitted, all sources:
  base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/fabric-permissions-api-0.1-SNAPSHOT.jar:me/lucko/fabric/api/permissions/v0/Permissions.class
  base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/fabric-permissions-api-0.2-SNAPSHOT.jar:me/lucko/fabric/api/permissions/v0/Permissions.class
 */
/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/fabric-permissions-api-0.1-SNAPSHOT.jar:me/lucko/fabric/api/permissions/v0/Permissions.class */
public interface Permissions {
    @NotNull
    static TriState getPermissionValue(@NotNull class_2172 source, @NotNull String permission) {
        Objects.requireNonNull(source, "source");
        Objects.requireNonNull(permission, "permission");
        return ((PermissionCheckEvent) PermissionCheckEvent.EVENT.invoker()).onPermissionCheck(source, permission);
    }

    static boolean check(@NotNull class_2172 source, @NotNull String permission, boolean defaultValue) {
        return getPermissionValue(source, permission).orElse(defaultValue);
    }

    static boolean check(@NotNull class_2172 source, @NotNull String permission, int defaultRequiredLevel) {
        return getPermissionValue(source, permission).orElseGet(() -> {
            return source.method_9259(defaultRequiredLevel);
        });
    }

    static boolean check(@NotNull class_2172 source, @NotNull String permission) {
        return getPermissionValue(source, permission).orElse(false);
    }

    @NotNull
    static Predicate<class_2168> require(@NotNull String permission, boolean defaultValue) {
        Objects.requireNonNull(permission, "permission");
        return player -> {
            return check((class_2172) player, permission, defaultValue);
        };
    }

    @NotNull
    static Predicate<class_2168> require(@NotNull String permission, int defaultRequiredLevel) {
        Objects.requireNonNull(permission, "permission");
        return player -> {
            return check((class_2172) player, permission, defaultRequiredLevel);
        };
    }

    @NotNull
    static Predicate<class_2168> require(@NotNull String permission) {
        Objects.requireNonNull(permission, "permission");
        return player -> {
            return check((class_2172) player, permission);
        };
    }

    @NotNull
    static TriState getPermissionValue(@NotNull class_1297 entity, @NotNull String permission) {
        Objects.requireNonNull(entity, "entity");
        return getPermissionValue((class_2172) entity.method_5671(), permission);
    }

    static boolean check(@NotNull class_1297 entity, @NotNull String permission, boolean defaultValue) {
        Objects.requireNonNull(entity, "entity");
        return check((class_2172) entity.method_5671(), permission, defaultValue);
    }

    static boolean check(@NotNull class_1297 entity, @NotNull String permission, int defaultRequiredLevel) {
        Objects.requireNonNull(entity, "entity");
        return check((class_2172) entity.method_5671(), permission, defaultRequiredLevel);
    }

    static boolean check(@NotNull class_1297 entity, @NotNull String permission) {
        Objects.requireNonNull(entity, "entity");
        return check((class_2172) entity.method_5671(), permission);
    }
}
