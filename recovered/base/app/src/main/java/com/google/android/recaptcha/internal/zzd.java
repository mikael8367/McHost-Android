package com.google.android.recaptcha.internal;

import ag.c;
import cf.n5;
import cg.i;
import kg.e;
import ug.c0;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
final class zzd extends i implements e {
    int zza;
    final /* synthetic */ zze zzb;
    final /* synthetic */ zzsc zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzd(zze zzeVar, zzsc zzscVar, c cVar) {
        super(2, cVar);
        this.zzb = zzeVar;
        this.zzc = zzscVar;
    }

    @Override // cg.a
    public final c create(Object obj, c cVar) {
        return new zzd(this.zzb, this.zzc, cVar);
    }

    @Override // kg.e
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzd) create((c0) obj, (c) obj2)).invokeSuspend(r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        Object objZzh;
        bg.a aVar = bg.a.f2840a;
        int i4 = this.zza;
        n5.y(obj);
        if (i4 != 0) {
            objZzh = ((vf.i) obj).f34448a;
        } else {
            zze zzeVar = this.zzb;
            zzsc zzscVar = this.zzc;
            this.zza = 1;
            objZzh = zzeVar.zzh(zzscVar, this);
            if (objZzh == aVar) {
                return aVar;
            }
        }
        return new vf.i(objZzh);
    }
}
