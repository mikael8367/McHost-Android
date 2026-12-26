package ef;

import android.content.Context;
import cf.n5;
import cf.th;
import com.fatfrog.mchost.R;
import j0.a7;
import j0.c7;
import j0.d7;
import l0.i2;
import qf.w5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class q0 implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21082a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f21083b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f21084c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f21085d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f21086e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f21087f;

    public /* synthetic */ q0(long j, long j10, h1.f fVar, String str, t0.a aVar, int i4) {
        this.f21083b = j;
        this.f21084c = j10;
        this.f21085d = fVar;
        this.f21086e = str;
        this.f21087f = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:116:0x035d  */
    /* JADX WARN: Code duplicated, block: B:117:0x0361  */
    /* JADX WARN: Code duplicated, block: B:124:0x0381  */
    /* JADX WARN: Code duplicated, block: B:24:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:25:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:32:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:35:0x0174  */
    /* JADX WARN: Code duplicated, block: B:37:0x0178  */
    /* JADX WARN: Code duplicated, block: B:45:0x018a  */
    /* JADX WARN: Code duplicated, block: B:49:0x0190 A[PHI: r5
      0x0190: PHI (r5v18 java.lang.String) = (r5v13 java.lang.String), (r5v16 java.lang.String), (r5v20 java.lang.String) binds: [B:85:0x01f7, B:69:0x01d3, B:47:0x018d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:52:0x0197  */
    /* JADX WARN: Code duplicated, block: B:54:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:55:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:57:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:59:0x01be  */
    /* JADX WARN: Code duplicated, block: B:67:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:71:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:73:0x01de  */
    /* JADX WARN: Code duplicated, block: B:75:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:83:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:89:0x0200  */
    /* JADX WARN: Code duplicated, block: B:90:0x0203  */
    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        String str;
        int i4;
        long j;
        int i10;
        String raw;
        String str2;
        Context context;
        Object objI;
        String str3;
        Context context2;
        Object objI2;
        float f10;
        Context context3;
        Object objI3;
        switch (this.f21082a) {
            case 0:
                long j10 = this.f21083b;
                t0.a aVar = (t0.a) this.f21087f;
                h1.f fVar = (h1.f) this.f21085d;
                long j11 = this.f21084c;
                String str4 = this.f21086e;
                l0.o oVar = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    x0.l lVar = x0.l.f35300a;
                    x0.o oVarJ = androidx.compose.foundation.layout.a.j(androidx.compose.foundation.a.a(lVar, new d1.b0(th.F(new d1.u(d1.u.c(0.1f, j10)), new d1.u(of.k.f28725b)), c1.c.f2936b, c1.c.f2937c)), 18);
                    x.d dVar = x.i.f35174a;
                    float f11 = 10;
                    x.f fVar2 = new x.f(f11);
                    oVar.W(-483455358);
                    q1.h0 h0VarA = x.s.a(fVar2, x0.b.H, oVar);
                    oVar.W(-1323940314);
                    int i11 = oVar.P;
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
                    s1.h hVar = s1.j.f31847f;
                    l0.p.V(h0VarA, hVar, oVar);
                    s1.h hVar2 = s1.j.f31846e;
                    l0.p.V(e1VarO, hVar2, oVar);
                    s1.h hVar3 = s1.j.f31848g;
                    if (oVar.O) {
                        str = str4;
                    } else {
                        str = str4;
                        if (!kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i11))) {
                        }
                        l.c.v(oVar, aVarH, oVar, 0, 2058660585);
                        x.t tVar = x.t.f35249a;
                        x0.f fVar3 = x0.b.F;
                        x.f fVar4 = new x.f(f11);
                        oVar.W(693286680);
                        q1.h0 h0VarA2 = x.a1.a(fVar4, fVar3, oVar);
                        oVar.W(-1323940314);
                        i4 = oVar.P;
                        l0.e1 e1VarO2 = oVar.o();
                        t0.a aVarH2 = q1.v0.h(lVar);
                        oVar.Z();
                        if (oVar.O) {
                            oVar.n(iVar);
                        } else {
                            oVar.l0();
                        }
                        l0.p.V(h0VarA2, hVar, oVar);
                        l0.p.V(e1VarO2, hVar2, oVar);
                        if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i4))) {
                            l.c.r(i4, oVar, i4, hVar3);
                        }
                        l.c.v(oVar, aVarH2, oVar, 0, 2058660585);
                        of.f0.g(fVar, null, androidx.compose.foundation.layout.c.l(lVar, 24), j11, oVar, 432, 0);
                        a7.b(str, null, j11, 0L, f2.s.D, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar.l(d7.f24060a)).f24014h, oVar, 196608, 0, 65498);
                        l.c.w(oVar, false, true, false, false);
                        aVar.invoke(tVar, oVar, 6);
                        oVar.s(false);
                        com.google.android.recaptcha.internal.a.t(oVar, true, false, false);
                    }
                    l.c.r(i11, oVar, i11, hVar3);
                    l.c.v(oVar, aVarH, oVar, 0, 2058660585);
                    x.t tVar2 = x.t.f35249a;
                    x0.f fVar5 = x0.b.F;
                    x.f fVar6 = new x.f(f11);
                    oVar.W(693286680);
                    q1.h0 h0VarA3 = x.a1.a(fVar6, fVar5, oVar);
                    oVar.W(-1323940314);
                    i4 = oVar.P;
                    l0.e1 e1VarO3 = oVar.o();
                    t0.a aVarH3 = q1.v0.h(lVar);
                    oVar.Z();
                    if (oVar.O) {
                        oVar.n(iVar);
                    } else {
                        oVar.l0();
                    }
                    l0.p.V(h0VarA3, hVar, oVar);
                    l0.p.V(e1VarO3, hVar2, oVar);
                    if (oVar.O) {
                        l.c.r(i4, oVar, i4, hVar3);
                    } else {
                        l.c.r(i4, oVar, i4, hVar3);
                    }
                    l.c.v(oVar, aVarH3, oVar, 0, 2058660585);
                    of.f0.g(fVar, null, androidx.compose.foundation.layout.c.l(lVar, 24), j11, oVar, 432, 0);
                    a7.b(str, null, j11, 0L, f2.s.D, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar.l(d7.f24060a)).f24014h, oVar, 196608, 0, 65498);
                    l.c.w(oVar, false, true, false, false);
                    aVar.invoke(tVar2, oVar, 6);
                    oVar.s(false);
                    com.google.android.recaptcha.internal.a.t(oVar, true, false, false);
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                p1.C(this.f21083b, this.f21084c, (h1.f) this.f21085d, this.f21086e, (t0.a) this.f21087f, (l0.o) obj, l0.p.X(24631));
                break;
            default:
                xe.m mVar = (xe.m) this.f21087f;
                xe.l lVar2 = (xe.l) this.f21085d;
                long j12 = this.f21083b;
                String str5 = this.f21086e;
                long j13 = this.f21084c;
                l0.o oVar2 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    oVar2.W(-483455358);
                    x0.l lVar3 = x0.l.f35300a;
                    q1.h0 h0VarA4 = x.s.a(x.i.f35176c, x0.b.H, oVar2);
                    oVar2.W(-1323940314);
                    int i12 = oVar2.P;
                    l0.e1 e1VarO4 = oVar2.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar2 = s1.j.f31843b;
                    t0.a aVarH4 = q1.v0.h(lVar3);
                    oVar2.Z();
                    if (oVar2.O) {
                        oVar2.n(iVar2);
                    } else {
                        oVar2.l0();
                    }
                    s1.h hVar4 = s1.j.f31847f;
                    l0.p.V(h0VarA4, hVar4, oVar2);
                    s1.h hVar5 = s1.j.f31846e;
                    l0.p.V(e1VarO4, hVar5, oVar2);
                    s1.h hVar6 = s1.j.f31848g;
                    if (oVar2.O) {
                        j = j12;
                    } else {
                        j = j12;
                        if (!kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i12))) {
                        }
                        l.c.v(oVar2, aVarH4, oVar2, 0, 2058660585);
                        x0.f fVar7 = x0.b.F;
                        oVar2.W(693286680);
                        q1.h0 h0VarA5 = x.a1.a(x.i.f35174a, fVar7, oVar2);
                        oVar2.W(-1323940314);
                        i10 = oVar2.P;
                        l0.e1 e1VarO5 = oVar2.o();
                        t0.a aVarH5 = q1.v0.h(lVar3);
                        oVar2.Z();
                        if (oVar2.O) {
                            oVar2.n(iVar2);
                        } else {
                            oVar2.l0();
                        }
                        l0.p.V(h0VarA5, hVar4, oVar2);
                        l0.p.V(e1VarO5, hVar5, oVar2);
                        if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i10))) {
                            l.c.r(i10, oVar2, i10, hVar6);
                        }
                        l.c.v(oVar2, aVarH5, oVar2, 0, 2058660585);
                        String strB = w5.b(lVar2);
                        f2.s sVar = f2.s.D;
                        i2 i2Var = d7.f24060a;
                        a7.b(strB, null, j, 0L, sVar, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(i2Var)).f24016k, oVar2, 196608, 0, 65498);
                        we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar3, 8));
                        a7.b(str5, null, j13, 0L, sVar, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(i2Var)).f24020o, oVar2, 196608, 0, 65498);
                        l.c.w(oVar2, false, true, false, false);
                        raw = mVar.f36013d;
                        kotlin.jvm.internal.m.f(raw, "raw");
                        str2 = "Lowest ping";
                        if (raw.equals("Lowest ping")) {
                            context3 = qf.c.f30553c;
                            if (context3 != null) {
                                try {
                                    objI3 = context3.getString(R.string.rt_lowest_ping);
                                } catch (Throwable th2) {
                                    objI3 = n5.i(th2);
                                }
                                str3 = (String) (objI3 instanceof vf.h ? null : objI3);
                                if (str3 == null) {
                                    raw = str3;
                                }
                            }
                            raw = str2;
                        } else if (sg.r.Y(raw, "Same Wi-Fi: ", false)) {
                            raw = qf.c.b(new Object[]{sg.k.B0(raw, "Same Wi-Fi: ")}, R.string.rt_same_wifi, "Same Wi-Fi: %1$s");
                        } else {
                            str2 = "Connect to Wi-Fi";
                            if (raw.equals("Connect to Wi-Fi")) {
                                context2 = qf.c.f30553c;
                                if (context2 != null) {
                                    try {
                                        objI2 = context2.getString(R.string.rt_connect_wifi);
                                    } catch (Throwable th3) {
                                        objI2 = n5.i(th3);
                                    }
                                    str3 = (String) (objI2 instanceof vf.h ? null : objI2);
                                    if (str3 == null) {
                                        raw = str3;
                                    }
                                }
                                raw = str2;
                            } else {
                                str2 = "McHost relay";
                                if (raw.equals("McHost relay")) {
                                    context = qf.c.f30553c;
                                    if (context != null) {
                                        try {
                                            objI = context.getString(R.string.rt_relay);
                                        } catch (Throwable th4) {
                                            objI = n5.i(th4);
                                        }
                                        str3 = (String) (objI instanceof vf.h ? null : objI);
                                        if (str3 == null) {
                                            raw = str3;
                                        }
                                    }
                                    raw = str2;
                                }
                            }
                        }
                        String str6 = raw;
                        long j14 = of.k.f28743u;
                        if (mVar.f36011b) {
                            f10 = 1.0f;
                        } else {
                            f10 = 0.45f;
                        }
                        a7.b(str6, null, d1.u.c(f10, j14), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(d7.f24060a)).f24020o, oVar2, 0, 0, 65530);
                        l.c.w(oVar2, false, true, false, false);
                    }
                    l.c.r(i12, oVar2, i12, hVar6);
                    l.c.v(oVar2, aVarH4, oVar2, 0, 2058660585);
                    x0.f fVar8 = x0.b.F;
                    oVar2.W(693286680);
                    q1.h0 h0VarA6 = x.a1.a(x.i.f35174a, fVar8, oVar2);
                    oVar2.W(-1323940314);
                    i10 = oVar2.P;
                    l0.e1 e1VarO6 = oVar2.o();
                    t0.a aVarH6 = q1.v0.h(lVar3);
                    oVar2.Z();
                    if (oVar2.O) {
                        oVar2.n(iVar2);
                    } else {
                        oVar2.l0();
                    }
                    l0.p.V(h0VarA6, hVar4, oVar2);
                    l0.p.V(e1VarO6, hVar5, oVar2);
                    if (oVar2.O) {
                        l.c.r(i10, oVar2, i10, hVar6);
                    } else {
                        l.c.r(i10, oVar2, i10, hVar6);
                    }
                    l.c.v(oVar2, aVarH6, oVar2, 0, 2058660585);
                    String strB2 = w5.b(lVar2);
                    f2.s sVar2 = f2.s.D;
                    i2 i2Var2 = d7.f24060a;
                    a7.b(strB2, null, j, 0L, sVar2, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(i2Var2)).f24016k, oVar2, 196608, 0, 65498);
                    we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar3, 8));
                    a7.b(str5, null, j13, 0L, sVar2, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(i2Var2)).f24020o, oVar2, 196608, 0, 65498);
                    l.c.w(oVar2, false, true, false, false);
                    raw = mVar.f36013d;
                    kotlin.jvm.internal.m.f(raw, "raw");
                    str2 = "Lowest ping";
                    if (raw.equals("Lowest ping")) {
                        context3 = qf.c.f30553c;
                        if (context3 != null) {
                            objI3 = context3.getString(R.string.rt_lowest_ping);
                            str3 = (String) (objI3 instanceof vf.h ? null : objI3);
                            if (str3 == null) {
                                raw = str3;
                            }
                        }
                        raw = str2;
                    } else if (sg.r.Y(raw, "Same Wi-Fi: ", false)) {
                        raw = qf.c.b(new Object[]{sg.k.B0(raw, "Same Wi-Fi: ")}, R.string.rt_same_wifi, "Same Wi-Fi: %1$s");
                    } else {
                        str2 = "Connect to Wi-Fi";
                        if (raw.equals("Connect to Wi-Fi")) {
                            context2 = qf.c.f30553c;
                            if (context2 != null) {
                                objI2 = context2.getString(R.string.rt_connect_wifi);
                                str3 = (String) (objI2 instanceof vf.h ? null : objI2);
                                if (str3 == null) {
                                    raw = str3;
                                }
                            }
                            raw = str2;
                        } else {
                            str2 = "McHost relay";
                            if (raw.equals("McHost relay")) {
                                context = qf.c.f30553c;
                                if (context != null) {
                                    objI = context.getString(R.string.rt_relay);
                                    str3 = (String) (objI instanceof vf.h ? null : objI);
                                    if (str3 == null) {
                                        raw = str3;
                                    }
                                }
                                raw = str2;
                            }
                        }
                    }
                    String str7 = raw;
                    long j15 = of.k.f28743u;
                    if (mVar.f36011b) {
                        f10 = 1.0f;
                    } else {
                        f10 = 0.45f;
                    }
                    a7.b(str7, null, d1.u.c(f10, j15), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(d7.f24060a)).f24020o, oVar2, 0, 0, 65530);
                    l.c.w(oVar2, false, true, false, false);
                }
                break;
        }
        return vf.r.f34459a;
    }

    public /* synthetic */ q0(long j, t0.a aVar, h1.f fVar, long j10, String str) {
        this.f21083b = j;
        this.f21087f = aVar;
        this.f21085d = fVar;
        this.f21084c = j10;
        this.f21086e = str;
    }

    public /* synthetic */ q0(xe.m mVar, xe.l lVar, long j, String str, long j10) {
        this.f21087f = mVar;
        this.f21085d = lVar;
        this.f21083b = j;
        this.f21086e = str;
        this.f21084c = j10;
    }
}
