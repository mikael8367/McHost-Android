package com.google.android.recaptcha;

import bg.a;
import cg.c;
import vf.i;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class Recaptcha$getClient$1 extends c {
    /* synthetic */ Object zza;
    final /* synthetic */ Recaptcha zzb;
    int zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Recaptcha$getClient$1(Recaptcha recaptcha, ag.c cVar) {
        super(cVar);
        this.zzb = recaptcha;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        Object objM50getClientBWLJW6A = this.zzb.m50getClientBWLJW6A(null, null, 0L, this);
        return objM50getClientBWLJW6A == a.f2840a ? objM50getClientBWLJW6A : new i(objM50getClientBWLJW6A);
    }
}
