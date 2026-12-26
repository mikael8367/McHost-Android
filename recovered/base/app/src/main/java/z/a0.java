package z;

import f0.z0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a0 extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z0 f36799a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f36800b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y1.h f36801c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kg.e f36802d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kg.c f36803e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y1.b f36804f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(z0 z0Var, boolean z2, y1.h hVar, f0.f fVar, b1.e eVar, y1.b bVar) {
        super(1);
        this.f36799a = z0Var;
        this.f36800b = z2;
        this.f36801c = hVar;
        this.f36802d = fVar;
        this.f36803e = eVar;
        this.f36804f = bVar;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        y1.j jVar = (y1.j) obj;
        qg.p[] pVarArr = y1.s.f36466a;
        y1.t tVar = y1.q.f36450l;
        qg.p[] pVarArr2 = y1.s.f36466a;
        qg.p pVar = pVarArr2[6];
        tVar.a(jVar, Boolean.TRUE);
        jVar.d(y1.q.E, this.f36799a);
        boolean z2 = this.f36800b;
        y1.h hVar = this.f36801c;
        if (z2) {
            y1.t tVar2 = y1.q.f36454p;
            qg.p pVar2 = pVarArr2[9];
            tVar2.a(jVar, hVar);
        } else {
            y1.t tVar3 = y1.q.f36453o;
            qg.p pVar3 = pVarArr2[8];
            tVar3.a(jVar, hVar);
        }
        kg.e eVar = this.f36802d;
        if (eVar != null) {
            jVar.d(y1.i.f36401d, new y1.a(null, eVar));
        }
        kg.c cVar = this.f36803e;
        if (cVar != null) {
            jVar.d(y1.i.f36402e, new y1.a(null, cVar));
        }
        y1.t tVar4 = y1.q.f36445f;
        qg.p pVar4 = pVarArr2[18];
        tVar4.a(jVar, this.f36804f);
        return vf.r.f34459a;
    }
}
