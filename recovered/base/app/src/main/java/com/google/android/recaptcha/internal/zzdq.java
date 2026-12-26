package com.google.android.recaptcha.internal;

import android.app.Application;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class zzdq extends n implements kg.a {
    public static final zzdq zza = new zzdq();

    public zzdq() {
        super(0);
    }

    @Override // kg.a
    public final Object invoke() throws zzbd {
        int i4 = zzav.zza;
        Object objZzb = zzau.zza().zzb(735120228);
        if (objZzb != null) {
            return (Application) objZzb;
        }
        throw new zzbd(zzbb.zzb, zzba.zzax, null);
    }
}
