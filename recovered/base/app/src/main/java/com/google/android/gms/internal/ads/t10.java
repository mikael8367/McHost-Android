package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t10 extends Exception {
    /* JADX WARN: Illegal instructions before constructor call */
    public t10(String str, j00 j00Var) {
        String strValueOf = String.valueOf(j00Var);
        super(a4.a.j(new StringBuilder(str.length() + 1 + strValueOf.length()), str, " ", strValueOf));
    }
}
