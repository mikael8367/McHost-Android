package lf;

import androidx.compose.foundation.layout.LayoutWeightElement;
import com.fatfrog.mchost.R;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h4 implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27002a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kg.c f27003b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ df.b f27004c;

    public /* synthetic */ h4(int i4, df.b bVar, kg.c cVar) {
        this.f27004c = bVar;
        this.f27003b = cVar;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        switch (this.f27002a) {
            case 0:
                ((Integer) obj2).getClass();
                x.b(this.f27004c, this.f27003b, (l0.o) obj, l0.p.X(1));
                return vf.r.f34459a;
            default:
                l0.o oVar = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    float f10 = 2;
                    x0.o oVarM = androidx.compose.foundation.layout.a.m(androidx.compose.foundation.layout.c.f1153a, 12, f10, 4, f10);
                    x0.f fVar = x0.b.F;
                    oVar.W(693286680);
                    q1.h0 h0VarA = x.a1.a(x.i.f35174a, fVar, oVar);
                    oVar.W(-1323940314);
                    int i4 = oVar.P;
                    l0.e1 e1VarO = oVar.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar = s1.j.f31843b;
                    t0.a aVarH = q1.v0.h(oVarM);
                    oVar.Z();
                    if (oVar.O) {
                        oVar.n(iVar);
                    } else {
                        oVar.l0();
                    }
                    s1.h hVar = s1.j.f31847f;
                    l0.p.V(h0VarA, hVar, oVar);
                    s1.h hVar2 = s1.j.f31846e;
                    l0.p.V(e1VarO, hVar2, oVar);
                    s1.h hVar3 = s1.j.f31848g;
                    if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i4))) {
                        l.c.r(i4, oVar, i4, hVar3);
                    }
                    l.c.v(oVar, aVarH, oVar, 0, 2058660585);
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                    }
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                    oVar.W(-483455358);
                    q1.h0 h0VarA2 = x.s.a(x.i.f35176c, x0.b.H, oVar);
                    oVar.W(-1323940314);
                    int i10 = oVar.P;
                    l0.e1 e1VarO2 = oVar.o();
                    t0.a aVarH2 = q1.v0.h(layoutWeightElement);
                    oVar.Z();
                    if (oVar.O) {
                        oVar.n(iVar);
                    } else {
                        oVar.l0();
                    }
                    l0.p.V(h0VarA2, hVar, oVar);
                    l0.p.V(e1VarO2, hVar2, oVar);
                    if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i10))) {
                        l.c.r(i10, oVar, i10, hVar3);
                    }
                    l.c.v(oVar, aVarH2, oVar, 0, 2058660585);
                    String strF = qf.c.f(R.string.bed109_row_label, "Minecraft Bedrock");
                    l0.i2 i2Var = j0.d7.f24060a;
                    j0.a7.b(strF, null, of.k.f28743u, 0L, f2.s.D, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar.l(i2Var)).f24020o, oVar, 196992, 0, 65498);
                    final df.b bVar = this.f27004c;
                    String str = bVar.f19756b;
                    a2.b0 b0Var = ((j0.c7) oVar.l(i2Var)).f24017l;
                    long j = of.k.f28729f;
                    j0.a7.b(str, null, j, 0L, null, null, 0L, null, 0L, 0, true, 0, 0, b0Var, oVar, 384, 384, 61434);
                    j0.a7.b(qf.c.b(new Object[]{Integer.valueOf(bVar.f19757c)}, R.string.card_port_value, "Port: %1$d"), null, j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar.l(i2Var)).f24017l, oVar, 384, 0, 65530);
                    l.c.w(oVar, false, true, false, false);
                    String strF2 = qf.c.f(R.string.card_address, "Address");
                    oVar.W(-1633490746);
                    final kg.c cVar = this.f27003b;
                    boolean zG = oVar.g(cVar) | oVar.g(bVar);
                    Object objM = oVar.M();
                    l0.o0 o0Var = l0.k.f26310a;
                    if (zG || objM == o0Var) {
                        final int i11 = 0;
                        objM = new kg.a() { // from class: lf.k4
                            @Override // kg.a
                            public final Object invoke() {
                                switch (i11) {
                                    case 0:
                                        cVar.invoke(bVar.f19756b);
                                        break;
                                    default:
                                        cVar.invoke(String.valueOf(bVar.f19757c));
                                        break;
                                }
                                return vf.r.f34459a;
                            }
                        };
                        oVar.i0(objM);
                    }
                    oVar.s(false);
                    x.k(strF2, (kg.a) objM, oVar, 0);
                    String strF3 = qf.c.f(R.string.t_fe035157cd, "Port");
                    oVar.W(-1633490746);
                    boolean zG2 = oVar.g(cVar) | oVar.g(bVar);
                    Object objM2 = oVar.M();
                    if (zG2 || objM2 == o0Var) {
                        final int i12 = 1;
                        objM2 = new kg.a() { // from class: lf.k4
                            @Override // kg.a
                            public final Object invoke() {
                                switch (i12) {
                                    case 0:
                                        cVar.invoke(bVar.f19756b);
                                        break;
                                    default:
                                        cVar.invoke(String.valueOf(bVar.f19757c));
                                        break;
                                }
                                return vf.r.f34459a;
                            }
                        };
                        oVar.i0(objM2);
                    }
                    oVar.s(false);
                    x.k(strF3, (kg.a) objM2, oVar, 0);
                    l.c.w(oVar, false, true, false, false);
                }
                return vf.r.f34459a;
        }
    }

    public /* synthetic */ h4(kg.c cVar, df.b bVar) {
        this.f27003b = cVar;
        this.f27004c = bVar;
    }
}
