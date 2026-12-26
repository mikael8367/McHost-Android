package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class mn1 implements ac1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u50 f10658a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f10659b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte[] f10660c;

    static {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        gn1 gn1Var = gn1.f8326a;
        xl1 xl1Var = xl1.f14587b;
        map.put(gn1Var, xl1Var);
        map2.put(xl1Var, gn1Var);
        gn1 gn1Var2 = gn1.f8327b;
        xl1 xl1Var2 = xl1.f14588c;
        map.put(gn1Var2, xl1Var2);
        map2.put(xl1Var2, gn1Var2);
        gn1 gn1Var3 = gn1.f8328c;
        xl1 xl1Var3 = xl1.f14589d;
        map.put(gn1Var3, xl1Var3);
        map2.put(xl1Var3, gn1Var3);
        f10658a = new u50(18, (Object) Collections.unmodifiableMap(map), (Object) Collections.unmodifiableMap(map2), false);
        f10659b = new byte[0];
        f10660c = new byte[]{0};
    }
}
