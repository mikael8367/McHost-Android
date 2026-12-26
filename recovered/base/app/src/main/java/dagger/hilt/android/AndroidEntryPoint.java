package dagger.hilt.android;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
@Target({ElementType.TYPE})
public @interface AndroidEntryPoint {
    Class<?> value() default Void.class;
}
