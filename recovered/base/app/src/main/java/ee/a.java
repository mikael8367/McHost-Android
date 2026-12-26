package ee;

import cf.e1;
import com.google.android.gms.internal.p000firebaseauthapi.j7;
import com.unity3d.services.UnityAdsConstants;
import ea.z;
import fe.c;
import fe.g;
import fe.h;
import id.b;
import id.d;
import id.e;
import id.i;
import id.k;
import id.m;
import id.n;
import id.o;
import id.p;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import od.f;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a implements k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final o[] f20878b = new o[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f20879a = new c(0);

    /* JADX WARN: Code duplicated, block: B:217:0x0426  */
    /* JADX WARN: Code duplicated, block: B:219:0x0433  */
    /* JADX WARN: Code duplicated, block: B:222:0x046c  */
    /* JADX WARN: Code duplicated, block: B:223:0x047c  */
    @Override // id.k
    public final m a(b bVar, Map map) throws id.c, e, i {
        int i4;
        ArrayList arrayList;
        ge.c cVar;
        ge.c cVar2;
        ge.c cVar3;
        float f10;
        float f11;
        ge.a aVarA;
        float f12;
        float f13;
        float f14;
        float f15;
        int i10;
        o[] oVarArr;
        bb.a aVarC;
        o[] oVarArr2;
        double d10;
        int i11;
        int iAbs;
        int i12;
        int i13 = 3;
        c cVar4 = this.f20879a;
        int i14 = 1;
        int i15 = 0;
        if (map == null || !map.containsKey(d.f23843b)) {
            od.b bVarA = bVar.a();
            j7 j7Var = new j7(bVarA);
            p pVar = map == null ? null : (p) map.get(d.F);
            j7Var.f16543c = pVar;
            ge.e eVar = new ge.e(bVarA, pVar);
            boolean z2 = map != null && map.containsKey(d.f23845d);
            int i16 = bVarA.f28607b;
            int i17 = bVarA.f28606a;
            int i18 = (i16 * 3) / 388;
            if (i18 < 3 || z2) {
                i18 = 3;
            }
            int[] iArr = new int[5];
            int i19 = i18 - 1;
            boolean zD = false;
            while (true) {
                i4 = i13;
                arrayList = eVar.f22283b;
                if (i19 >= i16 || zD) {
                    break;
                }
                Arrays.fill(iArr, i15);
                int i20 = i18;
                int i21 = i15;
                while (i15 < i17) {
                    if (bVarA.c(i15, i19)) {
                        if ((i21 & 1) == i14) {
                            i21++;
                        }
                        iArr[i21] = iArr[i21] + i14;
                    } else if ((i21 & 1) != 0) {
                        iArr[i21] = iArr[i21] + 1;
                    } else if (i21 == 4) {
                        if (!ge.e.b(iArr)) {
                            int i22 = i14;
                            iArr[0] = iArr[2];
                            iArr[i22] = iArr[i4];
                            iArr[2] = iArr[4];
                            iArr[i4] = i22;
                            iArr[4] = 0;
                        } else if (eVar.c(i19, i15, iArr)) {
                            if (eVar.f22284c) {
                                zD = eVar.d();
                                i11 = 2;
                            } else {
                                if (arrayList.size() > i14) {
                                    int size = arrayList.size();
                                    ge.c cVar5 = null;
                                    int i23 = 0;
                                    while (true) {
                                        if (i23 >= size) {
                                            i15 = i15;
                                            i11 = 2;
                                            iAbs = 0;
                                            break;
                                        }
                                        Object obj = arrayList.get(i23);
                                        i23++;
                                        ge.c cVar6 = (ge.c) obj;
                                        i15 = i15;
                                        size = size;
                                        if (cVar6.f22280d >= 2) {
                                            if (cVar5 != null) {
                                                eVar.f22284c = true;
                                                i11 = 2;
                                                iAbs = ((int) (Math.abs(cVar5.f23873a - cVar6.f23873a) - Math.abs(cVar5.f23874b - cVar6.f23874b))) / 2;
                                                break;
                                            }
                                            cVar5 = cVar6;
                                        }
                                    }
                                } else {
                                    i15 = i15;
                                    iAbs = 0;
                                    i11 = 2;
                                }
                                int i24 = iArr[i11];
                                if (iAbs > i24) {
                                    i19 += (iAbs - i24) - 2;
                                    i15 = i17 - 1;
                                } else {
                                    i15 = i15;
                                }
                            }
                            Arrays.fill(iArr, 0);
                            i21 = 0;
                            i20 = i11;
                        } else {
                            iArr[0] = iArr[2];
                            iArr[1] = iArr[i4];
                            iArr[2] = iArr[4];
                            iArr[i4] = 1;
                            iArr[4] = 0;
                        }
                        i21 = i4;
                    } else {
                        int i25 = i21 + 1;
                        iArr[i25] = iArr[i25] + 1;
                        i21 = i25;
                    }
                    i15++;
                    i14 = 1;
                }
                if (ge.e.b(iArr) && eVar.c(i19, i17, iArr)) {
                    int i26 = iArr[0];
                    if (eVar.f22284c) {
                        i18 = i26;
                        zD = eVar.d();
                    } else {
                        i18 = i26;
                    }
                } else {
                    i18 = i20;
                }
                i19 += i18;
                i13 = i4;
                i14 = 1;
                i15 = 0;
            }
            if (arrayList.size() < i4) {
                throw i.f23856c;
            }
            arrayList.sort(ge.e.f22281f);
            ge.c[] cVarArr = new ge.c[i4];
            int i27 = 0;
            double d11 = Double.MAX_VALUE;
            while (i27 < arrayList.size() - 2) {
                ge.c cVar7 = (ge.c) arrayList.get(i27);
                float f16 = cVar7.f22279c;
                i27++;
                int i28 = i27;
                while (i28 < arrayList.size() - 1) {
                    ge.c cVar8 = (ge.c) arrayList.get(i28);
                    double dE = ge.e.e(cVar7, cVar8);
                    i28++;
                    for (int i29 = i28; i29 < arrayList.size(); i29++) {
                        ge.c cVar9 = (ge.c) arrayList.get(i29);
                        if (cVar9.f22279c <= 1.4f * f16) {
                            double dE2 = ge.e.e(cVar8, cVar9);
                            double dE3 = ge.e.e(cVar7, cVar9);
                            if (dE < dE2) {
                                if (dE2 <= dE3) {
                                    dE3 = dE2;
                                    dE2 = dE3;
                                } else if (dE >= dE3) {
                                    d10 = dE3;
                                    dE3 = dE;
                                }
                                d10 = dE;
                            } else {
                                if (dE2 >= dE3) {
                                    d10 = dE3;
                                    dE3 = dE2;
                                } else if (dE < dE3) {
                                    d10 = dE2;
                                    dE2 = dE3;
                                    dE3 = dE;
                                } else {
                                    d10 = dE2;
                                }
                                dE2 = dE;
                            }
                            double dAbs = Math.abs(dE2 - (d10 * 2.0d)) + Math.abs(dE2 - (dE3 * 2.0d));
                            if (dAbs < d11) {
                                cVarArr[0] = cVar7;
                                cVarArr[1] = cVar8;
                                cVarArr[2] = cVar9;
                                d11 = dAbs;
                            }
                        }
                    }
                }
            }
            if (d11 == Double.MAX_VALUE) {
                throw i.f23856c;
            }
            float fA = o.a(cVarArr[0], cVarArr[1]);
            float fA2 = o.a(cVarArr[1], cVarArr[2]);
            float fA3 = o.a(cVarArr[0], cVarArr[2]);
            if (fA2 >= fA && fA2 >= fA3) {
                cVar = cVarArr[0];
                cVar2 = cVarArr[1];
                cVar3 = cVarArr[2];
            } else if (fA3 < fA2 || fA3 < fA) {
                cVar = cVarArr[2];
                cVar2 = cVarArr[0];
                cVar3 = cVarArr[1];
            } else {
                cVar = cVarArr[1];
                cVar2 = cVarArr[0];
                cVar3 = cVarArr[2];
            }
            float f17 = cVar.f23873a;
            float f18 = cVar.f23874b;
            if (((cVar2.f23874b - f18) * (cVar3.f23873a - f17)) - ((cVar2.f23873a - f17) * (cVar3.f23874b - f18)) < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                ge.c cVar10 = cVar3;
                cVar3 = cVar2;
                cVar2 = cVar10;
            }
            cVarArr[0] = cVar2;
            cVarArr[1] = cVar;
            cVarArr[2] = cVar3;
            float fG = j7Var.g(cVar, cVar3);
            float f19 = cVar.f23873a;
            float f20 = cVar3.f23874b;
            float f21 = cVar3.f23873a;
            float fG2 = j7Var.g(cVar, cVar2);
            float f22 = cVar2.f23874b;
            float f23 = cVar2.f23873a;
            float f24 = (fG2 + fG) / 2.0f;
            if (f24 < 1.0f) {
                throw i.f23856c;
            }
            int iG = (e1.G(o.a(cVar, cVar2) / f24) + e1.G(o.a(cVar, cVar3) / f24)) / 2;
            int i30 = iG + 7;
            int i31 = i30 & 3;
            if (i31 == 0) {
                i30 = iG + 8;
            } else if (i31 == 2) {
                i30 = iG + 6;
            } else if (i31 == 3) {
                throw i.f23856c;
            }
            int i32 = i30;
            int[] iArr2 = h.f21726e;
            if (i32 % 4 != 1) {
                throw e.a();
            }
            try {
                h hVarC = h.c((i32 - 17) / 4);
                int i33 = (hVarC.f21728a * 4) + 10;
                if (hVarC.f21729b.length > 0) {
                    float f25 = 1.0f - (3.0f / i33);
                    int i34 = (int) (((((f21 - f19) + f23) - f19) * f25) + f19);
                    int i35 = (int) (((((f20 - f18) + f22) - f18) * f25) + f18);
                    f10 = f18;
                    f11 = f20;
                    int i36 = 4;
                    while (true) {
                        if (i36 <= 16) {
                            try {
                                aVarA = j7Var.A(f24, i36, i34, i35);
                                break;
                            } catch (i unused) {
                                i36 <<= 1;
                            }
                        }
                    }
                    f12 = i32 - 3.5f;
                    if (aVarA != null) {
                        f13 = aVarA.f23873a;
                        f14 = aVarA.f23874b;
                        f15 = f12 - 3.0f;
                    } else {
                        f13 = (f21 - f19) + f23;
                        f14 = (f11 - f10) + f22;
                        f15 = f12;
                    }
                    od.b bVarP = z.p(bVarA, i32, i32, f.a(3.5f, 3.5f, f12, 3.5f, f15, f15, 3.5f, f12, cVar.f23873a, cVar.f23874b, cVar3.f23873a, cVar3.f23874b, f13, f14, cVar2.f23873a, cVar2.f23874b));
                    if (aVarA == null) {
                        i10 = 3;
                        oVarArr = new o[]{cVar2, cVar, cVar3};
                    } else {
                        i10 = 3;
                        oVarArr = new o[]{cVar2, cVar, cVar3, aVarA};
                    }
                    aVarC = cVar4.c(bVarP, map);
                    oVarArr2 = oVarArr;
                } else {
                    f10 = f18;
                    f11 = f20;
                }
                aVarA = null;
                f12 = i32 - 3.5f;
                if (aVarA != null) {
                    f13 = aVarA.f23873a;
                    f14 = aVarA.f23874b;
                    f15 = f12 - 3.0f;
                } else {
                    f13 = (f21 - f19) + f23;
                    f14 = (f11 - f10) + f22;
                    f15 = f12;
                }
                od.b bVarP2 = z.p(bVarA, i32, i32, f.a(3.5f, 3.5f, f12, 3.5f, f15, f15, 3.5f, f12, cVar.f23873a, cVar.f23874b, cVar3.f23873a, cVar3.f23874b, f13, f14, cVar2.f23873a, cVar2.f23874b));
                if (aVarA == null) {
                    i10 = 3;
                    oVarArr = new o[]{cVar2, cVar, cVar3};
                } else {
                    i10 = 3;
                    oVarArr = new o[]{cVar2, cVar, cVar3, aVarA};
                }
                aVarC = cVar4.c(bVarP2, map);
                oVarArr2 = oVarArr;
            } catch (IllegalArgumentException unused2) {
                throw e.a();
            }
        } else {
            od.b bVarA2 = bVar.a();
            int[] iArrF = bVarA2.f();
            int i37 = bVarA2.f28606a;
            int[] iArrD = bVarA2.d();
            if (iArrF == null || iArrD == null) {
                throw i.f23856c;
            }
            int i38 = bVarA2.f28607b;
            int i39 = iArrF[0];
            int i40 = iArrF[1];
            boolean z8 = true;
            int i41 = 0;
            while (i39 < i37 && i40 < i38) {
                if (z8 != bVarA2.c(i39, i40)) {
                    int i42 = i41 + 1;
                    if (i42 == 5) {
                        break;
                    }
                    z8 = !z8;
                    i41 = i42;
                }
                i39++;
                i40++;
            }
            if (i39 == i37 || i40 == i38) {
                throw i.f23856c;
            }
            int i43 = iArrF[0];
            float f26 = (i39 - i43) / 7.0f;
            int i44 = iArrF[1];
            int i45 = iArrD[1];
            int i46 = iArrD[0];
            if (i43 >= i46 || i44 >= i45) {
                throw i.f23856c;
            }
            int i47 = i45 - i44;
            if (i47 != i46 - i43 && (i46 = i43 + i47) >= i37) {
                throw i.f23856c;
            }
            int iRound = Math.round(((i46 - i43) + 1) / f26);
            int iRound2 = Math.round((i47 + 1) / f26);
            if (iRound <= 0 || iRound2 <= 0) {
                throw i.f23856c;
            }
            if (iRound2 != iRound) {
                throw i.f23856c;
            }
            int i48 = (int) (f26 / 2.0f);
            int i49 = i44 + i48;
            int i50 = i43 + i48;
            int i51 = (((int) ((iRound - 1) * f26)) + i50) - i46;
            if (i51 > 0) {
                if (i51 > i48) {
                    throw i.f23856c;
                }
                i50 -= i51;
            }
            int i52 = (((int) ((iRound2 - 1) * f26)) + i49) - i45;
            if (i52 > 0) {
                if (i52 > i48) {
                    throw i.f23856c;
                }
                i49 -= i52;
            }
            od.b bVar2 = new od.b(iRound, iRound2);
            for (int i53 = 0; i53 < iRound2; i53++) {
                int i54 = ((int) (i53 * f26)) + i49;
                for (int i55 = 0; i55 < iRound; i55++) {
                    if (bVarA2.c(((int) (i55 * f26)) + i50, i54)) {
                        bVar2.g(i55, i53);
                    }
                }
            }
            aVarC = cVar4.c(bVar2, map);
            oVarArr2 = f20878b;
            i10 = 3;
        }
        int i56 = aVarC.f2228b;
        if ((aVarC.C instanceof g) && oVarArr2.length >= i10) {
            o oVar = oVarArr2[0];
            oVarArr2[0] = oVarArr2[2];
            oVarArr2[2] = oVar;
        }
        m mVar = new m(aVarC.f2227a, (byte[]) aVarC.f2230d, oVarArr2, id.a.H);
        List list = (List) aVarC.f2231e;
        if (list != null) {
            mVar.b(n.f23868b, list);
        }
        String str = (String) aVarC.f2232f;
        if (str != null) {
            mVar.b(n.f23869c, str);
        }
        if (i56 >= 0 && (i12 = aVarC.f2229c) >= 0) {
            mVar.b(n.E, Integer.valueOf(i12));
            mVar.b(n.F, Integer.valueOf(i56));
        }
        return mVar;
    }

    @Override // id.k
    public final void reset() {
    }
}
