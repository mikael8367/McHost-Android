package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile x0 f17779a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final x0 f17780b;

    static {
        x0 x0Var = new x0();
        Map map = Collections.EMPTY_MAP;
        f17780b = x0Var;
    }

    public static x0 a() {
        x0 x0Var = f17779a;
        if (x0Var != null) {
            return x0Var;
        }
        synchronized (x0.class) {
            try {
                x0 x0Var2 = f17779a;
                if (x0Var2 != null) {
                    return x0Var2;
                }
                int i4 = n0.f17470a;
                x0 x0VarC = b1.c();
                f17779a = x0VarC;
                return x0VarC;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
