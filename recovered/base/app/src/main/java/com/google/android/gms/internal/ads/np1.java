package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class np1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f10964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ByteBuffer f10965b;

    static {
        byte[] bArr = new byte[0];
        f10964a = bArr;
        f10965b = ByteBuffer.wrap(bArr);
        uo1.j(bArr, 0, 0);
    }

    public static void a() {
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    public static int b(int i4, byte[] bArr, int i10, int i11) {
        for (int i12 = i10; i12 < i10 + i11; i12++) {
            i4 = (i4 * 31) + bArr[i12];
        }
        return i4;
    }
}
