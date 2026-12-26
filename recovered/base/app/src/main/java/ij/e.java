package ij;

import cj.h;
import cj.i;
import cj.j;
import cj.k;
import com.google.android.gms.internal.ads.cm;
import java.util.HashMap;
import nj.g;
import r4.c0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final HashMap f23892g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final mj.b f23893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public cj.e f23894b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final oj.a f23895c = new oj.a(100);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final oj.a f23896d = new oj.a(10);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public f f23897e = new a(this, 19);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.gms.internal.p000firebaseauthapi.f f23898f;

    static {
        HashMap map = new HashMap();
        f23892g = map;
        map.put("!", "!");
        map.put("!!", "tag:yaml.org,2002:");
    }

    public e(jj.b bVar, c0 c0Var) {
        this.f23893a = new mj.b(bVar, c0Var);
        int i4 = 17;
        this.f23898f = new com.google.android.gms.internal.p000firebaseauthapi.f(i4, (Object) null, new HashMap(f23892g));
    }

    public static j a(e eVar, bj.a aVar) {
        eVar.getClass();
        return new j(null, null, new cj.f(true, false), "", aVar, aVar, xi.b.PLAIN);
    }

    public static cj.c b(e eVar, nj.e eVar2) {
        eVar.getClass();
        bj.a aVar = eVar2.f28500a;
        bj.a aVar2 = eVar2.f28501b;
        return new cj.c(eVar2.f28492c, eVar2.f28493d, aVar, aVar2);
    }

    public final boolean c(int i4) {
        f();
        cj.e eVar = this.f23894b;
        return eVar != null && eVar.b() == i4;
    }

    public final cj.e d() {
        f();
        cj.e eVar = this.f23894b;
        this.f23894b = null;
        return eVar;
    }

    public final i e(boolean z2, boolean z8) {
        cm cmVar;
        bj.a aVar;
        String str;
        bj.a aVar2;
        bj.a aVar3;
        bj.a aVar4;
        cj.f fVar;
        bj.a aVar5;
        mj.b bVar = this.f23893a;
        boolean zC = bVar.c(1);
        oj.a aVar6 = this.f23895c;
        if (zC) {
            nj.a aVar7 = (nj.a) bVar.k();
            String str2 = aVar7.f28489c;
            cj.a aVar8 = new cj.a(str2, aVar7.f28500a, aVar7.f28501b);
            if (str2 == null) {
                throw new NullPointerException("anchor is not specified for alias");
            }
            this.f23897e = (f) aVar6.h();
            return aVar8;
        }
        String strN = null;
        if (bVar.c(2)) {
            nj.b bVar2 = (nj.b) bVar.k();
            bj.a aVar9 = bVar2.f28500a;
            bj.a aVar10 = bVar2.f28501b;
            String str3 = bVar2.f28490c;
            if (bVar.c(19)) {
                nj.j jVar = (nj.j) bVar.k();
                aVar5 = jVar.f28500a;
                aVar = jVar.f28501b;
                cmVar = jVar.f28499c;
            } else {
                cmVar = null;
                aVar = aVar10;
                aVar5 = null;
            }
            str = str3;
            aVar2 = aVar9;
            aVar3 = aVar5;
        } else if (bVar.c(19)) {
            nj.j jVar2 = (nj.j) bVar.k();
            bj.a aVar11 = jVar2.f28500a;
            aVar = jVar2.f28501b;
            cm cmVar2 = jVar2.f28499c;
            if (bVar.c(2)) {
                nj.b bVar3 = (nj.b) bVar.k();
                aVar = bVar3.f28501b;
                str = bVar3.f28490c;
                aVar2 = aVar11;
                aVar3 = aVar2;
            } else {
                aVar2 = aVar11;
                aVar3 = aVar2;
                str = null;
            }
            cmVar = cmVar2;
        } else {
            cmVar = null;
            aVar = null;
            str = null;
            aVar2 = null;
            aVar3 = null;
        }
        if (cmVar != null) {
            String str4 = cmVar.f6917a;
            strN = cmVar.f6918b;
            if (str4 != null) {
                if (!((HashMap) this.f23898f.f16407c).containsKey(str4)) {
                    throw new aj.d("while parsing a node", aVar2, "found undefined tag handle ".concat(str4), aVar3, null);
                }
                strN = l.c.n(new StringBuilder(), (String) ((HashMap) this.f23898f.f16407c).get(str4), strN);
            }
        }
        String str5 = strN;
        if (aVar2 == null) {
            aVar2 = bVar.m().f28500a;
            aVar4 = aVar2;
        } else {
            aVar4 = aVar;
        }
        boolean z10 = str5 == null || str5.equals("!");
        bj.a aVar12 = aVar4;
        xi.a aVar13 = xi.a.BLOCK;
        if (z8 && bVar.c(4)) {
            k kVar = new k(str, str5, z10, aVar2, bVar.m().f28501b, aVar13);
            this.f23897e = new a(this, 18);
            return kVar;
        }
        if (bVar.c(16)) {
            g gVar = (g) bVar.k();
            bj.a aVar14 = gVar.f28501b;
            if ((gVar.f28497d && str5 == null) || "!".equals(str5)) {
                fVar = new cj.f(true, false);
            } else {
                fVar = str5 == null ? new cj.f(false, true) : new cj.f(false, false);
            }
            j jVar3 = new j(str, str5, fVar, gVar.f28496c, aVar2, aVar14, gVar.f28498e);
            this.f23897e = (f) aVar6.h();
            return jVar3;
        }
        boolean zC2 = bVar.c(14);
        xi.a aVar15 = xi.a.FLOW;
        if (zC2) {
            k kVar2 = new k(str, str5, z10, aVar2, bVar.m().f28501b, aVar15);
            this.f23897e = new a(this, 16);
            return kVar2;
        }
        if (bVar.c(12)) {
            h hVar = new h(str, str5, z10, aVar2, bVar.m().f28501b, aVar15);
            this.f23897e = new a(this, 11);
            return hVar;
        }
        if (z2 && bVar.c(6)) {
            k kVar3 = new k(str, str5, z10, aVar2, bVar.m().f28500a, aVar13);
            this.f23897e = new a(this, 5);
            return kVar3;
        }
        if (z2 && bVar.c(5)) {
            h hVar2 = new h(str, str5, z10, aVar2, bVar.m().f28500a, aVar13);
            this.f23897e = new a(this, 0);
            return hVar2;
        }
        if (str != null || str5 != null) {
            j jVar4 = new j(str, str5, new cj.f(z10, false), "", aVar2, aVar12, xi.b.PLAIN);
            this.f23897e = (f) aVar6.h();
            return jVar4;
        }
        nj.k kVarM = bVar.m();
        throw new aj.d(l.c.n(new StringBuilder("while parsing a "), z2 ? "block" : "flow", " node"), aVar2, "expected the node content, but found '" + l.c.z(kVarM.a()) + "'", kVarM.f28500a, null);
    }

    public final cj.e f() {
        f fVar;
        if (this.f23894b == null && (fVar = this.f23897e) != null) {
            this.f23894b = fVar.a();
        }
        return this.f23894b;
    }
}
