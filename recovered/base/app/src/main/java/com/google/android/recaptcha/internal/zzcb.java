package com.google.android.recaptcha.internal;

import ag.c;
import cf.n5;
import dh.b;
import kotlin.jvm.internal.m;
import kotlinx.coroutines.sync.Mutex;
import vf.r;
import wf.l;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class zzcb {
    private Object zza;
    private final Mutex zzb = new b();

    public zzcb(Object obj) {
        this.zza = obj;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zza(Object obj, c cVar) {
        zzby zzbyVar;
        Mutex mutex;
        zzcb zzcbVar;
        if (cVar instanceof zzby) {
            zzbyVar = (zzby) cVar;
            int i4 = zzbyVar.zzd;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                zzbyVar.zzd = i4 - Integer.MIN_VALUE;
            } else {
                zzbyVar = new zzby(this, cVar);
            }
        } else {
            zzbyVar = new zzby(this, cVar);
        }
        Object obj2 = zzbyVar.zzb;
        bg.a aVar = bg.a.f2840a;
        int i10 = zzbyVar.zzd;
        if (i10 == 0) {
            n5.y(obj2);
            mutex = this.zzb;
            zzbyVar.zze = this;
            zzbyVar.zzf = (zzje) obj;
            zzbyVar.zza = mutex;
            zzbyVar.zzd = 1;
            if (mutex.I(zzbyVar) == aVar) {
                return aVar;
            }
            zzcbVar = this;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Mutex mutex2 = (Mutex) zzbyVar.zza;
            zzje zzjeVar = zzbyVar.zzf;
            zzcbVar = zzbyVar.zze;
            n5.y(obj2);
            mutex = mutex2;
            obj = zzjeVar;
        }
        try {
            return Boolean.valueOf(m.a(zzcbVar.zza, obj));
        } finally {
            mutex.Q(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzb(Object[] objArr, c cVar) {
        zzbz zzbzVar;
        Mutex mutex;
        zzcb zzcbVar;
        if (cVar instanceof zzbz) {
            zzbzVar = (zzbz) cVar;
            int i4 = zzbzVar.zzd;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                zzbzVar.zzd = i4 - Integer.MIN_VALUE;
            } else {
                zzbzVar = new zzbz(this, cVar);
            }
        } else {
            zzbzVar = new zzbz(this, cVar);
        }
        Object obj = zzbzVar.zzb;
        bg.a aVar = bg.a.f2840a;
        int i10 = zzbzVar.zzd;
        if (i10 == 0) {
            n5.y(obj);
            mutex = this.zzb;
            zzbzVar.zze = this;
            zzbzVar.zzf = (zzje[]) objArr;
            zzbzVar.zza = mutex;
            zzbzVar.zzd = 1;
            if (mutex.I(zzbzVar) == aVar) {
                return aVar;
            }
            zzcbVar = this;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Mutex mutex2 = (Mutex) zzbzVar.zza;
            zzje[] zzjeVarArr = zzbzVar.zzf;
            zzcbVar = zzbzVar.zze;
            n5.y(obj);
            mutex = mutex2;
            objArr = zzjeVarArr;
        }
        try {
            return Boolean.valueOf(l.t(zzcbVar.zza, objArr));
        } finally {
            mutex.Q(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzc(Object obj, c cVar) {
        zzca zzcaVar;
        Mutex mutex;
        zzcb zzcbVar;
        if (cVar instanceof zzca) {
            zzcaVar = (zzca) cVar;
            int i4 = zzcaVar.zzd;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                zzcaVar.zzd = i4 - Integer.MIN_VALUE;
            } else {
                zzcaVar = new zzca(this, cVar);
            }
        } else {
            zzcaVar = new zzca(this, cVar);
        }
        Object obj2 = zzcaVar.zzb;
        bg.a aVar = bg.a.f2840a;
        int i10 = zzcaVar.zzd;
        if (i10 == 0) {
            n5.y(obj2);
            mutex = this.zzb;
            zzcaVar.zze = this;
            zzcaVar.zzf = (zzje) obj;
            zzcaVar.zza = mutex;
            zzcaVar.zzd = 1;
            if (mutex.I(zzcaVar) == aVar) {
                return aVar;
            }
            zzcbVar = this;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Mutex mutex2 = (Mutex) zzcaVar.zza;
            zzje zzjeVar = zzcaVar.zzf;
            zzcbVar = zzcaVar.zze;
            n5.y(obj2);
            mutex = mutex2;
            obj = zzjeVar;
        }
        try {
            zzcbVar.zza = obj;
            return r.f34459a;
        } finally {
            mutex.Q(null);
        }
    }
}
