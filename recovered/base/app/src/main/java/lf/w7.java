package lf;

import android.content.Context;
import java.io.File;
import java.text.DateFormat;
import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class w7 implements kg.e {
    public final /* synthetic */ e.h C;
    public final /* synthetic */ l0.t0 D;
    public final /* synthetic */ l0.t0 E;
    public final /* synthetic */ l0.t0 F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ File f27708a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v0.u f27709b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ zg.d f27710c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f27711d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v0.u f27712e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f27713f;

    public w7(File file, v0.u uVar, zg.d dVar, Context context, v0.u uVar2, String str, e.h hVar, l0.t0 t0Var, l0.t0 t0Var2, l0.t0 t0Var3) {
        this.f27708a = file;
        this.f27709b = uVar;
        this.f27710c = dVar;
        this.f27711d = context;
        this.f27712e = uVar2;
        this.f27713f = str;
        this.C = hVar;
        this.D = t0Var;
        this.E = t0Var2;
        this.F = t0Var3;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        v0.u uVar;
        boolean z2;
        w7 w7Var;
        v0.u uVar2;
        Boolean bool;
        boolean z8;
        l0.o oVar = (l0.o) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && oVar.E()) {
            oVar.Q();
        } else {
            x0.o oVarJ = androidx.compose.foundation.layout.a.j(androidx.compose.foundation.layout.c.f1153a, 14);
            x.d dVar = x.i.f35174a;
            x.f fVar = new x.f(8);
            oVar.W(-483455358);
            q1.h0 h0VarA = x.s.a(fVar, x0.b.H, oVar);
            oVar.W(-1323940314);
            int i4 = oVar.P;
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
            if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i4))) {
                l.c.r(i4, oVar, i4, hVar);
            }
            l.c.s(0, aVarH, new l0.r1(oVar), oVar, 2058660585);
            DateFormat dateTimeInstance = DateFormat.getDateTimeInstance(2, 3);
            File file = this.f27708a;
            String str = dateTimeInstance.format(new Date(file.lastModified()));
            kotlin.jvm.internal.m.e(str, "format(...)");
            l0.i2 i2Var = j0.d7.f24060a;
            j0.a7.b(str, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar.l(i2Var)).f24015i, oVar, 0, 0, 65534);
            l0.o oVar2 = oVar;
            String name = file.getName();
            v0.u uVar3 = this.f27709b;
            String str2 = (String) uVar3.get(name);
            if (str2 == null) {
                oVar2.W(-1072098191);
                oVar2.s(false);
                w7Var = this;
                uVar = uVar3;
                z2 = false;
            } else {
                oVar2.W(-1072098190);
                uVar = uVar3;
                z2 = false;
                j0.a7.b(str2, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar2.l(i2Var)).f24017l, oVar2, 384, 0, 65530);
                oVar2 = oVar2;
                oVar2.s(false);
                w7Var = this;
            }
            l0.t0 t0Var = w7Var.D;
            boolean z10 = ((String) t0Var.getValue()) == null ? true : z2;
            oVar2.W(-1224400529);
            boolean zI = oVar2.i(file);
            zg.d dVar2 = w7Var.f27710c;
            v0.u uVar4 = uVar;
            boolean zI2 = zI | oVar2.i(dVar2) | oVar2.g(uVar4);
            Context context = w7Var.f27711d;
            boolean zI3 = zI2 | oVar2.i(context);
            v0.u uVar5 = w7Var.f27712e;
            boolean zG = zI3 | oVar2.g(uVar5);
            String str3 = w7Var.f27713f;
            boolean zG2 = zG | oVar2.g(str3);
            Object objM = oVar2.M();
            l0.o0 o0Var = l0.k.f26310a;
            if (zG2 || objM == o0Var) {
                u7 u7Var = new u7(file, dVar2, t0Var, uVar4, context, uVar5, str3);
                uVar2 = uVar5;
                oVar2.i0(u7Var);
                objM = u7Var;
            } else {
                uVar2 = uVar5;
            }
            oVar2.s(z2);
            of.f0.o((kg.a) objM, null, z10, null, null, null, null, t0.f.b(oVar2, -1005369496, new v7(r11, t0Var)), oVar2, 805306368, 506);
            Object obj3 = uVar2.get(r11.getName());
            Boolean bool2 = Boolean.TRUE;
            if (kotlin.jvm.internal.m.a(obj3, bool2)) {
                oVar2.W(658208132);
                oVar2.W(-1633490746);
                boolean zI4 = oVar2.i(r11);
                Object objM2 = oVar2.M();
                if (zI4 || objM2 == o0Var) {
                    objM2 = new s7(file, this.E, 2);
                    oVar2.i0(objM2);
                }
                kg.a aVar = (kg.a) objM2;
                oVar2.s(false);
                bool = bool2;
                of.f0.o(aVar, null, ((String) t0Var.getValue()) == null, null, null, null, null, x.F, oVar2, 805306368, 506);
                oVar2.s(false);
            } else {
                bool = bool2;
                oVar2.W(-1070114345);
                oVar2.s(false);
            }
            if (kotlin.jvm.internal.m.a(uVar2.get(r11.getName()), bool)) {
                oVar2.W(658218984);
                oVar2.W(-1746271574);
                boolean zI5 = oVar2.i(r11);
                e.h hVar2 = this.C;
                boolean zI6 = zI5 | oVar2.i(hVar2);
                Object objM3 = oVar2.M();
                if (zI6 || objM3 == o0Var) {
                    objM3 = new af.l1(8, r11, (Object) hVar2, this.F);
                    oVar2.i0(objM3);
                }
                kg.a aVar2 = (kg.a) objM3;
                oVar2.s(false);
                of.f0.o(aVar2, null, ((String) t0Var.getValue()) == null, null, null, null, null, x.G, oVar2, 805306368, 506);
                z8 = false;
                oVar2.s(false);
            } else {
                z8 = false;
                oVar2.W(-1069712585);
                oVar2.s(false);
            }
            l.c.w(oVar2, z8, true, z8, z8);
        }
        return vf.r.f34459a;
    }
}
