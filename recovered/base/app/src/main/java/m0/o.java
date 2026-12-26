package m0;

import l0.w1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o extends z {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final o f28057c = new o(3, 0, 2);

    @Override // m0.z
    public final void a(androidx.datastore.preferences.protobuf.k kVar, k9.e eVar, w1 w1Var, we.d dVar) {
        ((androidx.compose.ui.node.a) eVar.f25508d).G(kVar.e(0), kVar.e(1), kVar.e(2));
    }

    @Override // m0.z
    public final String b(int i4) {
        if (i4 == 0) {
            return "from";
        }
        if (i4 == 1) {
            return "to";
        }
        return i4 == 2 ? "count" : super.b(i4);
    }
}
