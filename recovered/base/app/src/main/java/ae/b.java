package ae;

import be.g;
import com.google.android.gms.internal.ads.oa0;
import id.e;
import id.i;
import id.k;
import id.m;
import id.n;
import id.o;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Map;
import q5.j;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m[] f403a = new m[0];

    public static int b(o oVar, o oVar2) {
        if (oVar == null || oVar2 == null) {
            return 0;
        }
        return (int) Math.abs(oVar.f23873a - oVar2.f23873a);
    }

    public static int c(o oVar, o oVar2) {
        if (oVar == null || oVar2 == null) {
            return Integer.MAX_VALUE;
        }
        return (int) Math.abs(oVar.f23873a - oVar2.f23873a);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x025c  */
    /* JADX WARN: Code duplicated, block: B:105:0x026a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:106:0x026c  */
    /* JADX WARN: Code duplicated, block: B:107:0x026f  */
    /* JADX WARN: Code duplicated, block: B:108:0x0272  */
    /* JADX WARN: Code duplicated, block: B:125:0x02af A[EDGE_INSN: B:125:0x02af->B:127:0x02bc BREAK  A[LOOP:5: B:109:0x0276->B:123:0x02a8]] */
    /* JADX WARN: Code duplicated, block: B:126:0x02b6 A[EDGE_INSN: B:126:0x02b6->B:127:0x02bc BREAK  A[LOOP:5: B:109:0x0276->B:123:0x02a8]] */
    /* JADX WARN: Code duplicated, block: B:130:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:133:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:136:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:137:0x0308  */
    /* JADX WARN: Code duplicated, block: B:138:0x030b  */
    /* JADX WARN: Code duplicated, block: B:21:0x0135  */
    /* JADX WARN: Code duplicated, block: B:36:0x015e  */
    /* JADX WARN: Code duplicated, block: B:92:0x0240 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x0242  */
    /* JADX WARN: Code duplicated, block: B:94:0x0246  */
    /* JADX WARN: Code duplicated, block: B:95:0x024a  */
    /* JADX WARN: Code duplicated, block: B:97:0x0252 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:98:0x0254  */
    /* JADX WARN: Code duplicated, block: B:99:0x0258  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v48 */
    /* JADX WARN: Type inference failed for: r10v49 */
    /* JADX WARN: Type inference failed for: r10v51, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v47 */
    /* JADX WARN: Type inference failed for: r13v54 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v19 */
    @Override // id.k
    public final m a(id.b bVar, Map map) throws id.c, e, i {
        od.b bVar2;
        m mVar;
        int i4;
        int i10;
        int i11;
        int i12;
        be.c cVar;
        od.b bVar3;
        be.e eVar;
        be.a aVarC;
        u8.m mVar2;
        be.a aVarC2;
        int i13;
        oa0[] oa0VarArr;
        int i14;
        be.a[] aVarArr;
        od.b bVar4;
        od.b bVar5;
        int i15;
        be.a[] aVarArr2;
        int i16;
        int i17;
        int i18;
        bb.a aVarB;
        int i19;
        oa0 oa0Var;
        be.a aVar;
        int i20;
        int i21;
        int i22;
        ?? r10;
        be.c cVar2;
        oa0[] oa0VarArr2;
        int i23;
        int i24;
        oa0 eVar2;
        int i25;
        be.a aVar2;
        be.a aVarL;
        int i26;
        int i27;
        int i28;
        int i29;
        oa0[] oa0VarArr3;
        int i30;
        int i31;
        be.c cVar3;
        int i32;
        be.a aVarC3;
        ArrayList arrayList = new ArrayList();
        od.b bVarA = bVar.a();
        ArrayList arrayListA = de.a.a(bVarA);
        int i33 = 0;
        char c10 = 2;
        int i34 = 1;
        if (arrayListA.isEmpty()) {
            int i35 = bVarA.f28606a;
            int i36 = bVarA.f28607b;
            od.b bVar6 = new od.b(i35, i36, bVarA.f28608c, (int[]) bVarA.f28609d.clone());
            od.a aVar3 = new od.a(i35);
            od.a aVar4 = new od.a(i35);
            int i37 = (i36 + 1) / 2;
            for (int i38 = 0; i38 < i37; i38++) {
                aVar3 = bVar6.e(aVar3, i38);
                int i39 = (i36 - 1) - i38;
                aVar4 = bVar6.e(aVar4, i39);
                aVar3.j();
                aVar4.j();
                int[] iArr = aVar4.f28604a;
                int i40 = bVar6.f28608c;
                int[] iArr2 = bVar6.f28609d;
                System.arraycopy(iArr, 0, iArr2, i38 * i40, i40);
                System.arraycopy(aVar3.f28604a, 0, iArr2, i39 * i40, i40);
            }
            bVar2 = bVar6;
            arrayListA = de.a.a(bVar6);
        } else {
            bVar2 = bVarA;
        }
        int size = arrayListA.size();
        int i41 = 0;
        while (i41 < size) {
            Object obj = arrayListA.get(i41);
            int i42 = i41 + 1;
            o[] oVarArr = (o[]) obj;
            o oVar = oVarArr[4];
            o oVar2 = oVarArr[5];
            o oVar3 = oVarArr[6];
            o oVar4 = oVarArr[7];
            int i43 = i33;
            int iMin = Math.min(Math.min(c(oVarArr[i33], oVar), (c(oVarArr[6], oVarArr[c10]) * 17) / 18), Math.min(c(oVarArr[i34], oVarArr[5]), (c(oVarArr[7], oVarArr[3]) * 17) / 18));
            int i44 = i34;
            int iMax = Math.max(Math.max(b(oVarArr[i43], oVarArr[4]), (b(oVarArr[6], oVarArr[c10]) * 17) / 18), Math.max(b(oVarArr[i34], oVarArr[5]), (b(oVarArr[7], oVarArr[3]) * 17) / 18));
            j jVar = g.f2300a;
            od.b bVar7 = bVar2;
            be.c cVar4 = new be.c(bVar7, oVar, oVar2, oVar3, oVar4);
            int i45 = i44;
            be.e eVarD = null;
            be.e eVarD2 = null;
            while (true) {
                int i46 = cVar4.f2294i;
                i4 = cVar4.f2293h;
                if (oVar != null) {
                    i10 = iMin;
                    i11 = iMax;
                    i12 = i46;
                    od.b bVar8 = bVar7;
                    cVar = cVar4;
                    bVar3 = bVar8;
                    eVarD = g.d(bVar3, cVar, oVar, true, i10, i11);
                } else {
                    i10 = iMin;
                    i11 = iMax;
                    i12 = i46;
                    od.b bVar9 = bVar7;
                    cVar = cVar4;
                    bVar3 = bVar9;
                }
                o oVar5 = oVar;
                eVar = eVarD;
                if (oVar3 != null) {
                    eVarD2 = g.d(bVar3, cVar, oVar3, false, i10, i11);
                }
                if (eVar == null && eVarD2 == null) {
                    size = size;
                    mVar2 = null;
                } else {
                    if (eVar == null || (aVarC = eVar.C()) == null) {
                        if (eVarD2 == null) {
                            aVarC = null;
                        } else {
                            aVarC = eVarD2.C();
                        }
                    } else if (eVarD2 != null && (aVarC2 = eVarD2.C()) != null && aVarC.f2280b != aVarC2.f2280b && aVarC.f2281c != aVarC2.f2281c && aVarC.f2284f != aVarC2.f2284f) {
                        aVarC = null;
                    }
                    if (aVarC == null) {
                        size = size;
                        mVar2 = null;
                    } else {
                        be.c cVarA = g.a(eVar);
                        be.c cVarA2 = g.a(eVarD2);
                        if (cVarA == null) {
                            cVarA = cVarA2;
                        } else if (cVarA2 != null) {
                            cVarA = new be.c(cVarA.f2286a, cVarA.f2287b, cVarA.f2288c, cVarA2.f2289d, cVarA2.f2290e);
                        }
                        mVar2 = new u8.m(aVarC, cVarA);
                    }
                }
                if (mVar2 == null) {
                    throw i.f23856c;
                }
                i13 = mVar2.f33374b;
                oa0VarArr = (oa0[]) mVar2.f33376d;
                be.c cVar5 = (be.c) mVar2.f33377e;
                if (i45 == 0 || cVar5 == null || (cVar5.f2293h >= i4 && cVar5.f2294i <= i12)) {
                    break;
                }
                i45 = i43;
                bVar7 = bVar3;
                cVar4 = cVar5;
                iMin = i10;
                iMax = i11;
                oVar = oVar5;
                eVarD = eVar;
                size = size;
            }
            mVar2.f33377e = cVar;
            int i47 = i13 + 1;
            oa0VarArr[i43] = eVar;
            oa0VarArr[i47] = eVarD2;
            int iMax2 = i11;
            int i48 = i10;
            int i49 = i44;
            ?? r13 = eVar != null ? i44 : i43;
            while (i49 <= i47) {
                int i50 = r13 != 0 ? i49 : i47 - i49;
                if (oa0VarArr[i50] == null) {
                    if (i50 == 0 || i50 == i47) {
                        i24 = i50;
                        eVar2 = new be.e(cVar, i24 == 0 ? i44 : i43);
                    } else {
                        i24 = i50;
                        eVar2 = new oa0(cVar);
                    }
                    oa0VarArr[i24] = eVar2;
                    i20 = i4;
                    int i51 = i47;
                    r10 = r13;
                    int iMin2 = i48;
                    int i52 = -1;
                    int i53 = i20;
                    while (i53 <= i12) {
                        int i54 = r10 != 0 ? i44 : -1;
                        int i55 = i24 - i54;
                        if (i55 >= 0) {
                            i25 = i12;
                            if (i55 <= i13 + 1) {
                                oa0 oa0Var2 = oa0VarArr[i55];
                                aVar2 = ((be.a[]) oa0Var2.f11259c)[oa0Var2.q(i53)];
                            }
                            if (aVar2 != null) {
                                aVarL = oa0VarArr[i24].l(i53);
                                if (aVarL != null) {
                                    if (i55 >= 0 && i55 <= i13 + 1) {
                                        aVarL = oa0VarArr[i55].l(i53);
                                    }
                                    if (aVarL != null) {
                                        i26 = i43;
                                        i27 = i24;
                                        while (true) {
                                            i28 = i27 - i54;
                                            if (i28 >= 0 || i28 > i13 + 1) {
                                                if (r10 != 0) {
                                                    i29 = ((be.c) mVar2.f33377e).f2292g;
                                                    break;
                                                }
                                                i29 = ((be.c) mVar2.f33377e).f2291f;
                                                break;
                                            }
                                            be.a[] aVarArr3 = (be.a[]) oa0VarArr[i28].f11259c;
                                            int length = aVarArr3.length;
                                            int i56 = i26;
                                            int i57 = i43;
                                            while (i57 < length) {
                                                int i58 = length;
                                                be.a aVar5 = aVarArr3[i57];
                                                if (aVar5 != null) {
                                                    int i59 = aVar5.f2280b;
                                                    int i60 = aVar5.f2281c;
                                                    i29 = ((i60 - i59) * i54 * i56) + (r10 != 0 ? i60 : i59);
                                                    break;
                                                }
                                                i57++;
                                                length = i58;
                                            }
                                            i26 = i56 + 1;
                                            i27 = i28;
                                        }
                                    } else if (r10 != 0) {
                                        i29 = aVarL.f2281c;
                                    } else {
                                        i29 = aVarL.f2280b;
                                    }
                                } else if (r10 != 0) {
                                    i29 = aVarL.f2280b;
                                } else {
                                    i29 = aVarL.f2281c;
                                }
                            } else if (r10 != 0) {
                                i29 = aVar2.f2281c;
                            } else {
                                i29 = aVar2.f2280b;
                            }
                            if (i29 >= 0 || i29 > cVar.f2292g) {
                                if (i52 != -1) {
                                    i32 = i52;
                                } else {
                                    oa0VarArr3 = oa0VarArr;
                                    i30 = i49;
                                    i31 = i51;
                                    bVar3 = bVar3;
                                    cVar3 = cVar;
                                }
                                i52 = i52;
                                i53++;
                                oa0VarArr = oa0VarArr3;
                                cVar = cVar3;
                                i49 = i30;
                                i51 = i31;
                                i12 = i25;
                            } else {
                                i32 = i29;
                            }
                            i30 = i49;
                            i31 = i51;
                            oa0VarArr3 = oa0VarArr;
                            cVar3 = cVar;
                            bVar3 = bVar3;
                            aVarC3 = g.c(bVar3, cVar.f2291f, cVar.f2292g, r10, i32, i53, iMin2, iMax2);
                            if (aVarC3 != null) {
                                int i61 = aVarC3.f2280b;
                                int i62 = aVarC3.f2281c;
                                ((be.a[]) eVar2.f11259c)[eVar2.q(i53)] = aVarC3;
                                iMin2 = Math.min(iMin2, i62 - i61);
                                iMax2 = Math.max(iMax2, i62 - i61);
                                i52 = i32;
                            } else {
                                i52 = i52;
                            }
                            i53++;
                            oa0VarArr = oa0VarArr3;
                            cVar = cVar3;
                            i49 = i30;
                            i51 = i31;
                            i12 = i25;
                        } else {
                            i25 = i12;
                        }
                        aVar2 = null;
                        if (aVar2 != null) {
                            aVarL = oa0VarArr[i24].l(i53);
                            if (aVarL != null) {
                                if (i55 >= 0) {
                                    aVarL = oa0VarArr[i55].l(i53);
                                }
                                if (aVarL != null) {
                                    i26 = i43;
                                    i27 = i24;
                                    while (true) {
                                        i28 = i27 - i54;
                                        if (i28 >= 0) {
                                        }
                                        if (r10 != 0) {
                                            i29 = ((be.c) mVar2.f33377e).f2292g;
                                            break;
                                        }
                                        i29 = ((be.c) mVar2.f33377e).f2291f;
                                        break;
                                        i26 = i56 + 1;
                                        i27 = i28;
                                    }
                                } else if (r10 != 0) {
                                    i29 = aVarL.f2281c;
                                } else {
                                    i29 = aVarL.f2280b;
                                }
                            } else if (r10 != 0) {
                                i29 = aVarL.f2280b;
                            } else {
                                i29 = aVarL.f2281c;
                            }
                        } else if (r10 != 0) {
                            i29 = aVar2.f2281c;
                        } else {
                            i29 = aVar2.f2280b;
                        }
                        if (i29 >= 0) {
                            if (i52 != -1) {
                                i32 = i52;
                                i30 = i49;
                                i31 = i51;
                                oa0VarArr3 = oa0VarArr;
                                cVar3 = cVar;
                                bVar3 = bVar3;
                                aVarC3 = g.c(bVar3, cVar.f2291f, cVar.f2292g, r10, i32, i53, iMin2, iMax2);
                                if (aVarC3 != null) {
                                    int i63 = aVarC3.f2280b;
                                    int i64 = aVarC3.f2281c;
                                    ((be.a[]) eVar2.f11259c)[eVar2.q(i53)] = aVarC3;
                                    iMin2 = Math.min(iMin2, i64 - i63);
                                    iMax2 = Math.max(iMax2, i64 - i63);
                                    i52 = i32;
                                }
                                i53++;
                                oa0VarArr = oa0VarArr3;
                                cVar = cVar3;
                                i49 = i30;
                                i51 = i31;
                                i12 = i25;
                            } else {
                                oa0VarArr3 = oa0VarArr;
                                i30 = i49;
                                i31 = i51;
                                bVar3 = bVar3;
                                cVar3 = cVar;
                            }
                        } else if (i52 != -1) {
                            i32 = i52;
                            i30 = i49;
                            i31 = i51;
                            oa0VarArr3 = oa0VarArr;
                            cVar3 = cVar;
                            bVar3 = bVar3;
                            aVarC3 = g.c(bVar3, cVar.f2291f, cVar.f2292g, r10, i32, i53, iMin2, iMax2);
                            if (aVarC3 != null) {
                                int i65 = aVarC3.f2280b;
                                int i66 = aVarC3.f2281c;
                                ((be.a[]) eVar2.f11259c)[eVar2.q(i53)] = aVarC3;
                                iMin2 = Math.min(iMin2, i66 - i65);
                                iMax2 = Math.max(iMax2, i66 - i65);
                                i52 = i32;
                            }
                            i53++;
                            oa0VarArr = oa0VarArr3;
                            cVar = cVar3;
                            i49 = i30;
                            i51 = i31;
                            i12 = i25;
                        } else {
                            oa0VarArr3 = oa0VarArr;
                            i30 = i49;
                            i31 = i51;
                            bVar3 = bVar3;
                            cVar3 = cVar;
                        }
                        i52 = i52;
                        i53++;
                        oa0VarArr = oa0VarArr3;
                        cVar = cVar3;
                        i49 = i30;
                        i51 = i31;
                        i12 = i25;
                    }
                    i21 = i12;
                    i22 = i51;
                    i48 = iMin2;
                    oa0VarArr2 = oa0VarArr;
                    i23 = i49;
                    cVar2 = cVar;
                } else {
                    i42 = i42;
                    i20 = i4;
                    i21 = i12;
                    i22 = i47;
                    r10 = r13;
                    cVar2 = cVar;
                    oa0VarArr2 = oa0VarArr;
                    i23 = i49;
                }
                i49 = i23 + 1;
                oa0VarArr = oa0VarArr2;
                r13 = r10;
                arrayListA = arrayListA;
                i42 = i42;
                cVar = cVar2;
                i4 = i20;
                i47 = i22;
                i12 = i21;
            }
            ArrayList arrayList2 = arrayListA;
            int i67 = i42;
            oa0[] oa0VarArr4 = oa0VarArr;
            int i68 = i47;
            byte[] bArr = null;
            be.a aVar6 = (be.a) mVar2.f33375c;
            int i69 = aVar6.f2284f;
            int[] iArr3 = new int[2];
            iArr3[i44] = i13 + 2;
            iArr3[i43] = i69;
            be.b[][] bVarArr = (be.b[][]) Array.newInstance((Class<?>) be.b.class, iArr3);
            for (int i70 = i43; i70 < bVarArr.length; i70++) {
                int i71 = i43;
                while (true) {
                    be.b[] bVarArr2 = bVarArr[i70];
                    if (i71 < bVarArr2.length) {
                        bVarArr2[i71] = new be.b();
                        i71++;
                    }
                }
            }
            mVar2.b(oa0VarArr4[i43]);
            mVar2.b(oa0VarArr4[i68]);
            int i72 = 928;
            while (true) {
                oa0 oa0Var3 = oa0VarArr4[i43];
                if (oa0Var3 != null && (oa0Var = oa0VarArr4[i68]) != null) {
                    be.a[] aVarArr4 = (be.a[]) oa0Var3.f11259c;
                    be.a[] aVarArr5 = (be.a[]) oa0Var.f11259c;
                    for (int i73 = i43; i73 < aVarArr4.length; i73++) {
                        be.a aVar7 = aVarArr4[i73];
                        if (aVar7 != null && (aVar = aVarArr5[i73]) != null && aVar7.f2284f == aVar.f2284f) {
                            for (int i74 = i44; i74 <= i13; i74++) {
                                be.a aVar8 = ((be.a[]) oa0VarArr4[i74].f11259c)[i73];
                                if (aVar8 != null) {
                                    int i75 = aVarArr4[i73].f2284f;
                                    aVar8.f2284f = i75;
                                    if (!aVar8.a(i75)) {
                                        ((be.a[]) oa0VarArr4[i74].f11259c)[i73] = null;
                                    }
                                }
                            }
                        }
                    }
                }
                oa0 oa0Var4 = oa0VarArr4[i43];
                if (oa0Var4 == null) {
                    i14 = i43;
                } else {
                    be.a[] aVarArr6 = (be.a[]) oa0Var4.f11259c;
                    int i76 = i43;
                    i14 = i76;
                    while (i76 < aVarArr6.length) {
                        be.a aVar9 = aVarArr6[i76];
                        if (aVar9 != null) {
                            int i77 = aVar9.f2284f;
                            int i78 = i43;
                            int i79 = i14;
                            int i80 = i44;
                            while (true) {
                                aVarArr = aVarArr6;
                                if (i80 >= i68 || i78 >= 2) {
                                    break;
                                }
                                be.a aVar10 = ((be.a[]) oa0VarArr4[i80].f11259c)[i76];
                                od.b bVar10 = bVar3;
                                if (aVar10 != null) {
                                    if (!aVar10.a(aVar10.f2284f)) {
                                        if (aVar10.a(i77)) {
                                            aVar10.f2284f = i77;
                                            i78 = i43;
                                        } else {
                                            i78++;
                                        }
                                    }
                                    if (!aVar10.a(aVar10.f2284f)) {
                                        i79++;
                                    }
                                }
                                i80++;
                                aVarArr6 = aVarArr;
                                bVar3 = bVar10;
                            }
                            bVar4 = bVar3;
                            i14 = i79;
                        } else {
                            aVarArr = aVarArr6;
                            bVar4 = bVar3;
                        }
                        i76++;
                        aVarArr6 = aVarArr;
                        bVar3 = bVar4;
                    }
                }
                bVar5 = bVar3;
                oa0 oa0Var5 = oa0VarArr4[i68];
                if (oa0Var5 == null) {
                    i15 = i43;
                } else {
                    be.a[] aVarArr7 = (be.a[]) oa0Var5.f11259c;
                    int i81 = i43;
                    i15 = i81;
                    while (i81 < aVarArr7.length) {
                        be.a aVar11 = aVarArr7[i81];
                        if (aVar11 != null) {
                            int i82 = aVar11.f2284f;
                            int i83 = i43;
                            int i84 = i15;
                            int i85 = i68;
                            while (true) {
                                aVarArr2 = aVarArr7;
                                if (i85 <= 0 || i83 >= 2) {
                                    break;
                                }
                                be.a aVar12 = ((be.a[]) oa0VarArr4[i85].f11259c)[i81];
                                int i86 = i81;
                                if (aVar12 != null) {
                                    if (!aVar12.a(aVar12.f2284f)) {
                                        if (aVar12.a(i82)) {
                                            aVar12.f2284f = i82;
                                            i83 = i43;
                                        } else {
                                            i83++;
                                        }
                                    }
                                    if (!aVar12.a(aVar12.f2284f)) {
                                        i84++;
                                    }
                                }
                                i85--;
                                aVarArr7 = aVarArr2;
                                i81 = i86;
                            }
                            i16 = i81;
                            i15 = i84;
                        } else {
                            aVarArr2 = aVarArr7;
                            i16 = i81;
                        }
                        i81 = i16 + 1;
                        aVarArr7 = aVarArr2;
                    }
                }
                int i87 = i14 + i15;
                if (i87 == 0) {
                    i87 = i43;
                } else {
                    int i88 = i44;
                    while (i88 < i68) {
                        be.a[] aVarArr8 = (be.a[]) oa0VarArr4[i88].f11259c;
                        int i89 = i43;
                        while (i89 < aVarArr8.length) {
                            be.a aVar13 = aVarArr8[i89];
                            if (aVar13 == null || aVar13.a(aVar13.f2284f)) {
                                i17 = i88;
                                i18 = i68;
                            } else {
                                be.a aVar14 = aVarArr8[i89];
                                be.a[] aVarArr9 = (be.a[]) oa0VarArr4[i88 - 1].f11259c;
                                oa0 oa0Var6 = oa0VarArr4[i88 + 1];
                                be.a[] aVarArr10 = oa0Var6 != null ? (be.a[]) oa0Var6.f11259c : aVarArr9;
                                i17 = i88;
                                i18 = i68;
                                be.a[] aVarArr11 = new be.a[14];
                                aVarArr11[2] = aVarArr9[i89];
                                aVarArr11[3] = aVarArr10[i89];
                                if (i89 > 0) {
                                    int i90 = i89 - 1;
                                    aVarArr11[i43] = aVarArr8[i90];
                                    aVarArr11[4] = aVarArr9[i90];
                                    aVarArr11[5] = aVarArr10[i90];
                                }
                                if (i89 > i44) {
                                    int i91 = i89 - 2;
                                    aVarArr11[8] = aVarArr8[i91];
                                    aVarArr11[10] = aVarArr9[i91];
                                    aVarArr11[11] = aVarArr10[i91];
                                }
                                if (i89 < aVarArr8.length - 1) {
                                    int i92 = i89 + 1;
                                    aVarArr11[1] = aVarArr8[i92];
                                    aVarArr11[6] = aVarArr9[i92];
                                    aVarArr11[7] = aVarArr10[i92];
                                }
                                if (i89 < aVarArr8.length - 2) {
                                    int i93 = i89 + 2;
                                    aVarArr11[9] = aVarArr8[i93];
                                    aVarArr11[12] = aVarArr9[i93];
                                    aVarArr11[13] = aVarArr10[i93];
                                }
                                for (int i94 = i43; i94 < 14; i94++) {
                                    be.a aVar15 = aVarArr11[i94];
                                    if (aVar15 != null && aVar15.a(aVar15.f2284f)) {
                                        if (aVar15.f2282d == aVar14.f2282d) {
                                            aVar14.f2284f = aVar15.f2284f;
                                            break;
                                        }
                                    }
                                }
                            }
                            i89++;
                            i88 = i17;
                            i68 = i18;
                            i44 = 1;
                        }
                        i88++;
                        i44 = 1;
                    }
                }
                int i95 = i68;
                if (i87 <= 0 || i87 >= i72) {
                    break;
                }
                i72 = i87;
                bVar3 = bVar5;
                i68 = i95;
                i44 = 1;
            }
            int length2 = oa0VarArr4.length;
            int i96 = i43;
            int i97 = i96;
            while (i96 < length2) {
                oa0 oa0Var7 = oa0VarArr4[i96];
                if (oa0Var7 != null) {
                    be.a[] aVarArr12 = (be.a[]) oa0Var7.f11259c;
                    int length3 = aVarArr12.length;
                    for (int i98 = i43; i98 < length3; i98++) {
                        be.a aVar16 = aVarArr12[i98];
                        if (aVar16 != null && (i19 = aVar16.f2284f) >= 0 && i19 < bVarArr.length) {
                            bVarArr[i19][i97].b(aVar16.f2283e);
                        }
                    }
                }
                i97++;
                i96++;
            }
            be.b bVar11 = bVarArr[i43][1];
            int[] iArrA = bVar11.a();
            int i99 = aVar6.f2281c;
            int i100 = i13 * i69;
            int i101 = i100 - (2 << i99);
            if (iArrA.length == 0) {
                if (i101 <= 0 || i101 > 928) {
                    throw i.f23856c;
                }
                bVar11.b(i101);
            } else if (iArrA[i43] != i101 && i101 > 0 && i101 <= 928) {
                bVar11.b(i101);
            }
            ArrayList arrayList3 = new ArrayList();
            int[] iArr4 = new int[i100];
            ArrayList arrayList4 = new ArrayList();
            ArrayList arrayList5 = new ArrayList();
            for (int i102 = i43; i102 < i69; i102++) {
                int i103 = i43;
                while (i103 < i13) {
                    int i104 = i103 + 1;
                    int[] iArrA2 = bVarArr[i102][i104].a();
                    int i105 = (i102 * i13) + i103;
                    if (iArrA2.length == 0) {
                        arrayList3.add(Integer.valueOf(i105));
                    } else if (iArrA2.length == 1) {
                        iArr4[i105] = iArrA2[i43];
                    } else {
                        arrayList5.add(Integer.valueOf(i105));
                        arrayList4.add(iArrA2);
                    }
                    i103 = i104;
                }
            }
            int size2 = arrayList4.size();
            int[][] iArr5 = new int[size2][];
            for (int i106 = i43; i106 < size2; i106++) {
                iArr5[i106] = (int[]) arrayList4.get(i106);
            }
            int[] iArrA3 = a.a(arrayList3);
            int[] iArrA4 = a.a(arrayList5);
            int length4 = iArrA4.length;
            int[] iArr6 = new int[length4];
            int i107 = 100;
            while (true) {
                int i108 = i107 - 1;
                if (i107 <= 0) {
                    throw id.c.a();
                }
                for (int i109 = i43; i109 < length4; i109++) {
                    iArr4[iArrA4[i109]] = iArr5[i109][iArr6[i109]];
                }
                try {
                    aVarB = g.b(iArr4, iArrA3, i99);
                } catch (id.c unused) {
                    byte[] bArr2 = bArr;
                    if (length4 == 0) {
                        throw id.c.a();
                    }
                    for (int i110 = i43; i110 < length4; i110++) {
                        int i111 = iArr6[i110];
                        if (i111 < iArr5[i110].length - 1) {
                            iArr6[i110] = i111 + 1;
                            break;
                        }
                        iArr6[i110] = i43;
                        if (i110 == length4 - 1) {
                            throw id.c.a();
                        }
                    }
                    bArr = bArr2;
                    i107 = i108;
                }
            }
            m mVar3 = new m(aVarB.f2227a, bArr, oVarArr, id.a.G);
            mVar3.b(n.f23869c, (String) aVarB.f2232f);
            c cVar6 = (c) aVarB.C;
            if (cVar6 != null) {
                mVar3.b(n.D, cVar6);
            }
            arrayList.add(mVar3);
            i33 = i43;
            arrayListA = arrayList2;
            i41 = i67;
            bVar2 = bVar5;
            c10 = 2;
            size = size;
            i34 = 1;
        }
        int i112 = i33;
        m[] mVarArr = (m[]) arrayList.toArray(f403a);
        if (mVarArr.length == 0 || (mVar = mVarArr[i112]) == null) {
            throw i.f23856c;
        }
        return mVar;
    }

    @Override // id.k
    public final void reset() {
    }
}
