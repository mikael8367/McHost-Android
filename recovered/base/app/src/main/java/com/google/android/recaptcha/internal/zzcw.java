package com.google.android.recaptcha.internal;

import cg.c;
import vf.i;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
final class zzcw extends c {
    /* synthetic */ Object zza;
    final /* synthetic */ zzdc zzb;
    int zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcw(zzdc zzdcVar, ag.c cVar) {
        super(cVar);
        this.zzb = zzdcVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        Object objMo51execute0E7RQCE = this.zzb.mo51execute0E7RQCE(null, 0L, this);
        return objMo51execute0E7RQCE == bg.a.f2840a ? objMo51execute0E7RQCE : new i(objMo51execute0E7RQCE);
    }
}
