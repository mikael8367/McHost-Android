package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class pv0 implements f90, j51 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final pv0 f11752b = new pv0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f11753a;

    @Override // com.google.android.gms.internal.ads.j51
    /* JADX INFO: renamed from: zza */
    public Object mo48zza() {
        c0 c0Var;
        int i4 = lu1.A;
        Context context = this.f11753a;
        r71 r71Var = c0.J;
        synchronized (c0.class) {
            try {
                if (c0.P == null) {
                    Context applicationContext = context == null ? null : context.getApplicationContext();
                    HashMap map = new HashMap(8);
                    map.put(0, 1000000L);
                    map.put(2, -9223372036854775807L);
                    map.put(3, -9223372036854775807L);
                    map.put(4, -9223372036854775807L);
                    map.put(5, -9223372036854775807L);
                    map.put(10, -9223372036854775807L);
                    map.put(9, -9223372036854775807L);
                    map.put(7, -9223372036854775807L);
                    c0.P = new c0(applicationContext, map);
                }
                c0Var = c0.P;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c0Var;
    }

    @Override // com.google.android.gms.internal.ads.f90
    /* JADX INFO: renamed from: zza */
    public /* synthetic */ void mo38zza(Object obj) {
        ((u70) obj).k(this.f11753a);
    }
}
