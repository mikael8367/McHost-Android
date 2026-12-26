package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f17103a = {"com.google.common.flogger.util.StackWalkerStackGetter", "com.google.common.flogger.util.JavaLangAccessStackGetter"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f0 f17104b;

    static {
        f0 f0Var;
        for (int i4 = 0; i4 < 2; i4++) {
            f0Var = null;
            try {
                f0Var = (f0) Class.forName(f17103a[i4]).asSubclass(f0.class).getDeclaredConstructor(null).newInstance(null);
            } catch (Throwable unused) {
            }
            if (f0Var != null) {
                f17104b = f0Var;
            }
        }
        f0Var = new f0();
        f17104b = f0Var;
    }
}
