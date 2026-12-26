package com.google.android.recaptcha.internal;

import ag.c;
import cf.n5;
import cg.i;
import kg.e;
import ug.c0;
import ug.e0;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
final class zzds extends i implements e {
    int zza;
    final /* synthetic */ zzdt zzb;
    final /* synthetic */ zzen zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzds(zzdt zzdtVar, zzen zzenVar, c cVar) {
        super(2, cVar);
        this.zzb = zzdtVar;
        this.zzc = zzenVar;
    }

    @Override // cg.a
    public final c create(Object obj, c cVar) {
        return new zzds(this.zzb, this.zzc, cVar);
    }

    @Override // kg.e
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzds) create((c0) obj, (c) obj2)).invokeSuspend(r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        bg.a aVar = bg.a.f2840a;
        int i4 = this.zza;
        n5.y(obj);
        if (i4 == 0) {
            zzdt zzdtVar = this.zzb;
            this.zza = 1;
            obj = e0.P(zzdtVar.zzi.zza().getCoroutineContext(), new zzdh(zzdtVar, null), this);
            if (obj == aVar) {
                return aVar;
            }
        }
        zzsc zzscVar = (zzsc) obj;
        this.zzc.zza();
        return zzscVar;
    }
}
