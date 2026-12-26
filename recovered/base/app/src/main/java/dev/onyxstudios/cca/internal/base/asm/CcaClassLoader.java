package dev.onyxstudios.cca.internal.base.asm;

/* JADX WARN: Classes with same name are omitted, all sources:
  base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/internal/base/asm/CcaClassLoader.class
  base.apk:mchost-compat/stacc-153-original-field-annotation.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/internal/base/asm/CcaClassLoader.class
 */
/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/internal/base/asm/CcaClassLoader.class */
public class CcaClassLoader extends ClassLoader {
    public static final CcaClassLoader INSTANCE = new CcaClassLoader();

    private CcaClassLoader() {
        super(CcaClassLoader.class.getClassLoader());
    }

    public Class<?> define(String name, byte[] data) {
        return defineClass(name, data, 0, data.length);
    }
}
