package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.tasks.Task;
import com.unity3d.services.UnityAdsConstants;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Map;
import java.util.PriorityQueue;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class tt implements s2 {
    public static final ha0 C;
    public static final /* synthetic */ int K = 0;
    public static final /* synthetic */ int L = 0;
    public static int M = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final hi f13310e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f13306a = {96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, 8000, 7350};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f13307b = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte[] f13308c = {0, 0, 0, 0, 16, 0, -128, 0, 0, -86, 0, 56, -101, 113};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte[] f13309d = {0, 0, 33, 7, -45, 17, -122, 68, -56, -63, -54, 0, 0, 0};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final hi f13311f = new hi(16);
    public static final ha0 D = new ha0(13);
    public static final ha0 E = new ha0(20);
    public static final ha0 F = new ha0(28);
    public static final sn0 G = new sn0(8);
    public static final sn0 H = new sn0(14);
    public static final sn0 I = new sn0(21);
    public static final int[] J = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};

    static {
        int i4 = 1;
        f13310e = new hi(i4);
        C = new ha0(i4);
    }

    public static void A(Bundle bundle, String str, boolean z2, boolean z8) {
        if (z8) {
            bundle.putBoolean(str, z2);
        }
    }

    public static double B(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[4];
        byteBuffer.get(bArr);
        return ((double) (((((bArr[0] << 24) & (-16777216)) | ((bArr[1] << 16) & 16711680)) | (65280 & (bArr[2] << 8))) | (bArr[3] & 255))) / 65536.0d;
    }

    public static long C(int i4, String[] strArr) {
        long jH = (((long) bp1.h(strArr[0])) + 2147483647L) % 1073807359;
        for (int i10 = 1; i10 < i4; i10++) {
            jH = (((((long) bp1.h(strArr[i10])) + 2147483647L) % 1073807359) + ((jH * 16785407) % 1073807359)) % 1073807359;
        }
        return jH;
    }

    public static void D(String str, Bundle bundle, String str2) {
        if (str2 != null) {
            bundle.putString(str, str2);
        }
    }

    public static double E(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[4];
        byteBuffer.get(bArr);
        return ((double) (((((bArr[0] << 24) & (-16777216)) | ((bArr[1] << 16) & 16711680)) | (65280 & (bArr[2] << 8))) | (bArr[3] & 255))) / 1.073741824E9d;
    }

    public static int F(int i4) {
        if (i4 == 20) {
            return 63750;
        }
        if (i4 == 30) {
            return 2250000;
        }
        switch (i4) {
            case 5:
                return 80000;
            case 6:
                return 768000;
            case 7:
                return 192000;
            case 8:
                return 2250000;
            case 9:
                return 40000;
            case 10:
                return 100000;
            case 11:
                return 16000;
            case 12:
                return 7000;
            default:
                switch (i4) {
                    case 14:
                        return 3062500;
                    case 15:
                        return 8000;
                    case 16:
                        return 256000;
                    case 17:
                        return 336000;
                    case 18:
                        return 768000;
                    default:
                        return -2147483647;
                }
        }
    }

    public static long G(byte b10, byte b11) {
        int i4;
        int i10;
        int i11 = b10 & 255;
        int i12 = b10 & 3;
        if (i12 != 0) {
            i4 = 2;
            if (i12 != 1 && i12 != 2) {
                i4 = b11 & 63;
            }
        } else {
            i4 = 1;
        }
        int i13 = i11 >> 3;
        int i14 = i13 & 3;
        if (i13 >= 16) {
            i10 = UnityAdsConstants.RequestPolicy.RETRY_MAX_INTERVAL << i14;
        } else if (i13 >= 12) {
            i10 = UnityAdsConstants.AdOperations.SHOW_TIMEOUT_MS << (i13 & 1);
        } else {
            i10 = i14 == 3 ? 60000 : UnityAdsConstants.AdOperations.SHOW_TIMEOUT_MS << i14;
        }
        return ((long) i4) * ((long) i10);
    }

    public static int a(int i4) {
        return (int) (((long) Integer.rotateLeft((int) (((long) i4) * (-862048943)), 15)) * 461845907);
    }

    public static long b(ByteBuffer byteBuffer) {
        long j = byteBuffer.getInt();
        return j < 0 ? j + 4294967296L : j;
    }

    public static Bundle c(Bundle bundle, String str) {
        Bundle bundle2 = bundle.getBundle(str);
        return bundle2 == null ? new Bundle() : bundle2;
    }

    public static Bundle e(Pair... pairArr) {
        Bundle bundle = new Bundle();
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.V2)).booleanValue()) {
            for (int i4 = 0; i4 < 2; i4++) {
                Pair pair = pairArr[i4];
                if (!TextUtils.isEmpty((CharSequence) pair.first) && ((Long) pair.second).longValue() > 0) {
                    bundle.putLong((String) pair.first, ((Long) pair.second).longValue());
                }
            }
        }
        return bundle;
    }

    public static m8 f(m8 m8Var, String[] strArr, Map map) {
        int length;
        int i4 = 0;
        if (m8Var == null) {
            if (strArr == null) {
                return null;
            }
            int length2 = strArr.length;
            if (length2 == 1) {
                return (m8) map.get(strArr[0]);
            }
            if (length2 > 1) {
                m8 m8Var2 = new m8();
                while (i4 < length2) {
                    m8Var2.d((m8) map.get(strArr[i4]));
                    i4++;
                }
                return m8Var2;
            }
        } else {
            if (strArr != null && strArr.length == 1) {
                m8Var.d((m8) map.get(strArr[0]));
                return m8Var;
            }
            if (strArr != null && (length = strArr.length) > 1) {
                while (i4 < length) {
                    m8Var.d((m8) map.get(strArr[i4]));
                    i4++;
                }
            }
        }
        return m8Var;
    }

    public static yy0 g(Task task) {
        yy0 yy0Var = new yy0();
        yy0Var.D = task;
        task.addOnCompleteListener(da1.f7227a, new sq0(yy0Var, 4));
        return yy0Var;
    }

    public static ArrayList i(byte[] bArr) {
        long j = ((bArr[11] & 255) << 8) | (bArr[10] & 255);
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(bArr);
        arrayList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong((j * 1000000000) / 48000).array());
        arrayList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(80000000L).array());
        return arrayList;
    }

    public static void j() {
        try {
            if (ne1.a()) {
                throw new GeneralSecurityException("Cannot use non-FIPS-compliant AeadConfigurationV1 in FIPS mode");
            }
        } catch (GeneralSecurityException e10) {
            throw new IllegalStateException(e10);
        }
    }

    public static void k(String str) {
        if (((Boolean) ln.f10279a.o()).booleanValue()) {
            int i4 = z7.z.f37050b;
            a8.m.a(str);
        }
    }

    public static void l(String str, boolean z2) throws ra {
        if (!z2) {
            throw ra.a(null, str);
        }
    }

    public static boolean m(q2 q2Var) {
        bn0 bn0Var = new bn0(8);
        int i4 = d0.a(q2Var, bn0Var).f7068a;
        if (i4 != 1380533830 && i4 != 1380333108) {
            return false;
        }
        q2Var.i(bn0Var.f6617a, 0, 4);
        bn0Var.E(0);
        int iB = bn0Var.b();
        if (iB == 1463899717) {
            return true;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(iB).length() + 23);
        sb2.append("Unsupported form type: ");
        sb2.append(iB);
        yv0.H("WavHeaderReader", sb2.toString());
        return false;
    }

    public static boolean n(String str) {
        return str == null || str.isEmpty();
    }

    public static long[] o(long[]... jArr) {
        long length = 0;
        for (long[] jArr2 : jArr) {
            length += (long) jArr2.length;
        }
        int i4 = (int) length;
        iz.G(length, "the total number of elements (%s) in the arrays must fit in an int", length == ((long) i4));
        long[] jArr3 = new long[i4];
        int i10 = 0;
        for (long[] jArr4 : jArr) {
            int length2 = jArr4.length;
            System.arraycopy(jArr4, 0, jArr3, i10, length2);
            i10 += length2;
        }
        return jArr3;
    }

    public static int p(Object obj) {
        return a(obj == null ? 0 : obj.hashCode());
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x00d5, code lost:
    
        if (r11 != 3) goto L64;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.google.android.gms.internal.ads.t5 q(com.google.android.gms.internal.ads.gl0 r11, boolean r12) throws com.google.android.gms.internal.ads.ra {
        /*
            Method dump skipped, instruction units count: 300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.tt.q(com.google.android.gms.internal.ads.gl0, boolean):com.google.android.gms.internal.ads.t5");
    }

    public static void s(int i4, long j, String str, int i10, PriorityQueue priorityQueue) {
        si siVar = new si(str, j, i10);
        if ((priorityQueue.size() != i4 || (((si) priorityQueue.peek()).f12851c <= i10 && ((si) priorityQueue.peek()).f12849a <= j)) && !priorityQueue.contains(siVar)) {
            priorityQueue.add(siVar);
            if (priorityQueue.size() > i4) {
                priorityQueue.poll();
            }
        }
    }

    public static void t(Bundle bundle, String str, String str2, boolean z2) {
        if (!z2 || str2 == null) {
            return;
        }
        bundle.putString(str, str2);
    }

    public static String u(String[] strArr, int i4, int i10) {
        int i11 = i10 + i4;
        if (strArr.length < i11) {
            int i12 = z7.z.f37050b;
            a8.m.c("Unable to construct shingle");
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            int i13 = i11 - 1;
            if (i4 >= i13) {
                sb2.append(strArr[i13]);
                return sb2.toString();
            }
            sb2.append(strArr[i4]);
            sb2.append(' ');
            i4++;
        }
    }

    public static void v(Bundle bundle, String str, int i4, boolean z2) {
        if (z2) {
            bundle.putInt(str, i4);
        }
    }

    public static int w(gl0 gl0Var) throws ra {
        int iH = gl0Var.h(4);
        if (iH == 15) {
            if (gl0Var.b() >= 24) {
                return gl0Var.h(24);
            }
            throw ra.a(null, "AAC header insufficient data");
        }
        if (iH < 13) {
            return f13306a[iH];
        }
        throw ra.a(null, "AAC header wrong Sampling Frequency Index");
    }

    public static long x(int i4, long j) {
        if (i4 == 1) {
            return j;
        }
        int i10 = i4 >> 1;
        long j10 = (j * j) % 1073807359;
        return (i4 & 1) == 0 ? x(i10, j10) % 1073807359 : ((x(i10, j10) % 1073807359) * j) % 1073807359;
    }

    public static long y(ByteBuffer byteBuffer) {
        long jB = b(byteBuffer) << 32;
        if (jB >= 0) {
            return b(byteBuffer) + jB;
        }
        throw new RuntimeException("I don't know how to deal with UInt64! long is not sufficient and I don't want to use BigInt");
    }

    public static d0 z(int i4, q2 q2Var, bn0 bn0Var) throws ra {
        d0 d0VarA = d0.a(q2Var, bn0Var);
        while (true) {
            int i10 = d0VarA.f7068a;
            if (i10 == i4) {
                return d0VarA;
            }
            a4.a.s(new StringBuilder(String.valueOf(i10).length() + 28), "Ignoring unknown WAV chunk: ", i10, "WavHeaderReader");
            long j = d0VarA.f7069b;
            long j10 = 8 + j;
            if ((1 & j) != 0) {
                j10 = 9 + j;
            }
            if (j10 > 2147483647L) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 40);
                sb2.append("Chunk is too large (~2GB+) to skip; id: ");
                sb2.append(i10);
                throw ra.b(sb2.toString());
            }
            q2Var.e((int) j10);
            d0VarA = d0.a(q2Var, bn0Var);
        }
    }

    public abstract ub1 h();

    public abstract Integer r();
}
