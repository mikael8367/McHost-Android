package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ii {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9062b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9063c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final jy1[] f9064d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9065e;

    static {
        String str = zr0.f15760a;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
    }

    public ii(String str, jy1... jy1VarArr) {
        int length = jy1VarArr.length;
        int i4 = 1;
        iz.l(length > 0);
        this.f9062b = str;
        this.f9064d = jy1VarArr;
        this.f9061a = length;
        String str2 = jy1VarArr[0].f9560o;
        this.f9063c = TextUtils.isEmpty(str2) ? ea.f(jy1VarArr[0].f9559n) : ea.f(str2);
        jy1 jy1Var = jy1VarArr[0];
        String str3 = jy1Var.f9550d;
        str3 = (str3 == null || str3.equals("und")) ? "" : str3;
        int i10 = jy1Var.f9552f | 16384;
        while (true) {
            jy1[] jy1VarArr2 = this.f9064d;
            if (i4 >= jy1VarArr2.length) {
                return;
            }
            jy1 jy1Var2 = jy1VarArr2[i4];
            String str4 = jy1Var2.f9550d;
            if (!str3.equals((str4 == null || str4.equals("und")) ? "" : str4)) {
                a("languages", jy1VarArr2[0].f9550d, i4, str4);
                return;
            } else {
                if (i10 != (jy1Var2.f9552f | 16384)) {
                    a("role flags", Integer.toBinaryString(jy1VarArr2[0].f9552f), i4, Integer.toBinaryString(this.f9064d[i4].f9552f));
                    return;
                }
                i4++;
            }
        }
    }

    public static void a(String str, String str2, int i4, String str3) {
        int length = String.valueOf(str2).length();
        int length2 = String.valueOf(str3).length();
        StringBuilder sb2 = new StringBuilder(str.length() + 40 + length + 17 + length2 + 9 + String.valueOf(i4).length() + 1);
        a4.a.u(sb2, "Different ", str, " combined in one TrackGroup: '", str2);
        sb2.append("' (track 0) and '");
        sb2.append(str3);
        sb2.append("' (track ");
        sb2.append(i4);
        sb2.append(")");
        yv0.I("TrackGroup", "", new IllegalStateException(sb2.toString()));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ii.class == obj.getClass()) {
            ii iiVar = (ii) obj;
            if (this.f9062b.equals(iiVar.f9062b) && Arrays.equals(this.f9064d, iiVar.f9064d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i4 = this.f9065e;
        if (i4 != 0) {
            return i4;
        }
        int iHashCode = Arrays.hashCode(this.f9064d) + ((this.f9062b.hashCode() + 527) * 31);
        this.f9065e = iHashCode;
        return iHashCode;
    }

    public final String toString() {
        String string = Arrays.toString(this.f9064d);
        String str = this.f9062b;
        return a4.a.j(new StringBuilder(String.valueOf(str).length() + 2 + String.valueOf(string).length()), str, ": ", string);
    }
}
