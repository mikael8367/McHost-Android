package m0;

import l0.t1;
import l0.w1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l extends z {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l f28054c = new l(0, 2, 1);

    @Override // m0.z
    public final void a(androidx.datastore.preferences.protobuf.k kVar, k9.e eVar, w1 w1Var, we.d dVar) {
        t1 t1Var = (t1) kVar.f(1);
        l0.c cVar = (l0.c) kVar.f(0);
        w1Var.d();
        cVar.getClass();
        w1Var.r(t1Var, t1Var.a(cVar));
        w1Var.i();
    }

    @Override // m0.z
    public final String c(int i4) {
        if (i4 == 0) {
            return "anchor";
        }
        return i4 == 1 ? "from" : super.c(i4);
    }
}
