package jf;

import android.content.Context;
import androidx.compose.foundation.layout.LayoutWeightElement;
import cf.n5;
import com.fatfrog.mchost.R;
import j0.a7;
import j0.c7;
import j0.d7;
import l0.e1;
import l0.i2;
import lf.a4;
import lf.x;
import of.f0;
import q1.h0;
import q1.v0;
import vf.r;
import x.a1;
import x.s;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25013a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f25014b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f25015c;

    public /* synthetic */ b(int i4, Object obj, boolean z2) {
        this.f25013a = i4;
        this.f25014b = z2;
        this.f25015c = obj;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004c  */
    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        s1.h hVar;
        s1.h hVar2;
        s1.h hVar3;
        l0.o oVar;
        String str;
        Object objI;
        switch (this.f25013a) {
            case 0:
                ((Integer) obj2).getClass();
                c.b((x0.o) this.f25015c, this.f25014b, (l0.o) obj, l0.p.X(1));
                return r.f34459a;
            case 1:
                boolean z2 = this.f25014b;
                a4 a4Var = (a4) this.f25015c;
                l0.o oVar2 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    x0.l lVar = x0.l.f35300a;
                    float f10 = 4;
                    x0.o oVarK = androidx.compose.foundation.layout.a.k(androidx.compose.foundation.layout.c.c(lVar, 1.0f), 8, f10);
                    x0.f fVar = x0.b.F;
                    x.d dVar = x.i.f35174a;
                    x.f fVar2 = new x.f(f10);
                    oVar2.W(693286680);
                    h0 h0VarA = a1.a(fVar2, fVar, oVar2);
                    oVar2.W(-1323940314);
                    int i4 = oVar2.P;
                    e1 e1VarO = oVar2.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar = s1.j.f31843b;
                    t0.a aVarH = v0.h(oVarK);
                    oVar2.Z();
                    if (oVar2.O) {
                        oVar2.n(iVar);
                    } else {
                        oVar2.l0();
                    }
                    s1.h hVar4 = s1.j.f31847f;
                    l0.p.V(h0VarA, hVar4, oVar2);
                    s1.h hVar5 = s1.j.f31846e;
                    l0.p.V(e1VarO, hVar5, oVar2);
                    s1.h hVar6 = s1.j.f31848g;
                    if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i4))) {
                        l.c.r(i4, oVar2, i4, hVar6);
                    }
                    l.c.v(oVar2, aVarH, oVar2, 0, 2058660585);
                    if (z2) {
                        oVar2.W(1198164960);
                        h1.f fVar3 = a4Var.f26674d;
                        if (fVar3 == null) {
                            oVar2.W(-1511591903);
                            oVar2.s(false);
                            hVar = hVar5;
                            hVar2 = hVar6;
                            hVar3 = hVar4;
                        } else {
                            oVar2.W(-1511591902);
                            hVar2 = hVar6;
                            hVar3 = hVar4;
                            hVar = hVar5;
                            f0.g(fVar3, null, androidx.compose.foundation.layout.c.l(lVar, 14), of.k.f28743u, oVar2, 3504, 0);
                            oVar2.s(false);
                        }
                    } else {
                        hVar = hVar5;
                        hVar2 = hVar6;
                        hVar3 = hVar4;
                        oVar2.W(-1511522710);
                    }
                    oVar2.s(false);
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                    }
                    x0.o oVarC = androidx.compose.foundation.layout.c.c(new LayoutWeightElement(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true), 1.0f);
                    x.c cVar = x.i.f35179f;
                    oVar2.W(-483455358);
                    h0 h0VarA2 = s.a(cVar, x0.b.H, oVar2);
                    oVar2.W(-1323940314);
                    int i10 = oVar2.P;
                    e1 e1VarO2 = oVar2.o();
                    t0.a aVarH2 = v0.h(oVarC);
                    oVar2.Z();
                    if (oVar2.O) {
                        oVar2.n(iVar);
                    } else {
                        oVar2.l0();
                    }
                    l0.p.V(h0VarA2, hVar3, oVar2);
                    l0.p.V(e1VarO2, hVar, oVar2);
                    if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i10))) {
                        l.c.r(i10, oVar2, i10, hVar2);
                    }
                    l.c.v(oVar2, aVarH2, oVar2, 0, 2058660585);
                    String str2 = a4Var.f26671a;
                    i2 i2Var = d7.f24060a;
                    a7.b(str2, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 2, false, 2, 0, ((c7) oVar2.l(i2Var)).f24020o, oVar2, 384, 3120, 55290);
                    a7.b(a4Var.f26672b, null, a4Var.f26673c, 0L, f2.s.D, null, 0L, null, 0L, 0, false, 1, 0, ((c7) oVar2.l(i2Var)).f24015i, oVar2, 196608, 3072, 57306);
                    l.c.w(oVar2, false, true, false, false);
                    l.c.w(oVar2, false, true, false, false);
                }
                return r.f34459a;
            default:
                boolean z8 = this.f25014b;
                xe.i iVar2 = (xe.i) this.f25015c;
                l0.o oVar3 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar3.E()) {
                    if (z8) {
                        oVar3.W(1896889347);
                        Context context = qf.c.f30553c;
                        if (context != null) {
                            try {
                                objI = context.getString(R.string.t_71de3bee71);
                            } catch (Throwable th2) {
                                objI = n5.i(th2);
                            }
                            if (objI instanceof vf.h) {
                                objI = null;
                            }
                            str = (String) objI;
                            if (str == null) {
                                str = "STOPPING…";
                            }
                        } else {
                            str = "STOPPING…";
                        }
                        a7.b(str, null, of.k.f28746x, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar3.l(d7.f24060a)).f24020o, oVar3, 384, 0, 65530);
                        oVar = oVar3;
                    } else {
                        oVar = oVar3;
                        oVar.W(1896894028);
                        x.E0(iVar2, oVar, 0);
                    }
                    oVar.s(false);
                    break;
                } else {
                    oVar3.Q();
                }
                return r.f34459a;
        }
    }

    public /* synthetic */ b(x0.o oVar, boolean z2, int i4) {
        this.f25013a = 0;
        this.f25015c = oVar;
        this.f25014b = z2;
    }
}
