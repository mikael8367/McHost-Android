package m0;

import java.util.ArrayList;
import l0.n1;
import l0.w1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p extends z {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p f28058c;

    static {
        int i4 = 1;
        f28058c = new p(0, i4, i4);
    }

    @Override // m0.z
    public final void a(androidx.datastore.preferences.protobuf.k kVar, k9.e eVar, w1 w1Var, we.d dVar) {
        ((ArrayList) dVar.f34991c).add((n1) kVar.f(0));
    }

    @Override // m0.z
    public final String c(int i4) {
        return i4 == 0 ? "value" : super.c(i4);
    }
}
