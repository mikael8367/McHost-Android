package com.google.android.gms.internal.consent_sdk;

import java.nio.charset.Charset;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h6 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final h6 f15962c = new h6();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f15964b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y5 f15963a = new y5(0);

    public final k6 a(Class cls) {
        k6 k6VarJ;
        Charset charset = u5.f16116a;
        if (cls == null) {
            throw new NullPointerException("messageType");
        }
        ConcurrentHashMap concurrentHashMap = this.f15964b;
        k6 k6Var = (k6) concurrentHashMap.get(cls);
        if (k6Var != null) {
            return k6Var;
        }
        y5 y5Var = this.f15963a;
        y5Var.getClass();
        q6 q6Var = l6.f16005a;
        if (!q5.class.isAssignableFrom(cls)) {
            int i4 = h5.f15961a;
        }
        j6 j6VarZzb = ((y5) y5Var.f16148b).zzb(cls);
        if ((j6VarZzb.f15987d & 2) == 2) {
            int i10 = h5.f15961a;
            q6 q6Var2 = l6.f16005a;
            m4 m4Var = m5.f16026a;
            k6VarJ = new f6(q6Var2, j6VarZzb.f15984a);
        } else {
            int i11 = h5.f15961a;
            int i12 = g6.f15952a;
            int i13 = x5.f16143a;
            q6 q6Var3 = l6.f16005a;
            m4 m4Var2 = j6VarZzb.a() + (-1) != 1 ? m5.f16026a : null;
            int i14 = b6.f15897a;
            k6VarJ = e6.j(j6VarZzb, q6Var3, m4Var2);
        }
        k6 k6Var2 = (k6) concurrentHashMap.putIfAbsent(cls, k6VarJ);
        return k6Var2 != null ? k6Var2 : k6VarJ;
    }
}
