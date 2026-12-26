package af;

import android.content.Context;
import cf.a5;
import cf.n5;
import com.fatfrog.mchost.R;
import j0.a7;
import j0.c7;
import j0.d7;
import lf.x6;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c1 implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ xe.g f477b;

    public /* synthetic */ c1(xe.g gVar, int i4) {
        this.f476a = i4;
        this.f477b = gVar;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:104:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:106:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:108:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:116:0x0302  */
    /* JADX WARN: Code duplicated, block: B:120:0x0308  */
    /* JADX WARN: Code duplicated, block: B:121:0x030a  */
    /* JADX WARN: Code duplicated, block: B:99:0x02d2  */
    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        Context context;
        String strB;
        Object objI;
        String str;
        switch (this.f476a) {
            case 0:
                xe.g gVar = this.f477b;
                l0.o oVar = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    oVar.W(-483455358);
                    x0.l lVar = x0.l.f35300a;
                    q1.h0 h0VarA = x.s.a(x.i.f35176c, x0.b.H, oVar);
                    oVar.W(-1323940314);
                    int i4 = oVar.P;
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
                    if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i4))) {
                        l.c.r(i4, oVar, i4, hVar);
                    }
                    l.c.s(0, aVarH, new l0.r1(oVar), oVar, 2058660585);
                    a7.b(gVar.f35955b, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 0, 0, 131070);
                    if (!c.x(gVar) || gVar.f35958e != xe.k.f35995a || gVar.E != null) {
                        if (c.x(gVar)) {
                            String str2 = gVar.f35973u;
                            strB = qf.c.b(new Object[]{str2 != null ? str2 : ""}, R.string.t_ee40aaae52, "Paper %1$s");
                        } else {
                            context = qf.c.f30553c;
                            if (context != null) {
                                try {
                                    objI = context.getString(R.string.t_81fe1e7d06);
                                } catch (Throwable th2) {
                                    objI = n5.i(th2);
                                }
                                str = (String) (objI instanceof vf.h ? null : objI);
                                if (str == null) {
                                    strB = "Live Map not available for this server type yet";
                                } else {
                                    strB = str;
                                }
                            } else {
                                strB = "Live Map not available for this server type yet";
                            }
                        }
                        break;
                    } else {
                        String str3 = gVar.L;
                        if (str3 == null || !str3.equals("purpur")) {
                            str3 = null;
                        }
                        if (kotlin.jvm.internal.m.a(str3, "purpur")) {
                            String str4 = gVar.f35973u;
                            strB = qf.c.b(new Object[]{str4 != null ? str4 : ""}, R.string.t_744a8500e2, "Purpur %1$s");
                        } else if (c.x(gVar)) {
                            String str5 = gVar.f35973u;
                            strB = qf.c.b(new Object[]{str5 != null ? str5 : ""}, R.string.t_ee40aaae52, "Paper %1$s");
                        } else {
                            context = qf.c.f30553c;
                            if (context != null) {
                                objI = context.getString(R.string.t_81fe1e7d06);
                                str = (String) (objI instanceof vf.h ? null : objI);
                                if (str == null) {
                                    strB = "Live Map not available for this server type yet";
                                } else {
                                    strB = str;
                                }
                            } else {
                                strB = "Live Map not available for this server type yet";
                            }
                        }
                    }
                    a7.b(strB, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar.l(d7.f24060a)).f24017l, oVar, 0, 0, 65534);
                    l.c.w(oVar, false, true, false, false);
                }
                return vf.r.f34459a;
            case 1:
                xe.g gVar2 = this.f477b;
                l0.o oVar2 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    a7.b(l.c.n(new StringBuilder("This Paper/Purpur JAR needs to download Mojang and Paper setup files during its first start. McHost will allow that only for \""), gVar2.f35955b, "\" after you confirm."), null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar2, 384, 0, 131066);
                }
                return vf.r.f34459a;
            case 2:
                ((Integer) obj2).getClass();
                lf.x.u0(this.f477b, (l0.o) obj, l0.p.X(1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                lf.x.p(this.f477b, (l0.o) obj, l0.p.X(1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                lf.x.D(this.f477b, (l0.o) obj, l0.p.X(1));
                break;
            case 5:
                ((Integer) obj2).getClass();
                lf.x.q(this.f477b, (l0.o) obj, l0.p.X(1));
                break;
            case 6:
                ((Integer) obj2).getClass();
                lf.x.D0(this.f477b, (l0.o) obj, l0.p.X(1));
                break;
            case 7:
                xe.g gVar3 = this.f477b;
                l0.o oVar3 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar3.E()) {
                    oVar3.Q();
                } else {
                    c.t(gVar3, null, oVar3, 0);
                }
                return vf.r.f34459a;
            case 8:
                xe.g gVar4 = this.f477b;
                l0.o oVar4 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar4.E()) {
                    oVar4.Q();
                } else {
                    oVar4.W(1564535641);
                    String str6 = "bedrock-card-" + gVar4.f35954a;
                    oVar4.W(1890788296);
                    androidx.lifecycle.h1 h1VarA = m4.b.a(oVar4);
                    if (h1VarA == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    }
                    androidx.lifecycle.c1 c1VarH = cf.e1.h(h1VarA, oVar4);
                    oVar4.W(1729797275);
                    androidx.lifecycle.z0 z0VarA = a5.A(lf.j.class, h1VarA, str6, c1VarH, h1VarA instanceof androidx.lifecycle.j ? ((androidx.lifecycle.j) h1VarA).getDefaultViewModelCreationExtras() : l4.a.f26537b, oVar4);
                    oVar4.s(false);
                    oVar4.s(false);
                    lf.x.d(gVar4, (lf.j) z0VarA, oVar4, 0);
                    oVar4.s(false);
                }
                return vf.r.f34459a;
            case 9:
                xe.g gVar5 = this.f477b;
                l0.o oVar5 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar5.E()) {
                    oVar5.Q();
                } else {
                    a7.b(qf.c.b(new Object[]{gVar5.f35955b}, R.string.t_0c6013a52a, "Delete \"%1$s\"?"), null, d1.u.f19345c, 0L, f2.s.D, null, 0L, null, 0L, 0, false, 0, 0, null, oVar5, 196992, 0, 131034);
                }
                return vf.r.f34459a;
            default:
                xe.g gVar6 = this.f477b;
                l0.o oVar6 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar6.E()) {
                    oVar6.Q();
                } else {
                    x6.v(gVar6, null, oVar6, 0);
                }
                return vf.r.f34459a;
        }
        return vf.r.f34459a;
    }

    public /* synthetic */ c1(xe.g gVar, int i4, int i10) {
        this.f476a = i10;
        this.f477b = gVar;
    }
}
