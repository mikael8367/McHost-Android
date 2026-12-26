package m0;

import l0.w1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v extends z {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final v f28064c;

    static {
        int i4 = 1;
        f28064c = new v(0, i4, i4);
    }

    @Override // m0.z
    public final void a(androidx.datastore.preferences.protobuf.k kVar, k9.e eVar, w1 w1Var, we.d dVar) {
        w1Var.G(kVar.f(0));
    }

    @Override // m0.z
    public final String c(int i4) {
        return i4 == 0 ? "data" : super.c(i4);
    }
}
