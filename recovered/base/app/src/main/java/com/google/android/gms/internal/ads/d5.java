package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d5 extends a5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7140b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f7141c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f7142d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f7143e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f7144f;

    public d5(int i4, int i10, int i11, int[] iArr, int[] iArr2) {
        super("MLLT");
        this.f7140b = i4;
        this.f7141c = i10;
        this.f7142d = i11;
        this.f7143e = iArr;
        this.f7144f = iArr2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && d5.class == obj.getClass()) {
            d5 d5Var = (d5) obj;
            if (this.f7140b == d5Var.f7140b && this.f7141c == d5Var.f7141c && this.f7142d == d5Var.f7142d && Arrays.equals(this.f7143e, d5Var.f7143e) && Arrays.equals(this.f7144f, d5Var.f7144f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f7144f) + ((Arrays.hashCode(this.f7143e) + ((((((this.f7140b + 527) * 31) + this.f7141c) * 31) + this.f7142d) * 31)) * 31);
    }
}
