package kf;

import cf.m7;
import gf.l2;
import java.io.File;
import l0.t0;
import x.u0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f25968b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f25969c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f25970d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f25971e;

    public /* synthetic */ i(m7 m7Var, int i4, kg.a aVar, kg.a aVar2, int i10) {
        this.f25967a = 3;
        this.f25969c = m7Var;
        this.f25968b = i4;
        this.f25970d = aVar;
        this.f25971e = aVar2;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        int i4 = this.f25967a;
        int i10 = this.f25968b;
        vf.r rVar = vf.r.f34459a;
        Object obj3 = this.f25971e;
        Object obj4 = this.f25970d;
        Object obj5 = this.f25969c;
        switch (i4) {
            case 0:
                l2 l2Var = (l2) obj5;
                String str = (String) obj4;
                t0 t0Var = (t0) obj3;
                l0.o oVar = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    oVar.W(-1746271574);
                    boolean zI = oVar.i(l2Var) | oVar.g(str);
                    Object objM = oVar.M();
                    if (zI || objM == l0.k.f26310a) {
                        objM = new s(l2Var, str, t0Var, 0);
                        oVar.i0(objM);
                    }
                    oVar.s(false);
                    u0 u0Var = j0.n0.f24398a;
                    of.f0.a((kg.a) objM, null, false, null, j0.n0.a(of.k.A, 0L, 0L, 0L, oVar, 14), null, null, t0.f.b(oVar, 1569882958, new e(i10, 1)), oVar, 805306368, 494);
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                lf.x.f((kg.a) obj5, (kg.a) obj4, (t0.a) obj3, (l0.o) obj, l0.p.X(1 | i10));
                break;
            case 2:
                ((Integer) obj2).intValue();
                lf.x.v((File) obj5, (kg.a) obj4, (gf.i) obj3, (l0.o) obj, l0.p.X(1 | i10));
                break;
            case 3:
                ((Integer) obj2).getClass();
                int iX = l0.p.X(3121);
                lf.x.I0((m7) obj5, this.f25968b, (kg.a) obj4, (kg.a) obj3, (l0.o) obj, iX);
                break;
            default:
                ((Integer) obj2).intValue();
                lf.x.m0((gf.m) obj5, (gf.u) obj4, (kg.a) obj3, (l0.o) obj, l0.p.X(1 | i10));
                break;
        }
        return rVar;
    }

    public /* synthetic */ i(Object obj, Object obj2, Object obj3, int i4, int i10) {
        this.f25967a = i10;
        this.f25969c = obj;
        this.f25970d = obj2;
        this.f25971e = obj3;
        this.f25968b = i4;
    }
}
