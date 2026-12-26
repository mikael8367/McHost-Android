package com.google.android.gms.internal.ads;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ti extends qi {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public MessageDigest f13261d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f13262e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f13263f;

    public ti(int i4) {
        super(0);
        int i10 = i4 >> 3;
        this.f13262e = (i4 & 7) > 0 ? i10 + 1 : i10;
        this.f13263f = i4;
    }

    public final byte[] s(String str) {
        synchronized (this.f12058c) {
            try {
                MessageDigest messageDigestN = n();
                this.f13261d = messageDigestN;
                if (messageDigestN == null) {
                    return new byte[0];
                }
                messageDigestN.reset();
                this.f13261d.update(str.getBytes(StandardCharsets.UTF_8));
                byte[] bArrDigest = this.f13261d.digest();
                int length = bArrDigest.length;
                int i4 = this.f13262e;
                if (length > i4) {
                    length = i4;
                }
                byte[] bArr = new byte[length];
                System.arraycopy(bArrDigest, 0, bArr, 0, length);
                int i10 = this.f13263f & 7;
                if (i10 > 0) {
                    long j = 0;
                    for (int i11 = 0; i11 < length; i11++) {
                        if (i11 > 0) {
                            j <<= 8;
                        }
                        j += (long) (bArr[i11] & 255);
                    }
                    long j10 = j >>> (8 - i10);
                    while (true) {
                        i4--;
                        if (i4 < 0) {
                            break;
                        }
                        bArr[i4] = (byte) (255 & j10);
                        j10 >>>= 8;
                    }
                }
                return bArr;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
