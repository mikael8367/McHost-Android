package x9;

import com.google.android.gms.internal.ads.hc;
import com.google.android.gms.internal.measurement.s8;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35620a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g4 f35621b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p1 f35622c;

    public /* synthetic */ l1(p1 p1Var, g4 g4Var, int i4) {
        this.f35620a = i4;
        this.f35621b = g4Var;
        this.f35622c = p1Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        switch (this.f35620a) {
            case 0:
                p1 p1Var = this.f35622c;
                p1Var.f35676a.V();
                z3 z3Var = p1Var.f35676a;
                z3Var.h().x();
                z3Var.l0();
                g4 g4Var = this.f35621b;
                w8.z.h(g4Var);
                String str = g4Var.f35544a;
                w8.z.e(str);
                int i4 = 0;
                if (z3Var.e0().K(null, e0.f35505y0)) {
                    z3Var.f().getClass();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    int iH = z3Var.e0().H(null, e0.h0);
                    z3Var.e0();
                    long jLongValue = jCurrentTimeMillis - ((Long) e0.f35461e.a(null)).longValue();
                    while (i4 < iH && z3Var.I(jLongValue, null)) {
                        i4++;
                    }
                } else {
                    z3Var.e0();
                    long jIntValue = ((Integer) e0.f35478l.a(null)).intValue();
                    while (i4 < jIntValue && z3Var.I(0L, str)) {
                        i4++;
                    }
                }
                if (z3Var.e0().K(null, e0.f35507z0)) {
                    z3Var.h().x();
                    z3Var.H();
                }
                w3 w3Var = z3Var.F;
                int i10 = hc.i(g4Var.f35545a0);
                w3Var.x();
                if (i10 == 2 && !w3.A(str)) {
                    d1 d1Var = w3Var.f35702b.f35874a;
                    z3.T(d1Var);
                    s8 s8VarL = d1Var.L(str);
                    if (s8VarL != null && s8VarL.H() && !s8VarL.I().u().isEmpty()) {
                        z3Var.c().J.f(str, "[sgtm] Going background, trigger client side upload. appId");
                        z3Var.f().getClass();
                        z3Var.r(System.currentTimeMillis(), str);
                        break;
                    }
                }
                break;
            case 1:
                p1 p1Var2 = this.f35622c;
                p1Var2.f35676a.V();
                z3 z3Var2 = p1Var2.f35676a;
                z3Var2.h().x();
                z3Var2.l0();
                g4 g4Var2 = this.f35621b;
                w8.z.e(g4Var2.f35544a);
                z3Var2.c0(g4Var2);
                break;
            case 2:
                p1 p1Var3 = this.f35622c;
                p1Var3.f35676a.V();
                z3 z3Var3 = p1Var3.f35676a;
                z3Var3.h().x();
                z3Var3.l0();
                g4 g4Var3 = this.f35621b;
                w8.z.e(g4Var3.f35544a);
                z3Var3.m0(g4Var3);
                z3Var3.n0(g4Var3);
                break;
            default:
                z3 z3Var4 = this.f35622c.f35676a;
                z3Var4.V();
                z3Var4.m0(this.f35621b);
                break;
        }
    }
}
