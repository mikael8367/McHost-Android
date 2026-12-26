package pi;

import com.google.android.gms.internal.p000firebaseauthapi.e6;
import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends e6 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long[][] f30052e = (long[][]) Array.newInstance((Class<?>) Long.TYPE, 4, 256);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f30053d;

    static {
        int i4 = 0;
        while (i4 < 4) {
            for (int i10 = 0; i10 < 256; i10++) {
                long j = i4 == 0 ? i10 : f30052e[i4 - 1][i10];
                for (int i11 = 0; i11 < 8; i11++) {
                    long j10 = j & 1;
                    j >>>= 1;
                    if (j10 == 1) {
                        j ^= -3932672073523589310L;
                    }
                }
                f30052e[i4][i10] = j;
            }
            i4++;
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.e6
    public final byte[] a() {
        long j = ~this.f30053d;
        this.f30053d = -1L;
        byte[] bArr = new byte[8];
        for (int i4 = 0; i4 < 8; i4++) {
            bArr[i4] = (byte) (j >> (i4 * 8));
        }
        return bArr;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.e6
    public final void b(byte[] bArr, int i4, int i10) {
        long[][] jArr;
        int i11 = i10 + i4;
        int i12 = i11 - 3;
        while (true) {
            jArr = f30052e;
            if (i4 >= i12) {
                break;
            }
            long j = this.f30053d;
            int i13 = (int) j;
            this.f30053d = (((j >>> 32) ^ (jArr[3][(i13 & 255) ^ (bArr[i4] & 255)] ^ jArr[2][((i13 >>> 8) & 255) ^ (bArr[i4 + 1] & 255)])) ^ jArr[1][((i13 >>> 16) & 255) ^ (bArr[i4 + 2] & 255)]) ^ jArr[0][((i13 >>> 24) & 255) ^ (bArr[i4 + 3] & 255)];
            i4 += 4;
        }
        while (i4 < i11) {
            long[] jArr2 = jArr[0];
            int i14 = i4 + 1;
            int i15 = bArr[i4] & 255;
            long j10 = this.f30053d;
            this.f30053d = (j10 >>> 8) ^ jArr2[i15 ^ (((int) j10) & 255)];
            i4 = i14;
        }
    }
}
