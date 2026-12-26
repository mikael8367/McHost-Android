package m0;

import l0.w1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x extends z {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final x f28066c = new x(1, 0, 2);

    @Override // m0.z
    public final void a(androidx.datastore.preferences.protobuf.k kVar, k9.e eVar, w1 w1Var, we.d dVar) {
        int iE = kVar.e(0);
        for (int i4 = 0; i4 < iE; i4++) {
            eVar.r();
        }
    }

    @Override // m0.z
    public final String b(int i4) {
        return i4 == 0 ? "count" : super.b(i4);
    }
}
