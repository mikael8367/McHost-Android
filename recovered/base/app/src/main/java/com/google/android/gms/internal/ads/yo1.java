package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class yo1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile yo1 f15347a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final yo1 f15348b;

    static {
        yo1 yo1Var = new yo1();
        Map map = Collections.EMPTY_MAP;
        f15348b = yo1Var;
    }

    public static yo1 a() {
        yo1 yo1Var = f15347a;
        if (yo1Var != null) {
            return yo1Var;
        }
        synchronized (yo1.class) {
            try {
                yo1 yo1Var2 = f15347a;
                if (yo1Var2 != null) {
                    return yo1Var2;
                }
                int i4 = jo1.f9456a;
                yo1 yo1VarX = bp1.x();
                f15347a = yo1VarX;
                return yo1VarX;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
