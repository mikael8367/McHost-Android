package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qc0 implements y91 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11986a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q91 f11987b;

    public /* synthetic */ qc0(q91 q91Var, int i4) {
        this.f11986a = i4;
        this.f11987b = q91Var;
    }

    @Override // com.google.android.gms.internal.ads.y91
    public final ListenableFuture zza(Object obj) throws mk0 {
        u00 u00Var = (u00) obj;
        switch (this.f11986a) {
            case 0:
                if (u00Var != null) {
                    return this.f11987b;
                }
                throw new mk0(1, "Retrieve Web View from image ad response failed.");
            default:
                if (u00Var != null) {
                    if (((Boolean) v7.r.f34166e.f34169c.a(yl.f14894a5)).booleanValue() || u00Var.zzh() != null) {
                        return this.f11987b;
                    }
                }
                throw new mk0(1, "Retrieve video view in html5 ad response failed.");
        }
    }
}
