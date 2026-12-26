package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u41 extends t41 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final char f13479a;

    public u41(char c10) {
        this.f13479a = c10;
    }

    @Override // com.google.android.gms.internal.ads.t41
    public final boolean a(char c10) {
        return c10 == this.f13479a;
    }

    public final String toString() {
        char[] cArr = new char[6];
        cArr[0] = '\\';
        cArr[1] = 'u';
        cArr[2] = 0;
        cArr[3] = 0;
        cArr[4] = 0;
        cArr[5] = 0;
        int i4 = this.f13479a;
        for (int i10 = 0; i10 < 4; i10++) {
            cArr[5 - i10] = "0123456789ABCDEF".charAt(i4 & 15);
            i4 >>= 4;
        }
        String strCopyValueOf = String.copyValueOf(cArr);
        return a4.a.j(new StringBuilder(String.valueOf(strCopyValueOf).length() + 18), "CharMatcher.is('", strCopyValueOf, "')");
    }
}
