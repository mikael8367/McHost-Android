package com.google.android.recaptcha.internal;

import ag.c;
import cf.n5;
import cg.i;
import kg.e;
import ug.c0;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
final class zzdl extends i implements e {
    int zza;
    final /* synthetic */ zzdt zzb;
    final /* synthetic */ zzsc zzc;
    final /* synthetic */ long zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdl(zzdt zzdtVar, zzsc zzscVar, long j, c cVar) {
        super(2, cVar);
        this.zzb = zzdtVar;
        this.zzc = zzscVar;
        this.zzd = j;
    }

    @Override // cg.a
    public final c create(Object obj, c cVar) {
        return new zzdl(this.zzb, this.zzc, this.zzd, cVar);
    }

    @Override // kg.e
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdl) create((c0) obj, (c) obj2)).invokeSuspend(r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        bg.a aVar = bg.a.f2840a;
        int i4 = this.zza;
        n5.y(obj);
        if (i4 == 0) {
            zzdt zzdtVar = this.zzb;
            zzsc zzscVar = this.zzc;
            long j = this.zzd;
            this.zza = 1;
            if (zzdtVar.zzv(zzscVar, j, this) == aVar) {
                return aVar;
            }
        }
        return r.f34459a;
    }
}
