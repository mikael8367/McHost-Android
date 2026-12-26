package androidx.lifecycle;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final bf.x0 f1453a;

    public f1(g1 store, c1 c1Var, l4.c defaultCreationExtras) {
        kotlin.jvm.internal.m.f(store, "store");
        kotlin.jvm.internal.m.f(defaultCreationExtras, "defaultCreationExtras");
        this.f1453a = new bf.x0(store, c1Var, defaultCreationExtras);
    }

    public final z0 a(kotlin.jvm.internal.f fVar) {
        String strB = fVar.b();
        if (strB == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        return this.f1453a.p(fVar, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strB));
    }
}
