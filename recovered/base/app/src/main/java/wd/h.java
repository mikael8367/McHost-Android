package wd;

import com.unity3d.services.UnityAdsConstants;
import id.l;
import id.m;
import id.n;
import id.o;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class h implements id.k {
    public static float d(int[] iArr, int[] iArr2, float f10) {
        int length = iArr.length;
        int i4 = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            i4 += iArr[i11];
            i10 += iArr2[i11];
        }
        if (i4 < i10) {
            return Float.POSITIVE_INFINITY;
        }
        float f11 = i4;
        float f12 = f11 / i10;
        float f13 = f10 * f12;
        float f14 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        for (int i12 = 0; i12 < length; i12++) {
            int i13 = iArr[i12];
            float f15 = iArr2[i12] * f12;
            float f16 = i13;
            float f17 = f16 > f15 ? f16 - f15 : f15 - f16;
            if (f17 > f13) {
                return Float.POSITIVE_INFINITY;
            }
            f14 += f17;
        }
        return f14 / f11;
    }

    public static void e(int i4, od.a aVar, int[] iArr) throws id.i {
        int length = iArr.length;
        int i10 = 0;
        Arrays.fill(iArr, 0, length, 0);
        int i11 = aVar.f28605b;
        if (i4 >= i11) {
            throw id.i.f23856c;
        }
        boolean z2 = !aVar.e(i4);
        while (i4 < i11) {
            if (aVar.e(i4) == z2) {
                i10++;
                if (i10 == length) {
                    break;
                }
                iArr[i10] = 1;
                z2 = !z2;
            } else {
                iArr[i10] = iArr[i10] + 1;
            }
            i4++;
        }
        if (i10 != length) {
            if (i10 != length - 1 || i4 != i11) {
                throw id.i.f23856c;
            }
        }
    }

    public static void f(int i4, od.a aVar, int[] iArr) throws id.i {
        int length = iArr.length;
        boolean zE = aVar.e(i4);
        while (i4 > 0 && length >= 0) {
            i4--;
            if (aVar.e(i4) != zE) {
                length--;
                zE = !zE;
            }
        }
        if (length >= 0) {
            throw id.i.f23856c;
        }
        e(i4 + 1, aVar, iArr);
    }

    @Override // id.k
    public m a(id.b bVar, Map map) throws id.i {
        try {
            return c(bVar, map);
        } catch (id.i e10) {
            if (map == null || !map.containsKey(id.d.f23845d) || !bVar.f23840a.f28619a.c()) {
                throw e10;
            }
            id.g gVarD = bVar.f23840a.f28619a.d();
            m mVarC = c(new id.b(new od.e(gVarD)), map);
            Map map2 = mVarC.f23866e;
            n nVar = n.f23867a;
            int iIntValue = 270;
            if (map2 != null && map2.containsKey(nVar)) {
                iIntValue = (((Integer) map2.get(nVar)).intValue() + 270) % 360;
            }
            mVarC.b(nVar, Integer.valueOf(iIntValue));
            o[] oVarArr = mVarC.f23864c;
            if (oVarArr != null) {
                int i4 = gVarD.f23852b;
                for (int i10 = 0; i10 < oVarArr.length; i10++) {
                    o oVar = oVarArr[i10];
                    oVarArr[i10] = new o((i4 - oVar.f23874b) - 1.0f, oVar.f23873a);
                }
            }
            return mVarC;
        }
    }

    public abstract m b(int i4, od.a aVar, Map map);

    public final m c(id.b bVar, Map map) throws id.i {
        int i4;
        id.b bVar2 = bVar;
        Map map2 = map;
        id.g gVar = bVar2.f23840a.f28619a;
        int i10 = gVar.f23851a;
        int i11 = gVar.f23852b;
        od.a aVar = new od.a(i10);
        int i12 = 1;
        boolean z2 = map2 != null && map2.containsKey(id.d.f23845d);
        int iMax = Math.max(1, i11 >> (z2 ? 8 : 5));
        int i13 = z2 ? i11 : 15;
        int i14 = i11 / 2;
        int i15 = 0;
        while (i15 < i13) {
            int i16 = i15 + 1;
            int i17 = i16 / 2;
            if ((i15 & 1) != 0) {
                i17 = -i17;
            }
            int i18 = (i17 * iMax) + i14;
            if (i18 < 0 || i18 >= i11) {
                break;
            }
            try {
                aVar = bVar2.b(aVar, i18);
                int i19 = 0;
                while (i19 < 2) {
                    if (i19 == i12) {
                        aVar.j();
                        if (map2 != null) {
                            Object obj = id.d.F;
                            if (map2.containsKey(obj)) {
                                EnumMap enumMap = new EnumMap(id.d.class);
                                enumMap.putAll(map2);
                                enumMap.remove(obj);
                                map2 = enumMap;
                            }
                        }
                    }
                    try {
                        m mVarB = b(i18, aVar, map2);
                        if (i19 == i12) {
                            try {
                                mVarB.b(n.f23867a, 180);
                                o[] oVarArr = mVarB.f23864c;
                                if (oVarArr != null) {
                                    i4 = i12;
                                    float f10 = i10;
                                    try {
                                        o oVar = oVarArr[0];
                                        try {
                                            oVarArr[0] = new o((f10 - oVar.f23873a) - 1.0f, oVar.f23874b);
                                            o oVar2 = oVarArr[i4];
                                            oVarArr[i4] = new o((f10 - oVar2.f23873a) - 1.0f, oVar2.f23874b);
                                        } catch (l unused) {
                                            continue;
                                            i19++;
                                            map2 = map2;
                                            i12 = i4;
                                        }
                                    } catch (l unused2) {
                                    }
                                }
                            } catch (l unused3) {
                                i4 = i12;
                            }
                        }
                        return mVarB;
                    } catch (l unused4) {
                        i4 = i12;
                    }
                }
            } catch (id.i unused5) {
            }
            bVar2 = bVar;
            i15 = i16;
            i12 = i12;
        }
        throw id.i.f23856c;
    }

    @Override // id.k
    public void reset() {
    }
}
