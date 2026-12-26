package lf;

import android.content.Context;
import com.fatfrog.mchost.R;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e0 implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26857a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ File f26858b;

    public /* synthetic */ e0(File file, int i4) {
        this.f26857a = i4;
        this.f26858b = file;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x013a  */
    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        String str;
        Object objI;
        switch (this.f26857a) {
            case 0:
                File file = this.f26858b;
                l0.o oVar = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    x0.e eVar = x0.b.I;
                    oVar.W(-483455358);
                    x0.l lVar = x0.l.f35300a;
                    q1.h0 h0VarA = x.s.a(x.i.f35176c, eVar, oVar);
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
                    String name = file.getName();
                    kotlin.jvm.internal.m.e(name, "getName(...)");
                    j0.a7.b(name, null, d1.u.f19345c, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar.l(j0.d7.f24060a)).f24015i, oVar, 384, 0, 65530);
                    Context context = qf.c.f30553c;
                    if (context != null) {
                        try {
                            objI = context.getString(R.string.t_3b9ba1a251);
                        } catch (Throwable th2) {
                            objI = cf.n5.i(th2);
                        }
                        if (objI instanceof vf.h) {
                            objI = null;
                        }
                        str = (String) objI;
                        if (str == null) {
                            str = "Editing";
                        }
                    } else {
                        str = "Editing";
                    }
                    a2.b0 b0Var = ((j0.c7) oVar.l(j0.d7.f24060a)).f24020o;
                    j0.a7.b(str, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, b0Var, oVar, 384, 0, 65530);
                    l.c.w(oVar, false, true, false, false);
                }
                break;
            default:
                File file2 = this.f26858b;
                l0.o oVar2 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    j0.a7.b(qf.c.b(new Object[]{file2.getName()}, R.string.t_48116e7994, "Permanently delete '%1$s'?"), null, d1.u.f19345c, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar2, 384, 0, 131066);
                }
                break;
        }
        return vf.r.f34459a;
    }
}
