package ef;

import android.content.Context;
import cf.n5;
import com.fatfrog.mchost.R;
import j0.a7;
import j0.c7;
import j0.d7;
import java.util.Locale;
import l0.i2;
import lf.x6;
import qf.d3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k1 implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21012a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f21013b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f21014c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f21015d;

    public /* synthetic */ k1(d3 d3Var, boolean z2, int i4) {
        this.f21015d = d3Var;
        this.f21013b = z2;
        this.f21014c = i4;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00df  */
    /* JADX WARN: Code duplicated, block: B:48:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:75:0x01ce  */
    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        String str;
        Object objI;
        String str2;
        Object objI2;
        Object objI3;
        switch (this.f21012a) {
            case 0:
                d3 d3Var = (d3) this.f21015d;
                boolean z2 = this.f21013b;
                int i4 = this.f21014c;
                l0.o oVar = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    x0.o oVarJ = androidx.compose.foundation.layout.a.j(x0.l.f35300a, 12);
                    x.d dVar = x.i.f35174a;
                    x.f fVar = new x.f(4);
                    oVar.W(-483455358);
                    q1.h0 h0VarA = x.s.a(fVar, x0.b.H, oVar);
                    oVar.W(-1323940314);
                    int i10 = oVar.P;
                    l0.e1 e1VarO = oVar.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar = s1.j.f31843b;
                    t0.a aVarH = q1.v0.h(oVarJ);
                    oVar.Z();
                    if (oVar.O) {
                        oVar.n(iVar);
                    } else {
                        oVar.l0();
                    }
                    l0.p.V(h0VarA, s1.j.f31847f, oVar);
                    l0.p.V(e1VarO, s1.j.f31846e, oVar);
                    s1.h hVar = s1.j.f31848g;
                    if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i10))) {
                        l.c.r(i10, oVar, i10, hVar);
                    }
                    l.c.s(0, aVarH, new l0.r1(oVar), oVar, 2058660585);
                    if (d3Var.b()) {
                        Context context = qf.c.f30553c;
                        if (context != null) {
                            try {
                                objI3 = context.getString(R.string.shop2_yearly);
                            } catch (Throwable th2) {
                                objI3 = n5.i(th2);
                            }
                            if (objI3 instanceof vf.h) {
                                objI3 = null;
                            }
                            str = (String) objI3;
                            if (str == null) {
                                str = "Yearly";
                            }
                        } else {
                            str = "Yearly";
                        }
                    } else {
                        Context context2 = qf.c.f30553c;
                        if (context2 != null) {
                            try {
                                objI = context2.getString(R.string.shop2_monthly);
                            } catch (Throwable th3) {
                                objI = n5.i(th3);
                            }
                            if (objI instanceof vf.h) {
                                objI = null;
                            }
                            str = (String) objI;
                            if (str == null) {
                                str = "Monthly";
                            }
                        } else {
                            str = "Monthly";
                        }
                    }
                    long j = z2 ? of.k.A : of.k.f28743u;
                    i2 i2Var = d7.f24060a;
                    a7.b(str, null, j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar.l(i2Var)).f24018m, oVar, 0, 0, 65530);
                    a7.b(d3Var.f30584b, null, d1.u.f19345c, 0L, f2.s.D, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar.l(i2Var)).f24013g, oVar, 196992, 0, 65498);
                    if (d3Var.f30586d > 0) {
                        oVar.W(358795994);
                        p1.f(qf.c.b(new Object[]{Integer.valueOf(d3Var.f30586d)}, R.string.shop2_trial, "%1$d days free"), oVar, 0);
                    } else {
                        oVar.W(-1762125167);
                    }
                    oVar.s(false);
                    if (!d3Var.b() || i4 <= 0) {
                        oVar.W(-1761942639);
                    } else {
                        oVar.W(358803928);
                        Locale locale = Locale.getDefault(Locale.Category.FORMAT);
                        kotlin.jvm.internal.m.e(locale, "getDefault(...)");
                        StringBuilder sb2 = new StringBuilder();
                        Context context3 = qf.c.f30553c;
                        if (context3 != null) {
                            try {
                                objI2 = context3.getString(R.string.shop2_best);
                            } catch (Throwable th4) {
                                objI2 = n5.i(th4);
                            }
                            str2 = (String) (objI2 instanceof vf.h ? null : objI2);
                            if (str2 == null) {
                                str2 = "Best value";
                            }
                        } else {
                            str2 = "Best value";
                        }
                        sb2.append(str2);
                        sb2.append('\n');
                        sb2.append(r1.e(i4, locale));
                        p1.f(sb2.toString(), oVar, 0);
                    }
                    oVar.s(false);
                    l.c.w(oVar, false, true, false, false);
                }
                break;
            default:
                boolean z8 = this.f21013b;
                t0.a aVar = (t0.a) this.f21015d;
                int i11 = this.f21014c;
                ((Integer) obj2).getClass();
                x6.w(z8, aVar, (l0.o) obj, l0.p.X(1 | i11));
                break;
        }
        return vf.r.f34459a;
    }

    public /* synthetic */ k1(boolean z2, t0.a aVar, int i4) {
        this.f21013b = z2;
        this.f21015d = aVar;
        this.f21014c = i4;
    }
}
