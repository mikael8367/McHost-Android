package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ku1 extends Exception {
    public final int C;
    public final vz1 D;
    public final boolean E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9919a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f9920b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9921c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f9922d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f9923e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final jy1 f9924f;

    static {
        String str = zr0.f15760a;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
        Integer.toString(5, 36);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ku1(int i4, Exception exc, int i10, String str, int i11, jy1 jy1Var, int i12, vz1 vz1Var, boolean z2) {
        String str2;
        int i13;
        String strJ;
        String str3;
        if (i4 == 0) {
            str2 = str;
            i13 = i11;
            strJ = "Source error";
        } else if (i4 != 1) {
            strJ = "Unexpected runtime error";
            str2 = str;
            i13 = i11;
        } else {
            String strValueOf = String.valueOf(jy1Var);
            String str4 = zr0.f15760a;
            if (i12 == 0) {
                str3 = "NO";
            } else if (i12 == 1) {
                str3 = "NO_UNSUPPORTED_SUBTYPE";
            } else if (i12 == 2) {
                str3 = "NO_UNSUPPORTED_DRM";
            } else if (i12 == 3) {
                str3 = "NO_EXCEEDS_CAPABILITIES";
            } else {
                if (i12 != 4) {
                    throw new IllegalStateException();
                }
                str3 = "YES";
            }
            StringBuilder sb2 = new StringBuilder(str3.length() + strValueOf.length() + a4.a.c(String.valueOf(str).length() + 14, 9, String.valueOf(i11)) + 19);
            str2 = str;
            sb2.append(str2);
            sb2.append(" error, index=");
            i13 = i11;
            sb2.append(i13);
            sb2.append(", format=");
            strJ = a4.a.j(sb2, strValueOf, ", format_supported=", str3);
        }
        this(TextUtils.isEmpty(null) ? strJ : strJ.concat(": null"), exc, i10, i4, str2, i13, jy1Var, i12, vz1Var, SystemClock.elapsedRealtime(), z2);
    }

    public static ku1 a(RuntimeException runtimeException, int i4) {
        return new ku1(2, runtimeException, i4, null, -1, null, 4, null, false);
    }

    public final ku1 b(vz1 vz1Var) {
        String message = getMessage();
        String str = zr0.f15760a;
        return new ku1(message, getCause(), this.f9919a, this.f9921c, this.f9922d, this.f9923e, this.f9924f, this.C, vz1Var, this.f9920b, this.E);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ku1(String str, Throwable th2, int i4, int i10, String str2, int i11, jy1 jy1Var, int i12, vz1 vz1Var, long j, boolean z2) {
        boolean z8;
        super(str, th2);
        Bundle bundle = Bundle.EMPTY;
        this.f9919a = i4;
        this.f9920b = j;
        if (!z2) {
            z8 = true;
        } else if (i10 == 1) {
            i10 = 1;
            z8 = true;
        } else {
            z8 = false;
        }
        iz.l(z8);
        iz.l(th2 != null);
        this.f9921c = i10;
        this.f9922d = str2;
        this.f9923e = i11;
        this.f9924f = jy1Var;
        this.C = i12;
        this.D = vz1Var;
        this.E = z2;
    }
}
