package com.google.android.recaptcha.internal;

import cg.c;
import vf.i;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
final class zzcx extends c {
    /* synthetic */ Object zza;
    final /* synthetic */ zzdc zzb;
    int zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcx(zzdc zzdcVar, ag.c cVar) {
        super(cVar);
        this.zzb = zzdcVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        Object objMo52executegIAlus = this.zzb.mo52executegIAlus(null, this);
        return objMo52executegIAlus == bg.a.f2840a ? objMo52executegIAlus : new i(objMo52executegIAlus);
    }
}
