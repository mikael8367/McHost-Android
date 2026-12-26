package m0;

import l0.w1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s extends z {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final s f28061c;

    static {
        int i4 = 0;
        f28061c = new s(i4, i4, 3);
    }

    @Override // m0.z
    public final void a(androidx.datastore.preferences.protobuf.k kVar, k9.e eVar, w1 w1Var, we.d dVar) {
        if (w1Var.f26459m != 0) {
            l0.p.z("Cannot reset when inserting");
            throw null;
        }
        w1Var.w();
        w1Var.f26464r = 0;
        w1Var.f26465s = w1Var.l() - w1Var.f26454g;
        w1Var.f26455h = 0;
        w1Var.f26456i = 0;
        w1Var.f26460n = 0;
    }
}
