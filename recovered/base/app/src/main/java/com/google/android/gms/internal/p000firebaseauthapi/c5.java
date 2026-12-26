package com.google.android.gms.internal.p000firebaseauthapi;

import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c5 extends g3 {
    public final char Y;

    public c5(char c10) {
        this.Y = c10;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.g3
    public final boolean B(char c10) {
        return c10 == this.Y;
    }

    public final String toString() {
        char[] cArr = new char[6];
        cArr[0] = '\\';
        cArr[1] = 'u';
        cArr[2] = 0;
        cArr[3] = 0;
        cArr[4] = 0;
        cArr[5] = 0;
        char c10 = this.Y;
        for (int i4 = 0; i4 < 4; i4++) {
            cArr[5 - i4] = "0123456789ABCDEF".charAt(c10 & 15);
            c10 = (char) (c10 >> 4);
        }
        return f0.o("CharMatcher.is('", String.copyValueOf(cArr), "')");
    }
}
