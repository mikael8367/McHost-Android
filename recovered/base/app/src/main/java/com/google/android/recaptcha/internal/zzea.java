package com.google.android.recaptcha.internal;

import cf.n5;
import cg.i;
import kg.c;
import ug.s;
import ug.t;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
final class zzea extends i implements c {
    Object zza;
    int zzb;
    final /* synthetic */ zzec zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ s zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzea(zzec zzecVar, long j, s sVar, ag.c cVar) {
        super(1, cVar);
        this.zzc = zzecVar;
        this.zzd = j;
        this.zze = sVar;
    }

    @Override // cg.a
    public final ag.c create(ag.c cVar) {
        return new zzea(this.zzc, this.zzd, this.zze, cVar);
    }

    @Override // kg.c
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzea) create((ag.c) obj)).invokeSuspend(r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws zzbd {
        zzen zzenVar;
        zzbd e10;
        zzen zzenVar2;
        bg.a aVar = bg.a.f2840a;
        int i4 = this.zzb;
        if (i4 == 0) {
            n5.y(obj);
            zzen zzenVarZzf = this.zzc.zzb.zzf(41);
            try {
                zzdt zzdtVar = this.zzc.zza;
                long j = this.zzd;
                this.zza = zzenVarZzf;
                this.zzb = 1;
                Object objZzo = zzdtVar.zzo(j, this);
                if (objZzo != aVar) {
                    zzenVar2 = zzenVarZzf;
                    obj = objZzo;
                }
                return aVar;
            } catch (zzbd e11) {
                zzenVar = zzenVarZzf;
                e10 = e11;
                this.zzc.zzd = e10;
                zzenVar.zzb(e10);
                throw e10;
            }
        }
        if (i4 != 1) {
            zzenVar = (zzen) this.zza;
            try {
                n5.y(obj);
                zzenVar.zza();
                this.zzc.zzf = zzcm.zzb;
                return Boolean.valueOf(((t) this.zze).G(r.f34459a));
            } catch (zzbd e12) {
                e10 = e12;
                this.zzc.zzd = e10;
                zzenVar.zzb(e10);
                throw e10;
            }
        }
        zzenVar2 = (zzen) this.zza;
        try {
            n5.y(obj);
        } catch (zzbd e13) {
            e10 = e13;
            zzenVar = zzenVar2;
            this.zzc.zzd = e10;
            zzenVar.zzb(e10);
            throw e10;
        }
        zzsc zzscVar = (zzsc) obj;
        this.zzc.zze = zzscVar;
        zzdt zzdtVar2 = this.zzc.zza;
        long j10 = this.zzd;
        this.zza = zzenVar2;
        this.zzb = 2;
        if (zzdtVar2.zzn(zzscVar, j10, this) != aVar) {
            zzenVar = zzenVar2;
            zzenVar.zza();
            this.zzc.zzf = zzcm.zzb;
            return Boolean.valueOf(((t) this.zze).G(r.f34459a));
        }
        return aVar;
    }
}
