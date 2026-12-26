package com.google.android.gms.internal.p000firebaseauthapi;

import android.os.Build;
import com.google.android.gms.internal.ads.rb1;
import java.nio.charset.Charset;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class y8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f16988a = Charset.forName("UTF-8");

    public static boolean a(rb1 rb1Var) {
        for (int i4 = 0; i4 < rb1Var.f12371b.size(); i4++) {
            i3 i3VarE = rb1Var.e(i4);
            if (i3VarE.f16499e && i3VarE.f16497c.equals(e3.f16354c)) {
                return true;
            }
        }
        return false;
    }

    public static boolean b(byte[] bArr, byte[] bArr2) {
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

    public static Integer c() {
        if (Objects.equals(System.getProperty("java.vendor"), "The Android Project")) {
            return Integer.valueOf(Build.VERSION.SDK_INT);
        }
        return null;
    }
}
