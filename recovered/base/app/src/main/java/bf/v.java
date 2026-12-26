package bf;

import android.content.Context;
import cf.l7;
import cf.m7;
import cf.n5;
import com.fatfrog.mchost.R;
import j0.a7;
import j0.c7;
import j0.d7;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class v implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2756a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f2757b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2758c;

    public /* synthetic */ v(int i4, int i10, x0.o oVar) {
        this.f2756a = 1;
        this.f2757b = i4;
        this.f2758c = oVar;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00cf  */
    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        String strB;
        Object objI;
        switch (this.f2756a) {
            case 0:
                kg.a aVar = (kg.a) this.f2758c;
                int i4 = this.f2757b;
                ((Integer) obj2).intValue();
                a.f(aVar, (l0.o) obj, l0.p.X(1 | i4));
                break;
            case 1:
                ((Integer) obj2).getClass();
                gf.c3.m(this.f2757b, (x0.o) this.f2758c, (l0.o) obj, l0.p.X(1));
                break;
            default:
                m7 m7Var = (m7) this.f2758c;
                int i10 = this.f2757b;
                l0.o oVar = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar.E()) {
                    x.d dVar = x.i.f35174a;
                    x.f fVar = new x.f(12);
                    oVar.W(-483455358);
                    x0.l lVar = x0.l.f35300a;
                    q1.h0 h0VarA = x.s.a(fVar, x0.b.H, oVar);
                    oVar.W(-1323940314);
                    int i11 = oVar.P;
                    l0.e1 e1VarO = oVar.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar = s1.j.f31843b;
                    t0.a aVarH = q1.v0.h(lVar);
                    oVar.Z();
                    if (oVar.O) {
                        oVar.n(iVar);
                    } else {
                        oVar.l0();
                    }
                    l0.p.V(h0VarA, s1.j.f31847f, oVar);
                    l0.p.V(e1VarO, s1.j.f31846e, oVar);
                    s1.h hVar = s1.j.f31848g;
                    if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i11))) {
                        l.c.r(i11, oVar, i11, hVar);
                    }
                    l.c.s(0, aVarH, new l0.r1(oVar), oVar, 2058660585);
                    lf.x.Z(m7Var, null, oVar, 0);
                    if (m7Var.f4309a == l7.f4213d) {
                        strB = qf.c.b(new Object[]{Integer.valueOf(i10)}, R.string.c109m_try_body_ram, "This phone has %1$d GB of RAM. The pack will most likely not start on it.");
                    } else {
                        Context context = qf.c.f30553c;
                        if (context != null) {
                            try {
                                objI = context.getString(R.string.c109m_try_body);
                            } catch (Throwable th2) {
                                objI = n5.i(th2);
                            }
                            String str = (String) (objI instanceof vf.h ? null : objI);
                            if (str == null) {
                                strB = "It will most likely not start on McHost.";
                            } else {
                                strB = str;
                            }
                        } else {
                            strB = "It will most likely not start on McHost.";
                        }
                    }
                    a7.b(strB, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar.l(d7.f24060a)).f24016k, oVar, 384, 0, 65530);
                    l.c.w(oVar, false, true, false, false);
                    break;
                } else {
                    oVar.Q();
                }
                return vf.r.f34459a;
        }
        return vf.r.f34459a;
    }

    public /* synthetic */ v(Object obj, int i4, int i10) {
        this.f2756a = i10;
        this.f2758c = obj;
        this.f2757b = i4;
    }
}
