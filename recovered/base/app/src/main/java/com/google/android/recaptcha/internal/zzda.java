package com.google.android.recaptcha.internal;

import ag.c;
import cf.n5;
import cg.i;
import com.google.android.recaptcha.RecaptchaAction;
import kg.e;
import ug.c0;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
final class zzda extends i implements e {
    int zza;
    final /* synthetic */ zzdc zzb;
    final /* synthetic */ RecaptchaAction zzc;
    final /* synthetic */ long zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzda(zzdc zzdcVar, RecaptchaAction recaptchaAction, long j, c cVar) {
        super(2, cVar);
        this.zzb = zzdcVar;
        this.zzc = recaptchaAction;
        this.zzd = j;
    }

    @Override // cg.a
    public final c create(Object obj, c cVar) {
        return new zzda(this.zzb, this.zzc, this.zzd, cVar);
    }

    @Override // kg.e
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzda) create((c0) obj, (c) obj2)).invokeSuspend(r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        Object objZzf;
        bg.a aVar = bg.a.f2840a;
        int i4 = this.zza;
        n5.y(obj);
        if (i4 != 0) {
            objZzf = ((vf.i) obj).f34448a;
        } else {
            zzdc zzdcVar = this.zzb;
            RecaptchaAction recaptchaAction = this.zzc;
            long j = this.zzd;
            this.zza = 1;
            objZzf = zzdcVar.zzf(recaptchaAction, j, this);
            if (objZzf == aVar) {
                return aVar;
            }
        }
        n5.y(objZzf);
        return objZzf;
    }
}
