package com.google.android.recaptcha.internal;

import ag.c;
import cf.n5;
import cg.i;
import kg.e;
import ug.c0;
import ug.s;
import ug.t;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
final class zzeb extends i implements e {
    int zza;
    final /* synthetic */ zzec zzb;
    final /* synthetic */ s zzc;
    final /* synthetic */ long zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzeb(zzec zzecVar, s sVar, long j, c cVar) {
        super(2, cVar);
        this.zzb = zzecVar;
        this.zzc = sVar;
        this.zzd = j;
    }

    @Override // cg.a
    public final c create(Object obj, c cVar) {
        return new zzeb(this.zzb, this.zzc, this.zzd, cVar);
    }

    @Override // kg.e
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzeb) create((c0) obj, (c) obj2)).invokeSuspend(r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws Exception {
        zzbd zzbdVar;
        zzeb zzebVar;
        zzbd e10;
        bg.a aVar = bg.a.f2840a;
        if (this.zza != 0) {
            try {
                n5.y(obj);
                zzebVar = this;
            } catch (zzbd e11) {
                zzbdVar = e11;
                zzebVar = this;
                zzebVar.zzb.zzf = zzcm.zzd;
                ((t) zzebVar.zzc).U(zzbdVar);
            }
        } else {
            n5.y(obj);
            try {
                zzbq zzbqVar = zzbq.zza;
                zzdz zzdzVar = new zzdz(this.zzb);
                zzea zzeaVar = new zzea(this.zzb, this.zzd, this.zzc, null);
                this.zza = 1;
                zzebVar = this;
                try {
                    obj = zzbqVar.zza(zzdzVar, 100L, 1000L, 2.0d, zzeaVar, zzebVar);
                    if (obj == aVar) {
                        return aVar;
                    }
                } catch (zzbd e12) {
                    e10 = e12;
                    zzbdVar = e10;
                    zzebVar.zzb.zzf = zzcm.zzd;
                    ((t) zzebVar.zzc).U(zzbdVar);
                }
            } catch (zzbd e13) {
                e10 = e13;
                zzebVar = this;
                zzbdVar = e10;
                zzebVar.zzb.zzf = zzcm.zzd;
                ((t) zzebVar.zzc).U(zzbdVar);
            }
        }
        ((Boolean) obj).getClass();
        return r.f34459a;
    }
}
