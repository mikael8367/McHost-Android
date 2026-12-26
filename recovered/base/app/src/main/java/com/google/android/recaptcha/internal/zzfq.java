package com.google.android.recaptcha.internal;

import ag.c;
import cf.n5;
import cg.f;
import cg.i;
import java.util.List;
import kg.e;
import ug.c0;
import ug.e0;
import vf.r;
import wf.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
final class zzfq extends i implements e {
    int zza;
    final /* synthetic */ zzgd zzb;
    final /* synthetic */ List zzc;
    final /* synthetic */ zzft zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfq(zzgd zzgdVar, List list, zzft zzftVar, c cVar) {
        super(2, cVar);
        this.zzb = zzgdVar;
        this.zzc = list;
        this.zzd = zzftVar;
    }

    @Override // cg.a
    public final c create(Object obj, c cVar) {
        zzfq zzfqVar = new zzfq(this.zzb, this.zzc, this.zzd, cVar);
        zzfqVar.zze = obj;
        return zzfqVar;
    }

    @Override // kg.e
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfq) create((c0) obj, (c) obj2)).invokeSuspend(r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        bg.a aVar = bg.a.f2840a;
        int i4 = this.zza;
        r rVar = r.f34459a;
        n5.y(obj);
        if (i4 != 0) {
            return rVar;
        }
        c0 c0Var = (c0) this.zze;
        while (true) {
            zzgd zzgdVar = this.zzb;
            if (zzgdVar.zza() < 0) {
                break;
            }
            if (zzgdVar.zza() >= this.zzc.size() || !e0.z(c0Var)) {
                break;
            }
            zzuf zzufVar = (zzuf) this.zzc.get(this.zzb.zza());
            try {
                zzft.zzf(this.zzd, zzufVar, this.zzb);
            } catch (Exception e10) {
                zzufVar.zzk();
                f.b(zzufVar.zzg());
                m.s0(zzufVar.zzj(), null, null, null, new zzfp(this.zzd), 31);
                zzft zzftVar = this.zzd;
                zzgd zzgdVar2 = this.zzb;
                this.zza = 1;
                if (zzftVar.zzh(e10, zzgdVar2, this) == aVar) {
                    return aVar;
                }
            }
        }
        return rVar;
    }
}
