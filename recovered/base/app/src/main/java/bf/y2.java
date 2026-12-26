package bf;

import android.content.Context;
import cf.n5;
import com.fatfrog.mchost.R;
import j0.a7;
import j0.c7;
import j0.d7;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class y2 implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g3 f2822a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p3 f2823b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f2824c;

    public y2(g3 g3Var, p3 p3Var, l0.t0 t0Var) {
        this.f2822a = g3Var;
        this.f2823b = p3Var;
        this.f2824c = t0Var;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x008a  */
    /* JADX WARN: Code duplicated, block: B:48:0x0180  */
    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        String strB;
        Object objI;
        l0.o0 o0Var;
        boolean z2;
        String str;
        Object objI2;
        x.t BlockCard = (x.t) obj;
        l0.o oVar = (l0.o) obj2;
        int iIntValue = ((Number) obj3).intValue();
        l0.o0 o0Var2 = l0.k.f26310a;
        kotlin.jvm.internal.m.f(BlockCard, "$this$BlockCard");
        if ((iIntValue & 17) == 16 && oVar.E()) {
            oVar.Q();
        } else {
            g3 g3Var = this.f2822a;
            a.l(g3Var.f2457c, a.p(g3Var.f2458d), this.f2822a.f2460f, oVar, 0);
            x0.l lVar = x0.l.f35300a;
            we.c.c(oVar, androidx.compose.foundation.layout.c.g(lVar, 8));
            g3 g3Var2 = this.f2822a;
            String str2 = g3Var2.f2462h;
            String str3 = g3Var2.f2461g;
            if (str2.equals("ONLINE")) {
                Set set = i.f2480a;
                strB = qf.c.b(new Object[]{i.d(str3)}, R.string.t_60726013e7, "Host connected · %1$s");
            } else {
                Context context = qf.c.f30553c;
                if (context != null) {
                    try {
                        objI = context.getString(R.string.t_2a6a02416d);
                    } catch (Throwable th2) {
                        objI = n5.i(th2);
                    }
                    if (objI instanceof vf.h) {
                        objI = null;
                    }
                    strB = (String) objI;
                    if (strB == null) {
                        strB = "Host not connected · a wake-up request may be attempted";
                    }
                } else {
                    strB = "Host not connected · a wake-up request may be attempted";
                }
            }
            long j = of.k.f28743u;
            l0.i2 i2Var = d7.f24060a;
            a7.b(strB, null, j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar.l(i2Var)).f24017l, oVar, 384, 0, 65530);
            l0.o oVar2 = oVar;
            if (this.f2822a.f2463i.isEmpty()) {
                o0Var = o0Var2;
                z2 = false;
                oVar2.W(263086424);
            } else {
                oVar2.W(-822800806);
                Set set2 = this.f2822a.f2463i;
                oVar2.W(1849434622);
                Object objM = oVar2.M();
                if (objM == o0Var2) {
                    objM = x2.f2804b;
                    oVar2.i0(objM);
                }
                oVar2.s(false);
                o0Var = o0Var2;
                z2 = false;
                a7.b(wf.m.s0(set2, " · ", null, null, (kg.c) objM, 30), null, j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(i2Var)).f24017l, oVar2, 384, 0, 65530);
                oVar2 = oVar2;
            }
            oVar2.s(z2);
            we.c.c(oVar2, androidx.compose.foundation.layout.c.g(lVar, 10));
            Context context2 = qf.c.f30553c;
            if (context2 != null) {
                try {
                    objI2 = context2.getString(R.string.t_cf9b77061f);
                } catch (Throwable th3) {
                    objI2 = n5.i(th3);
                }
                str = (String) (objI2 instanceof vf.h ? null : objI2);
                if (str == null) {
                    str = "Open";
                }
            } else {
                str = "Open";
            }
            String str4 = str;
            oVar2.W(-1746271574);
            boolean zI = oVar2.i(this.f2822a) | oVar2.i(this.f2823b);
            g3 g3Var3 = this.f2822a;
            p3 p3Var = this.f2823b;
            l0.t0 t0Var = this.f2824c;
            Object objM2 = oVar2.M();
            if (zI || objM2 == o0Var) {
                objM2 = new af.l1(2, (Object) g3Var3, (Object) p3Var, t0Var);
                oVar2.i0(objM2);
            }
            oVar2.s(z2);
            of.l.b(str4, (kg.a) objM2, androidx.compose.foundation.layout.c.f1153a, of.a.Stone, n5.l(), false, 44, false, false, oVar2, 1576320, 416);
        }
        return vf.r.f34459a;
    }
}
