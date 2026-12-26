package b5;

import androidx.room.m0;
import xg.n0;
import xg.o0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l implements xg.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2074a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ xg.g f2075b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2076c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vf.a f2077d;

    public l(xg.g gVar, m0 m0Var, kg.c cVar) {
        this.f2075b = gVar;
        this.f2076c = m0Var;
        this.f2077d = cVar;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [cg.i, kg.f] */
    @Override // xg.g
    public final Object collect(xg.h hVar, ag.c cVar) {
        int i4 = this.f2074a;
        vf.r rVar = vf.r.f34459a;
        vf.a aVar = this.f2077d;
        int i10 = 0;
        Object obj = this.f2076c;
        xg.g gVar = this.f2075b;
        switch (i4) {
            case 0:
                Object objCollect = gVar.collect(new k(i10, hVar, (m0) obj, (kg.c) aVar), cVar);
                return objCollect == bg.a.f2840a ? objCollect : rVar;
            default:
                Object objA = yg.c.a(cVar, o0.f36158a, new n0((kg.f) aVar, (ag.c) null), hVar, new xg.g[]{gVar, (xg.g) obj});
                return objA == bg.a.f2840a ? objA : rVar;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public l(xg.g gVar, xg.g gVar2, kg.f fVar) {
        this.f2075b = gVar;
        this.f2076c = gVar2;
        this.f2077d = (cg.i) fVar;
    }
}
