package ij;

import bb.m;
import cj.g;
import cj.j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import nj.h;
import nj.i;
import nj.k;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f23882b;

    public /* synthetic */ a(e eVar, int i4) {
        this.f23881a = i4;
        this.f23882b = eVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r11v4, types: [java.lang.Object, java.util.HashMap, java.util.Map] */
    /* JADX WARN: Type inference failed for: r18v0, types: [bj.a, java.lang.String] */
    /* JADX WARN: Type inference failed for: r18v1, types: [bj.a, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v68 */
    /* JADX WARN: Type inference failed for: r2v69 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v34 */
    /* JADX WARN: Type inference failed for: r3v35 */
    /* JADX WARN: Type inference failed for: r3v36 */
    /* JADX WARN: Type inference failed for: r3v37 */
    /* JADX WARN: Type inference failed for: r3v38 */
    /* JADX WARN: Type inference failed for: r3v39 */
    /* JADX WARN: Type inference failed for: r3v40 */
    /* JADX WARN: Type inference failed for: r3v41 */
    /* JADX WARN: Type inference failed for: r3v42 */
    /* JADX WARN: Type inference failed for: r3v43 */
    /* JADX WARN: Type inference failed for: r3v44 */
    /* JADX WARN: Type inference failed for: r3v45 */
    /* JADX WARN: Type inference failed for: r3v46 */
    /* JADX WARN: Type inference failed for: r3v47 */
    /* JADX WARN: Type inference failed for: r3v48 */
    /* JADX WARN: Type inference failed for: r3v49 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [ij.f] */
    @Override // ij.f
    public final cj.e a() {
        ?? r7;
        int i4 = this.f23881a;
        int i10 = 13;
        int i11 = 8;
        int i12 = 7;
        int i13 = 3;
        int i14 = 4;
        int i15 = 17;
        e eVar = this.f23882b;
        int i16 = 1;
        ?? r10 = 1;
        ?? r11 = 1;
        ?? r12 = 1;
        ?? r13 = 1;
        ?? r14 = 1;
        ?? r15 = 1;
        ?? r16 = 1;
        ?? r17 = 1;
        ?? r18 = 1;
        ?? r19 = 1;
        switch (i4) {
            case 0:
                eVar.f23896d.i(eVar.f23893a.k().f28500a);
                return new a(eVar, r10 == true ? 1 : 0).a();
            case 1:
                mj.b bVar = eVar.f23893a;
                oj.a aVar = eVar.f23896d;
                oj.a aVar2 = eVar.f23895c;
                mj.b bVar2 = eVar.f23893a;
                if (bVar.c(22)) {
                    eVar.f23897e = new a(eVar, r11 == true ? 1 : 0);
                    return e.b(eVar, (nj.e) bVar2.k());
                }
                if (bVar2.c(15)) {
                    k kVarK = bVar2.k();
                    if (bVar2.d(15, 20, 3)) {
                        eVar.f23897e = new a(eVar, 2);
                        return e.a(eVar, kVarK.f28501b);
                    }
                    aVar2.i(new a(eVar, 2));
                    return eVar.e(true, true);
                }
                if (bVar2.c(3)) {
                    k kVarK2 = bVar2.k();
                    g gVar = new g(kVarK2.f28500a, kVarK2.f28501b, 0);
                    eVar.f23897e = (f) aVar2.h();
                    aVar.h();
                    return gVar;
                }
                k kVarM = bVar2.m();
                throw new aj.d("while parsing a block mapping", (bj.a) aVar.h(), "expected <block end>, but found '" + l.c.z(kVarM.a()) + "'", kVarM.f28500a, null);
            case 2:
                mj.b bVar3 = eVar.f23893a;
                oj.a aVar3 = eVar.f23895c;
                mj.b bVar4 = eVar.f23893a;
                if (!bVar3.c(20)) {
                    if (bVar4.c(16)) {
                        aVar3.i(new a(eVar, r13 == true ? 1 : 0));
                        return eVar.e(true, true);
                    }
                    eVar.f23897e = new a(eVar, r12 == true ? 1 : 0);
                    return e.a(eVar, bVar4.m().f28500a);
                }
                k kVarK3 = bVar4.k();
                if (bVar4.c(22)) {
                    b bVar5 = new b(eVar);
                    eVar.f23897e = bVar5;
                    return bVar5.a();
                }
                if (bVar4.d(15, 20, 3)) {
                    eVar.f23897e = new a(eVar, r14 == true ? 1 : 0);
                    return e.a(eVar, kVarK3.f28501b);
                }
                aVar3.i(new a(eVar, r15 == true ? 1 : 0));
                return eVar.e(true, true);
            case 3:
                HashMap map = e.f23892g;
                return eVar.e(true, false);
            case 4:
                mj.b bVar6 = eVar.f23893a;
                oj.a aVar4 = eVar.f23896d;
                oj.a aVar5 = eVar.f23895c;
                mj.b bVar7 = eVar.f23893a;
                if (bVar6.c(22)) {
                    eVar.f23897e = new a(eVar, i14);
                    return e.b(eVar, (nj.e) bVar7.k());
                }
                if (bVar7.c(4)) {
                    nj.d dVar = (nj.d) bVar7.k();
                    if (bVar7.c(22)) {
                        eVar.f23897e = new c(eVar, dVar, 0);
                        return e.b(eVar, (nj.e) bVar7.k());
                    }
                    if (bVar7.d(4, 3)) {
                        eVar.f23897e = new a(eVar, i14);
                        return e.a(eVar, dVar.f28501b);
                    }
                    aVar5.i(new a(eVar, i14));
                    HashMap map2 = e.f23892g;
                    return eVar.e(true, false);
                }
                if (bVar7.c(3)) {
                    k kVarK4 = bVar7.k();
                    g gVar2 = new g(kVarK4.f28500a, kVarK4.f28501b, 1);
                    eVar.f23897e = (f) aVar5.h();
                    aVar4.h();
                    return gVar2;
                }
                k kVarM2 = bVar7.m();
                throw new aj.d("while parsing a block collection", (bj.a) aVar4.h(), "expected <block end>, but found '" + l.c.z(kVarM2.a()) + "'", kVarM2.f28500a, null);
            case 5:
                eVar.f23896d.i(eVar.f23893a.k().f28500a);
                return new a(eVar, i14).a();
            case 6:
                mj.b bVar8 = eVar.f23893a;
                if (bVar8.c(22)) {
                    eVar.f23897e = new a(eVar, 6);
                    return e.b(eVar, (nj.e) bVar8.k());
                }
                if (!bVar8.d(7, 9, 8, 17)) {
                    HashMap map3 = e.f23892g;
                    return eVar.e(true, false);
                }
                j jVarA = e.a(eVar, bVar8.m().f28500a);
                eVar.f23897e = (f) eVar.f23895c.h();
                return jVarA;
            case 7:
                mj.b bVar9 = eVar.f23893a;
                bj.a aVar6 = bVar9.m().f28500a;
                cj.d dVar2 = new cj.d(aVar6, bVar9.c(8) ? bVar9.k().f28501b : aVar6, 0);
                eVar.f23897e = new a(eVar, i11);
                return dVar2;
            case 8:
                oj.a aVar7 = eVar.f23896d;
                oj.a aVar8 = eVar.f23895c;
                mj.b bVar10 = eVar.f23893a;
                while (bVar10.c(8)) {
                    bVar10.k();
                }
                ?? r110 = 0;
                ?? r111 = 0;
                if (bVar10.c(17)) {
                    r7 = 0;
                } else {
                    bVar10.f28250a.f25128h = 0;
                    bj.a aVar9 = bVar10.m().f28500a;
                    ?? map4 = new HashMap((HashMap) eVar.f23898f.f16407c);
                    HashMap map5 = e.f23892g;
                    Iterator it = map5.keySet().iterator();
                    while (it.hasNext()) {
                        map4.remove((String) it.next());
                    }
                    eVar.f23898f = new com.google.android.gms.internal.p000firebaseauthapi.f(i15, (Object) (r111 == true ? 1 : 0), (Object) map4);
                    while (bVar10.c(i12)) {
                        nj.f fVar = (nj.f) bVar10.k();
                        String str = fVar.f28494c;
                        ?? r112 = r110;
                        List list = fVar.f28495d;
                        bj.a aVar10 = fVar.f28500a;
                        if (str.equals("YAML")) {
                            if (((xi.c) eVar.f23898f.f16406b) != null) {
                                throw new aj.d(r112, r112, "found duplicate YAML directive", aVar10, null);
                            }
                            if (((Integer) list.get(0)).intValue() != 1) {
                                throw new aj.d(r112, r112, "found incompatible YAML document (version 1.* is required)", aVar10, null);
                            }
                            if (((Integer) list.get(1)).intValue() == 0) {
                                eVar.f23898f = new com.google.android.gms.internal.p000firebaseauthapi.f(i15, xi.c.V1_0, (Object) map4);
                            } else {
                                eVar.f23898f = new com.google.android.gms.internal.p000firebaseauthapi.f(i15, xi.c.V1_1, (Object) map4);
                            }
                        } else if (fVar.f28494c.equals("TAG")) {
                            String str2 = (String) list.get(0);
                            String str3 = (String) list.get(1);
                            if (map4.containsKey(str2)) {
                                throw new aj.d(r112, r112, l.c.h("duplicate tag handle ", str2), aVar10, null);
                            }
                            map4.put(str2, str3);
                        } else {
                            continue;
                        }
                        r110 = r112;
                        i12 = 7;
                    }
                    ?? r113 = r110;
                    new HashMap();
                    if (!map4.isEmpty()) {
                        new HashMap((Map) map4);
                    }
                    for (String str4 : map5.keySet()) {
                        if (!map4.containsKey(str4)) {
                            map4.put(str4, (String) map5.get(str4));
                        }
                    }
                    Object obj = eVar.f23898f.f16406b;
                    while (bVar10.c(22)) {
                        bVar10.k();
                    }
                    if (!bVar10.c(17)) {
                        if (bVar10.c(9)) {
                            cj.d dVar3 = new cj.d(aVar9, bVar10.k().f28501b, 1);
                            aVar8.i(new a(eVar, 7));
                            eVar.f23897e = new a(eVar, 6);
                            return dVar3;
                        }
                        throw new aj.d(r113, r113, "expected '<document start>', but found '" + l.c.z(bVar10.m().a()) + "'", bVar10.m().f28500a, null);
                    }
                    r7 = r113;
                }
                h hVar = (h) bVar10.k();
                cj.d dVar4 = new cj.d(hVar.f28500a, hVar.f28501b, 2);
                if (!((ArrayList) aVar8.f28842b).isEmpty()) {
                    throw new m("Unexpected end of stream. States left: " + aVar8, 1);
                }
                if (((ArrayList) aVar7.f28842b).isEmpty()) {
                    eVar.f23897e = r7;
                    return dVar4;
                }
                throw new m("Unexpected end of stream. Marks left: " + aVar7, 1);
            case 9:
                mj.b bVar11 = eVar.f23893a;
                cj.c cVarB = e.b(eVar, (nj.e) bVar11.k());
                if (!bVar11.c(22)) {
                    eVar.f23897e = (f) eVar.f23895c.h();
                }
                return cVarB;
            case 10:
                eVar.f23897e = new d(eVar, false, 0 == true ? 1 : 0);
                return e.a(eVar, eVar.f23893a.m().f28500a);
            case 11:
                eVar.f23896d.i(eVar.f23893a.k().f28500a);
                return new d(eVar, r16 == true ? 1 : 0, 0).a();
            case 12:
                mj.b bVar12 = eVar.f23893a;
                if (!bVar12.c(20)) {
                    eVar.f23897e = new d(eVar, false, 0 == true ? 1 : 0);
                    return e.a(eVar, bVar12.m().f28500a);
                }
                k kVarK5 = bVar12.k();
                if (bVar12.d(10, 11)) {
                    eVar.f23897e = new d(eVar, false, 0 == true ? 1 : 0);
                    return e.a(eVar, kVarK5.f28501b);
                }
                eVar.f23895c.i(new d(eVar, false, 0 == true ? 1 : 0));
                return eVar.e(false, false);
            case 13:
                eVar.f23897e = new d(eVar, false, r17 == true ? 1 : 0);
                k kVarM3 = eVar.f23893a.m();
                return new g(kVarM3.f28500a, kVarM3.f28501b, 0);
            case 14:
                mj.b bVar13 = eVar.f23893a;
                k kVarK6 = bVar13.k();
                if (bVar13.d(20, 10, 13)) {
                    eVar.f23897e = new a(eVar, 15);
                    return e.a(eVar, kVarK6.f28501b);
                }
                eVar.f23895c.i(new a(eVar, 15));
                return eVar.e(false, false);
            case 15:
                mj.b bVar14 = eVar.f23893a;
                if (!bVar14.c(20)) {
                    eVar.f23897e = new a(eVar, i10);
                    return e.a(eVar, bVar14.m().f28500a);
                }
                k kVarK7 = bVar14.k();
                if (bVar14.d(10, 13)) {
                    eVar.f23897e = new a(eVar, i10);
                    return e.a(eVar, kVarK7.f28501b);
                }
                eVar.f23895c.i(new a(eVar, i10));
                return eVar.e(false, false);
            case 16:
                eVar.f23896d.i(eVar.f23893a.k().f28500a);
                return new d(eVar, r19 == true ? 1 : 0, r18 == true ? 1 : 0).a();
            case 17:
                mj.b bVar15 = eVar.f23893a;
                if (bVar15.c(22)) {
                    eVar.f23897e = new a(eVar, i15);
                    return e.b(eVar, (nj.e) bVar15.k());
                }
                if (bVar15.d(7, 9, 17)) {
                    return new a(eVar, i11).a();
                }
                bj.a aVar11 = bVar15.m().f28500a;
                cj.d dVar5 = new cj.d(aVar11, aVar11, 1);
                eVar.f23895c.i(new a(eVar, i12));
                eVar.f23897e = new a(eVar, i13);
                return dVar5;
            case 18:
                mj.b bVar16 = eVar.f23893a;
                mj.b bVar17 = eVar.f23893a;
                if (bVar16.c(22)) {
                    eVar.f23897e = new a(eVar, 18);
                    return e.b(eVar, (nj.e) bVar17.k());
                }
                if (bVar17.c(4)) {
                    return new c(eVar, (nj.d) bVar17.k(), i16).a();
                }
                k kVarM4 = bVar17.m();
                g gVar3 = new g(kVarM4.f28500a, kVarM4.f28501b, 1);
                eVar.f23897e = (f) eVar.f23895c.h();
                return gVar3;
            default:
                i iVar = (i) eVar.f23893a.k();
                cj.d dVar6 = new cj.d(iVar.f28500a, iVar.f28501b, 3);
                eVar.f23897e = new a(eVar, i15);
                return dVar6;
        }
    }
}
