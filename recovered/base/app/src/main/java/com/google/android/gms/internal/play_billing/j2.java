package com.google.android.gms.internal.play_billing;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class j2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f18014a = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f18015b;

    static {
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        f18015b = bArr;
        ByteBuffer.wrap(bArr);
    }

    public static int a(int i4, byte[] bArr, int i10, int i11) {
        for (int i12 = i10; i12 < i10 + i11; i12++) {
            i4 = (i4 * 31) + bArr[i12];
        }
        return i4;
    }
}
