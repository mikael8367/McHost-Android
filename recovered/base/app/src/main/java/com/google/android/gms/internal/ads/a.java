package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6069a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Uri[] f6070b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final x4[] f6071c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f6072d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long[] f6073e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String[] f6074f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ve[] f6075g;

    static {
        String str = zr0.f15760a;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
        Integer.toString(5, 36);
        Integer.toString(6, 36);
        Integer.toString(7, 36);
        Integer.toString(8, 36);
        Integer.toString(9, 36);
        Integer.toString(10, 36);
        Integer.toString(11, 36);
    }

    public a(int i4, int[] iArr, x4[] x4VarArr, long[] jArr, String[] strArr, ve[] veVarArr) {
        Uri uri;
        int length = iArr.length;
        int length2 = x4VarArr.length;
        int i10 = 0;
        iz.l(length == length2);
        iz.l(length == veVarArr.length);
        this.f6069a = i4;
        this.f6072d = iArr;
        this.f6071c = x4VarArr;
        this.f6073e = jArr;
        this.f6070b = new Uri[length2];
        while (true) {
            Uri[] uriArr = this.f6070b;
            if (i10 >= uriArr.length) {
                this.f6074f = strArr;
                this.f6075g = veVarArr;
                return;
            }
            x4 x4Var = x4VarArr[i10];
            if (x4Var == null) {
                uri = null;
            } else {
                i2 i2Var = x4Var.f14424b;
                i2Var.getClass();
                uri = i2Var.f8879a;
            }
            uriArr[i10] = uri;
            i10++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && a.class == obj.getClass()) {
            a aVar = (a) obj;
            if (this.f6069a == aVar.f6069a && Arrays.equals(this.f6071c, aVar.f6071c) && Arrays.equals(this.f6072d, aVar.f6072d) && Arrays.equals(this.f6073e, aVar.f6073e) && Arrays.equals(this.f6074f, aVar.f6074f) && Arrays.equals(this.f6075g, aVar.f6075g)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (Arrays.hashCode(this.f6075g) + ((((Arrays.hashCode(this.f6073e) + ((Arrays.hashCode(this.f6072d) + ((Arrays.hashCode(this.f6071c) + (((this.f6069a * 31) - 1) * 961)) * 31)) * 31)) * 29791) + Arrays.hashCode(this.f6074f)) * 31)) * 31;
    }
}
