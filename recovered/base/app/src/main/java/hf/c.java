package hf;

import a2.b0;
import af.h3;
import af.j0;
import af.j2;
import af.j3;
import af.r0;
import af.z;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Build;
import android.view.View;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import cf.n5;
import cf.pj;
import cf.th;
import com.fatfrog.mchost.R;
import com.unity3d.services.UnityAdsConstants;
import d0.b1;
import d1.u;
import g2.c0;
import g2.d0;
import gf.c3;
import gf.v2;
import gf.w2;
import gf.x2;
import j0.a7;
import j0.c7;
import j0.d7;
import j0.i1;
import j0.i4;
import j0.k1;
import j0.k6;
import j0.m0;
import j0.t1;
import kb.a2;
import l0.e1;
import l0.i2;
import l0.o;
import l0.o0;
import l0.p;
import l0.t0;
import lf.z1;
import of.f0;
import q1.h0;
import q1.v0;
import t1.n0;
import t1.y0;
import vf.r;
import x.a1;
import x.s;
import x.t;
import x.u0;
import z7.e0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c implements kg.e {
    public final /* synthetic */ boolean C;
    public final /* synthetic */ Object D;
    public final /* synthetic */ t0 E;
    public final /* synthetic */ t0 F;
    public final /* synthetic */ t0 G;
    public final /* synthetic */ Object H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23390a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f23391b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t0 f23392c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f23393d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t0 f23394e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ t0 f23395f;

    public /* synthetic */ c(String str, t0 t0Var, String str2, t0 t0Var2, t0 t0Var3, boolean z2, Context context, t0 t0Var4, t0 t0Var5, t0 t0Var6, y0 y0Var, int i4) {
        this.f23390a = i4;
        this.f23391b = str;
        this.f23392c = t0Var;
        this.f23393d = str2;
        this.f23394e = t0Var2;
        this.f23395f = t0Var3;
        this.C = z2;
        this.D = context;
        this.E = t0Var4;
        this.F = t0Var5;
        this.G = t0Var6;
        this.H = y0Var;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0424  */
    /* JADX WARN: Code duplicated, block: B:104:0x046a  */
    /* JADX WARN: Code duplicated, block: B:110:0x04bf  */
    /* JADX WARN: Code duplicated, block: B:113:0x04fe  */
    /* JADX WARN: Code duplicated, block: B:116:0x0523  */
    /* JADX WARN: Code duplicated, block: B:118:0x054b  */
    /* JADX WARN: Code duplicated, block: B:122:0x055e  */
    /* JADX WARN: Code duplicated, block: B:124:0x05a0  */
    /* JADX WARN: Code duplicated, block: B:148:0x06ae  */
    /* JADX WARN: Code duplicated, block: B:149:0x06b2  */
    /* JADX WARN: Code duplicated, block: B:156:0x06d2  */
    /* JADX WARN: Code duplicated, block: B:159:0x06f9  */
    /* JADX WARN: Code duplicated, block: B:162:0x0704  */
    /* JADX WARN: Code duplicated, block: B:166:0x0740  */
    /* JADX WARN: Code duplicated, block: B:169:0x07a1  */
    /* JADX WARN: Code duplicated, block: B:170:0x07a5  */
    /* JADX WARN: Code duplicated, block: B:177:0x07c5  */
    /* JADX WARN: Code duplicated, block: B:180:0x0825  */
    /* JADX WARN: Code duplicated, block: B:181:0x0829  */
    /* JADX WARN: Code duplicated, block: B:188:0x0849  */
    /* JADX WARN: Code duplicated, block: B:192:0x086c  */
    /* JADX WARN: Code duplicated, block: B:196:0x08b6  */
    /* JADX WARN: Code duplicated, block: B:199:0x08e7  */
    /* JADX WARN: Code duplicated, block: B:201:0x08f7  */
    /* JADX WARN: Code duplicated, block: B:208:0x0917  */
    /* JADX WARN: Code duplicated, block: B:214:0x0965  */
    /* JADX WARN: Code duplicated, block: B:218:0x09c7  */
    /* JADX WARN: Code duplicated, block: B:221:0x0a3b  */
    /* JADX WARN: Code duplicated, block: B:223:0x0a75  */
    /* JADX WARN: Code duplicated, block: B:226:0x0a87  */
    /* JADX WARN: Code duplicated, block: B:228:0x0a9c  */
    /* JADX WARN: Code duplicated, block: B:233:0x0b10  */
    /* JADX WARN: Code duplicated, block: B:238:0x0b9a  */
    /* JADX WARN: Code duplicated, block: B:241:0x0bc0  */
    /* JADX WARN: Code duplicated, block: B:244:0x0be9  */
    /* JADX WARN: Code duplicated, block: B:247:0x0c36  */
    /* JADX WARN: Code duplicated, block: B:24:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:262:0x0c90  */
    /* JADX WARN: Code duplicated, block: B:267:0x0cbf  */
    /* JADX WARN: Code duplicated, block: B:31:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:42:0x0176  */
    /* JADX WARN: Code duplicated, block: B:45:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:48:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:50:0x020d  */
    /* JADX WARN: Code duplicated, block: B:52:0x023a  */
    /* JADX WARN: Code duplicated, block: B:53:0x023e  */
    /* JADX WARN: Code duplicated, block: B:60:0x025e  */
    /* JADX WARN: Code duplicated, block: B:63:0x0281  */
    /* JADX WARN: Code duplicated, block: B:70:0x0292  */
    /* JADX WARN: Code duplicated, block: B:75:0x029b  */
    /* JADX WARN: Code duplicated, block: B:79:0x0321  */
    /* JADX WARN: Code duplicated, block: B:82:0x0378  */
    /* JADX WARN: Code duplicated, block: B:84:0x037d  */
    /* JADX WARN: Code duplicated, block: B:87:0x0397  */
    /* JADX WARN: Code duplicated, block: B:88:0x039c  */
    /* JADX WARN: Code duplicated, block: B:91:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:92:0x03bd  */
    /* JADX WARN: Instruction removed from duplicated block: B:159:0x06f9, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        t0 t0Var;
        int i4;
        String strF;
        i2 i2Var;
        b0 b0Var;
        boolean zG;
        Object objM;
        int i10;
        long j;
        float f10;
        int i11;
        boolean zG2;
        Object objM2;
        boolean zG3;
        Object objM3;
        String strF2;
        long j10;
        FillElement fillElement;
        final t0 t0Var2;
        final t0 t0Var3;
        boolean zG4;
        Object objM4;
        boolean z2;
        final t0 t0Var4;
        boolean zG5;
        Object objM5;
        boolean z8;
        String str;
        boolean z10;
        String str2;
        boolean zG6;
        Object objM6;
        t0 t0Var5;
        o oVar;
        boolean zG7;
        Object objM7;
        kg.a aVar;
        o oVar2;
        boolean z11;
        boolean z12;
        boolean zG8;
        Object objM8;
        t0 t0Var6;
        Context context;
        String str3;
        long j11;
        boolean z13;
        FillElement fillElement2;
        float f11;
        long j12;
        o oVar3;
        float f12;
        boolean zG9;
        Object objM9;
        int i12;
        Context context2;
        String str4;
        x0.l lVar;
        FillElement fillElement3;
        t0 t0Var7;
        boolean zG10;
        Object objM10;
        int i13;
        d0 pVar;
        t0.a aVar2;
        Object objM11;
        t0 t0Var8;
        boolean z14;
        boolean zG11;
        Object objM12;
        boolean zG12;
        Object objM13;
        boolean z15;
        boolean z16;
        boolean zG13;
        Object objM14;
        Object objI;
        boolean z17;
        boolean zG14;
        Object objM15;
        Object objI2;
        int i14 = 3;
        switch (this.f23390a) {
            case 0:
                String str5 = this.f23391b;
                t0 t0Var9 = this.f23392c;
                String str6 = (String) this.f23393d;
                t0 t0Var10 = this.f23394e;
                t0 t0Var11 = this.f23395f;
                boolean z18 = this.C;
                Context context3 = (Context) this.D;
                t0 t0Var12 = this.E;
                t0 t0Var13 = this.F;
                t0 t0Var14 = this.G;
                y0 y0Var = (y0) this.H;
                o oVar4 = (o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar4.E()) {
                    oVar4.Q();
                } else {
                    View view = (View) oVar4.l(n0.f32621f);
                    oVar4.W(5004770);
                    boolean zI = oVar4.i(view);
                    Object objM16 = oVar4.M();
                    if (zI || objM16 == l0.k.f26310a) {
                        objM16 = new af.i(view, 27);
                        oVar4.i0(objM16);
                    }
                    oVar4.s(false);
                    p.e(view, (kg.c) objM16, oVar4);
                    FillElement fillElement4 = androidx.compose.foundation.layout.c.f1153a;
                    int i15 = ((Configuration) oVar4.l(n0.f32616a)).screenHeightDp - 64;
                    if (i15 < 240) {
                        i15 = 240;
                    }
                    k6.a(androidx.compose.foundation.layout.c.g(fillElement4, i15), null, of.k.f28724a, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, t0.f.b(oVar4, -564608453, new c(str5, t0Var9, str6, t0Var10, t0Var11, z18, context3, t0Var12, t0Var13, t0Var14, y0Var, 1)), oVar4, 12583296, 122);
                }
                return r.f34459a;
            case 1:
                String str7 = this.f23391b;
                t0 t0Var15 = this.f23392c;
                final String str8 = (String) this.f23393d;
                final t0 t0Var16 = this.f23394e;
                t0 t0Var17 = this.f23395f;
                boolean z19 = this.C;
                final Context context4 = (Context) this.D;
                t0 t0Var18 = this.E;
                t0 t0Var19 = this.F;
                t0 t0Var20 = this.G;
                y0 y0Var2 = (y0) this.H;
                o oVar5 = (o) obj;
                int iIntValue = ((Integer) obj2).intValue();
                o0 o0Var = l0.k.f26310a;
                if ((iIntValue & 3) == 2 && oVar5.E()) {
                    oVar5.Q();
                } else {
                    x0.l lVar2 = x0.l.f35300a;
                    x0.o oVarL = androidx.compose.foundation.layout.a.l(e0.k(x0.a.b(androidx.compose.foundation.layout.c.d(1.0f), new x.d0(3, 13))), 20, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2);
                    oVar5.W(-483455358);
                    x.b bVar = x.i.f35176c;
                    x0.e eVar = x0.b.H;
                    h0 h0VarA = s.a(bVar, eVar, oVar5);
                    oVar5.W(-1323940314);
                    int i16 = oVar5.P;
                    e1 e1VarO = oVar5.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar = s1.j.f31843b;
                    t0.a aVarH = v0.h(oVarL);
                    oVar5.Z();
                    if (oVar5.O) {
                        oVar5.n(iVar);
                    } else {
                        oVar5.l0();
                    }
                    s1.h hVar = s1.j.f31847f;
                    p.V(h0VarA, hVar, oVar5);
                    s1.h hVar2 = s1.j.f31846e;
                    p.V(e1VarO, hVar2, oVar5);
                    s1.h hVar3 = s1.j.f31848g;
                    if (oVar5.O) {
                        t0Var = t0Var19;
                    } else {
                        t0Var = t0Var19;
                        if (!kotlin.jvm.internal.m.a(oVar5.M(), Integer.valueOf(i16))) {
                        }
                        l.c.v(oVar5, aVarH, oVar5, 0, 2058660585);
                        x0.f fVar = x0.b.F;
                        oVar5.W(693286680);
                        h0 h0VarA2 = a1.a(x.i.f35174a, fVar, oVar5);
                        oVar5.W(-1323940314);
                        i4 = oVar5.P;
                        e1 e1VarO2 = oVar5.o();
                        t0.a aVarH2 = v0.h(lVar2);
                        oVar5.Z();
                        if (oVar5.O) {
                            oVar5.n(iVar);
                        } else {
                            oVar5.l0();
                        }
                        p.V(h0VarA2, hVar, oVar5);
                        p.V(e1VarO2, hVar2, oVar5);
                        if (oVar5.O || !kotlin.jvm.internal.m.a(oVar5.M(), Integer.valueOf(i4))) {
                            l.c.r(i4, oVar5, i4, hVar3);
                        }
                        l.c.v(oVar5, aVarH2, oVar5, 0, 2058660585);
                        strF = qf.c.f(R.string.t_43fc50c502, "Help improve McHost");
                        i2Var = d7.f24060a;
                        b0Var = ((c7) oVar5.l(i2Var)).f24013g;
                        if (1.0f > 0.0d) {
                            throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                        }
                        a7.b(strF, new LayoutWeightElement(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true), 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, b0Var, oVar5, 0, 0, 65532);
                        oVar5.W(5004770);
                        zG = oVar5.g(t0Var20);
                        objM = oVar5.M();
                        if (zG || objM == o0Var) {
                            objM = new v2(t0Var20, 4);
                            oVar5.i0(objM);
                        }
                        oVar5.s(false);
                        t1.i((kg.a) objM, null, false, null, null, a.f23377c, oVar5, 196608, 30);
                        l.c.w(oVar5, false, true, false, false);
                        x0.o oVarO = a2.o(t.a(lVar2, 1.0f), a2.l(oVar5));
                        float f13 = 16;
                        x.f fVar2 = new x.f(f13);
                        oVar5.W(-483455358);
                        h0 h0VarA3 = s.a(fVar2, eVar, oVar5);
                        oVar5.W(-1323940314);
                        i10 = oVar5.P;
                        e1 e1VarO3 = oVar5.o();
                        t0.a aVarH3 = v0.h(oVarO);
                        oVar5.Z();
                        if (oVar5.O) {
                            oVar5.n(iVar);
                        } else {
                            oVar5.l0();
                        }
                        p.V(h0VarA3, hVar, oVar5);
                        p.V(e1VarO3, hVar2, oVar5);
                        if (oVar5.O || !kotlin.jvm.internal.m.a(oVar5.M(), Integer.valueOf(i10))) {
                            l.c.r(i10, oVar5, i10, hVar3);
                        }
                        l.c.v(oVar5, aVarH3, oVar5, 0, 2058660585);
                        j = of.k.A;
                        k6.a(null, of.h0.a(f13), u.c(0.08f, j), 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, pj.b(1, u.c(0.3f, j)), a.f23378d, oVar5, 14156160, 57);
                        f10 = 12;
                        h0 h0VarA4 = a1.a(x8.b.e(f10, oVar5, 693286680), x0.b.E, oVar5);
                        oVar5.W(-1323940314);
                        i11 = oVar5.P;
                        e1 e1VarO4 = oVar5.o();
                        t0.a aVarH4 = v0.h(lVar2);
                        oVar5.Z();
                        if (oVar5.O) {
                            oVar5.n(iVar);
                        } else {
                            oVar5.l0();
                        }
                        p.V(h0VarA4, hVar, oVar5);
                        p.V(e1VarO4, hVar2, oVar5);
                        if (oVar5.O || !kotlin.jvm.internal.m.a(oVar5.M(), Integer.valueOf(i11))) {
                            l.c.r(i11, oVar5, i11, hVar3);
                        }
                        l.c.v(oVar5, aVarH4, oVar5, 0, 2058660585);
                        boolean zBooleanValue = ((Boolean) t0Var16.getValue()).booleanValue();
                        oVar5.W(5004770);
                        zG2 = oVar5.g(t0Var16);
                        objM2 = oVar5.M();
                        if (zG2 || objM2 == o0Var) {
                            objM2 = new v2(t0Var16, 5);
                            oVar5.i0(objM2);
                        }
                        oVar5.s(false);
                        f0.f(zBooleanValue, (kg.a) objM2, a.f23379e, null, false, null, null, null, null, null, oVar5, 384, 4088);
                        boolean z20 = !((Boolean) t0Var16.getValue()).booleanValue();
                        oVar5.W(5004770);
                        zG3 = oVar5.g(t0Var16);
                        objM3 = oVar5.M();
                        if (zG3 || objM3 == o0Var) {
                            objM3 = new v2(t0Var16, 6);
                            oVar5.i0(objM3);
                        }
                        oVar5.s(false);
                        f0.f(z20, (kg.a) objM3, a.f23380f, null, false, null, null, null, null, null, oVar5, 384, 4088);
                        l.c.w(oVar5, false, true, false, false);
                        if (str7 != null) {
                            strF2 = qf.c.b(new Object[]{str7}, R.string.t_57e830eefc, "McHost account: %1$s");
                        } else {
                            strF2 = qf.c.f(R.string.t_37da239861, "Sign in from Profile before submitting feedback.");
                        }
                        String str9 = strF2;
                        b0 b0Var2 = ((c7) oVar5.l(i2Var)).f24016k;
                        if (str7 != null || sg.k.s0(str7)) {
                            j10 = j;
                        } else {
                            j10 = of.k.f28733k;
                        }
                        a7.b(str9, null, j10, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, b0Var2, oVar5, 0, 0, 65530);
                        String str10 = (String) t0Var17.getValue();
                        fillElement = androidx.compose.foundation.layout.c.f1153a;
                        oVar5.W(-1633490746);
                        t0Var2 = t0Var17;
                        t0Var3 = t0Var;
                        zG4 = oVar5.g(t0Var2) | oVar5.g(t0Var3);
                        objM4 = oVar5.M();
                        if (!zG4 || objM4 == o0Var) {
                            z2 = false;
                            objM4 = new d(t0Var2, t0Var3, null == true ? 1 : 0);
                            oVar5.i0(objM4);
                        } else {
                            z2 = false;
                        }
                        oVar5.s(z2);
                        i4.a(str10, (kg.c) objM4, fillElement, false, null, a.f23381g, null, null, null, null, null, false, null, null, null, true, 0, 0, null, null, null, oVar5, 1573248, 12582912, 8257464);
                        String str11 = (String) t0Var15.getValue();
                        oVar5.W(-1633490746);
                        t0Var4 = t0Var15;
                        zG5 = oVar5.g(t0Var4) | oVar5.g(t0Var3);
                        objM5 = oVar5.M();
                        if (zG5 || objM5 == o0Var) {
                            objM5 = new d(t0Var4, t0Var3, 1);
                            oVar5.i0(objM5);
                        }
                        oVar5.s(false);
                        i4.a(str11, (kg.c) objM5, fillElement, false, null, t0.f.b(oVar5, 1229185912, new j2(t0Var16, 7)), t0.f.b(oVar5, 1942383831, new j2(t0Var16, 8)), null, null, null, t0.f.b(oVar5, 1473080645, new j2(t0Var4, 9)), false, null, null, null, false, 10, 5, null, null, null, oVar5, 14156160, 905970048, 7597880);
                        if (((Boolean) t0Var3.getValue()).booleanValue()) {
                            oVar5.W(1551568342);
                            a7.b(qf.c.f(R.string.fb_sent_once, "Your email app opened with the message. Send it there once. A second email is not needed."), null, of.k.f28729f, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar5, 384, 0, 131066);
                            z8 = false;
                        } else {
                            z8 = false;
                            oVar5.W(854146523);
                        }
                        oVar5.s(z8);
                        str = (String) t0Var18.getValue();
                        if (str == null) {
                            oVar5.W(854198230);
                            oVar5.s(z8);
                            oVar = oVar5;
                            t0Var4 = t0Var4;
                            str2 = str7;
                            t0Var5 = t0Var18;
                            z10 = z19;
                        } else {
                            oVar5.W(854198231);
                            a7.b(str, null, ((i1) oVar5.l(k1.f24278a)).f24222w, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar5, 0, 0, 131066);
                            oVar5.W(-1224400529);
                            z10 = z19;
                            boolean zI2 = oVar5.i(y0Var2) | oVar5.g(t0Var16) | oVar5.g(t0Var2) | oVar5.h(z10);
                            str2 = str7;
                            zG6 = zI2 | oVar5.g(str2) | oVar5.g(t0Var4) | oVar5.g(t0Var18);
                            objM6 = oVar5.M();
                            if (!zG6 || objM6 == o0Var) {
                                z1 z1Var = new z1(y0Var2, z10, str2, t0Var16, t0Var2, t0Var4, t0Var18);
                                t0Var5 = t0Var18;
                                t0Var2 = t0Var2;
                                oVar5.i0(z1Var);
                                objM6 = z1Var;
                            } else {
                                t0Var5 = t0Var18;
                            }
                            z8 = false;
                            oVar5.s(false);
                            f0.o((kg.a) objM6, null, false, null, null, null, null, a.f23382h, oVar5, 805306368, 510);
                            oVar = oVar5;
                            oVar.s(false);
                        }
                        we.c.c(oVar, androidx.compose.foundation.layout.c.g(lVar2, 8));
                        oVar.s(z8);
                        oVar.s(true);
                        oVar.s(z8);
                        oVar.s(z8);
                        oVar.W(-1224400529);
                        zG7 = oVar.g(str2) | oVar.g(t0Var4) | oVar.g(str8) | oVar.g(t0Var16) | oVar.g(t0Var2) | oVar.h(z10) | oVar.i(context4) | oVar.g(t0Var5) | oVar.g(t0Var3);
                        objM7 = oVar.M();
                        if (zG7 || objM7 == o0Var) {
                            final t0 t0Var21 = t0Var5;
                            final String str12 = str2;
                            final boolean z21 = z10;
                            kg.a aVar3 = new kg.a() { // from class: hf.e
                                /* JADX WARN: Code duplicated, block: B:21:0x00b3  */
                                /* JADX WARN: Code duplicated, block: B:36:0x00d4  */
                                @Override // kg.a
                                public final Object invoke() {
                                    String str13;
                                    Object objI3;
                                    String str14;
                                    Object objI4;
                                    String str15 = str12;
                                    String str16 = str8;
                                    boolean z22 = z21;
                                    Context context5 = context4;
                                    t0 t0Var22 = t0Var4;
                                    t0 t0Var23 = t0Var16;
                                    t0 t0Var24 = t0Var2;
                                    t0 t0Var25 = t0Var21;
                                    t0 t0Var26 = t0Var3;
                                    if (str15 == null) {
                                        str15 = "";
                                    }
                                    try {
                                        context5.startActivity(new Intent("android.intent.action.SENDTO", Uri.parse("mailto:mchostappsupport@gmail.com?subject=" + Uri.encode(a.i((String) t0Var24.getValue(), ((Boolean) t0Var23.getValue()).booleanValue(), z22)) + "&body=" + Uri.encode(a.g(str15, (String) t0Var22.getValue(), Build.VERSION.SDK_INT, th.F("Phone: " + Build.MANUFACTURER + ' ' + Build.MODEL, str16), ((Boolean) t0Var23.getValue()).booleanValue())))));
                                        t0Var25.setValue(null);
                                        t0Var26.setValue(Boolean.TRUE);
                                    } catch (ActivityNotFoundException unused) {
                                        Context context6 = qf.c.f30553c;
                                        if (context6 != null) {
                                            try {
                                                objI4 = context6.getString(R.string.t_d2c2a6b26a);
                                            } catch (Throwable th2) {
                                                objI4 = n5.i(th2);
                                            }
                                            str14 = (String) (objI4 instanceof vf.h ? null : objI4);
                                            if (str14 == null) {
                                                str14 = "No email app is available. Install one, or copy this report and send it from webmail.";
                                            }
                                        } else {
                                            str14 = "No email app is available. Install one, or copy this report and send it from webmail.";
                                        }
                                        t0Var25.setValue(str14);
                                    } catch (SecurityException unused2) {
                                        Context context7 = qf.c.f30553c;
                                        if (context7 != null) {
                                            try {
                                                objI3 = context7.getString(R.string.t_fdabf6f282);
                                            } catch (Throwable th3) {
                                                objI3 = n5.i(th3);
                                            }
                                            str13 = (String) (objI3 instanceof vf.h ? null : objI3);
                                            if (str13 == null) {
                                                str13 = "Android could not open your email app. Copy the report and send it from webmail.";
                                            }
                                        } else {
                                            str13 = "Android could not open your email app. Copy the report and send it from webmail.";
                                        }
                                        t0Var25.setValue(str13);
                                    }
                                    return r.f34459a;
                                }
                            };
                            str2 = str12;
                            oVar.i0(aVar3);
                            objM7 = aVar3;
                        }
                        aVar = (kg.a) objM7;
                        oVar.s(false);
                        if (((Boolean) t0Var3.getValue()).booleanValue()) {
                            oVar.W(-327416110);
                            oVar.W(-1224400529);
                            zG8 = oVar.g(t0Var20) | oVar.g(t0Var2) | oVar.g(t0Var4) | oVar.g(t0Var3);
                            objM8 = oVar.M();
                            if (zG8 || objM8 == o0Var) {
                                j0 j0Var = new j0((Object) t0Var20, (Object) t0Var2, (Object) t0Var4, (Object) t0Var3, 6);
                                oVar.i0(j0Var);
                                objM8 = j0Var;
                            }
                            oVar.s(false);
                            o oVar6 = oVar;
                            f0.a((kg.a) objM8, androidx.compose.foundation.layout.c.i(androidx.compose.foundation.layout.a.l(fillElement, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f10, 1), 48, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2), false, null, null, null, null, a.f23383i, oVar6, 805306416, 508);
                            oVar2 = oVar6;
                            f0.o(aVar, fillElement, false, null, null, null, null, a.j, oVar6, 805306416, 508);
                            z12 = false;
                            oVar2.s(false);
                        } else {
                            t0 t0Var22 = t0Var4;
                            oVar2 = oVar;
                            oVar2.W(-326972717);
                            String title = (String) t0Var2.getValue();
                            String details = (String) t0Var22.getValue();
                            kotlin.jvm.internal.m.f(title, "title");
                            kotlin.jvm.internal.m.f(details, "details");
                            if (str2 != null || sg.k.s0(str2) || sg.k.V0(title).toString().length() <= 0 || title.length() > 120 || sg.k.V0(details).toString().length() <= 0 || details.length() > 6000) {
                                z11 = false;
                            } else {
                                z11 = true;
                            }
                            f0.a(aVar, androidx.compose.foundation.layout.c.i(androidx.compose.foundation.layout.a.l(fillElement, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f10, 1), 48, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2), z11, null, null, null, null, a.f23384k, oVar2, 805306416, 504);
                            z12 = false;
                            oVar2.s(false);
                        }
                        l.c.w(oVar2, z12, true, z12, z12);
                    }
                    l.c.r(i16, oVar5, i16, hVar3);
                    l.c.v(oVar5, aVarH, oVar5, 0, 2058660585);
                    x0.f fVar3 = x0.b.F;
                    oVar5.W(693286680);
                    h0 h0VarA5 = a1.a(x.i.f35174a, fVar3, oVar5);
                    oVar5.W(-1323940314);
                    i4 = oVar5.P;
                    e1 e1VarO5 = oVar5.o();
                    t0.a aVarH5 = v0.h(lVar2);
                    oVar5.Z();
                    if (oVar5.O) {
                        oVar5.n(iVar);
                    } else {
                        oVar5.l0();
                    }
                    p.V(h0VarA5, hVar, oVar5);
                    p.V(e1VarO5, hVar2, oVar5);
                    if (oVar5.O) {
                        l.c.r(i4, oVar5, i4, hVar3);
                    } else {
                        l.c.r(i4, oVar5, i4, hVar3);
                    }
                    l.c.v(oVar5, aVarH5, oVar5, 0, 2058660585);
                    strF = qf.c.f(R.string.t_43fc50c502, "Help improve McHost");
                    i2Var = d7.f24060a;
                    b0Var = ((c7) oVar5.l(i2Var)).f24013g;
                    if (1.0f > 0.0d) {
                        throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                    }
                    a7.b(strF, new LayoutWeightElement(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true), 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, b0Var, oVar5, 0, 0, 65532);
                    oVar5.W(5004770);
                    zG = oVar5.g(t0Var20);
                    objM = oVar5.M();
                    if (zG) {
                        objM = new v2(t0Var20, 4);
                        oVar5.i0(objM);
                    } else {
                        objM = new v2(t0Var20, 4);
                        oVar5.i0(objM);
                    }
                    oVar5.s(false);
                    t1.i((kg.a) objM, null, false, null, null, a.f23377c, oVar5, 196608, 30);
                    l.c.w(oVar5, false, true, false, false);
                    x0.o oVarO2 = a2.o(t.a(lVar2, 1.0f), a2.l(oVar5));
                    float f14 = 16;
                    x.f fVar4 = new x.f(f14);
                    oVar5.W(-483455358);
                    h0 h0VarA6 = s.a(fVar4, eVar, oVar5);
                    oVar5.W(-1323940314);
                    i10 = oVar5.P;
                    e1 e1VarO6 = oVar5.o();
                    t0.a aVarH6 = v0.h(oVarO2);
                    oVar5.Z();
                    if (oVar5.O) {
                        oVar5.n(iVar);
                    } else {
                        oVar5.l0();
                    }
                    p.V(h0VarA6, hVar, oVar5);
                    p.V(e1VarO6, hVar2, oVar5);
                    if (oVar5.O) {
                        l.c.r(i10, oVar5, i10, hVar3);
                    } else {
                        l.c.r(i10, oVar5, i10, hVar3);
                    }
                    l.c.v(oVar5, aVarH6, oVar5, 0, 2058660585);
                    j = of.k.A;
                    k6.a(null, of.h0.a(f14), u.c(0.08f, j), 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, pj.b(1, u.c(0.3f, j)), a.f23378d, oVar5, 14156160, 57);
                    f10 = 12;
                    h0 h0VarA7 = a1.a(x8.b.e(f10, oVar5, 693286680), x0.b.E, oVar5);
                    oVar5.W(-1323940314);
                    i11 = oVar5.P;
                    e1 e1VarO7 = oVar5.o();
                    t0.a aVarH7 = v0.h(lVar2);
                    oVar5.Z();
                    if (oVar5.O) {
                        oVar5.n(iVar);
                    } else {
                        oVar5.l0();
                    }
                    p.V(h0VarA7, hVar, oVar5);
                    p.V(e1VarO7, hVar2, oVar5);
                    if (oVar5.O) {
                        l.c.r(i11, oVar5, i11, hVar3);
                    } else {
                        l.c.r(i11, oVar5, i11, hVar3);
                    }
                    l.c.v(oVar5, aVarH7, oVar5, 0, 2058660585);
                    boolean zBooleanValue2 = ((Boolean) t0Var16.getValue()).booleanValue();
                    oVar5.W(5004770);
                    zG2 = oVar5.g(t0Var16);
                    objM2 = oVar5.M();
                    if (zG2) {
                        objM2 = new v2(t0Var16, 5);
                        oVar5.i0(objM2);
                    } else {
                        objM2 = new v2(t0Var16, 5);
                        oVar5.i0(objM2);
                    }
                    oVar5.s(false);
                    f0.f(zBooleanValue2, (kg.a) objM2, a.f23379e, null, false, null, null, null, null, null, oVar5, 384, 4088);
                    boolean z22 = !((Boolean) t0Var16.getValue()).booleanValue();
                    oVar5.W(5004770);
                    zG3 = oVar5.g(t0Var16);
                    objM3 = oVar5.M();
                    if (zG3) {
                        objM3 = new v2(t0Var16, 6);
                        oVar5.i0(objM3);
                    } else {
                        objM3 = new v2(t0Var16, 6);
                        oVar5.i0(objM3);
                    }
                    oVar5.s(false);
                    f0.f(z22, (kg.a) objM3, a.f23380f, null, false, null, null, null, null, null, oVar5, 384, 4088);
                    l.c.w(oVar5, false, true, false, false);
                    if (str7 != null) {
                        strF2 = qf.c.b(new Object[]{str7}, R.string.t_57e830eefc, "McHost account: %1$s");
                    } else {
                        strF2 = qf.c.f(R.string.t_37da239861, "Sign in from Profile before submitting feedback.");
                    }
                    String str13 = strF2;
                    b0 b0Var3 = ((c7) oVar5.l(i2Var)).f24016k;
                    if (str7 != null) {
                        j10 = j;
                    } else {
                        j10 = j;
                    }
                    a7.b(str13, null, j10, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, b0Var3, oVar5, 0, 0, 65530);
                    String str14 = (String) t0Var17.getValue();
                    fillElement = androidx.compose.foundation.layout.c.f1153a;
                    oVar5.W(-1633490746);
                    t0Var2 = t0Var17;
                    t0Var3 = t0Var;
                    zG4 = oVar5.g(t0Var2) | oVar5.g(t0Var3);
                    objM4 = oVar5.M();
                    if (zG4) {
                        z2 = false;
                        objM4 = new d(t0Var2, t0Var3, null == true ? 1 : 0);
                        oVar5.i0(objM4);
                    } else {
                        z2 = false;
                        objM4 = new d(t0Var2, t0Var3, null == true ? 1 : 0);
                        oVar5.i0(objM4);
                    }
                    oVar5.s(z2);
                    i4.a(str14, (kg.c) objM4, fillElement, false, null, a.f23381g, null, null, null, null, null, false, null, null, null, true, 0, 0, null, null, null, oVar5, 1573248, 12582912, 8257464);
                    String str15 = (String) t0Var15.getValue();
                    oVar5.W(-1633490746);
                    t0Var4 = t0Var15;
                    zG5 = oVar5.g(t0Var4) | oVar5.g(t0Var3);
                    objM5 = oVar5.M();
                    if (zG5) {
                        objM5 = new d(t0Var4, t0Var3, 1);
                        oVar5.i0(objM5);
                    } else {
                        objM5 = new d(t0Var4, t0Var3, 1);
                        oVar5.i0(objM5);
                    }
                    oVar5.s(false);
                    i4.a(str15, (kg.c) objM5, fillElement, false, null, t0.f.b(oVar5, 1229185912, new j2(t0Var16, 7)), t0.f.b(oVar5, 1942383831, new j2(t0Var16, 8)), null, null, null, t0.f.b(oVar5, 1473080645, new j2(t0Var4, 9)), false, null, null, null, false, 10, 5, null, null, null, oVar5, 14156160, 905970048, 7597880);
                    if (((Boolean) t0Var3.getValue()).booleanValue()) {
                        oVar5.W(1551568342);
                        a7.b(qf.c.f(R.string.fb_sent_once, "Your email app opened with the message. Send it there once. A second email is not needed."), null, of.k.f28729f, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar5, 384, 0, 131066);
                        z8 = false;
                    } else {
                        z8 = false;
                        oVar5.W(854146523);
                    }
                    oVar5.s(z8);
                    str = (String) t0Var18.getValue();
                    if (str == null) {
                        oVar5.W(854198230);
                        oVar5.s(z8);
                        oVar = oVar5;
                        t0Var4 = t0Var4;
                        str2 = str7;
                        t0Var5 = t0Var18;
                        z10 = z19;
                    } else {
                        oVar5.W(854198231);
                        a7.b(str, null, ((i1) oVar5.l(k1.f24278a)).f24222w, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar5, 0, 0, 131066);
                        oVar5.W(-1224400529);
                        z10 = z19;
                        boolean zI3 = oVar5.i(y0Var2) | oVar5.g(t0Var16) | oVar5.g(t0Var2) | oVar5.h(z10);
                        str2 = str7;
                        zG6 = zI3 | oVar5.g(str2) | oVar5.g(t0Var4) | oVar5.g(t0Var18);
                        objM6 = oVar5.M();
                        if (zG6) {
                            z1 z1Var2 = new z1(y0Var2, z10, str2, t0Var16, t0Var2, t0Var4, t0Var18);
                            t0Var5 = t0Var18;
                            t0Var2 = t0Var2;
                            oVar5.i0(z1Var2);
                            objM6 = z1Var2;
                        } else {
                            z1 z1Var3 = new z1(y0Var2, z10, str2, t0Var16, t0Var2, t0Var4, t0Var18);
                            t0Var5 = t0Var18;
                            t0Var2 = t0Var2;
                            oVar5.i0(z1Var3);
                            objM6 = z1Var3;
                        }
                        z8 = false;
                        oVar5.s(false);
                        f0.o((kg.a) objM6, null, false, null, null, null, null, a.f23382h, oVar5, 805306368, 510);
                        oVar = oVar5;
                        oVar.s(false);
                    }
                    we.c.c(oVar, androidx.compose.foundation.layout.c.g(lVar2, 8));
                    oVar.s(z8);
                    oVar.s(true);
                    oVar.s(z8);
                    oVar.s(z8);
                    oVar.W(-1224400529);
                    zG7 = oVar.g(str2) | oVar.g(t0Var4) | oVar.g(str8) | oVar.g(t0Var16) | oVar.g(t0Var2) | oVar.h(z10) | oVar.i(context4) | oVar.g(t0Var5) | oVar.g(t0Var3);
                    objM7 = oVar.M();
                    if (zG7) {
                        final t0 t0Var23 = t0Var5;
                        final String str16 = str2;
                        final boolean z23 = z10;
                        kg.a aVar4 = new kg.a() { // from class: hf.e
                            /* JADX WARN: Code duplicated, block: B:21:0x00b3  */
                            /* JADX WARN: Code duplicated, block: B:36:0x00d4  */
                            @Override // kg.a
                            public final Object invoke() {
                                String str17;
                                Object objI3;
                                String str18;
                                Object objI4;
                                String str19 = str16;
                                String str110 = str8;
                                boolean z24 = z23;
                                Context context5 = context4;
                                t0 t0Var24 = t0Var4;
                                t0 t0Var25 = t0Var16;
                                t0 t0Var26 = t0Var2;
                                t0 t0Var27 = t0Var23;
                                t0 t0Var28 = t0Var3;
                                if (str19 == null) {
                                    str19 = "";
                                }
                                try {
                                    context5.startActivity(new Intent("android.intent.action.SENDTO", Uri.parse("mailto:mchostappsupport@gmail.com?subject=" + Uri.encode(a.i((String) t0Var26.getValue(), ((Boolean) t0Var25.getValue()).booleanValue(), z24)) + "&body=" + Uri.encode(a.g(str19, (String) t0Var24.getValue(), Build.VERSION.SDK_INT, th.F("Phone: " + Build.MANUFACTURER + ' ' + Build.MODEL, str110), ((Boolean) t0Var25.getValue()).booleanValue())))));
                                    t0Var27.setValue(null);
                                    t0Var28.setValue(Boolean.TRUE);
                                } catch (ActivityNotFoundException unused) {
                                    Context context6 = qf.c.f30553c;
                                    if (context6 != null) {
                                        try {
                                            objI4 = context6.getString(R.string.t_d2c2a6b26a);
                                        } catch (Throwable th2) {
                                            objI4 = n5.i(th2);
                                        }
                                        str18 = (String) (objI4 instanceof vf.h ? null : objI4);
                                        if (str18 == null) {
                                            str18 = "No email app is available. Install one, or copy this report and send it from webmail.";
                                        }
                                    } else {
                                        str18 = "No email app is available. Install one, or copy this report and send it from webmail.";
                                    }
                                    t0Var27.setValue(str18);
                                } catch (SecurityException unused2) {
                                    Context context7 = qf.c.f30553c;
                                    if (context7 != null) {
                                        try {
                                            objI3 = context7.getString(R.string.t_fdabf6f282);
                                        } catch (Throwable th3) {
                                            objI3 = n5.i(th3);
                                        }
                                        str17 = (String) (objI3 instanceof vf.h ? null : objI3);
                                        if (str17 == null) {
                                            str17 = "Android could not open your email app. Copy the report and send it from webmail.";
                                        }
                                    } else {
                                        str17 = "Android could not open your email app. Copy the report and send it from webmail.";
                                    }
                                    t0Var27.setValue(str17);
                                }
                                return r.f34459a;
                            }
                        };
                        str2 = str16;
                        oVar.i0(aVar4);
                        objM7 = aVar4;
                    } else {
                        final t0 t0Var24 = t0Var5;
                        final String str17 = str2;
                        final boolean z24 = z10;
                        kg.a aVar5 = new kg.a() { // from class: hf.e
                            /* JADX WARN: Code duplicated, block: B:21:0x00b3  */
                            /* JADX WARN: Code duplicated, block: B:36:0x00d4  */
                            @Override // kg.a
                            public final Object invoke() {
                                String str18;
                                Object objI3;
                                String str19;
                                Object objI4;
                                String str110 = str17;
                                String str111 = str8;
                                boolean z25 = z24;
                                Context context5 = context4;
                                t0 t0Var25 = t0Var4;
                                t0 t0Var26 = t0Var16;
                                t0 t0Var27 = t0Var2;
                                t0 t0Var28 = t0Var24;
                                t0 t0Var29 = t0Var3;
                                if (str110 == null) {
                                    str110 = "";
                                }
                                try {
                                    context5.startActivity(new Intent("android.intent.action.SENDTO", Uri.parse("mailto:mchostappsupport@gmail.com?subject=" + Uri.encode(a.i((String) t0Var27.getValue(), ((Boolean) t0Var26.getValue()).booleanValue(), z25)) + "&body=" + Uri.encode(a.g(str110, (String) t0Var25.getValue(), Build.VERSION.SDK_INT, th.F("Phone: " + Build.MANUFACTURER + ' ' + Build.MODEL, str111), ((Boolean) t0Var26.getValue()).booleanValue())))));
                                    t0Var28.setValue(null);
                                    t0Var29.setValue(Boolean.TRUE);
                                } catch (ActivityNotFoundException unused) {
                                    Context context6 = qf.c.f30553c;
                                    if (context6 != null) {
                                        try {
                                            objI4 = context6.getString(R.string.t_d2c2a6b26a);
                                        } catch (Throwable th2) {
                                            objI4 = n5.i(th2);
                                        }
                                        str19 = (String) (objI4 instanceof vf.h ? null : objI4);
                                        if (str19 == null) {
                                            str19 = "No email app is available. Install one, or copy this report and send it from webmail.";
                                        }
                                    } else {
                                        str19 = "No email app is available. Install one, or copy this report and send it from webmail.";
                                    }
                                    t0Var28.setValue(str19);
                                } catch (SecurityException unused2) {
                                    Context context7 = qf.c.f30553c;
                                    if (context7 != null) {
                                        try {
                                            objI3 = context7.getString(R.string.t_fdabf6f282);
                                        } catch (Throwable th3) {
                                            objI3 = n5.i(th3);
                                        }
                                        str18 = (String) (objI3 instanceof vf.h ? null : objI3);
                                        if (str18 == null) {
                                            str18 = "Android could not open your email app. Copy the report and send it from webmail.";
                                        }
                                    } else {
                                        str18 = "Android could not open your email app. Copy the report and send it from webmail.";
                                    }
                                    t0Var28.setValue(str18);
                                }
                                return r.f34459a;
                            }
                        };
                        str2 = str17;
                        oVar.i0(aVar5);
                        objM7 = aVar5;
                    }
                    aVar = (kg.a) objM7;
                    oVar.s(false);
                    if (((Boolean) t0Var3.getValue()).booleanValue()) {
                        oVar.W(-327416110);
                        oVar.W(-1224400529);
                        zG8 = oVar.g(t0Var20) | oVar.g(t0Var2) | oVar.g(t0Var4) | oVar.g(t0Var3);
                        objM8 = oVar.M();
                        if (zG8) {
                            j0 j0Var2 = new j0((Object) t0Var20, (Object) t0Var2, (Object) t0Var4, (Object) t0Var3, 6);
                            oVar.i0(j0Var2);
                            objM8 = j0Var2;
                        } else {
                            j0 j0Var3 = new j0((Object) t0Var20, (Object) t0Var2, (Object) t0Var4, (Object) t0Var3, 6);
                            oVar.i0(j0Var3);
                            objM8 = j0Var3;
                        }
                        oVar.s(false);
                        o oVar7 = oVar;
                        f0.a((kg.a) objM8, androidx.compose.foundation.layout.c.i(androidx.compose.foundation.layout.a.l(fillElement, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f10, 1), 48, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2), false, null, null, null, null, a.f23383i, oVar7, 805306416, 508);
                        oVar2 = oVar7;
                        f0.o(aVar, fillElement, false, null, null, null, null, a.j, oVar7, 805306416, 508);
                        z12 = false;
                        oVar2.s(false);
                    } else {
                        t0 t0Var25 = t0Var4;
                        oVar2 = oVar;
                        oVar2.W(-326972717);
                        String title2 = (String) t0Var2.getValue();
                        String details2 = (String) t0Var25.getValue();
                        kotlin.jvm.internal.m.f(title2, "title");
                        kotlin.jvm.internal.m.f(details2, "details");
                        if (str2 != null) {
                            z11 = false;
                        } else {
                            z11 = false;
                        }
                        f0.a(aVar, androidx.compose.foundation.layout.c.i(androidx.compose.foundation.layout.a.l(fillElement, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f10, 1), 48, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2), z11, null, null, null, null, a.f23384k, oVar2, 805306416, 504);
                        z12 = false;
                        oVar2.s(false);
                    }
                    l.c.w(oVar2, z12, true, z12, z12);
                }
                return r.f34459a;
            default:
                boolean z25 = this.C;
                kg.a aVar6 = (kg.a) this.f23393d;
                t0 t0Var26 = this.f23392c;
                t0 t0Var27 = this.f23394e;
                kg.f fVar5 = (kg.f) this.D;
                int i17 = 0;
                t0 t0Var28 = this.f23395f;
                kg.c cVar = (kg.c) this.H;
                String str18 = this.f23391b;
                t0 t0Var29 = this.E;
                t0 t0Var30 = this.F;
                t0 t0Var31 = this.G;
                o oVar8 = (o) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                o0 o0Var2 = l0.k.f26310a;
                if ((iIntValue2 & 3) != 2 || !oVar8.E()) {
                    x0.l lVar3 = x0.l.f35300a;
                    x0.o oVarO3 = a2.o(lVar3, a2.l(oVar8));
                    x.d dVar = x.i.f35174a;
                    x.f fVar6 = new x.f(10);
                    oVar8.W(-483455358);
                    h0 h0VarA8 = s.a(fVar6, x0.b.H, oVar8);
                    oVar8.W(-1323940314);
                    int i18 = oVar8.P;
                    e1 e1VarO8 = oVar8.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar2 = s1.j.f31843b;
                    t0.a aVarH8 = v0.h(oVarO3);
                    oVar8.Z();
                    if (oVar8.O) {
                        oVar8.n(iVar2);
                    } else {
                        oVar8.l0();
                    }
                    s1.h hVar4 = s1.j.f31847f;
                    p.V(h0VarA8, hVar4, oVar8);
                    s1.h hVar5 = s1.j.f31846e;
                    p.V(e1VarO8, hVar5, oVar8);
                    s1.h hVar6 = s1.j.f31848g;
                    if (oVar8.O) {
                        t0Var6 = t0Var27;
                    } else {
                        t0Var6 = t0Var27;
                        if (!kotlin.jvm.internal.m.a(oVar8.M(), Integer.valueOf(i18))) {
                        }
                        l.c.v(oVar8, aVarH8, oVar8, 0, 2058660585);
                        context = qf.c.f30553c;
                        if (context != null) {
                            try {
                                objI2 = context.getString(R.string.si_why);
                            } catch (Throwable th2) {
                                objI2 = n5.i(th2);
                            }
                            if (objI2 instanceof vf.h) {
                                objI2 = null;
                            }
                            str3 = (String) objI2;
                            if (str3 == null) {
                                str3 = "One account keeps your server time, Premium and friends' servers on every phone.";
                            }
                        } else {
                            str3 = "One account keeps your server time, Premium and friends' servers on every phone.";
                        }
                        String str19 = str3;
                        j11 = of.k.f28743u;
                        a7.b(str19, null, j11, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar8.l(d7.f24060a)).f24016k, oVar8, 384, 0, 65530);
                        z13 = !z25;
                        fillElement2 = androidx.compose.foundation.layout.c.f1153a;
                        f11 = 48;
                        x0.o oVarA = t1.f0.A(androidx.compose.foundation.layout.c.g(fillElement2, f11), "si_google");
                        u0 u0Var = j0.n0.f24398a;
                        j12 = of.k.f28729f;
                        m0 m0VarA = j0.n0.a(j12, 0L, u.c(0.75f, j12), 0L, oVar8, 10);
                        oVar3 = oVar8;
                        f12 = 12;
                        d1.m0 m0VarA2 = of.h0.a(f12);
                        oVar3.W(-1633490746);
                        zG9 = oVar3.g(aVar6);
                        objM9 = oVar3.M();
                        if (zG9 || objM9 == o0Var2) {
                            objM9 = new j3(aVar6, t0Var29, 1);
                            oVar3.i0(objM9);
                        }
                        oVar3.s(false);
                        f0.a((kg.a) objM9, oVarA, z13, m0VarA2, m0VarA, null, null, t0.f.b(oVar3, -72187115, new w2(z25, t0Var29, i17)), oVar3, 805306416, 480);
                        oVar3.W(912425085);
                        oVar3.s(false);
                        if (((Boolean) t0Var26.getValue()).booleanValue()) {
                            oVar3.W(913119175);
                            x0.f fVar7 = x0.b.F;
                            oVar3.W(693286680);
                            h0 h0VarA9 = a1.a(x.i.f35174a, fVar7, oVar3);
                            oVar3.W(-1323940314);
                            i12 = oVar3.P;
                            e1 e1VarO9 = oVar3.o();
                            t0.a aVarH9 = v0.h(lVar3);
                            oVar3.Z();
                            if (oVar3.O) {
                                oVar3.n(iVar2);
                            } else {
                                oVar3.l0();
                            }
                            p.V(h0VarA9, hVar4, oVar3);
                            p.V(e1VarO9, hVar5, oVar3);
                            if (oVar3.O || !kotlin.jvm.internal.m.a(oVar3.M(), Integer.valueOf(i12))) {
                                l.c.r(i12, oVar3, i12, hVar6);
                            }
                            l.c.v(oVar3, aVarH9, oVar3, 0, 2058660585);
                            x.f0 f0Var = x.f0.f35158c;
                            x0.o oVarB = f0Var.b(1.0f, true);
                            long j13 = of.k.f28727d;
                            t1.h(oVarB, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, j13, oVar3, 384, 2);
                            context2 = qf.c.f30553c;
                            if (context2 != null) {
                                try {
                                    objI = context2.getString(R.string.si_or_email);
                                } catch (Throwable th3) {
                                    objI = n5.i(th3);
                                }
                                if (objI instanceof vf.h) {
                                    objI = null;
                                }
                                str4 = (String) objI;
                                if (str4 == null) {
                                    str4 = "or with e-mail";
                                }
                            } else {
                                str4 = "or with e-mail";
                            }
                            lVar = lVar3;
                            a7.b(str4, androidx.compose.foundation.layout.a.l(lVar, 8, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2), j11, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar3.l(d7.f24060a)).f24019n, oVar3, 432, 0, 65528);
                            t1.h(f0Var.b(1.0f, true), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, j13, oVar3, 384, 2);
                            l.c.w(oVar3, false, true, false, false);
                            String str20 = (String) t0Var6.getValue();
                            b1 b1Var = new b1(6, 27);
                            fillElement3 = androidx.compose.foundation.layout.c.f1153a;
                            x0.o oVarA2 = t1.f0.A(fillElement3, "si_email_field");
                            oVar3.W(5004770);
                            t0Var7 = t0Var6;
                            zG10 = oVar3.g(t0Var7);
                            objM10 = oVar3.M();
                            i13 = 14;
                            if (zG10 || objM10 == o0Var2) {
                                objM10 = new z(t0Var7, i13);
                                oVar3.i0(objM10);
                            }
                            oVar3.s(false);
                            i4.a(str20, (kg.c) objM10, oVarA2, z13, null, c3.f22351k, null, null, null, null, null, false, null, b1Var, null, true, 0, 0, null, null, null, oVar3, 1573248, 12779520, 8224688);
                            String str21 = (String) t0Var30.getValue();
                            if (((Boolean) t0Var31.getValue()).booleanValue()) {
                                pVar = c0.f21826a;
                            } else {
                                pVar = new g2.p();
                            }
                            d0 d0Var = pVar;
                            b1 b1Var2 = new b1(7, 27);
                            if (((Boolean) t0Var28.getValue()).booleanValue()) {
                                aVar2 = c3.f22352l;
                            } else {
                                aVar2 = null;
                            }
                            x0.o oVarA3 = t1.f0.A(fillElement3, "si_password_field");
                            oVar3.W(5004770);
                            objM11 = oVar3.M();
                            if (objM11 == o0Var2) {
                                t0Var8 = t0Var30;
                                objM11 = new z(t0Var8, 15);
                                oVar3.i0(objM11);
                            } else {
                                t0Var8 = t0Var30;
                            }
                            oVar3.s(false);
                            i4.a(str21, (kg.c) objM11, oVarA3, z13, null, c3.f22353m, null, null, t0.f.b(oVar3, 389799598, new j2(t0Var31, i14)), null, aVar2, false, d0Var, b1Var2, null, true, 0, 0, null, null, null, oVar3, 806879664, 12779520, 8203696);
                            if (!z25 || sg.k.s0((String) t0Var7.getValue()) || ((String) t0Var8.getValue()).length() <= 0) {
                                z14 = false;
                            } else {
                                z14 = true;
                            }
                            x0.o oVarA4 = t1.f0.A(androidx.compose.foundation.layout.c.g(fillElement3, f11), "si_email_go");
                            m0 m0VarA3 = j0.n0.a(j12, 0L, u.c(0.45f, j12), 0L, oVar3, 10);
                            d1.m0 m0VarA4 = of.h0.a(f12);
                            oVar3.W(-1224400529);
                            zG11 = oVar3.g(fVar5) | oVar3.g(t0Var7) | oVar3.g(t0Var28);
                            objM12 = oVar3.M();
                            if (zG11 || objM12 == o0Var2) {
                                objM12 = new h3(fVar5, t0Var29, t0Var7, t0Var8, t0Var28);
                                oVar3.i0(objM12);
                            }
                            oVar3.s(false);
                            f0.a((kg.a) objM12, oVarA4, z14, m0VarA4, m0VarA3, null, null, t0.f.b(oVar3, -1110529232, new x2(z25, t0Var29, t0Var28, 0)), oVar3, 805306416, 480);
                            x0.o oVarA5 = t1.f0.A(fillElement3, "si_mode");
                            oVar3.W(5004770);
                            zG12 = oVar3.g(t0Var28);
                            objM13 = oVar3.M();
                            if (!zG12 || objM13 == o0Var2) {
                                z15 = false;
                                objM13 = new v2(t0Var28, 0);
                                oVar3.i0(objM13);
                            } else {
                                z15 = false;
                            }
                            oVar3.s(z15);
                            f0.o((kg.a) objM13, oVarA5, z13, null, null, null, null, t0.f.b(oVar3, 1933493757, new ef.b1(t0Var28, 1)), oVar3, 805306416, 504);
                            oVar3 = oVar3;
                            if (((Boolean) t0Var28.getValue()).booleanValue()) {
                                z16 = false;
                                oVar3.W(916658941);
                                oVar3.s(false);
                            } else {
                                oVar3.W(916391783);
                                x0.o oVarA6 = t1.f0.A(fillElement3, "si_forgot");
                                oVar3.W(-1746271574);
                                zG13 = oVar3.g(cVar) | oVar3.g(t0Var7);
                                objM14 = oVar3.M();
                                if (zG13 || objM14 == o0Var2) {
                                    objM14 = new r0(i13, cVar, t0Var29, t0Var7);
                                    oVar3.i0(objM14);
                                }
                                z16 = false;
                                oVar3.s(false);
                                f0.o((kg.a) objM14, oVarA6, z13, null, null, null, null, c3.f22354n, oVar3, 805306416, 504);
                                oVar3.s(false);
                            }
                            oVar3.s(z16);
                        } else {
                            oVar3.W(912474716);
                            x0.o oVarA7 = t1.f0.A(androidx.compose.foundation.layout.c.g(fillElement2, f11), "si_email_open");
                            d1.m0 m0VarA5 = of.h0.a(f12);
                            oVar3.W(5004770);
                            zG14 = oVar3.g(t0Var26);
                            objM15 = oVar3.M();
                            if (zG14 || objM15 == o0Var2) {
                                objM15 = new v2(t0Var26, 1);
                                oVar3.i0(objM15);
                            }
                            oVar3.s(false);
                            f0.j((kg.a) objM15, oVarA7, z13, m0VarA5, null, null, null, null, c3.j, oVar3, 805306416, 496);
                            oVar3.s(false);
                            lVar = lVar3;
                        }
                        if (sg.k.s0(str18)) {
                            z17 = false;
                            oVar3.W(916857341);
                            oVar3.s(false);
                        } else {
                            oVar3.W(916722801);
                            a7.b(str18, t1.f0.A(lVar, "si_notice"), u.f19345c, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar3.l(d7.f24060a)).f24016k, oVar3, 432, 0, 65528);
                            z17 = false;
                            oVar3.s(false);
                        }
                        l.c.w(oVar3, z17, true, z17, z17);
                    }
                    l.c.r(i18, oVar8, i18, hVar6);
                    l.c.v(oVar8, aVarH8, oVar8, 0, 2058660585);
                    context = qf.c.f30553c;
                    if (context != null) {
                        objI2 = context.getString(R.string.si_why);
                        if (objI2 instanceof vf.h) {
                            objI2 = null;
                        }
                        str3 = (String) objI2;
                        if (str3 == null) {
                            str3 = "One account keeps your server time, Premium and friends' servers on every phone.";
                        }
                    } else {
                        str3 = "One account keeps your server time, Premium and friends' servers on every phone.";
                    }
                    String str110 = str3;
                    j11 = of.k.f28743u;
                    a7.b(str110, null, j11, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar8.l(d7.f24060a)).f24016k, oVar8, 384, 0, 65530);
                    z13 = !z25;
                    fillElement2 = androidx.compose.foundation.layout.c.f1153a;
                    f11 = 48;
                    x0.o oVarA8 = t1.f0.A(androidx.compose.foundation.layout.c.g(fillElement2, f11), "si_google");
                    u0 u0Var2 = j0.n0.f24398a;
                    j12 = of.k.f28729f;
                    m0 m0VarA6 = j0.n0.a(j12, 0L, u.c(0.75f, j12), 0L, oVar8, 10);
                    oVar3 = oVar8;
                    f12 = 12;
                    d1.m0 m0VarA7 = of.h0.a(f12);
                    oVar3.W(-1633490746);
                    zG9 = oVar3.g(aVar6);
                    objM9 = oVar3.M();
                    if (zG9) {
                        objM9 = new j3(aVar6, t0Var29, 1);
                        oVar3.i0(objM9);
                    } else {
                        objM9 = new j3(aVar6, t0Var29, 1);
                        oVar3.i0(objM9);
                    }
                    oVar3.s(false);
                    f0.a((kg.a) objM9, oVarA8, z13, m0VarA7, m0VarA6, null, null, t0.f.b(oVar3, -72187115, new w2(z25, t0Var29, i17)), oVar3, 805306416, 480);
                    oVar3.W(912425085);
                    oVar3.s(false);
                    if (((Boolean) t0Var26.getValue()).booleanValue()) {
                        oVar3.W(912474716);
                        x0.o oVarA9 = t1.f0.A(androidx.compose.foundation.layout.c.g(fillElement2, f11), "si_email_open");
                        d1.m0 m0VarA8 = of.h0.a(f12);
                        oVar3.W(5004770);
                        zG14 = oVar3.g(t0Var26);
                        objM15 = oVar3.M();
                        if (zG14) {
                            objM15 = new v2(t0Var26, 1);
                            oVar3.i0(objM15);
                        } else {
                            objM15 = new v2(t0Var26, 1);
                            oVar3.i0(objM15);
                        }
                        oVar3.s(false);
                        f0.j((kg.a) objM15, oVarA9, z13, m0VarA8, null, null, null, null, c3.j, oVar3, 805306416, 496);
                        oVar3.s(false);
                        lVar = lVar3;
                    } else {
                        oVar3.W(913119175);
                        x0.f fVar8 = x0.b.F;
                        oVar3.W(693286680);
                        h0 h0VarA10 = a1.a(x.i.f35174a, fVar8, oVar3);
                        oVar3.W(-1323940314);
                        i12 = oVar3.P;
                        e1 e1VarO10 = oVar3.o();
                        t0.a aVarH10 = v0.h(lVar3);
                        oVar3.Z();
                        if (oVar3.O) {
                            oVar3.n(iVar2);
                        } else {
                            oVar3.l0();
                        }
                        p.V(h0VarA10, hVar4, oVar3);
                        p.V(e1VarO10, hVar5, oVar3);
                        if (oVar3.O) {
                            l.c.r(i12, oVar3, i12, hVar6);
                        } else {
                            l.c.r(i12, oVar3, i12, hVar6);
                        }
                        l.c.v(oVar3, aVarH10, oVar3, 0, 2058660585);
                        x.f0 f0Var2 = x.f0.f35158c;
                        x0.o oVarB2 = f0Var2.b(1.0f, true);
                        long j14 = of.k.f28727d;
                        t1.h(oVarB2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, j14, oVar3, 384, 2);
                        context2 = qf.c.f30553c;
                        if (context2 != null) {
                            objI = context2.getString(R.string.si_or_email);
                            if (objI instanceof vf.h) {
                                objI = null;
                            }
                            str4 = (String) objI;
                            if (str4 == null) {
                                str4 = "or with e-mail";
                            }
                        } else {
                            str4 = "or with e-mail";
                        }
                        lVar = lVar3;
                        a7.b(str4, androidx.compose.foundation.layout.a.l(lVar, 8, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2), j11, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar3.l(d7.f24060a)).f24019n, oVar3, 432, 0, 65528);
                        t1.h(f0Var2.b(1.0f, true), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, j14, oVar3, 384, 2);
                        l.c.w(oVar3, false, true, false, false);
                        String str22 = (String) t0Var6.getValue();
                        b1 b1Var3 = new b1(6, 27);
                        fillElement3 = androidx.compose.foundation.layout.c.f1153a;
                        x0.o oVarA10 = t1.f0.A(fillElement3, "si_email_field");
                        oVar3.W(5004770);
                        t0Var7 = t0Var6;
                        zG10 = oVar3.g(t0Var7);
                        objM10 = oVar3.M();
                        i13 = 14;
                        if (zG10) {
                            objM10 = new z(t0Var7, i13);
                            oVar3.i0(objM10);
                        } else {
                            objM10 = new z(t0Var7, i13);
                            oVar3.i0(objM10);
                        }
                        oVar3.s(false);
                        i4.a(str22, (kg.c) objM10, oVarA10, z13, null, c3.f22351k, null, null, null, null, null, false, null, b1Var3, null, true, 0, 0, null, null, null, oVar3, 1573248, 12779520, 8224688);
                        String str23 = (String) t0Var30.getValue();
                        if (((Boolean) t0Var31.getValue()).booleanValue()) {
                            pVar = c0.f21826a;
                        } else {
                            pVar = new g2.p();
                        }
                        d0 d0Var2 = pVar;
                        b1 b1Var4 = new b1(7, 27);
                        if (((Boolean) t0Var28.getValue()).booleanValue()) {
                            aVar2 = c3.f22352l;
                        } else {
                            aVar2 = null;
                        }
                        x0.o oVarA11 = t1.f0.A(fillElement3, "si_password_field");
                        oVar3.W(5004770);
                        objM11 = oVar3.M();
                        if (objM11 == o0Var2) {
                            t0Var8 = t0Var30;
                            objM11 = new z(t0Var8, 15);
                            oVar3.i0(objM11);
                        } else {
                            t0Var8 = t0Var30;
                        }
                        oVar3.s(false);
                        i4.a(str23, (kg.c) objM11, oVarA11, z13, null, c3.f22353m, null, null, t0.f.b(oVar3, 389799598, new j2(t0Var31, i14)), null, aVar2, false, d0Var2, b1Var4, null, true, 0, 0, null, null, null, oVar3, 806879664, 12779520, 8203696);
                        if (z25) {
                            z14 = false;
                        } else {
                            z14 = false;
                        }
                        x0.o oVarA12 = t1.f0.A(androidx.compose.foundation.layout.c.g(fillElement3, f11), "si_email_go");
                        m0 m0VarA9 = j0.n0.a(j12, 0L, u.c(0.45f, j12), 0L, oVar3, 10);
                        d1.m0 m0VarA10 = of.h0.a(f12);
                        oVar3.W(-1224400529);
                        zG11 = oVar3.g(fVar5) | oVar3.g(t0Var7) | oVar3.g(t0Var28);
                        objM12 = oVar3.M();
                        if (zG11) {
                            objM12 = new h3(fVar5, t0Var29, t0Var7, t0Var8, t0Var28);
                            oVar3.i0(objM12);
                        } else {
                            objM12 = new h3(fVar5, t0Var29, t0Var7, t0Var8, t0Var28);
                            oVar3.i0(objM12);
                        }
                        oVar3.s(false);
                        f0.a((kg.a) objM12, oVarA12, z14, m0VarA10, m0VarA9, null, null, t0.f.b(oVar3, -1110529232, new x2(z25, t0Var29, t0Var28, 0)), oVar3, 805306416, 480);
                        x0.o oVarA13 = t1.f0.A(fillElement3, "si_mode");
                        oVar3.W(5004770);
                        zG12 = oVar3.g(t0Var28);
                        objM13 = oVar3.M();
                        if (zG12) {
                            z15 = false;
                            objM13 = new v2(t0Var28, 0);
                            oVar3.i0(objM13);
                        } else {
                            z15 = false;
                            objM13 = new v2(t0Var28, 0);
                            oVar3.i0(objM13);
                        }
                        oVar3.s(z15);
                        f0.o((kg.a) objM13, oVarA13, z13, null, null, null, null, t0.f.b(oVar3, 1933493757, new ef.b1(t0Var28, 1)), oVar3, 805306416, 504);
                        oVar3 = oVar3;
                        if (((Boolean) t0Var28.getValue()).booleanValue()) {
                            oVar3.W(916391783);
                            x0.o oVarA14 = t1.f0.A(fillElement3, "si_forgot");
                            oVar3.W(-1746271574);
                            zG13 = oVar3.g(cVar) | oVar3.g(t0Var7);
                            objM14 = oVar3.M();
                            if (zG13) {
                                objM14 = new r0(i13, cVar, t0Var29, t0Var7);
                                oVar3.i0(objM14);
                            } else {
                                objM14 = new r0(i13, cVar, t0Var29, t0Var7);
                                oVar3.i0(objM14);
                            }
                            z16 = false;
                            oVar3.s(false);
                            f0.o((kg.a) objM14, oVarA14, z13, null, null, null, null, c3.f22354n, oVar3, 805306416, 504);
                            oVar3.s(false);
                        } else {
                            z16 = false;
                            oVar3.W(916658941);
                            oVar3.s(false);
                        }
                        oVar3.s(z16);
                    }
                    if (sg.k.s0(str18)) {
                        oVar3.W(916722801);
                        a7.b(str18, t1.f0.A(lVar, "si_notice"), u.f19345c, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar3.l(d7.f24060a)).f24016k, oVar3, 432, 0, 65528);
                        z17 = false;
                        oVar3.s(false);
                    } else {
                        z17 = false;
                        oVar3.W(916857341);
                        oVar3.s(false);
                    }
                    l.c.w(oVar3, z17, true, z17, z17);
                    break;
                } else {
                    oVar8.Q();
                }
                return r.f34459a;
        }
    }

    public /* synthetic */ c(boolean z2, kg.a aVar, kg.a aVar2, t0 t0Var, t0 t0Var2, kg.f fVar, t0 t0Var3, kg.c cVar, String str, t0 t0Var4, t0 t0Var5, t0 t0Var6) {
        this.f23390a = 2;
        this.C = z2;
        this.f23393d = aVar;
        this.f23392c = t0Var;
        this.f23394e = t0Var2;
        this.D = fVar;
        this.f23395f = t0Var3;
        this.H = cVar;
        this.f23391b = str;
        this.E = t0Var4;
        this.F = t0Var5;
        this.G = t0Var6;
    }
}
