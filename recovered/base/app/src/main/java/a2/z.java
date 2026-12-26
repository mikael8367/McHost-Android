package a2;

import cf.e1;
import cf.g1;
import cf.l3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f2.h f161a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m2.b f162b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m2.l f163c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final r8.i f164d = new r8.i(1);

    public z(f2.h hVar, m2.b bVar, m2.l lVar) {
        this.f161a = hVar;
        this.f162b = bVar;
        this.f163c = lVar;
    }

    public static y a(z zVar, String str, b0 b0Var, long j, int i4) {
        y yVar;
        boolean z2 = (i4 & 8) != 0;
        int iH = Integer.MAX_VALUE;
        int i10 = (i4 & 16) != 0 ? Integer.MAX_VALUE : 1;
        long jB = (i4 & 32) != 0 ? cf.v.b(0, 0, 15) : j;
        m2.l lVar = zVar.f163c;
        m2.b bVar = zVar.f162b;
        f2.h hVar = zVar.f161a;
        zVar.getClass();
        y yVar2 = null;
        g gVar = new g(6, str, null);
        r8.i iVar = zVar.f164d;
        wf.t tVar = wf.t.f35060a;
        x xVar = new x(gVar, b0Var, tVar, i10, z2, 1, bVar, lVar, hVar, jB);
        if (iVar != null && (yVar = (y) ((e2.b) iVar.f31512a).a(new i(xVar))) != null && !yVar.f156b.f90a.a()) {
            yVar2 = yVar;
        }
        if (yVar2 != null) {
            l lVar2 = yVar2.f156b;
            return new y(xVar, lVar2, cf.v.k(jB, e1.a((int) Math.ceil(lVar2.f93d), (int) Math.ceil(lVar2.f94e))));
        }
        we.d dVar = new we.d(gVar, g1.p(b0Var, lVar), tVar, bVar, hVar);
        int iJ = m2.a.j(jB);
        if (z2 && m2.a.d(jB)) {
            iH = m2.a.h(jB);
        }
        int iN = iH;
        if (iJ != iN) {
            iN = l3.n((int) Math.ceil(dVar.c()), iJ, iN);
        }
        l lVar3 = new l(dVar, cf.v.b(iN, m2.a.g(jB), 5), i10, false);
        y yVar3 = new y(xVar, lVar3, cf.v.k(jB, e1.a((int) Math.ceil(lVar3.f93d), (int) Math.ceil(lVar3.f94e))));
        if (iVar != null) {
        }
        return yVar3;
    }
}
