package m0;

import l0.t1;
import l0.w1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m extends z {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final m f28055c = new m(0, 3, 1);

    @Override // m0.z
    public final void a(androidx.datastore.preferences.protobuf.k kVar, k9.e eVar, w1 w1Var, we.d dVar) {
        t1 t1Var = (t1) kVar.f(1);
        l0.c cVar = (l0.c) kVar.f(0);
        b bVar = (b) kVar.f(2);
        w1 w1VarE = t1Var.e();
        try {
            if (!bVar.f28041b.d()) {
                l0.p.z("FixupList has pending fixup operations that were not realized. Were there mismatched insertNode() and endNodeInsert() calls?");
                throw null;
            }
            bVar.f28040a.c(eVar, w1VarE, dVar);
            w1VarE.e();
            w1Var.d();
            cVar.getClass();
            w1Var.r(t1Var, t1Var.a(cVar));
            w1Var.i();
        } catch (Throwable th2) {
            w1VarE.e();
            throw th2;
        }
    }

    @Override // m0.z
    public final String c(int i4) {
        if (i4 == 0) {
            return "anchor";
        }
        if (i4 == 1) {
            return "from";
        }
        return i4 == 2 ? "fixups" : super.c(i4);
    }
}
