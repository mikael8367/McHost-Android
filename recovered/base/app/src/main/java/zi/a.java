package zi;

import bb.m;
import cj.j;
import cj.k;
import hj.b;
import hj.d;
import hj.g;
import hj.h;
import hj.i;
import ij.e;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import l.c;
import r4.c0;
import ze.f;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f37564a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final lj.a f37565b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f37566c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashSet f37567d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c0 f37569f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final f f37570g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final f f37571h;
    public final int j;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f37568e = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f37572i = 0;

    public a(e eVar, lj.a aVar, c0 c0Var) {
        if (aVar == null) {
            throw new NullPointerException("Resolver must be provided");
        }
        if (c0Var == null) {
            throw new NullPointerException("LoaderOptions must be provided");
        }
        this.f37564a = eVar;
        this.f37565b = aVar;
        this.f37566c = new HashMap();
        this.f37567d = new HashSet();
        this.f37569f = c0Var;
        this.f37570g = new f(eVar, new int[]{1, 2});
        this.f37571h = new f(eVar, new int[]{3});
        this.j = c0Var.f31306c;
    }

    public final d a(b bVar) {
        i iVarB;
        boolean z2;
        d dVar;
        i iVarB2;
        boolean z8;
        i iVarB3;
        boolean z10;
        f fVar = this.f37570g;
        fVar.c();
        HashSet hashSet = this.f37567d;
        if (bVar != null) {
            hashSet.add(bVar);
        }
        e eVar = this.f37564a;
        boolean zC = eVar.c(1);
        f fVar2 = this.f37571h;
        c0 c0Var = this.f37569f;
        HashMap map = this.f37566c;
        if (zC) {
            cj.a aVar = (cj.a) eVar.d();
            String str = aVar.f5528c;
            if (!map.containsKey(str)) {
                throw new aj.d(null, null, c.h("found undefined alias ", str), aVar.f5522a, null);
            }
            dVar = (d) map.get(str);
            if (!(dVar instanceof g)) {
                int i4 = this.f37568e + 1;
                this.f37568e = i4;
                if (i4 > c0Var.f31305b) {
                    throw new m("Number of aliases for non-scalar nodes exceeds the specified max=" + c0Var.f31305b, 1);
                }
            }
            if (hashSet.remove(dVar)) {
                dVar.f23481e = true;
            }
            fVar.e();
            fVar2.c();
            fVar2.e();
        } else {
            String str2 = ((cj.i) eVar.f()).f5528c;
            int i10 = this.f37572i;
            int i11 = this.j;
            if (i10 > i11) {
                throw new m(c.e(i11, "Nesting Depth exceeded max "), 1);
            }
            this.f37572i = i10 + 1;
            boolean zC2 = eVar.c(7);
            lj.a aVar2 = this.f37565b;
            if (zC2) {
                List listE = fVar.e();
                j jVar = (j) eVar.d();
                String str3 = jVar.f5529d;
                if (str3 == null || str3.equals("!")) {
                    iVarB3 = aVar2.b(hj.e.f23486a, jVar.f5531f, jVar.f5532g.f5525b);
                    z10 = true;
                } else {
                    iVarB3 = new i(str3);
                    if (iVarB3.a()) {
                        ((zb.d) c0Var.f31308e).getClass();
                        throw new aj.d(null, null, "Global tag is not allowed: ".concat(str3), jVar.f5522a, null);
                    }
                    z10 = false;
                }
                g gVar = new g(iVarB3, z10, jVar.f5531f, jVar.f5522a, jVar.f5523b, jVar.f5530e);
                if (str2 != null) {
                    map.put(str2, gVar);
                }
                gVar.f23483g = listE;
                fVar2.c();
                gVar.f23482f = fVar2.e();
                dVar = gVar;
            } else {
                boolean zC3 = eVar.c(9);
                xi.a aVar3 = xi.a.FLOW;
                if (zC3) {
                    k kVar = (k) eVar.d();
                    String str4 = kVar.f5516d;
                    xi.a aVar4 = kVar.f5518f;
                    if (str4 == null || str4.equals("!")) {
                        iVarB2 = aVar2.b(hj.e.f23487b, null, kVar.f5517e);
                        z8 = true;
                    } else {
                        iVarB2 = new i(str4);
                        if (iVarB2.a()) {
                            ((zb.d) c0Var.f31308e).getClass();
                            throw new aj.d(null, null, "Global tag is not allowed: ".concat(str4), kVar.f5522a, null);
                        }
                        z8 = false;
                    }
                    i iVar = iVarB2;
                    ArrayList arrayList = new ArrayList();
                    h hVar = new h(iVar, z8, arrayList, kVar.f5522a, aVar4);
                    if (aVar3 == aVar4) {
                        hVar.f23483g = fVar.e();
                    }
                    if (str2 != null) {
                        map.put(str2, hVar);
                    }
                    while (!eVar.c(8)) {
                        fVar.c();
                        if (eVar.c(8)) {
                            break;
                        }
                        arrayList.add(a(hVar));
                    }
                    if (aVar3 == aVar4) {
                        fVar2.c();
                        hVar.f23482f = fVar2.e();
                    }
                    hVar.f23479c = eVar.d().f5523b;
                    fVar2.c();
                    if (!((ArrayList) fVar2.f37296b).isEmpty()) {
                        hVar.f23482f = fVar2.e();
                    }
                    dVar = hVar;
                } else {
                    cj.h hVar2 = (cj.h) eVar.d();
                    String str5 = hVar2.f5516d;
                    xi.a aVar5 = hVar2.f5518f;
                    if (str5 == null || str5.equals("!")) {
                        iVarB = aVar2.b(hj.e.f23488c, null, hVar2.f5517e);
                        z2 = true;
                    } else {
                        iVarB = new i(str5);
                        if (iVarB.a()) {
                            ((zb.d) c0Var.f31308e).getClass();
                            throw new aj.d(null, null, "Global tag is not allowed: ".concat(str5), hVar2.f5522a, null);
                        }
                        z2 = false;
                    }
                    i iVar2 = iVarB;
                    ArrayList arrayList2 = new ArrayList();
                    hj.c cVar = new hj.c(iVar2, z2, arrayList2, hVar2.f5522a, aVar5);
                    if (aVar3 == aVar5) {
                        cVar.f23483g = fVar.e();
                    }
                    if (str2 != null) {
                        map.put(str2, cVar);
                    }
                    while (!eVar.c(5)) {
                        fVar.c();
                        if (eVar.c(5)) {
                            break;
                        }
                        d dVarA = a(cVar);
                        if (dVarA.f23477a.equals(i.f23494d)) {
                            cVar.f23476k = true;
                        }
                        arrayList2.add(new hj.f(dVarA, a(cVar)));
                    }
                    if (aVar3 == aVar5) {
                        fVar2.c();
                        cVar.f23482f = fVar2.e();
                    }
                    cVar.f23479c = eVar.d().f5523b;
                    fVar2.c();
                    if (!((ArrayList) fVar2.f37296b).isEmpty()) {
                        cVar.f23482f = fVar2.e();
                    }
                    c0Var.getClass();
                    dVar = cVar;
                }
            }
            int i12 = this.f37572i;
            if (i12 <= 0) {
                throw new m("Nesting Depth cannot be negative", 1);
            }
            this.f37572i = i12 - 1;
        }
        hashSet.remove(bVar);
        return dVar;
    }

    public final d b() {
        d dVarA;
        e eVar = this.f37564a;
        eVar.d();
        if (eVar.c(10)) {
            dVarA = null;
        } else {
            f fVar = this.f37570g;
            fVar.c();
            if (eVar.c(10)) {
                ArrayList arrayList = (ArrayList) fVar.e();
                dVarA = new hj.c(i.f23507r, false, Collections.EMPTY_LIST, ((yi.b) arrayList.get(0)).f36792a, xi.a.BLOCK);
                dVarA.f23483g = arrayList;
            } else {
                eVar.d();
                dVarA = a(null);
                fVar.c();
                if (!((ArrayList) fVar.f37296b).isEmpty()) {
                    dVarA.f23484h = fVar.e();
                }
                eVar.d();
                this.f37566c.clear();
                this.f37567d.clear();
            }
        }
        if (eVar.c(10)) {
            eVar.d();
            return dVarA;
        }
        throw new aj.d("expected a single document in the stream", dVarA != null ? dVarA.f23478b : null, "but found another document", eVar.d().f5522a, null);
    }
}
