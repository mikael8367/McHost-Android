package com.google.android.recaptcha.internal;

import cf.jg;
import sg.k;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class zzbj implements Comparable {
    private int zza;
    private long zzb;
    private long zzc;

    public final String toString() {
        String strY0 = k.y0(10, String.valueOf(this.zzb / ((long) this.zza)));
        String strY1 = k.y0(10, String.valueOf(this.zzc));
        return a4.a.j(a4.a.l("avgExecutionTime: ", strY0, " us| maxExecutionTime: ", strY1, " us| totalTime: "), k.y0(10, String.valueOf(this.zzb)), " us| #Usages: ", k.y0(5, String.valueOf(this.zza)));
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final int compareTo(zzbj zzbjVar) {
        return jg.i(Long.valueOf(this.zzb), Long.valueOf(zzbjVar.zzb));
    }

    public final int zzb() {
        return this.zza;
    }

    public final long zzc() {
        return this.zzc;
    }

    public final long zzd() {
        return this.zzb;
    }

    public final void zze(long j) {
        this.zzc = j;
    }

    public final void zzf(long j) {
        this.zzb = j;
    }

    public final void zzg(int i4) {
        this.zza = i4;
    }
}
