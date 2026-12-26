package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class kn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9867a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ii f9868b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f9869c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f9870d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean[] f9871e;

    static {
        String str = zr0.f15760a;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
    }

    public kn(ii iiVar, boolean z2, int[] iArr, boolean[] zArr) {
        int i4 = iiVar.f9061a;
        this.f9867a = i4;
        iz.l(i4 == iArr.length && i4 == zArr.length);
        this.f9868b = iiVar;
        this.f9869c = z2 && i4 > 1;
        this.f9870d = (int[]) iArr.clone();
        this.f9871e = (boolean[]) zArr.clone();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && kn.class == obj.getClass()) {
            kn knVar = (kn) obj;
            if (this.f9869c == knVar.f9869c && this.f9868b.equals(knVar.f9868b) && Arrays.equals(this.f9870d, knVar.f9870d) && Arrays.equals(this.f9871e, knVar.f9871e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f9871e) + ((Arrays.hashCode(this.f9870d) + (((this.f9868b.hashCode() * 31) + (this.f9869c ? 1 : 0)) * 31)) * 31);
    }
}
