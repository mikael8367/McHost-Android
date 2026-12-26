package bf;

import android.content.Context;
import cf.n5;
import com.fatfrog.mchost.R;
import j0.a7;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h2 f2515b;

    public /* synthetic */ k(h2 h2Var, int i4) {
        this.f2514a = i4;
        this.f2515b = h2Var;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0125  */
    /* JADX WARN: Code duplicated, block: B:55:0x0178  */
    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        String str;
        String str2;
        Object objI;
        Object objI2;
        switch (this.f2514a) {
            case 0:
                h2 h2Var = this.f2515b;
                l0.o oVar = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    a7.b(qf.c.b(new Object[]{h2Var.f2474b}, R.string.t_16393051b1, "Add %1$s?"), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 0, 0, 131070);
                }
                break;
            case 1:
                h2 h2Var2 = this.f2515b;
                l0.o oVar2 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    a7.b(qf.c.b(new Object[]{h2Var2.f2474b}, R.string.t_16393051b1, "Add %1$s?"), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar2, 0, 0, 131070);
                }
                break;
            default:
                h2 h2Var3 = this.f2515b;
                l0.o oVar3 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar3.E()) {
                    oVar3.Q();
                } else {
                    oVar3.W(-483455358);
                    x0.l lVar = x0.l.f35300a;
                    q1.h0 h0VarA = x.s.a(x.i.f35176c, x0.b.H, oVar3);
                    oVar3.W(-1323940314);
                    int i4 = oVar3.P;
                    l0.e1 e1VarO = oVar3.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar = s1.j.f31843b;
                    t0.a aVarH = q1.v0.h(lVar);
                    oVar3.Z();
                    if (oVar3.O) {
                        oVar3.n(iVar);
                    } else {
                        oVar3.l0();
                    }
                    l0.p.V(h0VarA, s1.j.f31847f, oVar3);
                    l0.p.V(e1VarO, s1.j.f31846e, oVar3);
                    s1.h hVar = s1.j.f31848g;
                    if (oVar3.O || !kotlin.jvm.internal.m.a(oVar3.M(), Integer.valueOf(i4))) {
                        l.c.r(i4, oVar3, i4, hVar);
                    }
                    boolean z2 = false;
                    l.c.s(0, aVarH, new l0.r1(oVar3), oVar3, 2058660585);
                    oVar3.W(1996429209);
                    for (g2 g2Var : g2.C) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(h2Var3.f2475c.contains(g2Var) ? "✓" : "—");
                        sb2.append(' ');
                        sb2.append(a.o(g2Var));
                        l0.o oVar4 = oVar3;
                        a7.b(sb2.toString(), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar4, 0, 0, 131070);
                        z2 = z2;
                        oVar3 = oVar4;
                    }
                    boolean z8 = z2;
                    oVar3.s(z8);
                    Context context = qf.c.f30553c;
                    if (context != null) {
                        try {
                            objI2 = context.getString(R.string.si_owner_sees);
                        } catch (Throwable th2) {
                            objI2 = n5.i(th2);
                        }
                        if (objI2 instanceof vf.h) {
                            objI2 = null;
                        }
                        str = (String) objI2;
                        if (str == null) {
                            str = "The owner will see the name of your McHost account.";
                        }
                    } else {
                        str = "The owner will see the name of your McHost account.";
                    }
                    l0.o oVar5 = oVar3;
                    a7.b(str, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar5, 384, 0, 131066);
                    l0.o oVar6 = oVar5;
                    if (h2Var3.f2475c.contains(g2.f2453e)) {
                        oVar6.W(1996437015);
                        Context context2 = qf.c.f30553c;
                        if (context2 != null) {
                            try {
                                objI = context2.getString(R.string.t_82877f27b3);
                            } catch (Throwable th3) {
                                objI = n5.i(th3);
                            }
                            str2 = (String) (objI instanceof vf.h ? null : objI);
                            if (str2 == null) {
                                str2 = "Console commands have administrator-level power inside Minecraft.";
                            }
                        } else {
                            str2 = "Console commands have administrator-level power inside Minecraft.";
                        }
                        a7.b(str2, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar6, 0, 0, 131070);
                        oVar6 = oVar6;
                    } else {
                        oVar6.W(1760131214);
                    }
                    oVar6.s(z8);
                    l.c.w(oVar6, z8, true, z8, z8);
                }
                break;
        }
        return vf.r.f34459a;
    }
}
