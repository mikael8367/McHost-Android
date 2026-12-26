package wd;

import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import id.m;
import id.o;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c extends h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f34935d = {52, 289, 97, 352, 49, 304, 112, 37, 292, 100, 265, 73, 328, 25, 280, 88, 13, 268, 76, 28, 259, 67, 322, 19, 274, 82, 7, 262, 70, 22, 385, 193, 448, 145, CommonGatewayClient.CODE_400, 208, 133, 388, 196, 168, 162, 138, 42};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f34936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final StringBuilder f34937b = new StringBuilder(20);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f34938c = new int[9];

    public c(boolean z2) {
        this.f34936a = z2;
    }

    public static int g(int[] iArr) {
        int length = iArr.length;
        int i4 = 0;
        while (true) {
            int i10 = Integer.MAX_VALUE;
            for (int i11 : iArr) {
                if (i11 < i10 && i11 > i4) {
                    i10 = i11;
                }
            }
            int i12 = 0;
            int i13 = 0;
            int i14 = 0;
            for (int i15 = 0; i15 < length; i15++) {
                int i16 = iArr[i15];
                if (i16 > i10) {
                    i13 |= 1 << ((length - 1) - i15);
                    i12++;
                    i14 += i16;
                }
            }
            if (i12 == 3) {
                for (int i17 = 0; i17 < length && i12 > 0; i17++) {
                    int i18 = iArr[i17];
                    if (i18 > i10) {
                        i12--;
                        if ((i18 << 1) >= i14) {
                            return -1;
                        }
                    }
                }
                return i13;
            }
            if (i12 <= 3) {
                return -1;
            }
            i4 = i10;
        }
    }

    @Override // wd.h
    public final m b(int i4, od.a aVar, Map map) throws id.c, id.i {
        int i10;
        char cCharAt;
        int[] iArr = this.f34938c;
        Arrays.fill(iArr, 0);
        StringBuilder sb2 = this.f34937b;
        sb2.setLength(0);
        int i11 = aVar.f28605b;
        int iF = aVar.f(0);
        int length = iArr.length;
        boolean z2 = false;
        int i12 = 0;
        int i13 = iF;
        while (iF < i11) {
            char c10 = 1;
            if (aVar.e(iF) != z2) {
                iArr[i12] = iArr[i12] + 1;
            } else {
                if (i12 != length - 1) {
                    i10 = 1;
                    i12++;
                } else if (g(iArr) == 148 && aVar.i(Math.max(0, i13 - ((iF - i13) / 2)), i13)) {
                    int[] iArr2 = {i13, iF};
                    int iF2 = aVar.f(iArr2[1]);
                    int i14 = aVar.f28605b;
                    while (true) {
                        h.e(iF2, aVar, iArr);
                        int iG = g(iArr);
                        if (iG < 0) {
                            throw id.i.f23856c;
                        }
                        int i15 = 0;
                        while (true) {
                            if (i15 >= 43) {
                                if (iG != 148) {
                                    throw id.i.f23856c;
                                }
                                cCharAt = '*';
                                break;
                            }
                            if (f34935d[i15] == iG) {
                                cCharAt = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".charAt(i15);
                                break;
                            }
                            i15++;
                        }
                        sb2.append(cCharAt);
                        char c11 = c10;
                        int i16 = iF2;
                        for (int i17 : iArr) {
                            i16 += i17;
                        }
                        int iF3 = aVar.f(i16);
                        if (cCharAt == '*') {
                            sb2.setLength(sb2.length() - 1);
                            int i18 = 0;
                            for (int i19 : iArr) {
                                i18 += i19;
                            }
                            int i20 = (iF3 - iF2) - i18;
                            if (iF3 != i14 && (i20 << 1) < i18) {
                                throw id.i.f23856c;
                            }
                            if (this.f34936a) {
                                int length2 = sb2.length() - 1;
                                int iIndexOf = 0;
                                for (int i21 = 0; i21 < length2; i21++) {
                                    iIndexOf += "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(sb2.charAt(i21));
                                }
                                if (sb2.charAt(length2) != "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".charAt(iIndexOf % 43)) {
                                    throw id.c.a();
                                }
                                sb2.setLength(length2);
                            }
                            if (sb2.length() == 0) {
                                throw id.i.f23856c;
                            }
                            String string = sb2.toString();
                            float f10 = (iArr2[c11] + iArr2[0]) / 2.0f;
                            float f11 = (i18 / 2.0f) + iF2;
                            float f12 = i4;
                            return new m(string, null, new o[]{new o(f10, f12), new o(f11, f12)}, id.a.f23836c);
                        }
                        c10 = c11;
                        iF2 = iF3;
                    }
                } else {
                    i10 = 1;
                    i13 += iArr[0] + iArr[1];
                    int i22 = i12 - 1;
                    System.arraycopy(iArr, 2, iArr, 0, i22);
                    iArr[i22] = 0;
                    iArr[i12] = 0;
                    i12--;
                }
                iArr[i12] = i10;
                z2 = !z2;
            }
            iF++;
        }
        throw id.i.f23856c;
    }
}
