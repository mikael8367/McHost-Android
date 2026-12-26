package dev.onyxstudios.cca.api.v3.component;

import net.minecraft.class_2487;
import org.jetbrains.annotations.Nullable;

/* JADX WARN: Classes with same name are omitted, all sources:
  base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/api/v3/component/TransientComponent.class
  base.apk:mchost-compat/stacc-153-original-field-annotation.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/api/v3/component/TransientComponent.class
 */
/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/api/v3/component/TransientComponent.class */
public interface TransientComponent extends Component {
    @Override // dev.onyxstudios.cca.api.v3.component.Component
    default void readFromNbt(class_2487 tag) {
    }

    @Override // dev.onyxstudios.cca.api.v3.component.Component
    default void writeToNbt(class_2487 tag) {
    }

    /* JADX WARN: Classes with same name are omitted, all sources:
      base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/api/v3/component/TransientComponent$SimpleImpl.class
      base.apk:mchost-compat/stacc-153-original-field-annotation.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/api/v3/component/TransientComponent$SimpleImpl.class
     */
    /* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/api/v3/component/TransientComponent$SimpleImpl.class */
    public static abstract class SimpleImpl implements TransientComponent {
        public int hashCode() {
            return 1337;
        }

        @Override // dev.onyxstudios.cca.api.v3.component.Component
        public boolean equals(@Nullable Object obj) {
            return obj != null && obj.getClass() == getClass();
        }
    }
}
