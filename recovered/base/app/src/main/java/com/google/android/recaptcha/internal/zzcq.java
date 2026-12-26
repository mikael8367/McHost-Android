package com.google.android.recaptcha.internal;

import ag.c;
import android.app.Application;
import com.google.android.gms.tasks.Task;
import ug.e0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class zzcq {
    private static zzcv zza;

    public static final zzcv zza(Application application) {
        zzcv zzcvVar = zza;
        if (zzcvVar == null) {
            zzcvVar = new zzcv(application);
        }
        if (zza == null) {
            zza = zzcvVar;
        }
        return zzcvVar;
    }

    public static final Object zzb(Application application, String str, long j, c cVar) {
        return zzcv.zzh(zza(application), str, j, null, null, null, cVar, 28, null);
    }

    public static final Task zzc(Application application, String str, long j) {
        return zzas.zza(e0.g(zza(application).zzd().zza(), null, new zzco(application, str, j, null), 3));
    }

    public static final Object zzd(Application application, String str, c cVar) {
        zzcv zzcvVarZza = zza(application);
        return zzcv.zzh(zzcvVarZza, str, 0L, null, zzcvVarZza.zzf, zzch.zzb, cVar, 2, null);
    }

    public static final Task zze(Application application, String str) {
        return zzas.zza(e0.g(zza(application).zzd().zza(), null, new zzcp(application, str, null), 3));
    }
}
