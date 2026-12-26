package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w4 extends a5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f14066b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f14067c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f14068d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String[] f14069e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a5[] f14070f;

    public w4(String str, boolean z2, boolean z8, String[] strArr, a5[] a5VarArr) {
        super("CTOC");
        this.f14066b = str;
        this.f14067c = z2;
        this.f14068d = z8;
        this.f14069e = strArr;
        this.f14070f = a5VarArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && w4.class == obj.getClass()) {
            w4 w4Var = (w4) obj;
            if (this.f14067c == w4Var.f14067c && this.f14068d == w4Var.f14068d && Objects.equals(this.f14066b, w4Var.f14066b) && Arrays.equals(this.f14069e, w4Var.f14069e) && Arrays.equals(this.f14070f, w4Var.f14070f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f14066b.hashCode() + (((((this.f14067c ? 1 : 0) + 527) * 31) + (this.f14068d ? 1 : 0)) * 31);
    }
}
