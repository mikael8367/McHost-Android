package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class ra extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f12356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f12357b;

    public ra(String str, Throwable th2, boolean z2, int i4) {
        super(str, th2);
        this.f12356a = z2;
        this.f12357b = i4;
    }

    public static ra a(RuntimeException runtimeException, String str) {
        return new ra(str, runtimeException, true, 1);
    }

    public static ra b(String str) {
        return new ra(str, null, false, 1);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String message = super.getMessage();
        String strConcat = message != null ? message.concat(" ") : "";
        int length = strConcat.length();
        boolean z2 = this.f12356a;
        int length2 = String.valueOf(z2).length() + length + 20;
        int i4 = this.f12357b;
        StringBuilder sb2 = new StringBuilder(String.valueOf(i4).length() + length2 + 11 + 1);
        sb2.append(strConcat);
        sb2.append("{contentIsMalformed=");
        sb2.append(z2);
        sb2.append(", dataType=");
        return l.c.f(i4, "}", sb2);
    }
}
