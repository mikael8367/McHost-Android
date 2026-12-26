package com.google.android.recaptcha.internal;

import java.util.concurrent.Executors;
import ug.b1;
import ug.c0;
import ug.e0;
import zg.d;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class zzbi {
    private final c0 zza = e0.d();
    private final c0 zzb;
    private final c0 zzc;
    private final c0 zzd;

    public zzbi() {
        d dVarB = e0.b(new b1(Executors.newSingleThreadExecutor()));
        e0.D(dVarB, null, null, new zzbh(null), 3);
        this.zzb = dVarB;
        this.zzc = e0.b(bh.d.f2868b);
        d dVarB2 = e0.b(new b1(Executors.newSingleThreadExecutor()));
        e0.D(dVarB2, null, null, new zzbg(null), 3);
        this.zzd = dVarB2;
    }

    public final c0 zza() {
        return this.zzc;
    }

    public final c0 zzb() {
        return this.zza;
    }

    public final c0 zzc() {
        return this.zzd;
    }

    public final c0 zzd() {
        return this.zzb;
    }
}
