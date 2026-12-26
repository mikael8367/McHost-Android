package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.android.gms.internal.ads.uo1;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class w1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f16916a;

    static {
        byte[] bArr = new byte[0];
        f16916a = bArr;
        ByteBuffer.wrap(bArr);
        uo1.v(bArr, 0, 0);
    }

    public static int a(int i4, byte[] bArr, int i10, int i11) {
        for (int i12 = i10; i12 < i10 + i11; i12++) {
            i4 = (i4 * 31) + bArr[i12];
        }
        return i4;
    }

    public static int b(long j) {
        return (int) (j ^ (j >>> 32));
    }

    public static void c() {
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
