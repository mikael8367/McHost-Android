package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ds implements oy, ja1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ my f7371a;

    public /* synthetic */ ds(my myVar) {
        this.f7371a = myVar;
    }

    @Override // com.google.android.gms.internal.ads.ja1
    public void g(Throwable th2) {
        int i4 = z7.z.f37050b;
        a8.m.c("Failed to load media data due to video view load failure.");
        this.f7371a.c(th2);
    }

    @Override // com.google.android.gms.internal.ads.oy, com.google.android.gms.internal.ads.f90
    /* JADX INFO: renamed from: zza */
    public /* synthetic */ void mo38zza(Object obj) {
        this.f7371a.b((rr) obj);
    }

    @Override // com.google.android.gms.internal.ads.ja1
    /* JADX INFO: renamed from: zzb */
    public void mo41zzb(Object obj) {
        u00 u00Var = (u00) obj;
        my myVar = this.f7371a;
        if (u00Var == null) {
            myVar.c(new mk0(1, "Missing webview from video view future."));
        } else {
            u00Var.C0("/video", new jp(new as(myVar), 7));
            u00Var.c0();
        }
    }

    public ds(rc0 rc0Var, my myVar) {
        this.f7371a = myVar;
        Objects.requireNonNull(rc0Var);
    }
}
