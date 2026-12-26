package com.google.android.recaptcha.internal;

import ag.c;
import cf.n5;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.g;
import ug.e0;
import vf.i;
import wf.r;
import wf.t;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class zzl {
    private final List zza;
    private zzek zzb;

    /* JADX WARN: Multi-variable type inference failed */
    public zzl() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    private final void zzh(zze... zzeVarArr) {
        r.Z(this.zza, zzeVarArr);
    }

    public final Object zzb(String str, long j, c cVar) {
        return e0.m(new zzh(this, str, j, null), cVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object zzc(long j, zzsc zzscVar, zzek zzekVar, c cVar) {
        zzi zziVar;
        if (cVar instanceof zzi) {
            zziVar = (zzi) cVar;
            int i4 = zziVar.zzc;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                zziVar.zzc = i4 - Integer.MIN_VALUE;
            } else {
                zziVar = new zzi(this, cVar);
            }
        } else {
            zziVar = new zzi(this, cVar);
        }
        Object objM = zziVar.zza;
        bg.a aVar = bg.a.f2840a;
        int i10 = zziVar.zzc;
        if (i10 == 0) {
            n5.y(objM);
            zzk zzkVar = new zzk(this, zzekVar, j, zzscVar, null);
            zziVar.zzc = 1;
            objM = e0.m(zzkVar, zziVar);
            if (objM == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(objM);
        }
        return ((i) objM).f34448a;
    }

    public final List zzd() {
        return this.zza;
    }

    public final void zzf(zze... zzeVarArr) {
        zzh((zze[]) Arrays.copyOf(zzeVarArr, 1));
    }

    public final void zzg(zzsr zzsrVar) {
        Iterator it = this.zza.iterator();
        while (it.hasNext()) {
            ((zze) it.next()).zzk(zzsrVar);
        }
    }

    public /* synthetic */ zzl(List list, int i4, g gVar) {
        this.zza = new ArrayList();
        zze[] zzeVarArr = (zze[]) t.f35060a.toArray(new zze[0]);
        zzh((zze[]) Arrays.copyOf(zzeVarArr, zzeVarArr.length));
    }
}
