package s5;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f32007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f32008b;

    static {
        String strG = r5.v.g("UnfinishedWorkListener");
        kotlin.jvm.internal.m.e(strG, "tagWithPrefix(\"UnfinishedWorkListener\")");
        f32007a = strG;
        f32008b = TimeUnit.HOURS.toMillis(1L);
    }
}
