package com.google.android.recaptcha.internal;

import ag.c;
import cf.n5;
import cg.i;
import kg.e;
import ug.c0;
import ug.e0;
import ug.s;
import ug.t;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
final class zzam extends i implements e {
    Object zza;
    int zzb;
    final /* synthetic */ zzan zzc;
    final /* synthetic */ zzen zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzam(zzan zzanVar, zzen zzenVar, c cVar) {
        super(2, cVar);
        this.zzc = zzanVar;
        this.zzd = zzenVar;
    }

    @Override // cg.a
    public final c create(Object obj, c cVar) {
        return new zzam(this.zzc, this.zzd, cVar);
    }

    @Override // kg.e
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzam) create((c0) obj, (c) obj2)).invokeSuspend(r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0041  */
    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        kotlin.jvm.internal.c0 c0Var;
        Exception e10;
        Throwable th2;
        bg.a aVar = bg.a.f2840a;
        if (this.zzb != 0) {
            c0Var = (kotlin.jvm.internal.c0) this.zza;
            try {
                n5.y(obj);
            } catch (Exception e11) {
                e10 = e11;
                s sVarZzf = this.zzc.zzf();
                th2 = (Throwable) c0Var.f26126a;
                if (th2 == null) {
                    th2 = e10;
                }
                ((t) sVarZzf).U(th2);
                this.zzc.zze = zzao.zza;
                this.zzd.zzb(new zzbd(zzbb.zzb, zzba.zza, e10.getMessage()));
            }
        } else {
            n5.y(obj);
            kotlin.jvm.internal.c0 c0Var2 = new kotlin.jvm.internal.c0();
            try {
                zzal zzalVar = new zzal(this.zzc, this.zzd, c0Var2, null);
                this.zza = c0Var2;
                this.zzb = 1;
                if (e0.Q(60000L, zzalVar, this) == aVar) {
                    return aVar;
                }
            } catch (Exception e12) {
                c0Var = c0Var2;
                e10 = e12;
                s sVarZzf2 = this.zzc.zzf();
                th2 = (Throwable) c0Var.f26126a;
                if (th2 == null) {
                    th2 = e10;
                }
                ((t) sVarZzf2).U(th2);
                this.zzc.zze = zzao.zza;
                this.zzd.zzb(new zzbd(zzbb.zzb, zzba.zza, e10.getMessage()));
            }
        }
        return r.f34459a;
    }
}
