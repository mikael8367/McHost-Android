package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ku {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ku f9913b = new ku(new a[0]);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f9914c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a[] f9915a;

    static {
        a aVar = new a(-1, new int[0], new x4[0], new long[0], new String[0], new ve[0]);
        int[] iArr = aVar.f6072d;
        int length = iArr.length;
        int iMax = Math.max(0, length);
        int[] iArrCopyOf = Arrays.copyOf(iArr, iMax);
        Arrays.fill(iArrCopyOf, length, iMax, 0);
        long[] jArr = aVar.f6073e;
        int length2 = jArr.length;
        int iMax2 = Math.max(0, length2);
        long[] jArrCopyOf = Arrays.copyOf(jArr, iMax2);
        Arrays.fill(jArrCopyOf, length2, iMax2, -9223372036854775807L);
        x4[] x4VarArr = (x4[]) Arrays.copyOf(aVar.f6071c, 0);
        String[] strArr = (String[]) Arrays.copyOf(aVar.f6074f, 0);
        ve[] veVarArr = aVar.f6075g;
        f9914c = new a(0, iArrCopyOf, x4VarArr, jArrCopyOf, strArr, (ve[]) Arrays.copyOf(veVarArr, Math.max(0, veVarArr.length)));
        String str = zr0.f15760a;
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
    }

    public ku(a[] aVarArr) {
        this.f9915a = aVarArr;
    }

    public final a a(int i4) {
        return i4 < 0 ? f9914c : this.f9915a[i4];
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && ku.class == obj.getClass() && Arrays.equals(this.f9915a, ((ku) obj).f9915a);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f9915a) + (((int) (-9223372036854775807L)) * 961);
    }

    public final String toString() {
        return l.c.h("AdPlaybackState(adsId=null, adResumePositionUs=0, adGroups=[", "])");
    }
}
