package m0;

import l0.w1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h extends z {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final h f28047c;

    static {
        int i4 = 0;
        f28047c = new h(i4, i4, 3);
    }

    @Override // m0.z
    public final void a(androidx.datastore.preferences.protobuf.k kVar, k9.e eVar, w1 w1Var, we.d dVar) {
        while (true) {
            int i4 = w1Var.f26466t;
            if ((i4 < 0 && w1Var.f26465s > 0) || i4 == 0) {
                break;
            }
            w1Var.B();
            if (l0.p.p(w1Var.f26449b, w1Var.n(w1Var.f26466t))) {
                eVar.r();
            }
            w1Var.h();
        }
        w1Var.h();
    }
}
