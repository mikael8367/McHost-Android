package com.google.android.gms.internal.ads;

import android.view.View;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class yg extends bh {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final mg f14867h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f14868i;

    public yg(hg hgVar, zd zdVar, int i4, mg mgVar) {
        super(hgVar, "uSD+CiV7I7tsadG9ogkeFViGtrSRVJxupLuHakWX5hwAfRBTyhysGKuyr4wnj+1s", "ixbxgJnXLn8A0/JkQkN6ZoXaTnLM2gufE7Jz4GvMA7k=", zdVar, i4, 53);
        this.f14867h = mgVar;
        if (mgVar != null) {
            if (mgVar.H <= -2) {
                WeakReference weakReference = mgVar.D;
                if ((weakReference != null ? (View) weakReference.get() : null) == null) {
                    mgVar.H = -3L;
                }
            }
            this.f14868i = mgVar.H;
        }
    }

    @Override // com.google.android.gms.internal.ads.bh
    public final void a() {
        if (this.f14867h != null) {
            long jLongValue = ((Long) this.f6570e.invoke(null, Long.valueOf(this.f14868i))).longValue();
            zd zdVar = this.f6569d;
            zdVar.c();
            ((ne) zdVar.f6964b).V(jLongValue);
        }
    }
}
