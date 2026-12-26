package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class z1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t.b1 f24792a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final t.b1 f24793b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final t.b1 f24794c;

    static {
        t.q qVar = new t.q(0.4f, 0.6f);
        f24792a = new t.b1(120, t.v.f32461a, 2);
        f24793b = new t.b1(150, qVar, 2);
        f24794c = new t.b1(120, qVar, 2);
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0009 A[PHI: r1
      0x0009: PHI (r1v1 t.b1) = (r1v0 t.b1), (r1v0 t.b1), (r1v0 t.b1), (r1v2 t.b1), (r1v2 t.b1), (r1v2 t.b1), (r1v2 t.b1) binds: [B:18:0x0020, B:21:0x0025, B:27:0x0031, B:5:0x0007, B:8:0x000d, B:11:0x0012, B:14:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    public static final Object a(t.b bVar, float f10, w.j jVar, w.j jVar2, cg.c cVar) {
        t.b1 b1Var;
        t.b1 b1Var2 = null;
        if (jVar2 != null) {
            boolean z2 = jVar2 instanceof w.m;
            b1Var = f24792a;
            if (z2 || (jVar2 instanceof w.b) || (jVar2 instanceof w.h) || (jVar2 instanceof w.d)) {
                b1Var2 = b1Var;
            }
        } else if (jVar != null) {
            boolean z8 = jVar instanceof w.m;
            b1Var = f24793b;
            if (z8 || (jVar instanceof w.b)) {
                b1Var2 = b1Var;
            } else if (jVar instanceof w.h) {
                b1Var2 = f24794c;
            } else if (jVar instanceof w.d) {
                b1Var2 = b1Var;
            }
        }
        if (b1Var2 != null) {
            Object objC = t.b.c(bVar, new m2.e(f10), b1Var2, cVar);
            if (objC == bg.a.f2840a) {
                return objC;
            }
        } else {
            Object objE = bVar.e(cVar, new m2.e(f10));
            if (objE == bg.a.f2840a) {
                return objE;
            }
        }
        return vf.r.f34459a;
    }
}
