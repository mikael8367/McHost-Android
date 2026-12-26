package com.google.android.gms.internal.ads;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ho {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final go f8708a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Drawable f8709b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Uri f8710c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final double f8711d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f8712e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f8713f;

    public ho(go goVar) {
        Drawable drawable;
        double dZzc;
        int iZzd;
        this.f8708a = goVar;
        Uri uriZzb = null;
        try {
            e9.a aVarZza = goVar.zza();
            drawable = aVarZza != null ? (Drawable) e9.b.G1(aVarZza) : null;
        } catch (RemoteException e10) {
            a8.m.d("", e10);
        }
        this.f8709b = drawable;
        try {
            uriZzb = this.f8708a.zzb();
        } catch (RemoteException e11) {
            a8.m.d("", e11);
        }
        this.f8710c = uriZzb;
        try {
            dZzc = this.f8708a.zzc();
        } catch (RemoteException e12) {
            a8.m.d("", e12);
            dZzc = 1.0d;
        }
        this.f8711d = dZzc;
        int iZze = -1;
        try {
            iZzd = this.f8708a.zzd();
        } catch (RemoteException e13) {
            a8.m.d("", e13);
            iZzd = -1;
        }
        this.f8712e = iZzd;
        try {
            iZze = this.f8708a.zze();
        } catch (RemoteException e14) {
            a8.m.d("", e14);
        }
        this.f8713f = iZze;
    }
}
