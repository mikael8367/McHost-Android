package yd;

import cf.a5;
import cf.e1;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.ads.qi;
import id.i;
import id.m;
import id.o;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import wd.h;
import ze.f;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c extends xd.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int[] f36585k = {7, 5, 4, 3, 1};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int[] f36586l = {4, 20, 52, 104, 204};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int[] f36587m = {0, 348, 1388, 2948, 3988};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int[][] f36588n = {new int[]{1, 8, 4, 1}, new int[]{3, 6, 4, 1}, new int[]{3, 4, 6, 1}, new int[]{3, 2, 8, 1}, new int[]{2, 6, 5, 1}, new int[]{2, 2, 9, 1}};

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int[][] f36589o = {new int[]{1, 3, 9, 27, 81, 32, 96, 77}, new int[]{20, 60, 180, 118, 143, 7, 21, 63}, new int[]{189, 145, 13, 39, 117, 140, 209, 205}, new int[]{193, 157, 49, 147, 19, 57, 171, 91}, new int[]{62, 186, 136, 197, 169, 85, 44, 132}, new int[]{ModuleDescriptor.MODULE_VERSION, 133, 188, 142, 4, 12, 36, 108}, new int[]{113, 128, 173, 97, 80, 29, 87, 50}, new int[]{150, 28, 84, 41, 123, 158, 52, 156}, new int[]{46, 138, 203, 187, 139, 206, 196, 166}, new int[]{76, 17, 51, 153, 37, 111, 122, 155}, new int[]{43, 129, 176, 106, 107, 110, 119, 146}, new int[]{16, 48, 144, 10, 30, 90, 59, 177}, new int[]{109, 116, 137, 200, 178, 112, 125, 164}, new int[]{70, 210, 208, 202, 184, 130, 179, 115}, new int[]{134, 191, 151, 31, 93, 68, 204, 190}, new int[]{148, 22, 66, 198, 172, 94, 71, 2}, new int[]{6, 18, 54, 162, 64, 192, 154, 40}, new int[]{120, 149, 25, 75, 14, 42, 126, 167}, new int[]{79, 26, 78, 23, 69, 207, 199, 175}, new int[]{103, 98, 83, 38, 114, 131, 182, 124}, new int[]{161, 61, 183, 127, 170, 88, 53, 159}, new int[]{55, 165, 73, 8, 24, 72, 5, 15}, new int[]{45, 135, 194, 160, 58, 174, 100, 89}};

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int[][] f36590p = {new int[]{0, 0}, new int[]{0, 1, 1}, new int[]{0, 2, 1, 3}, new int[]{0, 4, 1, 3, 2}, new int[]{0, 4, 1, 3, 3, 5}, new int[]{0, 4, 1, 3, 4, 5, 5}, new int[]{0, 0, 1, 1, 2, 2, 3, 3}, new int[]{0, 0, 1, 1, 2, 2, 3, 4, 4}, new int[]{0, 0, 1, 1, 2, 2, 3, 4, 5, 5}, new int[]{0, 0, 1, 1, 2, 3, 3, 4, 4, 5, 5}};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f36591g = new ArrayList(11);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f36592h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int[] f36593i = new int[2];
    public boolean j;

    public static m m(List list) {
        qi aVar;
        int size = list.size() << 1;
        int i4 = size - 1;
        if (((a) list.get(list.size() - 1)).f36581b == null) {
            i4 = size - 2;
        }
        od.a aVar2 = new od.a(i4 * 12);
        int i10 = ((a) list.get(0)).f36581b.f35917a;
        int i11 = 0;
        for (int i12 = 11; i12 >= 0; i12--) {
            if (((1 << i12) & i10) != 0) {
                aVar2.l(i11);
            }
            i11++;
        }
        for (int i13 = 1; i13 < list.size(); i13++) {
            a aVar3 = (a) list.get(i13);
            int i14 = aVar3.f36580a.f35917a;
            for (int i15 = 11; i15 >= 0; i15--) {
                if (((1 << i15) & i14) != 0) {
                    aVar2.l(i11);
                }
                i11++;
            }
            xd.b bVar = aVar3.f36581b;
            if (bVar != null) {
                int i16 = bVar.f35917a;
                for (int i17 = 11; i17 >= 0; i17--) {
                    if (((1 << i17) & i16) != 0) {
                        aVar2.l(i11);
                    }
                    i11++;
                }
            }
        }
        if (aVar2.e(1)) {
            aVar = new zd.b(aVar2, 2);
        } else if (aVar2.e(2)) {
            int iK = f.k(1, 4, aVar2);
            if (iK == 4) {
                aVar = new zd.a(aVar2, 0);
            } else if (iK != 5) {
                int iK2 = f.k(1, 5, aVar2);
                if (iK2 == 12) {
                    aVar = new zd.b(aVar2, 0);
                } else if (iK2 != 13) {
                    switch (f.k(1, 7, aVar2)) {
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_RECEIVED_VALUE:
                            aVar = new zd.c(aVar2, "310", "11");
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_PARSE_FAILURE_VALUE:
                            aVar = new zd.c(aVar2, "320", "11");
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_BUILD_FAILURE_VALUE:
                            aVar = new zd.c(aVar2, "310", "13");
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_STARTED_VALUE:
                            aVar = new zd.c(aVar2, "320", "13");
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_SUCCESS_TIME_VALUE:
                            aVar = new zd.c(aVar2, "310", "15");
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_FAILURE_TIME_VALUE:
                            aVar = new zd.c(aVar2, "320", "15");
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_SHOW_CALL_VALUE:
                            aVar = new zd.c(aVar2, "310", "17");
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_DISPLAY_READY_VALUE:
                            aVar = new zd.c(aVar2, "320", "17");
                            break;
                        default:
                            throw new IllegalStateException("unknown decoder: ".concat(String.valueOf(aVar2)));
                    }
                } else {
                    aVar = new zd.b(aVar2, 1);
                }
            } else {
                aVar = new zd.a(aVar2, 1);
            }
        } else {
            aVar = new zd.f(aVar2);
        }
        String strF = aVar.f();
        o[] oVarArr = ((a) list.get(0)).f36582c.f35921c;
        o[] oVarArr2 = ((a) list.get(list.size() - 1)).f36582c.f35921c;
        return new m(strF, null, new o[]{oVarArr[0], oVarArr[1], oVarArr2[0], oVarArr2[1]}, id.a.J);
    }

    @Override // wd.h
    public final m b(int i4, od.a aVar, Map map) {
        ArrayList arrayList = this.f36591g;
        arrayList.clear();
        this.j = false;
        try {
            return m(o(aVar, i4));
        } catch (i unused) {
            arrayList.clear();
            this.j = true;
            return m(o(aVar, i4));
        }
    }

    public final boolean j() {
        ArrayList arrayList = this.f36591g;
        a aVar = (a) arrayList.get(0);
        xd.b bVar = aVar.f36580a;
        xd.b bVar2 = aVar.f36581b;
        if (bVar2 != null) {
            int i4 = bVar2.f35918b;
            int i10 = 2;
            for (int i11 = 1; i11 < arrayList.size(); i11++) {
                a aVar2 = (a) arrayList.get(i11);
                i4 += aVar2.f36580a.f35918b;
                int i12 = i10 + 1;
                xd.b bVar3 = aVar2.f36581b;
                if (bVar3 != null) {
                    i4 += bVar3.f35918b;
                    i10 += 2;
                } else {
                    i10 = i12;
                }
            }
            if (((i10 - 4) * 211) + (i4 % 211) == bVar.f35917a) {
                return true;
            }
        }
        return false;
    }

    public final List k(int i4, ArrayList arrayList) throws i {
        while (true) {
            ArrayList arrayList2 = this.f36592h;
            if (i4 >= arrayList2.size()) {
                throw i.f23856c;
            }
            b bVar = (b) arrayList2.get(i4);
            ArrayList arrayList3 = this.f36591g;
            arrayList3.clear();
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                arrayList3.addAll(((b) obj).f36583a);
            }
            arrayList3.addAll(bVar.f36583a);
            for (int i11 = 0; i11 < 10; i11++) {
                int[] iArr = f36590p[i11];
                if (arrayList3.size() <= iArr.length) {
                    int i12 = 0;
                    while (true) {
                        if (i12 >= arrayList3.size()) {
                            if (!j()) {
                                ArrayList arrayList4 = new ArrayList(arrayList);
                                arrayList4.add(bVar);
                                try {
                                    return k(i4 + 1, arrayList4);
                                } catch (i unused) {
                                    break;
                                }
                            }
                            return arrayList3;
                        }
                        if (((a) arrayList3.get(i12)).f36582c.f35919a != iArr[i12]) {
                            break;
                        }
                        i12++;
                    }
                }
            }
            i4++;
        }
    }

    public final List l(boolean z2) {
        ArrayList arrayList = this.f36592h;
        List listK = null;
        if (arrayList.size() > 25) {
            arrayList.clear();
            return null;
        }
        this.f36591g.clear();
        if (z2) {
            Collections.reverse(arrayList);
        }
        try {
            listK = k(0, new ArrayList());
        } catch (i unused) {
        }
        if (z2) {
            Collections.reverse(arrayList);
        }
        return listK;
    }

    public final xd.b n(od.a aVar, xd.c cVar, boolean z2, boolean z8) throws i {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        int[][] iArr;
        int[] iArr2 = this.f35912b;
        Arrays.fill(iArr2, 0);
        if (z8) {
            h.f(cVar.f35920b[0], aVar, iArr2);
        } else {
            h.e(cVar.f35920b[1], aVar, iArr2);
            int i4 = 0;
            for (int length = iArr2.length - 1; i4 < length; length--) {
                int i10 = iArr2[i4];
                iArr2[i4] = iArr2[length];
                iArr2[length] = i10;
                i4++;
            }
        }
        float fJ = e1.J(iArr2) / 17.0f;
        int[] iArr3 = cVar.f35920b;
        int i11 = cVar.f35919a;
        float f10 = (iArr3[1] - iArr3[0]) / 15.0f;
        if (Math.abs(fJ - f10) / f10 > 0.3f) {
            throw i.f23856c;
        }
        int i12 = 0;
        while (true) {
            int length2 = iArr2.length;
            float[] fArr = this.f35914d;
            float[] fArr2 = this.f35913c;
            int[] iArr4 = this.f35916f;
            int[] iArr5 = this.f35915e;
            if (i12 >= length2) {
                int iJ = e1.J(iArr5);
                int iJ2 = e1.J(iArr4);
                if (iJ > 13) {
                    z10 = false;
                    z11 = true;
                } else if (iJ < 4) {
                    z11 = false;
                    z10 = true;
                } else {
                    z10 = false;
                    z11 = false;
                }
                if (iJ2 > 13) {
                    z12 = false;
                    z13 = true;
                } else if (iJ2 < 4) {
                    z13 = false;
                    z12 = true;
                } else {
                    z12 = false;
                    z13 = false;
                }
                int i13 = (iJ + iJ2) - 17;
                boolean z14 = (iJ & 1) == 1;
                boolean z15 = (iJ2 & 1) == 0;
                boolean z16 = z10;
                boolean z17 = z11;
                boolean z18 = z12;
                boolean z19 = z13;
                if (i13 != -1) {
                    if (i13 != 0) {
                        if (i13 != 1) {
                            throw i.f23856c;
                        }
                        if (z14) {
                            if (z15) {
                                throw i.f23856c;
                            }
                            z17 = true;
                            z16 = z10;
                            z18 = z12;
                            z19 = z13;
                        } else {
                            if (!z15) {
                                throw i.f23856c;
                            }
                            z19 = true;
                            z16 = z10;
                            z17 = z11;
                            z18 = z12;
                        }
                    } else if (z14) {
                        if (!z15) {
                            throw i.f23856c;
                        }
                        if (iJ < iJ2) {
                            z16 = true;
                            z19 = true;
                            z17 = z11;
                            z18 = z12;
                        } else {
                            z17 = true;
                            z18 = true;
                            z16 = z10;
                            z19 = z13;
                        }
                    } else if (z15) {
                        throw i.f23856c;
                    }
                } else if (z14) {
                    if (z15) {
                        throw i.f23856c;
                    }
                    z16 = true;
                    z17 = z11;
                    z18 = z12;
                    z19 = z13;
                } else {
                    if (!z15) {
                        throw i.f23856c;
                    }
                    z18 = true;
                    z16 = z10;
                    z17 = z11;
                    z19 = z13;
                }
                if (z16) {
                    if (z17) {
                        throw i.f23856c;
                    }
                    xd.a.h(iArr5, fArr2);
                }
                if (z17) {
                    xd.a.g(iArr5, fArr2);
                }
                if (z18) {
                    if (z19) {
                        throw i.f23856c;
                    }
                    xd.a.h(iArr4, fArr2);
                }
                if (z19) {
                    xd.a.g(iArr4, fArr);
                }
                int i14 = (((i11 * 4) + (z2 ? 0 : 2)) + (!z8 ? 1 : 0)) - 1;
                int length3 = iArr5.length - 1;
                int i15 = 0;
                int i16 = 0;
                while (true) {
                    iArr = f36589o;
                    if (length3 < 0) {
                        break;
                    }
                    if (i11 != 0 || !z2 || !z8) {
                        i15 += iArr5[length3] * iArr[i14][length3 * 2];
                    }
                    i16 += iArr5[length3];
                    length3--;
                }
                int i17 = 0;
                for (int length4 = iArr4.length - 1; length4 >= 0; length4--) {
                    if (i11 != 0 || !z2 || !z8) {
                        i17 += iArr4[length4] * iArr[i14][(length4 * 2) + 1];
                    }
                }
                int i18 = i15 + i17;
                if ((i16 & 1) != 0 || i16 > 13 || i16 < 4) {
                    throw i.f23856c;
                }
                int i19 = (13 - i16) / 2;
                int i20 = f36585k[i19];
                return new xd.b((a5.n(iArr5, i20, true) * f36586l[i19]) + a5.n(iArr4, 9 - i20, false) + f36587m[i19], i18);
            }
            float f11 = (iArr2[i12] * 1.0f) / fJ;
            int i21 = (int) (0.5f + f11);
            if (i21 <= 0) {
                if (f11 < 0.3f) {
                    throw i.f23856c;
                }
                i21 = 1;
            } else if (i21 > 8) {
                if (f11 > 8.7f) {
                    throw i.f23856c;
                }
                i21 = 8;
            }
            int i22 = i12 / 2;
            if ((i12 & 1) == 0) {
                iArr5[i22] = i21;
                fArr2[i22] = f11 - i21;
            } else {
                iArr4[i22] = i21;
                fArr[i22] = f11 - i21;
            }
            i12++;
        }
    }

    public final List o(od.a aVar, int i4) throws i {
        boolean zEquals;
        boolean z2;
        Object obj;
        boolean z8 = false;
        while (true) {
            ArrayList arrayList = this.f36591g;
            if (z8) {
                if (j()) {
                    return arrayList;
                }
                ArrayList arrayList2 = this.f36592h;
                boolean zIsEmpty = arrayList2.isEmpty();
                int i10 = 0;
                boolean zEquals2 = false;
                while (true) {
                    if (i10 >= arrayList2.size()) {
                        zEquals = false;
                        break;
                    }
                    b bVar = (b) arrayList2.get(i10);
                    int i11 = bVar.f36584b;
                    ArrayList arrayList3 = bVar.f36583a;
                    if (i11 > i4) {
                        zEquals = arrayList3.equals(arrayList);
                        break;
                    }
                    zEquals2 = arrayList3.equals(arrayList);
                    i10++;
                }
                if (!zEquals && !zEquals2) {
                    int size = arrayList2.size();
                    int i12 = 0;
                    loop2: while (true) {
                        if (i12 >= size) {
                            z2 = false;
                            break;
                        }
                        Object obj2 = arrayList2.get(i12);
                        i12++;
                        b bVar2 = (b) obj2;
                        int size2 = arrayList.size();
                        int i13 = 0;
                        while (true) {
                            if (i13 >= size2) {
                                z2 = true;
                                break loop2;
                            }
                            Object obj3 = arrayList.get(i13);
                            i13++;
                            a aVar2 = (a) obj3;
                            ArrayList arrayList4 = bVar2.f36583a;
                            int size3 = arrayList4.size();
                            int i14 = 0;
                            while (true) {
                                if (i14 < size3) {
                                    Object obj4 = arrayList4.get(i14);
                                    i14++;
                                    if (aVar2.equals((a) obj4)) {
                                    }
                                }
                            }
                        }
                    }
                    if (!z2) {
                        arrayList2.add(i10, new b(i4, arrayList));
                        Iterator it = arrayList2.iterator();
                        while (it.hasNext()) {
                            b bVar3 = (b) it.next();
                            if (bVar3.f36583a.size() != arrayList.size()) {
                                ArrayList arrayList5 = bVar3.f36583a;
                                int size4 = arrayList5.size();
                                int i15 = 0;
                                do {
                                    if (i15 >= size4) {
                                        it.remove();
                                        break;
                                    }
                                    obj = arrayList5.get(i15);
                                    i15++;
                                } while (arrayList.contains((a) obj));
                            }
                        }
                    }
                }
                if (!zIsEmpty) {
                    List listL = l(false);
                    if (listL != null) {
                        return listL;
                    }
                    List listL2 = l(true);
                    if (listL2 != null) {
                        return listL2;
                    }
                }
                throw i.f23856c;
            }
            try {
                arrayList.add(p(aVar, arrayList, i4));
            } catch (i e10) {
                if (arrayList.isEmpty()) {
                    throw e10;
                }
                z8 = true;
            }
        }
    }

    public final a p(od.a aVar, ArrayList arrayList, int i4) throws i {
        int i10;
        int i11;
        int i12;
        int iG;
        int i13;
        xd.c cVar;
        int i14 = 2;
        int i15 = 0;
        int i16 = 1;
        boolean z2 = arrayList.size() % 2 == 0;
        if (this.j) {
            z2 = !z2;
        }
        int iF = -1;
        boolean z8 = true;
        while (true) {
            int[] iArr = this.f35911a;
            iArr[i15] = i15;
            iArr[i16] = i15;
            iArr[i14] = i15;
            int i17 = 3;
            iArr[3] = i15;
            int i18 = aVar.f28605b;
            int i19 = iF >= 0 ? iF : arrayList.isEmpty() ? i15 : ((a) l.c.d(i16, arrayList)).f36582c.f35920b[i16];
            int i20 = arrayList.size() % i14 != 0 ? i16 : i15;
            if (this.j) {
                i20 ^= 1;
            }
            int i21 = i15;
            while (i19 < i18) {
                boolean zE = aVar.e(i19);
                int i22 = !zE;
                if (zE) {
                    i21 = i22;
                    break;
                }
                i19++;
                i21 = i22;
            }
            int i23 = i14;
            int i24 = i15;
            int i25 = i21;
            int i26 = i19;
            while (true) {
                if (i19 >= i18) {
                    throw i.f23856c;
                }
                i10 = i15;
                if (aVar.e(i19) != i25) {
                    iArr[i24] = iArr[i24] + i16;
                    i11 = i16;
                    i17 = i17;
                } else {
                    if (i24 == i17) {
                        if (i20 != 0) {
                            int length = iArr.length;
                            int i27 = i10;
                            while (true) {
                                i12 = i16;
                                if (i27 >= length / 2) {
                                    break;
                                }
                                int i28 = iArr[i27];
                                int i29 = (length - i27) - 1;
                                iArr[i27] = iArr[i29];
                                iArr[i29] = i28;
                                i27++;
                                i16 = i12;
                            }
                        } else {
                            i12 = i16;
                        }
                        if (xd.a.i(iArr)) {
                            break;
                        }
                        if (i20 != 0) {
                            int length2 = iArr.length;
                            for (int i30 = 0; i30 < length2 / 2; i30++) {
                                int i31 = iArr[i30];
                                int i32 = (length2 - i30) - 1;
                                iArr[i30] = iArr[i32];
                                iArr[i32] = i31;
                            }
                        }
                        i11 = 1;
                        i10 = 0;
                        i26 += iArr[0] + iArr[1];
                        iArr[0] = iArr[i23];
                        iArr[1] = iArr[i17];
                        iArr[i23] = 0;
                        iArr[i17] = 0;
                        i24--;
                    } else {
                        i11 = i16;
                        i17 = i17;
                        i24++;
                    }
                    iArr[i24] = i11;
                    i25 ^= 1;
                }
                i19++;
                i15 = i10;
                i17 = i17;
                i16 = i11;
            }
            int[] iArr2 = this.f36593i;
            iArr2[i10] = i26;
            iArr2[i12] = i19;
            if (z2) {
                int i33 = i26 - 1;
                while (i33 >= 0 && !aVar.e(i33)) {
                    i33--;
                }
                i26 = i33 + 1;
                i13 = iArr2[i10] - i26;
                iG = iArr2[i12];
            } else {
                iG = aVar.g(i19 + 1);
                i13 = iG - iArr2[i12];
            }
            int i34 = iG;
            int i35 = i26;
            System.arraycopy(iArr, i10, iArr, i12, iArr.length - 1);
            iArr[i10] = i13;
            xd.b bVarN = null;
            try {
                int[][] iArr3 = f36588n;
                int i36 = 0;
                while (true) {
                    if (i36 >= 6) {
                        throw i.f23856c;
                    }
                    if (h.d(iArr, iArr3[i36], 0.45f) < 0.2f) {
                        cVar = new xd.c(i36, i35, i34, i4, new int[]{i35, i34});
                        break;
                    }
                    i36++;
                }
            } catch (i unused) {
                cVar = null;
            }
            if (cVar == null) {
                int i37 = iArr2[0];
                iF = aVar.e(i37) ? aVar.f(aVar.g(i37)) : aVar.g(aVar.f(i37));
            } else {
                z8 = false;
            }
            if (!z8) {
                xd.b bVarN2 = n(aVar, cVar, z2, true);
                if (!arrayList.isEmpty() && ((a) l.c.d(1, arrayList)).f36581b == null) {
                    throw i.f23856c;
                }
                try {
                    bVarN = n(aVar, cVar, z2, false);
                } catch (i unused2) {
                }
                return new a(bVarN2, bVarN, cVar);
            }
            i14 = i23;
            i15 = 0;
            i16 = 1;
        }
    }

    @Override // wd.h, id.k
    public final void reset() {
        this.f36591g.clear();
        this.f36592h.clear();
    }
}
