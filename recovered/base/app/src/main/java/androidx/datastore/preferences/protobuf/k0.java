package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k0 {
    public static j0 a(Object obj, Object obj2) {
        j0 j0VarD = (j0) obj;
        j0 j0Var = (j0) obj2;
        if (!j0Var.isEmpty()) {
            if (!j0VarD.f1320a) {
                j0VarD = j0VarD.d();
            }
            j0VarD.c();
            if (!j0Var.isEmpty()) {
                j0VarD.putAll(j0Var);
            }
        }
        return j0VarD;
    }
}
