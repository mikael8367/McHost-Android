package androidx.lifecycle;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a1 implements vf.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlin.jvm.internal.f f1420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ue.e0 f1421b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ue.e0 f1422c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ue.e0 f1423d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public z0 f1424e;

    public a1(kotlin.jvm.internal.f fVar, ue.e0 e0Var, ue.e0 e0Var2, ue.e0 e0Var3) {
        this.f1420a = fVar;
        this.f1421b = e0Var;
        this.f1422c = e0Var2;
        this.f1423d = e0Var3;
    }

    @Override // vf.d
    public final Object getValue() {
        z0 z0Var = this.f1424e;
        if (z0Var != null) {
            return z0Var;
        }
        g1 store = this.f1421b.f33444b.getViewModelStore();
        c1 factory = this.f1422c.f33444b.getDefaultViewModelProviderFactory();
        l4.c extras = this.f1423d.f33444b.getDefaultViewModelCreationExtras();
        kotlin.jvm.internal.m.f(store, "store");
        kotlin.jvm.internal.m.f(factory, "factory");
        kotlin.jvm.internal.m.f(extras, "extras");
        bf.x0 x0Var = new bf.x0(store, factory, extras);
        kotlin.jvm.internal.f fVar = this.f1420a;
        String strB = fVar.b();
        if (strB == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        z0 z0VarP = x0Var.p(fVar, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strB));
        this.f1424e = z0VarP;
        return z0VarP;
    }
}
