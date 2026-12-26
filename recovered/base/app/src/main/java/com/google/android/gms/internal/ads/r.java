package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ii f12200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f12201b;

    public r(ii iiVar, int[] iArr) {
        if (iArr.length == 0) {
            yv0.I("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.f12200a = iiVar;
        this.f12201b = iArr;
    }
}
