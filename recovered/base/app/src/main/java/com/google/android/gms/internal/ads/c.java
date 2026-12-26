package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ii f6719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6720b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f6721c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final jy1[] f6722d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6723e;

    public c(ii iiVar, int[] iArr, d dVar) {
        int length = iArr.length;
        iz.N(length > 0);
        iiVar.getClass();
        jy1[] jy1VarArr = iiVar.f9064d;
        this.f6719a = iiVar;
        this.f6720b = length;
        this.f6722d = new jy1[length];
        for (int i4 = 0; i4 < iArr.length; i4++) {
            this.f6722d[i4] = jy1VarArr[iArr[i4]];
        }
        jy1[] jy1VarArr2 = this.f6722d;
        dVar.getClass();
        Arrays.sort(jy1VarArr2, dVar);
        this.f6721c = new int[this.f6720b];
        for (int i10 = 0; i10 < this.f6720b; i10++) {
            int[] iArr2 = this.f6721c;
            jy1 jy1Var = this.f6722d[i10];
            int i11 = 0;
            while (true) {
                if (i11 >= jy1VarArr.length) {
                    i11 = -1;
                    break;
                } else if (jy1Var == jy1VarArr[i11]) {
                    break;
                } else {
                    i11++;
                }
            }
            iArr2[i10] = i11;
        }
    }

    public static void a(ArrayList arrayList, long[] jArr) {
        long j = 0;
        for (int i4 = 0; i4 < 2; i4++) {
            j += jArr[i4];
        }
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            r61 r61Var = (r61) arrayList.get(i10);
            if (r61Var != null) {
                r61Var.a(new b(j, jArr[i10]));
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.s
    public final int e(int i4) {
        return this.f6721c[i4];
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            c cVar = (c) obj;
            if (this.f6719a.equals(cVar.f6719a) && Arrays.equals(this.f6721c, cVar.f6721c)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.s
    public final jy1 f(int i4) {
        return this.f6722d[i4];
    }

    public final int hashCode() {
        int i4 = this.f6723e;
        if (i4 != 0) {
            return i4;
        }
        int iHashCode = Arrays.hashCode(this.f6721c) + (System.identityHashCode(this.f6719a) * 31);
        this.f6723e = iHashCode;
        return iHashCode;
    }

    @Override // com.google.android.gms.internal.ads.s
    public final ii zza() {
        return this.f6719a;
    }

    @Override // com.google.android.gms.internal.ads.s
    public final jy1 zzc() {
        return this.f6722d[0];
    }

    @Override // com.google.android.gms.internal.ads.s
    public final int zze() {
        return this.f6721c.length;
    }

    @Override // com.google.android.gms.internal.ads.s
    public final int zzg(int i4) {
        for (int i10 = 0; i10 < this.f6720b; i10++) {
            if (this.f6721c[i10] == i4) {
                return i10;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.s
    public final int zzh() {
        return this.f6721c[0];
    }
}
