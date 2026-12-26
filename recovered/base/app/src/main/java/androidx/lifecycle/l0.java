package androidx.lifecycle;

import af.k2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l0 implements t {
    public final /* synthetic */ cg.i C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f1471a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f1472b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ug.c0 f1473c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f1474d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ug.m f1475e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ dh.b f1476f;

    /* JADX WARN: Multi-variable type inference failed */
    public l0(n nVar, kotlin.jvm.internal.c0 c0Var, ug.c0 c0Var2, n nVar2, ug.m mVar, dh.b bVar, kg.e eVar) {
        this.f1471a = nVar;
        this.f1472b = c0Var;
        this.f1473c = c0Var2;
        this.f1474d = nVar2;
        this.f1475e = mVar;
        this.f1476f = bVar;
        this.C = (cg.i) eVar;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [cg.i, kg.e] */
    @Override // androidx.lifecycle.t
    public final void onStateChanged(v vVar, n nVar) {
        n nVar2 = this.f1471a;
        kotlin.jvm.internal.c0 c0Var = this.f1472b;
        if (nVar == nVar2) {
            c0Var.f26126a = ug.e0.D(this.f1473c, null, null, new k2(this.f1476f, (kg.e) this.C, (ag.c) null), 3);
            return;
        }
        if (nVar == this.f1474d) {
            ug.i1 i1Var = (ug.i1) c0Var.f26126a;
            if (i1Var != null) {
                i1Var.cancel(null);
            }
            c0Var.f26126a = null;
        }
        if (nVar == n.ON_DESTROY) {
            this.f1475e.resumeWith(vf.r.f34459a);
        }
    }
}
