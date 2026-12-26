package s;

import cf.e1;
import d1.p0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c extends kotlin.jvm.internal.n implements kg.c {
    public static final c C;
    public static final c D;
    public static final c E;
    public static final c F;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f31689b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c f31690c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f31691d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f31692e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c f31693f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31694a;

    static {
        int i4 = 1;
        f31689b = new c(i4, 0);
        f31690c = new c(i4, 1);
        f31691d = new c(i4, 2);
        f31692e = new c(i4, 3);
        f31693f = new c(i4, 4);
        C = new c(i4, 5);
        D = new c(i4, 6);
        E = new c(i4, 7);
        F = new c(i4, 8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(int i4, int i10) {
        super(i4);
        this.f31694a = i10;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        switch (this.f31694a) {
            case 0:
                return obj;
            case 1:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return bool;
            case 2:
                long jB = d1.u.b(((d1.u) obj).f19351a, e1.d.f20459t);
                return new t.m(d1.u.e(jB), d1.u.i(jB), d1.u.h(jB), d1.u.f(jB));
            case 3:
                long j = ((p0) obj).f19340a;
                return new t.k(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)));
            case 4:
                t.k kVar = (t.k) obj;
                return new p0(d1.h0.i(kVar.f32404a, kVar.f32405b));
            case 5:
                return t.c.o(7, null);
            case 6:
                ((Number) obj).intValue();
                return 0;
            case 7:
                ((Number) obj).intValue();
                return 0;
            case 8:
                return x.f31779c;
            case 9:
                return new m2.k(e1.a((int) (((m2.k) obj).f28117a >> 32), 0));
            default:
                return new m2.k(e1.a((int) (((m2.k) obj).f28117a >> 32), 0));
        }
    }
}
