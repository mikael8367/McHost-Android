package d0;

import af.x2;
import cf.l3;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y implements q1.h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z1 f19251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kg.c f19252b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g2.u f19253c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g2.o f19254d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m2.b f19255e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f19256f;

    public y(z1 z1Var, kg.c cVar, g2.u uVar, g2.o oVar, m2.b bVar, int i4) {
        this.f19251a = z1Var;
        this.f19252b = cVar;
        this.f19253c = uVar;
        this.f19254d = oVar;
        this.f19255e = bVar;
        this.f19256f = i4;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0101  */
    /* JADX WARN: Code duplicated, block: B:48:0x010d  */
    /* JADX WARN: Code duplicated, block: B:54:0x011c  */
    /* JADX WARN: Code duplicated, block: B:56:0x0122  */
    /* JADX WARN: Code duplicated, block: B:59:0x0138  */
    /* JADX WARN: Code duplicated, block: B:70:0x0221  */
    /* JADX WARN: Code duplicated, block: B:72:0x0228  */
    @Override // q1.h0
    public final q1.i0 c(q1.j0 j0Var, List list, long j) throws Throwable {
        int iJ;
        we.d dVar;
        a2.y yVar;
        we.d dVar2;
        y yVar2;
        z1 z1Var;
        int i4;
        z1 z1Var2 = this.f19251a;
        v0.g gVarH = v0.m.h((v0.g) v0.m.f33946a.l(), null, false);
        try {
            v0.g gVarJ = gVarH.j();
            try {
                a2 a2VarD = z1Var2.d();
                a2.y yVar3 = a2VarD != null ? a2VarD.f18967a : null;
                v0.g.p(gVarJ);
                gVarH.c();
                g1 g1Var = z1Var2.f19268a;
                m2.l layoutDirection = j0Var.getLayoutDirection();
                boolean z2 = g1Var.f19064a;
                int iN = Integer.MAX_VALUE;
                if (yVar3 != null) {
                    a2.l lVar = yVar3.f156b;
                    a2.x xVar = yVar3.f155a;
                    a2.g gVar = (a2.g) g1Var.f19065b;
                    a2.b0 b0Var = (a2.b0) g1Var.f19066c;
                    List list2 = (List) g1Var.f19069f;
                    m2.b bVar = (m2.b) g1Var.f19067d;
                    f2.h hVar = (f2.h) g1Var.f19068e;
                    if (lVar.f90a.a()) {
                        g1Var.m(layoutDirection);
                        iJ = m2.a.j(j);
                        if (z2 && m2.a.d(j)) {
                            iN = m2.a.h(j);
                        }
                        if (iJ != iN) {
                            dVar2 = (we.d) g1Var.f19070g;
                            if (dVar2 == null) {
                                throw new IllegalStateException("layoutIntrinsics must be called first");
                            }
                            iN = l3.n(z0.m(dVar2.c()), iJ, iN);
                        }
                        dVar = (we.d) g1Var.f19070g;
                        if (dVar == null) {
                            throw new IllegalStateException("layoutIntrinsics must be called first");
                        }
                        a2.l lVar2 = new a2.l(dVar, cf.v.b(iN, m2.a.g(j), 5), Integer.MAX_VALUE, false);
                        yVar = new a2.y(new a2.x((a2.g) g1Var.f19065b, (a2.b0) g1Var.f19066c, (List) g1Var.f19069f, Integer.MAX_VALUE, g1Var.f19064a, 1, (m2.b) g1Var.f19067d, layoutDirection, (f2.h) g1Var.f19068e, j), lVar2, cf.v.k(j, cf.e1.a(z0.m(lVar2.f93d), z0.m(lVar2.f94e))));
                    } else {
                        a2.g gVar2 = xVar.f146a;
                        long j10 = xVar.j;
                        if (kotlin.jvm.internal.m.a(gVar2, gVar) && xVar.f147b.c(b0Var) && kotlin.jvm.internal.m.a(xVar.f148c, list2) && xVar.f149d == Integer.MAX_VALUE && xVar.f150e == z2 && xVar.f151f == 1 && kotlin.jvm.internal.m.a(xVar.f152g, bVar) && xVar.f153h == layoutDirection && kotlin.jvm.internal.m.a(xVar.f154i, hVar) && m2.a.j(j) == m2.a.j(j10) && (!z2 || (m2.a.h(j) == m2.a.h(j10) && m2.a.g(j) == m2.a.g(j10)))) {
                            yVar = new a2.y(new a2.x(xVar.f146a, (a2.b0) g1Var.f19066c, xVar.f148c, xVar.f149d, xVar.f150e, xVar.f151f, xVar.f152g, xVar.f153h, xVar.f154i, j), lVar, cf.v.k(j, cf.e1.a(z0.m(lVar.f93d), z0.m(lVar.f94e))));
                        } else {
                            g1Var.m(layoutDirection);
                            iJ = m2.a.j(j);
                            if (z2) {
                                iN = m2.a.h(j);
                            }
                            if (iJ != iN) {
                                dVar2 = (we.d) g1Var.f19070g;
                                if (dVar2 == null) {
                                    throw new IllegalStateException("layoutIntrinsics must be called first");
                                }
                                iN = l3.n(z0.m(dVar2.c()), iJ, iN);
                            }
                            dVar = (we.d) g1Var.f19070g;
                            if (dVar == null) {
                                throw new IllegalStateException("layoutIntrinsics must be called first");
                            }
                            a2.l lVar3 = new a2.l(dVar, cf.v.b(iN, m2.a.g(j), 5), Integer.MAX_VALUE, false);
                            yVar = new a2.y(new a2.x((a2.g) g1Var.f19065b, (a2.b0) g1Var.f19066c, (List) g1Var.f19069f, Integer.MAX_VALUE, g1Var.f19064a, 1, (m2.b) g1Var.f19067d, layoutDirection, (f2.h) g1Var.f19068e, j), lVar3, cf.v.k(j, cf.e1.a(z0.m(lVar3.f93d), z0.m(lVar3.f94e))));
                        }
                    }
                } else {
                    g1Var.m(layoutDirection);
                    iJ = m2.a.j(j);
                    if (z2) {
                        iN = m2.a.h(j);
                    }
                    if (iJ != iN) {
                        dVar2 = (we.d) g1Var.f19070g;
                        if (dVar2 == null) {
                            throw new IllegalStateException("layoutIntrinsics must be called first");
                        }
                        iN = l3.n(z0.m(dVar2.c()), iJ, iN);
                    }
                    dVar = (we.d) g1Var.f19070g;
                    if (dVar == null) {
                        throw new IllegalStateException("layoutIntrinsics must be called first");
                    }
                    a2.l lVar4 = new a2.l(dVar, cf.v.b(iN, m2.a.g(j), 5), Integer.MAX_VALUE, false);
                    yVar = new a2.y(new a2.x((a2.g) g1Var.f19065b, (a2.b0) g1Var.f19066c, (List) g1Var.f19069f, Integer.MAX_VALUE, g1Var.f19064a, 1, (m2.b) g1Var.f19067d, layoutDirection, (f2.h) g1Var.f19068e, j), lVar4, cf.v.k(j, cf.e1.a(z0.m(lVar4.f93d), z0.m(lVar4.f94e))));
                }
                long j11 = yVar.f157c;
                int i10 = (int) (j11 >> 32);
                int i11 = (int) (j11 & 4294967295L);
                if (kotlin.jvm.internal.m.a(yVar3, yVar)) {
                    yVar2 = this;
                    z1Var = z1Var2;
                    i4 = 0;
                } else {
                    z1Var = z1Var2;
                    z1Var.f19276i.setValue(new a2(yVar));
                    i4 = 0;
                    z1Var.f19282p = false;
                    yVar2 = this;
                    yVar2.f19252b.invoke(yVar);
                    z0.s(z1Var, yVar2.f19253c, yVar2.f19254d);
                }
                z1Var.f19274g.setValue(new m2.e(yVar2.f19255e.N(yVar2.f19256f == 1 ? z0.m(yVar.e(i4)) : i4)));
                return j0Var.E(i10, i11, wf.z.p0(new vf.g(q1.c.f30167a, Integer.valueOf(x2.q(yVar.f158d))), new vf.g(q1.c.f30168b, Integer.valueOf(x2.q(yVar.f159e)))), k.f19101e);
            } catch (Throwable th2) {
                try {
                    v0.g.p(gVarJ);
                    throw th2;
                } catch (Throwable th3) {
                    th = th3;
                    gVarH.c();
                    throw th;
                }
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    @Override // q1.h0
    public final int d(q1.o oVar, List list, int i4) {
        z1 z1Var = this.f19251a;
        z1Var.f19268a.m(oVar.getLayoutDirection());
        we.d dVar = (we.d) z1Var.f19268a.f19070g;
        if (dVar != null) {
            return z0.m(dVar.c());
        }
        throw new IllegalStateException("layoutIntrinsics must be called first");
    }
}
