package t;

import af.x2;
import kb.a2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p0 extends kotlin.jvm.internal.n implements kg.c {
    public static final p0 C;
    public static final p0 D;
    public static final p0 E;
    public static final p0 F;
    public static final p0 G;
    public static final p0 H;
    public static final p0 I;
    public static final p0 J;
    public static final p0 K;
    public static final p0 L;
    public static final p0 M;
    public static final p0 N;
    public static final p0 O;
    public static final p0 P;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p0 f32437b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p0 f32438c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p0 f32439d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final p0 f32440e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final p0 f32441f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32442a;

    static {
        int i4 = 1;
        f32437b = new p0(i4, 0);
        f32438c = new p0(i4, 1);
        f32439d = new p0(i4, 2);
        f32440e = new p0(i4, 3);
        f32441f = new p0(i4, 4);
        C = new p0(i4, 5);
        D = new p0(i4, 6);
        E = new p0(i4, 7);
        F = new p0(i4, 8);
        G = new p0(i4, 9);
        H = new p0(i4, 10);
        I = new p0(i4, 11);
        J = new p0(i4, 12);
        K = new p0(i4, 13);
        L = new p0(i4, 14);
        M = new p0(i4, 15);
        N = new p0(i4, 16);
        O = new p0(i4, 17);
        P = new p0(i4, 18);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p0(int i4, int i10) {
        super(i4);
        this.f32442a = i10;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        switch (this.f32442a) {
            case 0:
                return vf.r.f34459a;
            case 1:
                long j = ((m2.f) obj).f28104a;
                return new k(m2.f.a(j), m2.f.b(j));
            case 2:
                k kVar = (k) obj;
                return new m2.f(cf.f0.a(kVar.f32404a, kVar.f32405b));
            case 3:
                return new j(((m2.e) obj).f28101a);
            case 4:
                return new m2.e(((j) obj).f32396a);
            case 5:
                return new j(((Number) obj).floatValue());
            case 6:
                return Float.valueOf(((j) obj).f32396a);
            case 7:
                long j10 = ((m2.i) obj).f28112a;
                int i4 = m2.i.f28111c;
                return new k((int) (j10 >> 32), (int) (4294967295L & j10));
            case 8:
                k kVar2 = (k) obj;
                return new m2.i(cf.c1.a(x2.q(kVar2.f32404a), x2.q(kVar2.f32405b)));
            case 9:
                long j11 = ((m2.k) obj).f28117a;
                return new k((int) (j11 >> 32), (int) (4294967295L & j11));
            case 10:
                k kVar3 = (k) obj;
                return new m2.k(cf.e1.a(x2.q(kVar3.f32404a), x2.q(kVar3.f32405b)));
            case 11:
                return new j(((Number) obj).intValue());
            case 12:
                return Integer.valueOf((int) ((j) obj).f32396a);
            case 13:
                long j12 = ((c1.c) obj).f2940a;
                return new k(c1.c.d(j12), c1.c.e(j12));
            case 14:
                k kVar4 = (k) obj;
                return new c1.c(d9.a.a(kVar4.f32404a, kVar4.f32405b));
            case 15:
                c1.d dVar = (c1.d) obj;
                return new m(dVar.f2942a, dVar.f2943b, dVar.f2944c, dVar.f2945d);
            case 16:
                m mVar = (m) obj;
                return new c1.d(mVar.f32418a, mVar.f32419b, mVar.f32420c, mVar.f32421d);
            case 17:
                long j13 = ((c1.f) obj).f2957a;
                return new k(c1.f.d(j13), c1.f.b(j13));
            default:
                k kVar5 = (k) obj;
                return new c1.f(a2.a(kVar5.f32404a, kVar5.f32405b));
        }
    }
}
