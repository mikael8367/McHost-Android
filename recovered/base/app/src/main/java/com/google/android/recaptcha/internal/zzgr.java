package com.google.android.recaptcha.internal;

import kg.e;
import kotlin.jvm.internal.n;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
final class zzgr extends n implements e {
    final /* synthetic */ zzgd zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ int zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgr(zzgd zzgdVar, String str, int i4) {
        super(2);
        this.zza = zzgdVar;
        this.zzb = str;
        this.zzc = i4;
    }

    @Override // kg.e
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        Object[] objArr = (Object[]) obj;
        this.zza.zzi().zzb(this.zzb, (String) obj2);
        int i4 = this.zzc;
        if (i4 != -1) {
            this.zza.zzc().zze(i4, objArr);
        }
        return r.f34459a;
    }
}
