package ug;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j0 f33552a;

    static {
        String property;
        j0 j0Var;
        int i4 = zg.t.f37553a;
        try {
            property = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property != null ? Boolean.parseBoolean(property) : false) {
            bh.e eVar = p0.f33590a;
            vg.d dVar = zg.n.f37547a;
            vg.d dVar2 = dVar.f34468e;
            j0Var = dVar;
            if (dVar == null) {
                j0Var = f0.E;
            }
        } else {
            j0Var = f0.E;
        }
        f33552a = j0Var;
    }
}
