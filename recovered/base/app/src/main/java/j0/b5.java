package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class b5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l0.i2 f23960a = new l0.i2(j1.D);

    public static final d1.m0 a(int i4, l0.o oVar) {
        a5 a5Var = (a5) oVar.l(f23960a);
        switch (t.f.d(i4)) {
            case 0:
                return a5Var.f23927e;
            case 1:
                return b(a5Var.f23927e);
            case 2:
                return a5Var.f23923a;
            case 3:
                return b(a5Var.f23923a);
            case 4:
                return c0.e.f2929a;
            case 5:
                return a5Var.f23926d;
            case 6:
                c0.d dVar = a5Var.f23926d;
                float f10 = (float) 0.0d;
                return c0.d.a(dVar, new c0.b(f10), null, new c0.b(f10), 6);
            case 7:
                return b(a5Var.f23926d);
            case 8:
                return a5Var.f23925c;
            case 9:
                return d1.h0.f19312a;
            case 10:
                return a5Var.f23924b;
            default:
                throw new bb.m(false);
        }
    }

    public static final c0.d b(c0.d dVar) {
        float f10 = (float) 0.0d;
        return c0.d.a(dVar, null, new c0.b(f10), new c0.b(f10), 3);
    }
}
