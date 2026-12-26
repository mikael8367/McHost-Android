package com.google.android.gms.internal.ads;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class nv0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final gw0 f11007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f11008b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final yu0 f11009c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f11010d = "Ad overlay";

    public nv0(View view, yu0 yu0Var) {
        this.f11007a = new gw0(view);
        this.f11008b = view.getClass().getCanonicalName();
        this.f11009c = yu0Var;
    }
}
