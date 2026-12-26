package com.google.android.recaptcha.internal;

import ag.c;
import cf.j5;
import cf.n5;
import ug.e0;
import vf.d;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class zzfj {
    private final d zza;

    public zzfj() {
        int i4 = zzav.zza;
        this.zza = j5.z(zzfi.zza);
    }

    public static final /* synthetic */ zzex zza(zzfj zzfjVar) {
        return (zzex) zzfjVar.zza.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object zzc(zzfj zzfjVar, zzbr zzbrVar, zzsp zzspVar, c cVar) {
        zzfg zzfgVar;
        if (cVar instanceof zzfg) {
            zzfgVar = (zzfg) cVar;
            int i4 = zzfgVar.zzc;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                zzfgVar.zzc = i4 - Integer.MIN_VALUE;
            } else {
                zzfgVar = new zzfg(zzfjVar, cVar);
            }
        } else {
            zzfgVar = new zzfg(zzfjVar, cVar);
        }
        Object obj = zzfgVar.zza;
        bg.a aVar = bg.a.f2840a;
        int i10 = zzfgVar.zzc;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
            return obj;
        }
        n5.y(obj);
        zzfh zzfhVar = new zzfh(zzfjVar, zzbrVar, zzspVar, null);
        zzfgVar.zzc = 1;
        Object objM = e0.m(zzfhVar, zzfgVar);
        return objM == aVar ? aVar : objM;
    }

    public final Object zzb(zzbr zzbrVar, zzsp zzspVar, c cVar) {
        return zzc(this, zzbrVar, zzspVar, cVar);
    }
}
