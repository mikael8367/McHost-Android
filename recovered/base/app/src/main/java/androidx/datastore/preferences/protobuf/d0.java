package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d0 {
    public static x a(long j, Object obj) {
        x xVar = (x) k1.f1329c.h(j, obj);
        if (((b) xVar).f1260a) {
            return xVar;
        }
        v0 v0Var = (v0) xVar;
        int i4 = v0Var.f1402c;
        v0 v0VarD = v0Var.d(i4 == 0 ? 10 : i4 * 2);
        k1.o(obj, j, v0VarD);
        return v0VarD;
    }
}
