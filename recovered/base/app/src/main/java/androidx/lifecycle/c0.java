package androidx.lifecycle;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c0 extends d0 implements t {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final v f1432e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e0 f1433f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(e0 e0Var, v vVar, f0 f0Var) {
        super(e0Var, f0Var);
        this.f1433f = e0Var;
        this.f1432e = vVar;
    }

    @Override // androidx.lifecycle.d0
    public final void b() {
        this.f1432e.getLifecycle().c(this);
    }

    @Override // androidx.lifecycle.d0
    public final boolean c(v vVar) {
        return this.f1432e == vVar;
    }

    @Override // androidx.lifecycle.d0
    public final boolean d() {
        return this.f1432e.getLifecycle().b().compareTo(o.f1481d) >= 0;
    }

    @Override // androidx.lifecycle.t
    public final void onStateChanged(v vVar, n nVar) {
        v vVar2 = this.f1432e;
        o oVarB = vVar2.getLifecycle().b();
        if (oVarB == o.f1478a) {
            this.f1433f.h(this.f1437a);
            return;
        }
        o oVar = null;
        while (oVar != oVarB) {
            a(d());
            oVar = oVarB;
            oVarB = vVar2.getLifecycle().b();
        }
    }
}
