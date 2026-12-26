package dev.onyxstudios.cca.api.v3.util;

import com.mojang.serialization.Dynamic;
import net.minecraft.class_2487;
import net.minecraft.class_2509;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Contract;

/* JADX WARN: Classes with same name are omitted, all sources:
  base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/api/v3/util/NbtSerializable.class
  base.apk:mchost-compat/stacc-153-original-field-annotation.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/api/v3/util/NbtSerializable.class
 */
/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/api/v3/util/NbtSerializable.class */
@ApiStatus.Experimental
public interface NbtSerializable {
    @Contract(mutates = "this")
    void fromTag(class_2487 class_2487Var);

    @Contract(mutates = "param")
    class_2487 toTag(class_2487 class_2487Var);

    @Contract(mutates = "this")
    default void fromDynamic(Dynamic<?> dynamic) {
        fromTag((class_2487) dynamic.convert(class_2509.field_11560).getValue());
    }

    @Contract(pure = true)
    default <T> Dynamic<T> toDynamic(Dynamic<T> dynamic) {
        return dynamic.convert(class_2509.field_11560).map(tag -> {
            return toTag((class_2487) tag);
        }).convert(dynamic.getOps());
    }
}
