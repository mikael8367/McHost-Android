package ue;

import af.n2;
import bf.c2;
import bf.l0;
import bf.p3;
import cf.bl;
import cf.g3;
import cf.h7;
import cf.h9;
import cf.jj;
import cf.kj;
import cf.od;
import cf.p4;
import cf.qk;
import cf.v2;
import cf.wa;
import dagger.hilt.android.internal.modules.ApplicationContextModule_ProvideContextFactory;
import df.l4;
import ef.z1;
import gf.h3;
import gf.l2;
import qf.a6;
import qf.g4;
import qf.h5;
import qf.i0;
import qf.p2;
import qf.r0;
import qf.r1;
import qf.v3;
import qf.y4;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i implements sf.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f33474a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f33475b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f33476c;

    public i(f fVar, j jVar, int i4) {
        this.f33474a = fVar;
        this.f33475b = jVar;
        this.f33476c = i4;
    }

    @Override // uf.a
    public final Object get() {
        j jVar = this.f33475b;
        f fVar = this.f33474a;
        int i4 = this.f33476c;
        switch (i4) {
            case 0:
                return new lf.j((wa) fVar.f33467x.get(), (l4) fVar.f33466w.get());
            case 1:
                return new gf.i(jVar.f33477a, (kj) fVar.f33458o.get(), (p4) fVar.f33461r.get(), ApplicationContextModule_ProvideContextFactory.provideContext(fVar.f33445a));
            case 2:
                return new n2((af.x) fVar.f33465v.get(), (kj) fVar.f33458o.get());
            case 3:
                return new gf.l((h9) fVar.f33453i.get(), (v2) fVar.f33452h.get(), ApplicationContextModule_ProvideContextFactory.provideContext(fVar.f33445a));
            case 4:
                return new l0((c2) fVar.f33463t.get(), (h5) fVar.f33464u.get(), (y4) fVar.f33468y.get());
            case 5:
                return new gf.u((wa) fVar.f33467x.get(), (g3) fVar.f33469z.get());
            case 6:
                return new p3((c2) fVar.f33463t.get(), (kj) fVar.f33458o.get());
            case 7:
                return new gf.v(jVar.f33477a, (kj) fVar.f33458o.get(), (p4) fVar.f33461r.get(), ApplicationContextModule_ProvideContextFactory.provideContext(fVar.f33445a));
            case 8:
                return new gf.z((kj) fVar.f33458o.get(), (p4) fVar.f33461r.get(), (qk) fVar.A.get(), (jj) fVar.C.get(), (od) fVar.B.get(), (bl) fVar.D.get(), (wa) fVar.f33467x.get(), (h7) fVar.E.get(), (ve.d0) fVar.f33460q.get(), (ve.f) fVar.f33459p.get(), (c2) fVar.f33463t.get(), (af.x) fVar.f33465v.get(), ApplicationContextModule_ProvideContextFactory.provideContext(fVar.f33445a));
            case 9:
                return new l2(ApplicationContextModule_ProvideContextFactory.provideContext(fVar.f33445a), (ve.d0) fVar.f33460q.get(), (h5) fVar.f33464u.get(), (y4) fVar.f33468y.get(), (ve.f) fVar.f33459p.get(), (i0) fVar.F.get(), (r0) fVar.G.get(), (p2) fVar.j.get(), (v3) fVar.f33454k.get(), (g4) fVar.f33456m.get(), (p4) fVar.f33461r.get(), (kj) fVar.f33458o.get(), (c2) fVar.f33463t.get(), (af.x) fVar.f33465v.get(), (qk) fVar.A.get(), (l4) fVar.f33466w.get());
            case 10:
                return new z1((p2) fVar.j.get(), (a6) fVar.f33455l.get(), (ve.d0) fVar.f33460q.get(), (r1) fVar.H.get(), ApplicationContextModule_ProvideContextFactory.provideContext(fVar.f33445a));
            case 11:
                return new h3((kj) fVar.f33458o.get(), (qk) fVar.A.get());
            default:
                throw new AssertionError(i4);
        }
    }
}
