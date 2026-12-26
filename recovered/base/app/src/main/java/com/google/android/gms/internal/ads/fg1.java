package com.google.android.gms.internal.ads;

import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class fg1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f8007a = 0;

    static {
        Charset.forName("UTF-8");
    }

    public static boolean a(byte[] bArr, byte[] bArr2) {
        if (bArr2.length < bArr.length) {
            return false;
        }
        for (int i4 = 0; i4 < bArr.length; i4++) {
            if (bArr2[i4] != bArr[i4]) {
                return false;
            }
        }
        return true;
    }

    public static boolean b(rb1 rb1Var) {
        for (int i4 = 0; i4 < rb1Var.f12371b.size(); i4++) {
            qb1 qb1VarQ = rb1Var.q(i4);
            if (qb1VarQ.f11982d && qb1VarQ.f11980b.equals(ob1.f11271c)) {
                return true;
            }
        }
        return false;
    }
}
