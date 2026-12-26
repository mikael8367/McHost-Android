package com.google.android.gms.internal.measurement;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class n1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f17471a;

    static {
        byte[] bArr = new byte[0];
        f17471a = bArr;
        ByteBuffer.wrap(bArr);
        int i4 = 0 + 0;
        try {
            if (i4 < 0) {
                throw new r1("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
            }
            if (i4 > Integer.MAX_VALUE) {
                throw new r1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
        } catch (r1 e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public static int a(int i4, byte[] bArr, int i10, int i11) {
        for (int i12 = i10; i12 < i10 + i11; i12++) {
            i4 = (i4 * 31) + bArr[i12];
        }
        return i4;
    }
}
