package com.google.protobuf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f18512a = new ThreadLocal();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Class f18513b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f18514c;

    /* JADX WARN: Code duplicated, block: B:12:0x0024  */
    static {
        Class<?> cls;
        long jN;
        try {
            cls = Class.forName("java.io.FileOutputStream");
        } catch (ClassNotFoundException unused) {
            cls = null;
        }
        f18513b = cls;
        if (cls != null) {
            try {
                if (x4.f18652e) {
                    jN = x4.f18650c.n(cls.getDeclaredField("channel"));
                } else {
                    jN = -1;
                }
            } catch (Throwable unused2) {
            }
        } else {
            jN = -1;
        }
        f18514c = jN;
    }
}
