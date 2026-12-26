package be;

import cf.e1;
import com.unity3d.services.UnityAdsConstants;
import id.o;
import java.util.Arrays;
import q5.j;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f2300a = new j(6);

    public static c a(e eVar) {
        int[] iArr;
        int i4;
        o oVar;
        o oVar2;
        o oVar3;
        o oVar4;
        if (eVar == null) {
            return null;
        }
        boolean z2 = eVar.f2298e;
        c cVar = (c) eVar.f11258b;
        a[] aVarArr = (a[]) eVar.f11259c;
        a aVarC = eVar.C();
        int iMax = -1;
        if (aVarC == null) {
            iArr = null;
        } else {
            int i10 = aVarC.f2284f;
            int iQ = eVar.q((int) (z2 ? cVar.f2288c : cVar.f2290e).f23874b);
            int i11 = -1;
            int iMax2 = 1;
            int i12 = 0;
            for (int iQ2 = eVar.q((int) (z2 ? cVar.f2287b : cVar.f2289d).f23874b); iQ2 < iQ; iQ2++) {
                a aVar = aVarArr[iQ2];
                if (aVar != null) {
                    aVar.b();
                    int i13 = aVar.f2284f;
                    int i14 = i13 - i11;
                    if (i14 == 0) {
                        i12++;
                    } else if (i14 == 1) {
                        iMax2 = Math.max(iMax2, i12);
                        i11 = aVar.f2284f;
                        i12 = 1;
                    } else if (i13 >= i10) {
                        aVarArr[iQ2] = null;
                    } else {
                        i12 = 1;
                        i11 = i13;
                    }
                }
            }
            iArr = new int[i10];
            for (a aVar2 : aVarArr) {
                if (aVar2 != null && (i4 = aVar2.f2284f) < i10) {
                    iArr[i4] = iArr[i4] + 1;
                }
            }
        }
        if (iArr == null) {
            return null;
        }
        for (int i15 : iArr) {
            iMax = Math.max(iMax, i15);
        }
        int i16 = 0;
        for (int i17 : iArr) {
            i16 += iMax - i17;
            if (i17 > 0) {
                break;
            }
        }
        for (int i18 = 0; i16 > 0 && aVarArr[i18] == null; i18++) {
            i16--;
        }
        int i19 = 0;
        for (int length = iArr.length - 1; length >= 0; length--) {
            int i20 = iArr[length];
            i19 += iMax - i20;
            if (i20 > 0) {
                break;
            }
        }
        for (int length2 = aVarArr.length - 1; i19 > 0 && aVarArr[length2] == null; length2--) {
            i19--;
        }
        o oVar5 = cVar.f2287b;
        o oVar6 = cVar.f2288c;
        o oVar7 = cVar.f2289d;
        o oVar8 = cVar.f2290e;
        if (i16 > 0) {
            o oVar9 = z2 ? oVar5 : oVar7;
            int i21 = ((int) oVar9.f23874b) - i16;
            o oVar10 = new o(oVar9.f23873a, i21 >= 0 ? i21 : 0);
            if (z2) {
                oVar2 = oVar7;
                oVar = oVar10;
            } else {
                oVar = oVar5;
                oVar2 = oVar10;
            }
        } else {
            oVar = oVar5;
            oVar2 = oVar7;
        }
        if (i19 > 0) {
            o oVar11 = z2 ? oVar6 : oVar8;
            int i22 = ((int) oVar11.f23874b) + i19;
            int i23 = cVar.f2286a.f28607b;
            if (i22 >= i23) {
                i22 = i23 - 1;
            }
            o oVar12 = new o(oVar11.f23873a, i22);
            if (z2) {
                oVar3 = oVar12;
            } else {
                oVar3 = oVar6;
                oVar4 = oVar12;
            }
            return new c(cVar.f2286a, oVar, oVar3, oVar2, oVar4);
        }
        oVar3 = oVar6;
        oVar4 = oVar8;
        return new c(cVar.f2286a, oVar, oVar3, oVar2, oVar4);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:206:0x0407  */
    /* JADX WARN: Code duplicated, block: B:212:0x0425  */
    /* JADX WARN: Code duplicated, block: B:215:0x042d  */
    /* JADX WARN: Code duplicated, block: B:221:0x0440  */
    /* JADX WARN: Code duplicated, block: B:223:0x0449 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:224:0x044b  */
    /* JADX WARN: Code duplicated, block: B:225:0x044e  */
    /* JADX WARN: Code duplicated, block: B:227:0x0452 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:230:0x0457 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:235:0x0474  */
    /* JADX WARN: Code duplicated, block: B:238:0x047c  */
    /* JADX WARN: Code duplicated, block: B:261:0x04e5 A[LOOP:23: B:260:0x04e3->B:261:0x04e5, LOOP_END] */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1092)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:419)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:399)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:31)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:21)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    public static bb.a b(int[] r25, int[] r26, int r27) throws id.c, id.e {
        /*
            Method dump skipped, instruction units count: 1468
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: be.g.b(int[], int[], int):bb.a");
    }

    /* JADX WARN: Code duplicated, block: B:116:0x002d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:120:0x0032 A[EDGE_INSN: B:120:0x0032->B:19:0x0032 BREAK  A[LOOP:1: B:9:0x0018->B:18:0x0030], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:123:0x0060 A[EDGE_INSN: B:123:0x0060->B:34:0x0060 BREAK  A[LOOP:2: B:25:0x0045->B:126:0x0045], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:124:0x005b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:125:0x0054 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:13:0x001f  */
    /* JADX WARN: Code duplicated, block: B:15:0x0025  */
    /* JADX WARN: Code duplicated, block: B:18:0x0030 A[LOOP:1: B:9:0x0018->B:18:0x0030, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x004c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x004e  */
    public static a c(od.b bVar, int i4, int i10, boolean z2, int i11, int i12, int i13, int i14) {
        int i15;
        a aVar;
        a aVar2;
        int i16 = i4;
        int i17 = z2 ? -1 : 1;
        boolean z8 = z2;
        int i18 = i11;
        loop0: for (int i19 = 0; i19 < 2; i19++) {
            while (true) {
                if (!z8) {
                    if (i18 >= i10) {
                        break;
                    }
                    if (z8 == bVar.c(i18, i12)) {
                        break;
                        break;
                    }
                    if (Math.abs(i11 - i18) > 2) {
                        i18 = i11;
                        break loop0;
                    }
                    i18 += i17;
                } else {
                    if (i18 < i16) {
                        break;
                    }
                    if (z8 == bVar.c(i18, i12)) {
                        break;
                    }
                    if (Math.abs(i11 - i18) > 2) {
                        i18 = i11;
                        break loop0;
                    }
                    i18 += i17;
                }
            }
            i17 = -i17;
            z8 = !z8;
        }
        int[] iArr = new int[8];
        int i20 = z2 ? 1 : -1;
        boolean z10 = z2;
        int i21 = 0;
        int i22 = i18;
        while (true) {
            if (!z2) {
                if (i22 < i16) {
                    break;
                }
                if (i21 < 8) {
                    break;
                    break;
                }
                if (bVar.c(i22, i12) == z10) {
                    iArr[i21] = iArr[i21] + 1;
                    i22 += i20;
                } else {
                    i21++;
                    z10 = !z10;
                }
            } else {
                if (i22 >= i10) {
                    break;
                }
                if (i21 < 8) {
                    break;
                }
                if (bVar.c(i22, i12) == z10) {
                    iArr[i21] = iArr[i21] + 1;
                    i22 += i20;
                } else {
                    i21++;
                    z10 = !z10;
                }
            }
        }
        if (i21 != 8) {
            if (z2) {
                i16 = i10;
            }
            if (i22 != i16 || i21 != 7) {
                iArr = null;
            }
        }
        if (iArr != null) {
            int iJ = e1.J(iArr);
            if (z2) {
                i15 = i18 + iJ;
            } else {
                for (int i23 = 0; i23 < iArr.length / 2; i23++) {
                    int i24 = iArr[i23];
                    iArr[i23] = iArr[(iArr.length - 1) - i23];
                    iArr[(iArr.length - 1) - i23] = i24;
                }
                int i25 = i18;
                i18 -= iJ;
                i15 = i25;
            }
            if (i13 - 2 <= iJ && iJ <= i14 + 2) {
                float[][] fArr = f.f2299a;
                float fJ = e1.J(iArr);
                int[] iArr2 = new int[8];
                int i26 = 0;
                int i27 = 0;
                for (int i28 = 0; i28 < 17; i28++) {
                    float f10 = ((i28 * fJ) / 17.0f) + (fJ / 34.0f);
                    int i29 = iArr[i27] + i26;
                    if (i29 <= f10) {
                        i27++;
                        i26 = i29;
                    }
                    iArr2[i27] = iArr2[i27] + 1;
                }
                long j = 0;
                for (int i30 = 0; i30 < 8; i30++) {
                    for (int i31 = 0; i31 < iArr2[i30]; i31++) {
                        j = (j << 1) | ((long) (i30 % 2 == 0 ? 1 : 0));
                    }
                }
                int i32 = (int) j;
                int i33 = 262143;
                int[] iArr3 = ae.a.f401b;
                int iBinarySearch = Arrays.binarySearch(iArr3, i32 & 262143);
                int[] iArr4 = ae.a.f402c;
                if ((iBinarySearch < 0 ? -1 : (iArr4[iBinarySearch] - 1) % 929) == -1) {
                    i32 = -1;
                }
                if (i32 == -1) {
                    int iJ2 = e1.J(iArr);
                    float[] fArr2 = new float[8];
                    if (iJ2 > 1) {
                        for (int i34 = 0; i34 < 8; i34++) {
                            fArr2[i34] = iArr[i34] / iJ2;
                        }
                    }
                    float f11 = Float.MAX_VALUE;
                    i32 = -1;
                    int i35 = 0;
                    while (true) {
                        float[][] fArr3 = f.f2299a;
                        if (i35 >= fArr3.length) {
                            break;
                        }
                        float[] fArr4 = fArr3[i35];
                        float f12 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                        int i36 = i33;
                        for (int i37 = 0; i37 < 8; i37++) {
                            float f13 = fArr4[i37] - fArr2[i37];
                            f12 = (f13 * f13) + f12;
                            if (f12 >= f11) {
                                break;
                            }
                        }
                        if (f12 < f11) {
                            i32 = iArr3[i35];
                            f11 = f12;
                        }
                        i35++;
                        i33 = i36;
                    }
                }
                int iBinarySearch2 = Arrays.binarySearch(iArr3, i32 & i33);
                int i38 = iBinarySearch2 < 0 ? -1 : (iArr4[iBinarySearch2] - 1) % 929;
                if (i38 == -1) {
                    return null;
                }
                int[] iArr5 = new int[8];
                int i39 = 0;
                int i40 = 7;
                while (true) {
                    int i41 = i32 & 1;
                    if (i41 != i39) {
                        i40--;
                        if (i40 < 0) {
                            return new a(i18, i15, ((((iArr5[0] - iArr5[2]) + iArr5[4]) - iArr5[6]) + 9) % 9, i38, 1);
                        }
                        aVar2 = aVar;
                        i39 = i41;
                    } else {
                        aVar2 = aVar;
                    }
                    iArr5[i40] = iArr5[i40] + 1;
                    i32 >>= 1;
                    aVar = aVar2;
                    i38 = i38;
                }
            }
        }
        return null;
    }

    public static e d(od.b bVar, c cVar, o oVar, boolean z2, int i4, int i10) {
        e eVar = new e(cVar, z2);
        int i11 = 0;
        while (i11 < 2) {
            int i12 = i11 == 0 ? 1 : -1;
            int i13 = (int) oVar.f23873a;
            int i14 = (int) oVar.f23874b;
            while (i14 <= cVar.f2294i && i14 >= cVar.f2293h) {
                a aVarC = c(bVar, 0, bVar.f28606a, z2, i13, i14, i4, i10);
                if (aVarC != null) {
                    ((a[]) eVar.f11259c)[eVar.q(i14)] = aVarC;
                    i13 = z2 ? aVarC.f2280b : aVarC.f2281c;
                }
                i14 += i12;
                z2 = z2;
            }
            i11++;
        }
        return eVar;
    }
}
