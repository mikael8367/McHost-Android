package m0;

import l0.w1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f extends z {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f28045c = new f(0, 2, 1);

    @Override // m0.z
    public final void a(androidx.datastore.preferences.protobuf.k kVar, k9.e eVar, w1 w1Var, we.d dVar) {
        ((kg.c) kVar.f(0)).invoke((l0.q) kVar.f(1));
    }

    @Override // m0.z
    public final String c(int i4) {
        if (i4 == 0) {
            return "anchor";
        }
        return i4 == 1 ? "composition" : super.c(i4);
    }
}
