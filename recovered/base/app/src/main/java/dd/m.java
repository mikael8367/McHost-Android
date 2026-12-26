package dd;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m implements fd.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k0 f19650b;

    public /* synthetic */ m(k0 k0Var, int i4) {
        this.f19649a = i4;
        this.f19650b = k0Var;
    }

    @Override // uf.a
    public final Object get() {
        int i4 = this.f19649a;
        k0 k0Var = this.f19650b;
        switch (i4) {
            case 0:
                return new l((bc.b) k0Var.f19644b);
            case 1:
                ra.e firebaseApp = (ra.e) k0Var.f19644b;
                kotlin.jvm.internal.m.f(firebaseApp, "firebaseApp");
                p0 p0Var = p0.f19662a;
                return p0.a(firebaseApp);
            default:
                return new gd.a((Context) k0Var.f19644b);
        }
    }
}
