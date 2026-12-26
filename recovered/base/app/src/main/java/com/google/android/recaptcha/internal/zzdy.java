package com.google.android.recaptcha.internal;

import cf.n5;
import cg.i;
import kg.c;
import ug.e0;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
final class zzdy extends i implements c {
    int zza;
    final /* synthetic */ long zzb;
    final /* synthetic */ zzec zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdy(long j, zzec zzecVar, ag.c cVar) {
        super(1, cVar);
        this.zzb = j;
        this.zzc = zzecVar;
    }

    @Override // cg.a
    public final ag.c create(ag.c cVar) {
        return new zzdy(this.zzb, this.zzc, cVar);
    }

    @Override // kg.c
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzdy) create((ag.c) obj)).invokeSuspend(r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        bg.a aVar = bg.a.f2840a;
        int i4 = this.zza;
        n5.y(obj);
        if (i4 == 0) {
            long j = this.zzb;
            zzdx zzdxVar = new zzdx(this.zzc, null);
            this.zza = 1;
            if (e0.Q(j, zzdxVar, this) == aVar) {
                return aVar;
            }
        }
        return r.f34459a;
    }
}
