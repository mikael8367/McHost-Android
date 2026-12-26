package d0;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k extends kotlin.jvm.internal.n implements kg.c {
    public static final k C;
    public static final k D;
    public static final k E;
    public static final k F;
    public static final k G;
    public static final k H;
    public static final k I;
    public static final k J;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final k f19098b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final k f19099c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final k f19100d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final k f19101e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final k f19102f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19103a;

    static {
        int i4 = 1;
        f19098b = new k(i4, 0);
        f19099c = new k(i4, 1);
        f19100d = new k(i4, 2);
        f19101e = new k(i4, 3);
        f19102f = new k(i4, 4);
        C = new k(i4, 5);
        D = new k(i4, 6);
        E = new k(i4, 7);
        F = new k(i4, 8);
        G = new k(i4, 9);
        H = new k(i4, 10);
        I = new k(i4, 11);
        J = new k(i4, 12);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k(int i4, int i10) {
        super(i4);
        this.f19103a = i10;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        int i4 = this.f19103a;
        vf.r rVar = vf.r.f34459a;
        switch (i4) {
            case 0:
                return rVar;
            case 1:
                return Long.valueOf(((Number) obj).longValue());
            case 2:
                return rVar;
            case 3:
                return rVar;
            case 4:
                return rVar;
            case 5:
                f0.i1 i1Var = (f0.i1) obj;
                long j = i1Var.f21344f;
                int i10 = a2.a0.f51c;
                return new g2.h(((int) (j & 4294967295L)) - z0.r((int) (j & 4294967295L), i1Var.f21345g.f79a), 0);
            case 6:
                f0.i1 i1Var2 = (f0.i1) obj;
                String str = i1Var2.f21345g.f79a;
                long j10 = i1Var2.f21344f;
                int i11 = a2.a0.f51c;
                int iO = z0.o((int) (j10 & 4294967295L), str);
                if (iO != -1) {
                    return new g2.h(0, iO - ((int) (i1Var2.f21344f & 4294967295L)));
                }
                return null;
            case 7:
                f0.i1 i1Var3 = (f0.i1) obj;
                Integer numD = i1Var3.d();
                if (numD == null) {
                    return null;
                }
                int iIntValue = numD.intValue();
                long j11 = i1Var3.f21344f;
                int i12 = a2.a0.f51c;
                return new g2.h(((int) (j11 & 4294967295L)) - iIntValue, 0);
            case 8:
                f0.i1 i1Var4 = (f0.i1) obj;
                Integer numC = i1Var4.c();
                if (numC == null) {
                    return null;
                }
                int iIntValue2 = numC.intValue();
                long j12 = i1Var4.f21344f;
                int i13 = a2.a0.f51c;
                return new g2.h(0, iIntValue2 - ((int) (j12 & 4294967295L)));
            case 9:
                f0.i1 i1Var5 = (f0.i1) obj;
                g2.o oVar = i1Var5.f21342d;
                a2.y yVar = i1Var5.f21341c;
                Integer numValueOf = yVar != null ? Integer.valueOf(oVar.b(yVar.k(yVar.g(oVar.e(a2.a0.e(i1Var5.f21344f)))))) : null;
                if (numValueOf == null) {
                    return null;
                }
                int iIntValue3 = numValueOf.intValue();
                long j13 = i1Var5.f21344f;
                int i14 = a2.a0.f51c;
                return new g2.h(((int) (j13 & 4294967295L)) - iIntValue3, 0);
            case 10:
                f0.i1 i1Var6 = (f0.i1) obj;
                Integer numB = i1Var6.b();
                if (numB == null) {
                    return null;
                }
                int iIntValue4 = numB.intValue();
                long j14 = i1Var6.f21344f;
                int i15 = a2.a0.f51c;
                return new g2.h(0, iIntValue4 - ((int) (j14 & 4294967295L)));
            case 11:
                List list = (List) obj;
                Object obj2 = list.get(1);
                kotlin.jvm.internal.m.d(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                v.r0 r0Var = ((Boolean) obj2).booleanValue() ? v.r0.f33811a : v.r0.f33812b;
                Object obj3 = list.get(0);
                kotlin.jvm.internal.m.d(obj3, "null cannot be cast to non-null type kotlin.Float");
                return new w1(r0Var, ((Float) obj3).floatValue());
            default:
                return rVar;
        }
    }
}
