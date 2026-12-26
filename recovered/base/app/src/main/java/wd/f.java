package wd;

import id.m;
import id.o;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f34948b = {6, 8, 10, 12, 14};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f34949c = {1, 1, 1, 1};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[][] f34950d = {new int[]{1, 1, 2}, new int[]{1, 1, 3}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[][] f34951e = {new int[]{1, 1, 2, 2, 1}, new int[]{2, 1, 1, 1, 2}, new int[]{1, 2, 1, 1, 2}, new int[]{2, 2, 1, 1, 1}, new int[]{1, 1, 2, 1, 2}, new int[]{2, 1, 2, 1, 1}, new int[]{1, 2, 2, 1, 1}, new int[]{1, 1, 1, 2, 2}, new int[]{2, 1, 1, 2, 1}, new int[]{1, 2, 1, 2, 1}, new int[]{1, 1, 3, 3, 1}, new int[]{3, 1, 1, 1, 3}, new int[]{1, 3, 1, 1, 3}, new int[]{3, 3, 1, 1, 1}, new int[]{1, 1, 3, 1, 3}, new int[]{3, 1, 3, 1, 1}, new int[]{1, 3, 3, 1, 1}, new int[]{1, 1, 1, 3, 3}, new int[]{3, 1, 1, 3, 1}, new int[]{1, 3, 1, 3, 1}};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34952a = -1;

    public static int g(int[] iArr) throws id.i {
        float f10 = 0.38f;
        int i4 = -1;
        for (int i10 = 0; i10 < 20; i10++) {
            float fD = h.d(iArr, f34951e[i10], 0.5f);
            if (fD < f10) {
                i4 = i10;
                f10 = fD;
            } else if (fD == f10) {
                i4 = -1;
            }
        }
        if (i4 >= 0) {
            return i4 % 10;
        }
        throw id.i.f23856c;
    }

    public static int[] h(int i4, od.a aVar, int[] iArr) throws id.i {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        int i10 = aVar.f28605b;
        int i11 = i4;
        boolean z2 = false;
        int i12 = 0;
        while (i4 < i10) {
            if (aVar.e(i4) != z2) {
                iArr2[i12] = iArr2[i12] + 1;
            } else {
                if (i12 != length - 1) {
                    i12++;
                } else {
                    if (h.d(iArr2, iArr, 0.5f) < 0.38f) {
                        return new int[]{i11, i4};
                    }
                    i11 += iArr2[0] + iArr2[1];
                    int i13 = i12 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i13);
                    iArr2[i13] = 0;
                    iArr2[i12] = 0;
                    i12--;
                }
                iArr2[i12] = 1;
                z2 = !z2;
            }
            i4++;
        }
        throw id.i.f23856c;
    }

    @Override // wd.h
    public final m b(int i4, od.a aVar, Map map) throws id.e, id.i {
        int[] iArrH;
        int[] iArr;
        int length;
        int length2;
        int i10;
        int i11;
        boolean z2;
        int i12 = aVar.f28605b;
        int iF = aVar.f(0);
        if (iF == i12) {
            throw id.i.f23856c;
        }
        int[] iArrH2 = h(iF, aVar, f34949c);
        int i13 = iArrH2[1];
        int i14 = iArrH2[0];
        this.f34952a = (i13 - i14) / 4;
        i(aVar, i14);
        int[][] iArr2 = f34950d;
        aVar.j();
        try {
            int i15 = aVar.f28605b;
            int iF2 = aVar.f(0);
            if (iF2 == i15) {
                throw id.i.f23856c;
            }
            try {
                iArrH = h(iF2, aVar, iArr2[0]);
                while (true) {
                    if (i10 >= length2) {
                        z2 = false;
                        break;
                    }
                    int i16 = iArr[i10];
                    if (length == i16) {
                        z2 = true;
                        break;
                    }
                    if (i16 > i11) {
                        i11 = i16;
                    }
                    i10++;
                }
            } catch (id.i unused) {
                iArrH = h(iF2, aVar, iArr2[1]);
            }
            i(aVar, iArrH[0]);
            int i17 = iArrH[0];
            int i18 = aVar.f28605b;
            iArrH[0] = i18 - iArrH[1];
            iArrH[1] = i18 - i17;
            aVar.j();
            StringBuilder sb2 = new StringBuilder(20);
            int i19 = iArrH2[1];
            int i20 = iArrH[0];
            int[] iArr3 = new int[10];
            int[] iArr4 = new int[5];
            int[] iArr5 = new int[5];
            while (i19 < i20) {
                h.e(i19, aVar, iArr3);
                for (int i21 = 0; i21 < 5; i21++) {
                    int i22 = i21 * 2;
                    iArr4[i21] = iArr3[i22];
                    iArr5[i21] = iArr3[i22 + 1];
                }
                sb2.append((char) (g(iArr4) + 48));
                sb2.append((char) (g(iArr5) + 48));
                for (int i23 = 0; i23 < 10; i23++) {
                    i19 += iArr3[i23];
                }
            }
            String string = sb2.toString();
            iArr = map != null ? (int[]) map.get(id.d.f23847f) : null;
            if (iArr == null) {
                iArr = f34948b;
            }
            length = string.length();
            length2 = iArr.length;
            i10 = 0;
            i11 = 0;
            if (!z2 && length > i11) {
                z2 = true;
            }
            if (!z2) {
                throw id.e.a();
            }
            float f10 = i4;
            return new m(string, null, new o[]{new o(iArrH2[1], f10), new o(iArrH[0], f10)}, id.a.E);
        } catch (Throwable th2) {
            aVar.j();
            throw th2;
        }
    }

    public final void i(od.a aVar, int i4) throws id.i {
        int iMin = Math.min(this.f34952a * 10, i4);
        for (int i10 = i4 - 1; iMin > 0 && i10 >= 0 && !aVar.e(i10); i10--) {
            iMin--;
        }
        if (iMin != 0) {
            throw id.i.f23856c;
        }
    }
}
