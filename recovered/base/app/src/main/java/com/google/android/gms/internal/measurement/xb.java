package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class xb extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f17795a;

    public xb(int i4, String str, com.google.android.gms.common.api.e eVar) {
        String strValueOf;
        if (str != null) {
            StringBuilder sb2 = new StringBuilder(s.f0.e(i4, 2) + str.length());
            sb2.append(i4);
            sb2.append(": ");
            sb2.append(str);
            strValueOf = sb2.toString();
        } else {
            strValueOf = String.valueOf(i4);
        }
        super(strValueOf, eVar);
        this.f17795a = i4;
    }
}
