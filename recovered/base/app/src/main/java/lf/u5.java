package lf;

import android.content.Context;
import androidx.compose.foundation.layout.FillElement;
import cf.ii;
import cf.th;
import com.fatfrog.mchost.R;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class u5 implements kg.e {
    public final /* synthetic */ l0.t0 C;
    public final /* synthetic */ l0.t0 D;
    public final /* synthetic */ boolean E;
    public final /* synthetic */ Context F;
    public final /* synthetic */ l0.t0 G;
    public final /* synthetic */ l0.t0 H;
    public final /* synthetic */ kg.a I;
    public final /* synthetic */ l0.t0 J;
    public final /* synthetic */ boolean K;
    public final /* synthetic */ int L;
    public final /* synthetic */ l0.w0 M;
    public final /* synthetic */ kg.e N;
    public final /* synthetic */ t0.a O;
    public final /* synthetic */ l0.t0 P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ l0.w0 R;
    public final /* synthetic */ l0.w0 S;
    public final /* synthetic */ l0.t0 T;
    public final /* synthetic */ kg.a U;
    public final /* synthetic */ t0.a V;
    public final /* synthetic */ l0.t0 W;
    public final /* synthetic */ l0.t0 X;
    public final /* synthetic */ kg.c Y;
    public final /* synthetic */ int Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27617a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final /* synthetic */ int f27618a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kg.a f27619b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ xe.g f27620c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f27621d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t0.a f27622e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f27623f;

    public /* synthetic */ u5(kg.a aVar, xe.g gVar, boolean z2, t0.a aVar2, String str, l0.t0 t0Var, l0.t0 t0Var2, boolean z8, Context context, l0.t0 t0Var3, l0.t0 t0Var4, kg.a aVar3, l0.t0 t0Var5, boolean z10, int i4, l0.w0 w0Var, kg.e eVar, t0.a aVar4, l0.t0 t0Var6, int i10, l0.w0 w0Var2, l0.w0 w0Var3, l0.t0 t0Var7, kg.a aVar5, t0.a aVar6, l0.t0 t0Var8, l0.t0 t0Var9, kg.c cVar, int i11, int i12, int i13) {
        this.f27617a = i13;
        this.f27619b = aVar;
        this.f27620c = gVar;
        this.f27621d = z2;
        this.f27622e = aVar2;
        this.f27623f = str;
        this.C = t0Var;
        this.D = t0Var2;
        this.E = z8;
        this.F = context;
        this.G = t0Var3;
        this.H = t0Var4;
        this.I = aVar3;
        this.J = t0Var5;
        this.K = z10;
        this.L = i4;
        this.M = w0Var;
        this.N = eVar;
        this.O = aVar4;
        this.P = t0Var6;
        this.Q = i10;
        this.R = w0Var2;
        this.S = w0Var3;
        this.T = t0Var7;
        this.U = aVar5;
        this.V = aVar6;
        this.W = t0Var8;
        this.X = t0Var9;
        this.Y = cVar;
        this.Z = i11;
        this.f27618a0 = i12;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:36:0x01af  */
    /* JADX WARN: Code duplicated, block: B:39:0x047d  */
    /* JADX WARN: Code duplicated, block: B:41:0x048d  */
    /* JADX WARN: Code duplicated, block: B:44:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:46:0x04d3  */
    /* JADX WARN: Code duplicated, block: B:51:0x04f3  */
    /* JADX WARN: Code duplicated, block: B:58:0x0530  */
    /* JADX WARN: Code duplicated, block: B:61:0x05a0  */
    /* JADX WARN: Code duplicated, block: B:62:0x05ba  */
    /* JADX WARN: Code duplicated, block: B:65:0x0666  */
    /* JADX WARN: Code duplicated, block: B:66:0x066a  */
    /* JADX WARN: Code duplicated, block: B:71:0x0685  */
    /* JADX WARN: Code duplicated, block: B:76:0x06bb  */
    /* JADX WARN: Code duplicated, block: B:78:0x06c6  */
    /* JADX WARN: Code duplicated, block: B:83:0x0761  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v30 */
    /* JADX WARN: Type inference failed for: r9v31, types: [boolean, int] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        s1.i iVar;
        vf.r rVar;
        s1.h hVar;
        s1.i iVar2;
        s1.h hVar2;
        h1.f fVarB;
        l0.t0 t0Var;
        l0.t0 t0Var2;
        final boolean z2;
        l0.t0 t0Var3;
        l0.t0 t0Var4;
        l0.t0 t0Var5;
        final int i4;
        final l0.w0 w0Var;
        final l0.w0 w0Var2;
        final l0.w0 w0Var3;
        l0.t0 t0Var6;
        boolean z8;
        int i10;
        s1.i iVar3;
        s1.h hVar3;
        l0.t0 t0Var7;
        boolean zG;
        Object objM;
        s1.h hVar4;
        s1.i iVar4;
        l0.t0 t0Var8;
        l0.o oVar;
        ?? r10;
        String str;
        l0.t0 t0Var9;
        xe.g gVar;
        l0.t0 t0Var10;
        s1.i iVar5;
        boolean z10;
        l0.o oVar2;
        int i11;
        l0.o oVar3;
        int i12;
        String str2;
        kg.c cVar;
        xe.g gVar2;
        int i13;
        int i14;
        l0.t0 t0Var11;
        l0.t0 t0Var12;
        boolean zG2;
        Object objM2;
        int i15 = this.f27617a;
        vf.r rVar2 = vf.r.f34459a;
        switch (i15) {
            case 0:
                l0.o oVar4 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar4.E()) {
                    oVar4.Q();
                } else {
                    j0.k6.a(androidx.compose.foundation.layout.c.d(1.0f), null, of.k.f28724a, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, t0.f.b(oVar4, 1731686704, new u5(this.f27619b, this.f27620c, this.f27621d, this.f27622e, this.f27623f, this.C, this.D, this.E, this.F, this.G, this.H, this.I, this.J, this.K, this.L, this.M, this.N, this.O, this.P, this.Q, this.R, this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.f27618a0, 1)), oVar4, 12583302, 122);
                }
                return rVar2;
            default:
                l0.o oVar5 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar5.E()) {
                    oVar5.Q();
                    return rVar2;
                }
                x0.o oVarK = z7.e0.k(z7.e0.p(androidx.compose.foundation.layout.c.d(1.0f)));
                oVar5.W(-483455358);
                x.b bVar = x.i.f35176c;
                x0.e eVar = x0.b.H;
                q1.h0 h0VarA = x.s.a(bVar, eVar, oVar5);
                oVar5.W(-1323940314);
                int i16 = oVar5.P;
                l0.e1 e1VarO = oVar5.o();
                s1.k.f31854y.getClass();
                s1.i iVar6 = s1.j.f31843b;
                t0.a aVarH = q1.v0.h(oVarK);
                oVar5.Z();
                if (oVar5.O) {
                    oVar5.n(iVar6);
                } else {
                    oVar5.l0();
                }
                s1.h hVar5 = s1.j.f31847f;
                l0.p.V(h0VarA, hVar5, oVar5);
                s1.h hVar6 = s1.j.f31846e;
                l0.p.V(e1VarO, hVar6, oVar5);
                s1.h hVar7 = s1.j.f31848g;
                if (oVar5.O || !kotlin.jvm.internal.m.a(oVar5.M(), Integer.valueOf(i16))) {
                    l.c.r(i16, oVar5, i16, hVar7);
                }
                l.c.v(oVar5, aVarH, oVar5, 0, 2058660585);
                String strF = qf.c.f(R.string.t_28af3cc737, "Server settings");
                final xe.g gVar3 = this.f27620c;
                String str3 = gVar3.f35955b;
                final boolean z11 = this.f27621d;
                boolean z12 = !z11;
                kg.a aVar = this.f27619b;
                x.R(strF, aVar, null, str3, z12, 0L, null, oVar5, 0, 100);
                x0.l lVar = x0.l.f35300a;
                x0.o oVarA = x.t.a(lVar, 1.0f);
                FillElement fillElement = androidx.compose.foundation.layout.c.f1153a;
                float f10 = 16;
                x0.o oVarL = androidx.compose.foundation.layout.a.l(kb.a2.o(oVarA.j(fillElement), kb.a2.l(oVar5)), f10, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2);
                float f11 = 12;
                x.f fVar = new x.f(f11);
                oVar5.W(-483455358);
                q1.h0 h0VarA2 = x.s.a(fVar, eVar, oVar5);
                oVar5.W(-1323940314);
                int i17 = oVar5.P;
                l0.e1 e1VarO2 = oVar5.o();
                t0.a aVarH2 = q1.v0.h(oVarL);
                oVar5.Z();
                if (oVar5.O) {
                    iVar = iVar6;
                    oVar5.n(iVar);
                } else {
                    iVar = iVar6;
                    oVar5.l0();
                }
                l0.p.V(h0VarA2, hVar5, oVar5);
                l0.p.V(e1VarO2, hVar6, oVar5);
                if (!oVar5.O) {
                    rVar = rVar2;
                    if (kotlin.jvm.internal.m.a(oVar5.M(), Integer.valueOf(i17))) {
                        hVar = hVar7;
                    }
                    l.c.v(oVar5, aVarH2, oVar5, 0, 2058660585);
                    iVar2 = iVar;
                    hVar2 = hVar;
                    of.l.f(qf.c.f(R.string.rd_restart_note, "Changes marked ↻ apply after a server restart."), ii.m(), 0L, 0L, null, null, oVar5, 0, 60);
                    String strF2 = qf.c.f(R.string.rd_basics, "Basics");
                    fVarB = androidx.room.p0.f1722a;
                    if (fVarB != null) {
                        h1.e eVar2 = new h1.e("Filled.Badge", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i18 = h1.i0.f23008a;
                        d1.o0 o0Var = new d1.o0(d1.u.f19344b);
                        h1.g gVar4 = new h1.g(0);
                        gVar4.j(20.0f, 7.0f);
                        gVar4.g(-5.0f);
                        gVar4.n(4.0f);
                        gVar4.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                        gVar4.g(-2.0f);
                        gVar4.d(9.9f, 2.0f, 9.0f, 2.9f, 9.0f, 4.0f);
                        gVar4.o(3.0f);
                        gVar4.f(4.0f);
                        gVar4.d(2.9f, 7.0f, 2.0f, 7.9f, 2.0f, 9.0f);
                        gVar4.o(11.0f);
                        gVar4.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                        gVar4.g(16.0f);
                        gVar4.e(1.1f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2.0f, -0.9f, 2.0f, -2.0f);
                        gVar4.n(9.0f);
                        gVar4.d(22.0f, 7.9f, 21.1f, 7.0f, 20.0f, 7.0f);
                        gVar4.c();
                        gVar4.j(9.0f, 12.0f);
                        gVar4.e(0.83f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.5f, 0.67f, 1.5f, 1.5f);
                        gVar4.k(9.83f, 15.0f, 9.0f, 15.0f);
                        gVar4.l(-1.5f, -0.67f, -1.5f, -1.5f);
                        gVar4.k(8.17f, 12.0f, 9.0f, 12.0f);
                        gVar4.c();
                        gVar4.j(12.0f, 18.0f);
                        gVar4.f(6.0f);
                        gVar4.o(-0.75f);
                        gVar4.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.0f, 2.0f, -1.5f, 3.0f, -1.5f);
                        gVar4.l(3.0f, 0.5f, 3.0f, 1.5f);
                        gVar4.n(18.0f);
                        gVar4.c();
                        gVar4.j(13.0f, 9.0f);
                        gVar4.g(-2.0f);
                        gVar4.n(4.0f);
                        gVar4.g(2.0f);
                        gVar4.n(9.0f);
                        gVar4.c();
                        gVar4.j(18.0f, 16.5f);
                        gVar4.g(-4.0f);
                        gVar4.n(15.0f);
                        gVar4.g(4.0f);
                        gVar4.n(16.5f);
                        gVar4.c();
                        gVar4.j(18.0f, 13.5f);
                        gVar4.g(-4.0f);
                        gVar4.n(12.0f);
                        gVar4.g(4.0f);
                        gVar4.n(13.5f);
                        gVar4.c();
                        h1.e.a(eVar2, gVar4.f22978a, o0Var);
                        fVarB = eVar2.b();
                        androidx.room.p0.f1722a = fVarB;
                    }
                    long j = of.k.f28729f;
                    long j10 = of.k.f28732i;
                    t0Var = this.C;
                    t0Var2 = this.D;
                    z2 = this.E;
                    final Context context = this.F;
                    of.l.j(strF2, fVarB, j, j10, null, t0.f.b(oVar5, 1085853154, new ef.q(t0Var, z11, t0Var2, z2, gVar3, context, 1)), oVar5, 200064);
                    String strF3 = qf.c.f(R.string.t_e04c712a30, "Gameplay");
                    h1.f fVarO = cf.a5.o();
                    long j11 = of.k.f28735m;
                    long j12 = of.k.f28736n;
                    t0Var3 = this.G;
                    t0Var4 = this.H;
                    kg.a aVar2 = this.I;
                    t0Var5 = this.J;
                    of.l.j(strF3, fVarO, j11, j12, null, t0.f.b(oVar5, 768700811, new ef.q(t0Var3, z11, t0Var4, z2, aVar2, t0Var5, 2)), oVar5, 200064);
                    String strF4 = qf.c.f(R.string.rd_players, "Players");
                    h1.f fVarQ = cf.j5.q();
                    long j13 = of.k.f28737o;
                    long j14 = of.k.f28738p;
                    final boolean z13 = this.K;
                    i4 = this.L;
                    w0Var = this.M;
                    final kg.e eVar3 = this.N;
                    final t0.a aVar3 = this.O;
                    of.l.j(strF4, fVarQ, j13, j14, null, t0.f.b(oVar5, -1185203222, new kg.f() { // from class: lf.d6
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r2v33 */
                        /* JADX WARN: Type inference failed for: r2v7 */
                        /* JADX WARN: Type inference failed for: r2v8, types: [boolean, int] */
                        @Override // kg.f
                        public final Object invoke(Object obj3, Object obj4, Object obj5) throws Throwable {
                            boolean z14;
                            boolean z15;
                            final ?? r7;
                            l0.o oVar6;
                            boolean z16;
                            boolean z17;
                            boolean z18;
                            l0.o0 o0Var2 = l0.o0.f26392e;
                            x.t SettingsSection = (x.t) obj3;
                            l0.o oVar7 = (l0.o) obj4;
                            int iIntValue = ((Integer) obj5).intValue();
                            kotlin.jvm.internal.m.f(SettingsSection, "$this$SettingsSection");
                            if ((iIntValue & 17) == 16 && oVar7.E()) {
                                oVar7.Q();
                            } else {
                                String strF5 = qf.c.f(R.string.rd_players_count, "How many people can play");
                                String strF6 = qf.c.f(R.string.rd_players_hint, "More players need more power from the phone");
                                final int i19 = i4;
                                final boolean z19 = z11;
                                final l0.w0 w0Var4 = w0Var;
                                of.l.i(strF5, null, strF6, null, false, t0.f.b(oVar7, -493706327, new kg.f() { // from class: lf.x5
                                    @Override // kg.f
                                    public final Object invoke(Object obj6, Object obj7, Object obj8) throws Throwable {
                                        x.b1 SettingsRow = (x.b1) obj6;
                                        l0.o oVar8 = (l0.o) obj7;
                                        int iIntValue2 = ((Integer) obj8).intValue();
                                        kotlin.jvm.internal.m.f(SettingsRow, "$this$SettingsRow");
                                        if ((iIntValue2 & 17) == 16 && oVar8.E()) {
                                            oVar8.Q();
                                        } else {
                                            l0.w0 w0Var5 = w0Var4;
                                            int iH = (int) w0Var5.h();
                                            boolean z20 = !z19;
                                            oVar8.W(5004770);
                                            boolean zG3 = oVar8.g(w0Var5);
                                            Object objM3 = oVar8.M();
                                            if (zG3 || objM3 == l0.k.f26310a) {
                                                objM3 = new kf.y(w0Var5, 7);
                                                oVar8.i0(objM3);
                                            }
                                            oVar8.s(false);
                                            g6.k(iH, i19, z20, (kg.c) objM3, oVar8, 48);
                                        }
                                        return vf.r.f34459a;
                                    }
                                }), oVar7, 221184, 10);
                                x0.l lVar2 = x0.l.f35300a;
                                boolean z20 = z2;
                                if (z20) {
                                    oVar7.W(537756344);
                                    oVar7.s(false);
                                } else {
                                    oVar7.W(-813947492);
                                    float f12 = 16;
                                    x0.o oVarN = androidx.compose.foundation.layout.a.n(lVar2, f12, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f12, 8, 2);
                                    oVar7.W(733328855);
                                    q1.h0 h0VarC = x.n.c(x0.b.f35284a, false, oVar7);
                                    oVar7.W(-1323940314);
                                    int i20 = oVar7.P;
                                    l0.e1 e1VarO3 = oVar7.o();
                                    s1.k.f31854y.getClass();
                                    s1.i iVar7 = s1.j.f31843b;
                                    t0.a aVarH3 = q1.v0.h(oVarN);
                                    oVar7.Z();
                                    if (oVar7.O) {
                                        oVar7.n(iVar7);
                                    } else {
                                        oVar7.l0();
                                    }
                                    l0.p.V(h0VarC, s1.j.f31847f, oVar7);
                                    l0.p.V(e1VarO3, s1.j.f31846e, oVar7);
                                    s1.h hVar8 = s1.j.f31848g;
                                    if (oVar7.O || !kotlin.jvm.internal.m.a(oVar7.M(), Integer.valueOf(i20))) {
                                        l.c.r(i20, oVar7, i20, hVar8);
                                    }
                                    l.c.s(0, aVarH3, new l0.r1(oVar7), oVar7, 2058660585);
                                    g6.f(qf.c.b(new Object[]{20}, R.string.players_premium_here_20, "With Premium: up to %1$s players (depending on phone performance)"), oVar7, 0);
                                    oVar7.s(false);
                                    oVar7.s(true);
                                    com.google.android.recaptcha.internal.a.t(oVar7, false, false, false);
                                }
                                xe.f fVar2 = xe.f.f35949a;
                                int iH = (int) w0Var4.h();
                                if (!z13 || iH <= 10) {
                                    z14 = z20;
                                    z15 = z19;
                                    r7 = 0;
                                    oVar7.W(538328728);
                                    oVar7.s(false);
                                    oVar6 = oVar7;
                                } else {
                                    oVar7.W(-813931012);
                                    float f13 = 16;
                                    z15 = z19;
                                    z14 = z20;
                                    r7 = 0;
                                    j0.a7.b(qf.c.b(new Object[]{10}, R.string.players_weak_phone_note, "This phone may lag with more than %1$s players."), t1.f0.A(androidx.compose.foundation.layout.a.n(lVar2, f13, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f13, 8, 2), "players_lag_note"), of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar7.l(j0.d7.f24060a)).f24017l, oVar7, 432, 0, 65528);
                                    l0.o oVar8 = oVar7;
                                    oVar8.s(false);
                                    oVar6 = oVar8;
                                }
                                final xe.g gVar5 = gVar3;
                                String serverId = gVar5.f35954a;
                                oVar6.W(5004770);
                                boolean zG3 = oVar6.g(serverId);
                                Object objM3 = oVar6.M();
                                final Context c10 = context;
                                Object obj6 = l0.k.f26310a;
                                if (zG3 || objM3 == obj6) {
                                    kotlin.jvm.internal.m.f(c10, "c");
                                    kotlin.jvm.internal.m.f(serverId, "serverId");
                                    objM3 = l0.p.M(Boolean.valueOf(c10.getSharedPreferences("empty_server_stop", r7).getBoolean(serverId, true)), o0Var2);
                                    oVar6.i0(objM3);
                                }
                                final l0.t0 t0Var13 = (l0.t0) objM3;
                                oVar6.s(r7);
                                of.l.i(qf.c.f(R.string.win_empty_stop, "Stop an empty server after 15 min (saves battery)"), null, qf.c.f(R.string.win_empty_stop_hint, "Only when playing at home over Wi-Fi"), null, false, t0.f.b(oVar6, 1771830176, new kg.f() { // from class: lf.y5
                                    @Override // kg.f
                                    public final Object invoke(Object obj7, Object obj8, Object obj9) throws Throwable {
                                        int i21 = r7;
                                        x.b1 SettingsRow = (x.b1) obj7;
                                        l0.o oVar9 = (l0.o) obj8;
                                        int iIntValue2 = ((Integer) obj9).intValue();
                                        switch (i21) {
                                            case 0:
                                                kotlin.jvm.internal.m.f(SettingsRow, "$this$SettingsRow");
                                                if ((iIntValue2 & 17) == 16 && oVar9.E()) {
                                                    oVar9.Q();
                                                } else {
                                                    l0.t0 t0Var14 = t0Var13;
                                                    boolean zBooleanValue = ((Boolean) t0Var14.getValue()).booleanValue();
                                                    oVar9.W(-1746271574);
                                                    boolean zG4 = oVar9.g(t0Var14);
                                                    Context context2 = c10;
                                                    boolean zI = zG4 | oVar9.i(context2);
                                                    xe.g gVar6 = gVar5;
                                                    boolean zG5 = zI | oVar9.g(gVar6);
                                                    Object objM4 = oVar9.M();
                                                    if (zG5 || objM4 == l0.k.f26310a) {
                                                        objM4 = new t5(1, context2, t0Var14, gVar6);
                                                        oVar9.i0(objM4);
                                                    }
                                                    oVar9.s(false);
                                                    g6.c(zBooleanValue, (kg.c) objM4, false, t1.f0.A(x0.l.f35300a, "empty_stop_switch"), oVar9, 3072, 4);
                                                }
                                                break;
                                            default:
                                                kotlin.jvm.internal.m.f(SettingsRow, "$this$SettingsRow");
                                                if ((iIntValue2 & 17) == 16 && oVar9.E()) {
                                                    oVar9.Q();
                                                } else {
                                                    l0.t0 t0Var15 = t0Var13;
                                                    boolean zBooleanValue2 = ((Boolean) t0Var15.getValue()).booleanValue();
                                                    oVar9.W(-1746271574);
                                                    boolean zG6 = oVar9.g(t0Var15);
                                                    Context context3 = c10;
                                                    boolean zI2 = zG6 | oVar9.i(context3);
                                                    xe.g gVar7 = gVar5;
                                                    boolean zG7 = zI2 | oVar9.g(gVar7);
                                                    Object objM5 = oVar9.M();
                                                    if (zG7 || objM5 == l0.k.f26310a) {
                                                        objM5 = new t5(2, context3, t0Var15, gVar7);
                                                        oVar9.i0(objM5);
                                                    }
                                                    oVar9.s(false);
                                                    g6.c(zBooleanValue2, (kg.c) objM5, false, t1.f0.A(x0.l.f35300a, "time_chat_switch"), oVar9, 3072, 4);
                                                }
                                                break;
                                        }
                                        return vf.r.f34459a;
                                    }
                                }), oVar6, 196608, 26);
                                if (z14) {
                                    oVar6.W(539936760);
                                    oVar6.s(false);
                                } else {
                                    oVar6.W(539261177);
                                    oVar6.W(5004770);
                                    boolean zG4 = oVar6.g(serverId);
                                    Object objM4 = oVar6.M();
                                    if (zG4 || objM4 == obj6) {
                                        kotlin.jvm.internal.m.f(c10, "c");
                                        kotlin.jvm.internal.m.f(serverId, "serverId");
                                        z18 = false;
                                        objM4 = l0.p.M(Boolean.valueOf(c10.getSharedPreferences("play_window_notices", 0).getBoolean(serverId.concat(".chat"), true)), o0Var2);
                                        oVar6.i0(objM4);
                                    } else {
                                        z18 = false;
                                    }
                                    final l0.t0 t0Var14 = (l0.t0) objM4;
                                    oVar6.s(z18);
                                    final int i21 = 1;
                                    of.l.i(qf.c.f(R.string.win_chat_toggle, "Tell players in chat before internet play ends"), null, qf.c.f(R.string.win_chat_toggle_hint, "30, 5 and 1 minute before the end"), null, false, t0.f.b(oVar6, -1740334660, new kg.f() { // from class: lf.y5
                                        @Override // kg.f
                                        public final Object invoke(Object obj7, Object obj8, Object obj9) throws Throwable {
                                            int i22 = i21;
                                            x.b1 SettingsRow = (x.b1) obj7;
                                            l0.o oVar9 = (l0.o) obj8;
                                            int iIntValue2 = ((Integer) obj9).intValue();
                                            switch (i22) {
                                                case 0:
                                                    kotlin.jvm.internal.m.f(SettingsRow, "$this$SettingsRow");
                                                    if ((iIntValue2 & 17) == 16 && oVar9.E()) {
                                                        oVar9.Q();
                                                    } else {
                                                        l0.t0 t0Var15 = t0Var14;
                                                        boolean zBooleanValue = ((Boolean) t0Var15.getValue()).booleanValue();
                                                        oVar9.W(-1746271574);
                                                        boolean zG5 = oVar9.g(t0Var15);
                                                        Context context2 = c10;
                                                        boolean zI = zG5 | oVar9.i(context2);
                                                        xe.g gVar6 = gVar5;
                                                        boolean zG6 = zI | oVar9.g(gVar6);
                                                        Object objM5 = oVar9.M();
                                                        if (zG6 || objM5 == l0.k.f26310a) {
                                                            objM5 = new t5(1, context2, t0Var15, gVar6);
                                                            oVar9.i0(objM5);
                                                        }
                                                        oVar9.s(false);
                                                        g6.c(zBooleanValue, (kg.c) objM5, false, t1.f0.A(x0.l.f35300a, "empty_stop_switch"), oVar9, 3072, 4);
                                                    }
                                                    break;
                                                default:
                                                    kotlin.jvm.internal.m.f(SettingsRow, "$this$SettingsRow");
                                                    if ((iIntValue2 & 17) == 16 && oVar9.E()) {
                                                        oVar9.Q();
                                                    } else {
                                                        l0.t0 t0Var16 = t0Var14;
                                                        boolean zBooleanValue2 = ((Boolean) t0Var16.getValue()).booleanValue();
                                                        oVar9.W(-1746271574);
                                                        boolean zG7 = oVar9.g(t0Var16);
                                                        Context context3 = c10;
                                                        boolean zI2 = zG7 | oVar9.i(context3);
                                                        xe.g gVar7 = gVar5;
                                                        boolean zG8 = zI2 | oVar9.g(gVar7);
                                                        Object objM6 = oVar9.M();
                                                        if (zG8 || objM6 == l0.k.f26310a) {
                                                            objM6 = new t5(2, context3, t0Var16, gVar7);
                                                            oVar9.i0(objM6);
                                                        }
                                                        oVar9.s(false);
                                                        g6.c(zBooleanValue2, (kg.c) objM6, false, t1.f0.A(x0.l.f35300a, "time_chat_switch"), oVar9, 3072, 4);
                                                    }
                                                    break;
                                            }
                                            return vf.r.f34459a;
                                        }
                                    }), oVar6, 196608, 26);
                                    oVar6.s(false);
                                }
                                if (z15) {
                                    z16 = false;
                                    oVar6.W(540004216);
                                } else {
                                    oVar6.W(-813865432);
                                    g6.h(t0.f.b(oVar6, 1151753456, new bf.l2(eVar3, 8)), oVar6, 6);
                                    z16 = false;
                                }
                                oVar6.s(z16);
                                if (z15) {
                                    z17 = false;
                                    oVar6.W(540069688);
                                } else {
                                    oVar6.W(-813863258);
                                    g6.h(t0.f.b(oVar6, -552877391, new kf.o(aVar3, 2)), oVar6, 6);
                                    z17 = false;
                                }
                                oVar6.s(z17);
                                we.c.c(oVar6, androidx.compose.foundation.layout.c.g(lVar2, 4));
                            }
                            return vf.r.f34459a;
                        }
                    }), oVar5, 200064);
                    String strF5 = qf.c.f(R.string.t_63c9045599, "Performance");
                    h1.f fVarI = cf.c1.i();
                    long j15 = of.k.A;
                    long j16 = of.k.D;
                    final l0.t0 t0Var13 = this.P;
                    final int i19 = this.Q;
                    w0Var2 = this.R;
                    w0Var3 = this.S;
                    of.l.j(strF5, fVarI, j15, j16, null, t0.f.b(oVar5, 1155860041, new kg.f() { // from class: lf.e6
                        @Override // kg.f
                        public final Object invoke(Object obj3, Object obj4, Object obj5) throws Throwable {
                            x.t SettingsSection = (x.t) obj3;
                            l0.o oVar6 = (l0.o) obj4;
                            int iIntValue = ((Integer) obj5).intValue();
                            kotlin.jvm.internal.m.f(SettingsSection, "$this$SettingsSection");
                            if ((iIntValue & 6) == 0) {
                                iIntValue |= oVar6.g(SettingsSection) ? 4 : 2;
                            }
                            int i20 = iIntValue;
                            if ((i20 & 19) == 18 && oVar6.E()) {
                                oVar6.Q();
                            } else {
                                of.l.i(qf.c.f(R.string.rd_perf_auto, "Set up for this phone"), null, qf.c.f(R.string.rd_perf_auto_hint, "McHost picked these values for this phone. Change them only if the game lags or you want to see farther."), null, false, null, oVar6, 24576, 42);
                                x0.l lVar2 = x0.l.f35300a;
                                x0.o oVarL2 = androidx.compose.foundation.layout.a.l(lVar2, 16, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2);
                                oVar6.W(-483455358);
                                q1.h0 h0VarA3 = x.s.a(x.i.f35176c, x0.b.H, oVar6);
                                oVar6.W(-1323940314);
                                int i21 = oVar6.P;
                                l0.e1 e1VarO3 = oVar6.o();
                                s1.k.f31854y.getClass();
                                s1.i iVar7 = s1.j.f31843b;
                                t0.a aVarH3 = q1.v0.h(oVarL2);
                                oVar6.Z();
                                if (oVar6.O) {
                                    oVar6.n(iVar7);
                                } else {
                                    oVar6.l0();
                                }
                                l0.p.V(h0VarA3, s1.j.f31847f, oVar6);
                                l0.p.V(e1VarO3, s1.j.f31846e, oVar6);
                                s1.h hVar8 = s1.j.f31848g;
                                if (oVar6.O || !kotlin.jvm.internal.m.a(oVar6.M(), Integer.valueOf(i21))) {
                                    l.c.r(i21, oVar6, i21, hVar8);
                                }
                                l.c.s(0, aVarH3, new l0.r1(oVar6), oVar6, 2058660585);
                                int i22 = i19;
                                boolean z14 = i22 > 5;
                                String strConcat = qf.c.f(R.string.t_bbfe2955c5, "View distance").concat(" ↻");
                                l0.w0 w0Var4 = w0Var2;
                                float fH = w0Var4.h();
                                String strF6 = qf.c.f(R.string.rd_view_hint, "How far players see, in chunks.");
                                vf.g gVar5 = z14 ? null : new vf.g(5, 10);
                                oVar6.W(-1633490746);
                                boolean zG3 = oVar6.g(w0Var4);
                                l0.w0 w0Var5 = w0Var3;
                                boolean zG4 = zG3 | oVar6.g(w0Var5);
                                Object objM3 = oVar6.M();
                                l0.o0 o0Var2 = l0.k.f26310a;
                                if (zG4 || objM3 == o0Var2) {
                                    objM3 = new w5(w0Var4, w0Var5, 0);
                                    oVar6.i0(objM3);
                                }
                                oVar6.s(false);
                                boolean z15 = z2;
                                u2.T(strConcat, fH, 2, 5, 10, null, z15, strF6, gVar5, (kg.c) objM3, oVar6, 224640, 64);
                                if (z15 || !z14) {
                                    oVar6.W(-555448637);
                                    oVar6.s(false);
                                } else {
                                    oVar6.W(1090454573);
                                    g6.f(qf.c.b(new Object[]{10, Integer.valueOf(i22)}, R.string.c109p_view_premium_hint, "Premium: up to %1$d (recommended on this phone: %2$d)"), oVar6, 0);
                                    oVar6.s(false);
                                }
                                we.c.c(oVar6, androidx.compose.foundation.layout.c.g(lVar2, 4));
                                oVar6.s(false);
                                oVar6.s(true);
                                oVar6.s(false);
                                oVar6.s(false);
                                String strC = qf.c.c(R.plurals.n_perf_fold, (int) w0Var5.h(), "Advanced: view %1$d, simulation %2$d chunks", Integer.valueOf((int) w0Var4.h()), Integer.valueOf((int) w0Var5.h()));
                                l0.t0 t0Var14 = t0Var13;
                                boolean zBooleanValue = ((Boolean) t0Var14.getValue()).booleanValue();
                                oVar6.W(5004770);
                                boolean zG5 = oVar6.g(t0Var14);
                                Object objM4 = oVar6.M();
                                if (zG5 || objM4 == o0Var2) {
                                    objM4 = new z4(t0Var14, 2);
                                    oVar6.i0(objM4);
                                }
                                oVar6.s(false);
                                g6.e(strC, zBooleanValue, (kg.a) objM4, oVar6, 0);
                                androidx.compose.animation.a.b(SettingsSection, ((Boolean) t0Var14.getValue()).booleanValue(), null, null, null, null, t0.f.b(oVar6, 1204181793, new a1(z15, w0Var5, w0Var4, gVar3)), oVar6, (i20 & 14) | 1572864, 30);
                            }
                            return vf.r.f34459a;
                        }
                    }), oVar5, 200064);
                    String strF6 = qf.c.f(R.string.rd_backups, "World backups");
                    h1.f fVarX = th.x();
                    long j17 = of.k.f28743u;
                    long j18 = of.k.f28726c;
                    t0Var6 = this.T;
                    of.l.j(strF6, fVarX, j17, j18, null, t0.f.b(oVar5, -798043992, new t0(2, gVar3, t0Var6, z11)), oVar5, 200064);
                    of.l.j(qf.c.f(R.string.t_4f9be057f0, "Content"), a.a.e(), j, j10, null, t0.f.b(oVar5, 1543019271, new a1(gVar3, z11, this.U, this.V)), oVar5, 200064);
                    if (z11) {
                        z8 = false;
                        oVar5.W(1633013566);
                    } else {
                        oVar5.W(-917153964);
                        this.f27622e.invoke(oVar5, 0);
                        z8 = false;
                    }
                    oVar5.s(z8);
                    x0.o oVarD = androidx.room.p0.d(fillElement, of.h0.a(20));
                    long j19 = of.k.f28725b;
                    zb.d dVar = d1.h0.f19312a;
                    x0.o oVarB = androidx.compose.foundation.a.b(oVarD, j19, dVar);
                    oVar5.W(-483455358);
                    q1.h0 h0VarA3 = x.s.a(bVar, eVar, oVar5);
                    oVar5.W(-1323940314);
                    i10 = oVar5.P;
                    l0.e1 e1VarO3 = oVar5.o();
                    t0.a aVarH3 = q1.v0.h(oVarB);
                    oVar5.Z();
                    if (oVar5.O) {
                        iVar3 = iVar2;
                        oVar5.n(iVar3);
                    } else {
                        iVar3 = iVar2;
                        oVar5.l0();
                    }
                    l0.p.V(h0VarA3, hVar5, oVar5);
                    l0.p.V(e1VarO3, hVar6, oVar5);
                    if (oVar5.O && kotlin.jvm.internal.m.a(oVar5.M(), Integer.valueOf(i10))) {
                        hVar3 = hVar2;
                    } else {
                        hVar3 = hVar2;
                        l.c.r(i10, oVar5, i10, hVar3);
                    }
                    l.c.v(oVar5, aVarH3, oVar5, 0, 2058660585);
                    String strF7 = qf.c.f(R.string.rd_advanced, "Advanced");
                    String strF8 = qf.c.f(R.string.rd_advanced_hint, "Account check for joining players");
                    oVar5.W(5004770);
                    t0Var7 = this.W;
                    zG = oVar5.g(t0Var7);
                    objM = oVar5.M();
                    Object obj3 = l0.k.f26310a;
                    if (zG || objM == obj3) {
                        objM = new z4(t0Var7, 1);
                        oVar5.i0(objM);
                    }
                    oVar5.s(false);
                    hVar4 = hVar3;
                    iVar4 = iVar3;
                    of.l.i(strF7, null, strF8, (kg.a) objM, false, t0.f.b(oVar5, 917177263, new ef.b1(t0Var7, 11)), oVar5, 221184, 2);
                    boolean zBooleanValue = ((Boolean) t0Var7.getValue()).booleanValue();
                    t0Var8 = this.X;
                    androidx.compose.animation.a.b(x.t.f35249a, zBooleanValue, null, null, null, null, t0.f.b(oVar5, 1943161910, new gf.w2(t0Var8, z11, 2)), oVar5, 1572870, 30);
                    oVar = oVar5;
                    r10 = 0;
                    l.c.w(oVar, false, true, false, false);
                    str = this.f27623f;
                    if (str == null) {
                        oVar.W(1634269871);
                        oVar.s(false);
                        t0Var10 = t0Var8;
                        z10 = true;
                        t0Var9 = t0Var3;
                        iVar5 = iVar4;
                        gVar = gVar3;
                        oVar2 = oVar;
                    } else {
                        oVar.W(1634269872);
                        t0Var9 = t0Var3;
                        gVar = gVar3;
                        t0Var10 = t0Var8;
                        iVar5 = iVar4;
                        z10 = true;
                        j0.a7.b(str, null, of.k.f28748z, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar.l(j0.d7.f24060a)).f24016k, oVar, 384, 0, 65530);
                        l0.o oVar6 = oVar;
                        r10 = 0;
                        oVar6.s(false);
                        oVar2 = oVar6;
                    }
                    we.c.c(oVar2, androidx.compose.foundation.layout.c.g(lVar, 8));
                    oVar2.s(r10);
                    oVar2.s(z10);
                    oVar2.s(r10);
                    oVar2.s(r10);
                    qf.a1.a(r10, oVar2);
                    x0.o oVarK2 = androidx.compose.foundation.layout.a.k(androidx.compose.foundation.a.b(fillElement, of.k.f28728e, dVar), f10, f11);
                    q1.h0 h0VarA4 = x.a1.a(x8.b.e(10, oVar2, 693286680), x0.b.E, oVar2);
                    oVar2.W(-1323940314);
                    i11 = oVar2.P;
                    l0.e1 e1VarO4 = oVar2.o();
                    t0.a aVarH4 = q1.v0.h(oVarK2);
                    oVar2.Z();
                    if (oVar2.O) {
                        oVar2.n(iVar5);
                    } else {
                        oVar2.l0();
                    }
                    l0.p.V(h0VarA4, hVar5, oVar2);
                    l0.p.V(e1VarO4, hVar6, oVar2);
                    if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i11))) {
                        l.c.r(i11, oVar2, i11, hVar4);
                    }
                    l.c.v(oVar2, aVarH4, oVar2, 0, 2058660585);
                    x.f0 f0Var = x.f0.f35158c;
                    oVar3 = oVar2;
                    of.l.b(qf.c.f(R.string.t_77dfd2135f, "Cancel"), aVar, f0Var.b(1.0f, z10), of.a.Stone, null, z12, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, false, false, oVar3, 3072, 464);
                    if (z11) {
                        i12 = R.string.t_56a2285c5b;
                        str2 = "Saving…";
                    } else {
                        i12 = R.string.t_efc007a393;
                        str2 = "Save";
                    }
                    String strF9 = qf.c.f(i12, str2);
                    oVar3.W(-1224400529);
                    cVar = this.Y;
                    gVar2 = gVar;
                    boolean zG3 = oVar3.g(cVar) | oVar3.g(t0Var) | oVar3.g(gVar2) | oVar3.g(t0Var2) | oVar3.g(w0Var) | oVar3.e(i4) | oVar3.g(w0Var2);
                    i13 = this.Z;
                    boolean zE = zG3 | oVar3.e(i13) | oVar3.g(w0Var3);
                    i14 = this.f27618a0;
                    boolean zE2 = zE | oVar3.e(i14);
                    t0Var11 = t0Var10;
                    boolean zG4 = zE2 | oVar3.g(t0Var11);
                    t0Var12 = t0Var9;
                    zG2 = zG4 | oVar3.g(t0Var12) | oVar3.g(t0Var4) | oVar3.h(z2) | oVar3.g(t0Var5) | oVar3.g(t0Var6);
                    objM2 = oVar3.M();
                    if (zG2 || objM2 == obj3) {
                        objM2 = new f6(cVar, i4, i13, i14, z2, gVar2, t0Var, t0Var2, w0Var, w0Var2, w0Var3, t0Var11, t0Var12, t0Var4, t0Var5, t0Var6);
                        oVar3.i0(objM2);
                    }
                    oVar3.s(false);
                    of.l.b(strF9, (kg.a) ((qg.e) objM2), f0Var.b(2.0f, true), of.a.Grass, cf.a5.m(), z12, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, false, false, oVar3, 3072, 448);
                    l.c.w(oVar3, false, true, false, false);
                    l.c.w(oVar3, false, true, false, false);
                    return rVar;
                }
                rVar = rVar2;
                hVar = hVar7;
                l.c.r(i17, oVar5, i17, hVar);
                l.c.v(oVar5, aVarH2, oVar5, 0, 2058660585);
                iVar2 = iVar;
                hVar2 = hVar;
                of.l.f(qf.c.f(R.string.rd_restart_note, "Changes marked ↻ apply after a server restart."), ii.m(), 0L, 0L, null, null, oVar5, 0, 60);
                String strF10 = qf.c.f(R.string.rd_basics, "Basics");
                fVarB = androidx.room.p0.f1722a;
                if (fVarB != null) {
                    h1.e eVar4 = new h1.e("Filled.Badge", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int i110 = h1.i0.f23008a;
                    d1.o0 o0Var2 = new d1.o0(d1.u.f19344b);
                    h1.g gVar5 = new h1.g(0);
                    gVar5.j(20.0f, 7.0f);
                    gVar5.g(-5.0f);
                    gVar5.n(4.0f);
                    gVar5.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                    gVar5.g(-2.0f);
                    gVar5.d(9.9f, 2.0f, 9.0f, 2.9f, 9.0f, 4.0f);
                    gVar5.o(3.0f);
                    gVar5.f(4.0f);
                    gVar5.d(2.9f, 7.0f, 2.0f, 7.9f, 2.0f, 9.0f);
                    gVar5.o(11.0f);
                    gVar5.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                    gVar5.g(16.0f);
                    gVar5.e(1.1f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2.0f, -0.9f, 2.0f, -2.0f);
                    gVar5.n(9.0f);
                    gVar5.d(22.0f, 7.9f, 21.1f, 7.0f, 20.0f, 7.0f);
                    gVar5.c();
                    gVar5.j(9.0f, 12.0f);
                    gVar5.e(0.83f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.5f, 0.67f, 1.5f, 1.5f);
                    gVar5.k(9.83f, 15.0f, 9.0f, 15.0f);
                    gVar5.l(-1.5f, -0.67f, -1.5f, -1.5f);
                    gVar5.k(8.17f, 12.0f, 9.0f, 12.0f);
                    gVar5.c();
                    gVar5.j(12.0f, 18.0f);
                    gVar5.f(6.0f);
                    gVar5.o(-0.75f);
                    gVar5.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.0f, 2.0f, -1.5f, 3.0f, -1.5f);
                    gVar5.l(3.0f, 0.5f, 3.0f, 1.5f);
                    gVar5.n(18.0f);
                    gVar5.c();
                    gVar5.j(13.0f, 9.0f);
                    gVar5.g(-2.0f);
                    gVar5.n(4.0f);
                    gVar5.g(2.0f);
                    gVar5.n(9.0f);
                    gVar5.c();
                    gVar5.j(18.0f, 16.5f);
                    gVar5.g(-4.0f);
                    gVar5.n(15.0f);
                    gVar5.g(4.0f);
                    gVar5.n(16.5f);
                    gVar5.c();
                    gVar5.j(18.0f, 13.5f);
                    gVar5.g(-4.0f);
                    gVar5.n(12.0f);
                    gVar5.g(4.0f);
                    gVar5.n(13.5f);
                    gVar5.c();
                    h1.e.a(eVar4, gVar5.f22978a, o0Var2);
                    fVarB = eVar4.b();
                    androidx.room.p0.f1722a = fVarB;
                }
                long j20 = of.k.f28729f;
                long j110 = of.k.f28732i;
                t0Var = this.C;
                t0Var2 = this.D;
                z2 = this.E;
                final Context context2 = this.F;
                of.l.j(strF10, fVarB, j20, j110, null, t0.f.b(oVar5, 1085853154, new ef.q(t0Var, z11, t0Var2, z2, gVar3, context2, 1)), oVar5, 200064);
                String strF11 = qf.c.f(R.string.t_e04c712a30, "Gameplay");
                h1.f fVarO2 = cf.a5.o();
                long j111 = of.k.f28735m;
                long j112 = of.k.f28736n;
                t0Var3 = this.G;
                t0Var4 = this.H;
                kg.a aVar4 = this.I;
                t0Var5 = this.J;
                of.l.j(strF11, fVarO2, j111, j112, null, t0.f.b(oVar5, 768700811, new ef.q(t0Var3, z11, t0Var4, z2, aVar4, t0Var5, 2)), oVar5, 200064);
                String strF12 = qf.c.f(R.string.rd_players, "Players");
                h1.f fVarQ2 = cf.j5.q();
                long j113 = of.k.f28737o;
                long j114 = of.k.f28738p;
                final boolean z14 = this.K;
                i4 = this.L;
                w0Var = this.M;
                final kg.e eVar5 = this.N;
                final t0.a aVar5 = this.O;
                of.l.j(strF12, fVarQ2, j113, j114, null, t0.f.b(oVar5, -1185203222, new kg.f() { // from class: lf.d6
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r2v33 */
                    /* JADX WARN: Type inference failed for: r2v7 */
                    /* JADX WARN: Type inference failed for: r2v8, types: [boolean, int] */
                    @Override // kg.f
                    public final Object invoke(Object obj4, Object obj5, Object obj6) throws Throwable {
                        boolean z15;
                        boolean z16;
                        final int r7;
                        l0.o oVar7;
                        boolean z17;
                        boolean z18;
                        boolean z19;
                        l0.o0 o0Var3 = l0.o0.f26392e;
                        x.t SettingsSection = (x.t) obj4;
                        l0.o oVar8 = (l0.o) obj5;
                        int iIntValue = ((Integer) obj6).intValue();
                        kotlin.jvm.internal.m.f(SettingsSection, "$this$SettingsSection");
                        if ((iIntValue & 17) == 16 && oVar8.E()) {
                            oVar8.Q();
                        } else {
                            String strF13 = qf.c.f(R.string.rd_players_count, "How many people can play");
                            String strF14 = qf.c.f(R.string.rd_players_hint, "More players need more power from the phone");
                            final int i111 = i4;
                            final boolean z110 = z11;
                            final l0.w0 w0Var4 = w0Var;
                            of.l.i(strF13, null, strF14, null, false, t0.f.b(oVar8, -493706327, new kg.f() { // from class: lf.x5
                                @Override // kg.f
                                public final Object invoke(Object obj7, Object obj8, Object obj9) throws Throwable {
                                    x.b1 SettingsRow = (x.b1) obj7;
                                    l0.o oVar9 = (l0.o) obj8;
                                    int iIntValue2 = ((Integer) obj9).intValue();
                                    kotlin.jvm.internal.m.f(SettingsRow, "$this$SettingsRow");
                                    if ((iIntValue2 & 17) == 16 && oVar9.E()) {
                                        oVar9.Q();
                                    } else {
                                        l0.w0 w0Var5 = w0Var4;
                                        int iH = (int) w0Var5.h();
                                        boolean z20 = !z110;
                                        oVar9.W(5004770);
                                        boolean zG5 = oVar9.g(w0Var5);
                                        Object objM3 = oVar9.M();
                                        if (zG5 || objM3 == l0.k.f26310a) {
                                            objM3 = new kf.y(w0Var5, 7);
                                            oVar9.i0(objM3);
                                        }
                                        oVar9.s(false);
                                        g6.k(iH, i111, z20, (kg.c) objM3, oVar9, 48);
                                    }
                                    return vf.r.f34459a;
                                }
                            }), oVar8, 221184, 10);
                            x0.l lVar2 = x0.l.f35300a;
                            boolean z20 = z2;
                            if (z20) {
                                oVar8.W(537756344);
                                oVar8.s(false);
                            } else {
                                oVar8.W(-813947492);
                                float f12 = 16;
                                x0.o oVarN = androidx.compose.foundation.layout.a.n(lVar2, f12, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f12, 8, 2);
                                oVar8.W(733328855);
                                q1.h0 h0VarC = x.n.c(x0.b.f35284a, false, oVar8);
                                oVar8.W(-1323940314);
                                int i20 = oVar8.P;
                                l0.e1 e1VarO5 = oVar8.o();
                                s1.k.f31854y.getClass();
                                s1.i iVar7 = s1.j.f31843b;
                                t0.a aVarH5 = q1.v0.h(oVarN);
                                oVar8.Z();
                                if (oVar8.O) {
                                    oVar8.n(iVar7);
                                } else {
                                    oVar8.l0();
                                }
                                l0.p.V(h0VarC, s1.j.f31847f, oVar8);
                                l0.p.V(e1VarO5, s1.j.f31846e, oVar8);
                                s1.h hVar8 = s1.j.f31848g;
                                if (oVar8.O || !kotlin.jvm.internal.m.a(oVar8.M(), Integer.valueOf(i20))) {
                                    l.c.r(i20, oVar8, i20, hVar8);
                                }
                                l.c.s(0, aVarH5, new l0.r1(oVar8), oVar8, 2058660585);
                                g6.f(qf.c.b(new Object[]{20}, R.string.players_premium_here_20, "With Premium: up to %1$s players (depending on phone performance)"), oVar8, 0);
                                oVar8.s(false);
                                oVar8.s(true);
                                com.google.android.recaptcha.internal.a.t(oVar8, false, false, false);
                            }
                            xe.f fVar2 = xe.f.f35949a;
                            int iH = (int) w0Var4.h();
                            if (!z14 || iH <= 10) {
                                z15 = z20;
                                z16 = z110;
                                r7 = 0;
                                oVar8.W(538328728);
                                oVar8.s(false);
                                oVar7 = oVar8;
                            } else {
                                oVar8.W(-813931012);
                                float f13 = 16;
                                z16 = z110;
                                z15 = z20;
                                r7 = 0;
                                j0.a7.b(qf.c.b(new Object[]{10}, R.string.players_weak_phone_note, "This phone may lag with more than %1$s players."), t1.f0.A(androidx.compose.foundation.layout.a.n(lVar2, f13, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f13, 8, 2), "players_lag_note"), of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar8.l(j0.d7.f24060a)).f24017l, oVar8, 432, 0, 65528);
                                l0.o oVar9 = oVar8;
                                oVar9.s(false);
                                oVar7 = oVar9;
                            }
                            final xe.g gVar6 = gVar3;
                            String serverId = gVar6.f35954a;
                            oVar7.W(5004770);
                            boolean zG5 = oVar7.g(serverId);
                            Object objM3 = oVar7.M();
                            final Context c10 = context2;
                            Object obj7 = l0.k.f26310a;
                            if (zG5 || objM3 == obj7) {
                                kotlin.jvm.internal.m.f(c10, "c");
                                kotlin.jvm.internal.m.f(serverId, "serverId");
                                objM3 = l0.p.M(Boolean.valueOf(c10.getSharedPreferences("empty_server_stop", r7).getBoolean(serverId, true)), o0Var3);
                                oVar7.i0(objM3);
                            }
                            final l0.t0 t0Var14 = (l0.t0) objM3;
                            oVar7.s(r7);
                            of.l.i(qf.c.f(R.string.win_empty_stop, "Stop an empty server after 15 min (saves battery)"), null, qf.c.f(R.string.win_empty_stop_hint, "Only when playing at home over Wi-Fi"), null, false, t0.f.b(oVar7, 1771830176, new kg.f() { // from class: lf.y5
                                @Override // kg.f
                                public final Object invoke(Object obj8, Object obj9, Object obj10) throws Throwable {
                                    int i22 = r7;
                                    x.b1 SettingsRow = (x.b1) obj8;
                                    l0.o oVar10 = (l0.o) obj9;
                                    int iIntValue2 = ((Integer) obj10).intValue();
                                    switch (i22) {
                                        case 0:
                                            kotlin.jvm.internal.m.f(SettingsRow, "$this$SettingsRow");
                                            if ((iIntValue2 & 17) == 16 && oVar10.E()) {
                                                oVar10.Q();
                                            } else {
                                                l0.t0 t0Var15 = t0Var14;
                                                boolean zBooleanValue2 = ((Boolean) t0Var15.getValue()).booleanValue();
                                                oVar10.W(-1746271574);
                                                boolean zG6 = oVar10.g(t0Var15);
                                                Context context3 = c10;
                                                boolean zI = zG6 | oVar10.i(context3);
                                                xe.g gVar7 = gVar6;
                                                boolean zG7 = zI | oVar10.g(gVar7);
                                                Object objM5 = oVar10.M();
                                                if (zG7 || objM5 == l0.k.f26310a) {
                                                    objM5 = new t5(1, context3, t0Var15, gVar7);
                                                    oVar10.i0(objM5);
                                                }
                                                oVar10.s(false);
                                                g6.c(zBooleanValue2, (kg.c) objM5, false, t1.f0.A(x0.l.f35300a, "empty_stop_switch"), oVar10, 3072, 4);
                                            }
                                            break;
                                        default:
                                            kotlin.jvm.internal.m.f(SettingsRow, "$this$SettingsRow");
                                            if ((iIntValue2 & 17) == 16 && oVar10.E()) {
                                                oVar10.Q();
                                            } else {
                                                l0.t0 t0Var16 = t0Var14;
                                                boolean zBooleanValue3 = ((Boolean) t0Var16.getValue()).booleanValue();
                                                oVar10.W(-1746271574);
                                                boolean zG8 = oVar10.g(t0Var16);
                                                Context context4 = c10;
                                                boolean zI2 = zG8 | oVar10.i(context4);
                                                xe.g gVar8 = gVar6;
                                                boolean zG9 = zI2 | oVar10.g(gVar8);
                                                Object objM6 = oVar10.M();
                                                if (zG9 || objM6 == l0.k.f26310a) {
                                                    objM6 = new t5(2, context4, t0Var16, gVar8);
                                                    oVar10.i0(objM6);
                                                }
                                                oVar10.s(false);
                                                g6.c(zBooleanValue3, (kg.c) objM6, false, t1.f0.A(x0.l.f35300a, "time_chat_switch"), oVar10, 3072, 4);
                                            }
                                            break;
                                    }
                                    return vf.r.f34459a;
                                }
                            }), oVar7, 196608, 26);
                            if (z15) {
                                oVar7.W(539936760);
                                oVar7.s(false);
                            } else {
                                oVar7.W(539261177);
                                oVar7.W(5004770);
                                boolean zG6 = oVar7.g(serverId);
                                Object objM4 = oVar7.M();
                                if (zG6 || objM4 == obj7) {
                                    kotlin.jvm.internal.m.f(c10, "c");
                                    kotlin.jvm.internal.m.f(serverId, "serverId");
                                    z19 = false;
                                    objM4 = l0.p.M(Boolean.valueOf(c10.getSharedPreferences("play_window_notices", 0).getBoolean(serverId.concat(".chat"), true)), o0Var3);
                                    oVar7.i0(objM4);
                                } else {
                                    z19 = false;
                                }
                                final l0.t0 t0Var15 = (l0.t0) objM4;
                                oVar7.s(z19);
                                final int i21 = 1;
                                of.l.i(qf.c.f(R.string.win_chat_toggle, "Tell players in chat before internet play ends"), null, qf.c.f(R.string.win_chat_toggle_hint, "30, 5 and 1 minute before the end"), null, false, t0.f.b(oVar7, -1740334660, new kg.f() { // from class: lf.y5
                                    @Override // kg.f
                                    public final Object invoke(Object obj8, Object obj9, Object obj10) throws Throwable {
                                        int i22 = i21;
                                        x.b1 SettingsRow = (x.b1) obj8;
                                        l0.o oVar10 = (l0.o) obj9;
                                        int iIntValue2 = ((Integer) obj10).intValue();
                                        switch (i22) {
                                            case 0:
                                                kotlin.jvm.internal.m.f(SettingsRow, "$this$SettingsRow");
                                                if ((iIntValue2 & 17) == 16 && oVar10.E()) {
                                                    oVar10.Q();
                                                } else {
                                                    l0.t0 t0Var16 = t0Var15;
                                                    boolean zBooleanValue2 = ((Boolean) t0Var16.getValue()).booleanValue();
                                                    oVar10.W(-1746271574);
                                                    boolean zG7 = oVar10.g(t0Var16);
                                                    Context context3 = c10;
                                                    boolean zI = zG7 | oVar10.i(context3);
                                                    xe.g gVar7 = gVar6;
                                                    boolean zG8 = zI | oVar10.g(gVar7);
                                                    Object objM5 = oVar10.M();
                                                    if (zG8 || objM5 == l0.k.f26310a) {
                                                        objM5 = new t5(1, context3, t0Var16, gVar7);
                                                        oVar10.i0(objM5);
                                                    }
                                                    oVar10.s(false);
                                                    g6.c(zBooleanValue2, (kg.c) objM5, false, t1.f0.A(x0.l.f35300a, "empty_stop_switch"), oVar10, 3072, 4);
                                                }
                                                break;
                                            default:
                                                kotlin.jvm.internal.m.f(SettingsRow, "$this$SettingsRow");
                                                if ((iIntValue2 & 17) == 16 && oVar10.E()) {
                                                    oVar10.Q();
                                                } else {
                                                    l0.t0 t0Var17 = t0Var15;
                                                    boolean zBooleanValue3 = ((Boolean) t0Var17.getValue()).booleanValue();
                                                    oVar10.W(-1746271574);
                                                    boolean zG9 = oVar10.g(t0Var17);
                                                    Context context4 = c10;
                                                    boolean zI2 = zG9 | oVar10.i(context4);
                                                    xe.g gVar8 = gVar6;
                                                    boolean zG10 = zI2 | oVar10.g(gVar8);
                                                    Object objM6 = oVar10.M();
                                                    if (zG10 || objM6 == l0.k.f26310a) {
                                                        objM6 = new t5(2, context4, t0Var17, gVar8);
                                                        oVar10.i0(objM6);
                                                    }
                                                    oVar10.s(false);
                                                    g6.c(zBooleanValue3, (kg.c) objM6, false, t1.f0.A(x0.l.f35300a, "time_chat_switch"), oVar10, 3072, 4);
                                                }
                                                break;
                                        }
                                        return vf.r.f34459a;
                                    }
                                }), oVar7, 196608, 26);
                                oVar7.s(false);
                            }
                            if (z16) {
                                z17 = false;
                                oVar7.W(540004216);
                            } else {
                                oVar7.W(-813865432);
                                g6.h(t0.f.b(oVar7, 1151753456, new bf.l2(eVar5, 8)), oVar7, 6);
                                z17 = false;
                            }
                            oVar7.s(z17);
                            if (z16) {
                                z18 = false;
                                oVar7.W(540069688);
                            } else {
                                oVar7.W(-813863258);
                                g6.h(t0.f.b(oVar7, -552877391, new kf.o(aVar5, 2)), oVar7, 6);
                                z18 = false;
                            }
                            oVar7.s(z18);
                            we.c.c(oVar7, androidx.compose.foundation.layout.c.g(lVar2, 4));
                        }
                        return vf.r.f34459a;
                    }
                }), oVar5, 200064);
                String strF13 = qf.c.f(R.string.t_63c9045599, "Performance");
                h1.f fVarI2 = cf.c1.i();
                long j115 = of.k.A;
                long j116 = of.k.D;
                final l0.t0 t0Var14 = this.P;
                final int i111 = this.Q;
                w0Var2 = this.R;
                w0Var3 = this.S;
                of.l.j(strF13, fVarI2, j115, j116, null, t0.f.b(oVar5, 1155860041, new kg.f() { // from class: lf.e6
                    @Override // kg.f
                    public final Object invoke(Object obj4, Object obj5, Object obj6) throws Throwable {
                        x.t SettingsSection = (x.t) obj4;
                        l0.o oVar7 = (l0.o) obj5;
                        int iIntValue = ((Integer) obj6).intValue();
                        kotlin.jvm.internal.m.f(SettingsSection, "$this$SettingsSection");
                        if ((iIntValue & 6) == 0) {
                            iIntValue |= oVar7.g(SettingsSection) ? 4 : 2;
                        }
                        int i20 = iIntValue;
                        if ((i20 & 19) == 18 && oVar7.E()) {
                            oVar7.Q();
                        } else {
                            of.l.i(qf.c.f(R.string.rd_perf_auto, "Set up for this phone"), null, qf.c.f(R.string.rd_perf_auto_hint, "McHost picked these values for this phone. Change them only if the game lags or you want to see farther."), null, false, null, oVar7, 24576, 42);
                            x0.l lVar2 = x0.l.f35300a;
                            x0.o oVarL2 = androidx.compose.foundation.layout.a.l(lVar2, 16, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2);
                            oVar7.W(-483455358);
                            q1.h0 h0VarA5 = x.s.a(x.i.f35176c, x0.b.H, oVar7);
                            oVar7.W(-1323940314);
                            int i21 = oVar7.P;
                            l0.e1 e1VarO5 = oVar7.o();
                            s1.k.f31854y.getClass();
                            s1.i iVar7 = s1.j.f31843b;
                            t0.a aVarH5 = q1.v0.h(oVarL2);
                            oVar7.Z();
                            if (oVar7.O) {
                                oVar7.n(iVar7);
                            } else {
                                oVar7.l0();
                            }
                            l0.p.V(h0VarA5, s1.j.f31847f, oVar7);
                            l0.p.V(e1VarO5, s1.j.f31846e, oVar7);
                            s1.h hVar8 = s1.j.f31848g;
                            if (oVar7.O || !kotlin.jvm.internal.m.a(oVar7.M(), Integer.valueOf(i21))) {
                                l.c.r(i21, oVar7, i21, hVar8);
                            }
                            l.c.s(0, aVarH5, new l0.r1(oVar7), oVar7, 2058660585);
                            int i22 = i111;
                            boolean z15 = i22 > 5;
                            String strConcat = qf.c.f(R.string.t_bbfe2955c5, "View distance").concat(" ↻");
                            l0.w0 w0Var4 = w0Var2;
                            float fH = w0Var4.h();
                            String strF14 = qf.c.f(R.string.rd_view_hint, "How far players see, in chunks.");
                            vf.g gVar6 = z15 ? null : new vf.g(5, 10);
                            oVar7.W(-1633490746);
                            boolean zG5 = oVar7.g(w0Var4);
                            l0.w0 w0Var5 = w0Var3;
                            boolean zG6 = zG5 | oVar7.g(w0Var5);
                            Object objM3 = oVar7.M();
                            l0.o0 o0Var3 = l0.k.f26310a;
                            if (zG6 || objM3 == o0Var3) {
                                objM3 = new w5(w0Var4, w0Var5, 0);
                                oVar7.i0(objM3);
                            }
                            oVar7.s(false);
                            boolean z16 = z2;
                            u2.T(strConcat, fH, 2, 5, 10, null, z16, strF14, gVar6, (kg.c) objM3, oVar7, 224640, 64);
                            if (z16 || !z15) {
                                oVar7.W(-555448637);
                                oVar7.s(false);
                            } else {
                                oVar7.W(1090454573);
                                g6.f(qf.c.b(new Object[]{10, Integer.valueOf(i22)}, R.string.c109p_view_premium_hint, "Premium: up to %1$d (recommended on this phone: %2$d)"), oVar7, 0);
                                oVar7.s(false);
                            }
                            we.c.c(oVar7, androidx.compose.foundation.layout.c.g(lVar2, 4));
                            oVar7.s(false);
                            oVar7.s(true);
                            oVar7.s(false);
                            oVar7.s(false);
                            String strC = qf.c.c(R.plurals.n_perf_fold, (int) w0Var5.h(), "Advanced: view %1$d, simulation %2$d chunks", Integer.valueOf((int) w0Var4.h()), Integer.valueOf((int) w0Var5.h()));
                            l0.t0 t0Var15 = t0Var14;
                            boolean zBooleanValue2 = ((Boolean) t0Var15.getValue()).booleanValue();
                            oVar7.W(5004770);
                            boolean zG7 = oVar7.g(t0Var15);
                            Object objM4 = oVar7.M();
                            if (zG7 || objM4 == o0Var3) {
                                objM4 = new z4(t0Var15, 2);
                                oVar7.i0(objM4);
                            }
                            oVar7.s(false);
                            g6.e(strC, zBooleanValue2, (kg.a) objM4, oVar7, 0);
                            androidx.compose.animation.a.b(SettingsSection, ((Boolean) t0Var15.getValue()).booleanValue(), null, null, null, null, t0.f.b(oVar7, 1204181793, new a1(z16, w0Var5, w0Var4, gVar3)), oVar7, (i20 & 14) | 1572864, 30);
                        }
                        return vf.r.f34459a;
                    }
                }), oVar5, 200064);
                String strF14 = qf.c.f(R.string.rd_backups, "World backups");
                h1.f fVarX2 = th.x();
                long j117 = of.k.f28743u;
                long j118 = of.k.f28726c;
                t0Var6 = this.T;
                of.l.j(strF14, fVarX2, j117, j118, null, t0.f.b(oVar5, -798043992, new t0(2, gVar3, t0Var6, z11)), oVar5, 200064);
                of.l.j(qf.c.f(R.string.t_4f9be057f0, "Content"), a.a.e(), j20, j110, null, t0.f.b(oVar5, 1543019271, new a1(gVar3, z11, this.U, this.V)), oVar5, 200064);
                if (z11) {
                    oVar5.W(-917153964);
                    this.f27622e.invoke(oVar5, 0);
                    z8 = false;
                } else {
                    z8 = false;
                    oVar5.W(1633013566);
                }
                oVar5.s(z8);
                x0.o oVarD2 = androidx.room.p0.d(fillElement, of.h0.a(20));
                long j119 = of.k.f28725b;
                zb.d dVar2 = d1.h0.f19312a;
                x0.o oVarB2 = androidx.compose.foundation.a.b(oVarD2, j119, dVar2);
                oVar5.W(-483455358);
                q1.h0 h0VarA5 = x.s.a(bVar, eVar, oVar5);
                oVar5.W(-1323940314);
                i10 = oVar5.P;
                l0.e1 e1VarO5 = oVar5.o();
                t0.a aVarH5 = q1.v0.h(oVarB2);
                oVar5.Z();
                if (oVar5.O) {
                    iVar3 = iVar2;
                    oVar5.n(iVar3);
                } else {
                    iVar3 = iVar2;
                    oVar5.l0();
                }
                l0.p.V(h0VarA5, hVar5, oVar5);
                l0.p.V(e1VarO5, hVar6, oVar5);
                if (oVar5.O) {
                    hVar3 = hVar2;
                    l.c.r(i10, oVar5, i10, hVar3);
                } else {
                    hVar3 = hVar2;
                    l.c.r(i10, oVar5, i10, hVar3);
                }
                l.c.v(oVar5, aVarH5, oVar5, 0, 2058660585);
                String strF15 = qf.c.f(R.string.rd_advanced, "Advanced");
                String strF16 = qf.c.f(R.string.rd_advanced_hint, "Account check for joining players");
                oVar5.W(5004770);
                t0Var7 = this.W;
                zG = oVar5.g(t0Var7);
                objM = oVar5.M();
                Object obj4 = l0.k.f26310a;
                if (zG) {
                    objM = new z4(t0Var7, 1);
                    oVar5.i0(objM);
                } else {
                    objM = new z4(t0Var7, 1);
                    oVar5.i0(objM);
                }
                oVar5.s(false);
                hVar4 = hVar3;
                iVar4 = iVar3;
                of.l.i(strF15, null, strF16, (kg.a) objM, false, t0.f.b(oVar5, 917177263, new ef.b1(t0Var7, 11)), oVar5, 221184, 2);
                boolean zBooleanValue2 = ((Boolean) t0Var7.getValue()).booleanValue();
                t0Var8 = this.X;
                androidx.compose.animation.a.b(x.t.f35249a, zBooleanValue2, null, null, null, null, t0.f.b(oVar5, 1943161910, new gf.w2(t0Var8, z11, 2)), oVar5, 1572870, 30);
                oVar = oVar5;
                r10 = 0;
                l.c.w(oVar, false, true, false, false);
                str = this.f27623f;
                if (str == null) {
                    oVar.W(1634269871);
                    oVar.s(false);
                    t0Var10 = t0Var8;
                    z10 = true;
                    t0Var9 = t0Var3;
                    iVar5 = iVar4;
                    gVar = gVar3;
                    oVar2 = oVar;
                } else {
                    oVar.W(1634269872);
                    t0Var9 = t0Var3;
                    gVar = gVar3;
                    t0Var10 = t0Var8;
                    iVar5 = iVar4;
                    z10 = true;
                    j0.a7.b(str, null, of.k.f28748z, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar.l(j0.d7.f24060a)).f24016k, oVar, 384, 0, 65530);
                    l0.o oVar7 = oVar;
                    r10 = 0;
                    oVar7.s(false);
                    oVar2 = oVar7;
                }
                we.c.c(oVar2, androidx.compose.foundation.layout.c.g(lVar, 8));
                oVar2.s(r10);
                oVar2.s(z10);
                oVar2.s(r10);
                oVar2.s(r10);
                qf.a1.a(r10, oVar2);
                x0.o oVarK3 = androidx.compose.foundation.layout.a.k(androidx.compose.foundation.a.b(fillElement, of.k.f28728e, dVar2), f10, f11);
                q1.h0 h0VarA6 = x.a1.a(x8.b.e(10, oVar2, 693286680), x0.b.E, oVar2);
                oVar2.W(-1323940314);
                i11 = oVar2.P;
                l0.e1 e1VarO6 = oVar2.o();
                t0.a aVarH6 = q1.v0.h(oVarK3);
                oVar2.Z();
                if (oVar2.O) {
                    oVar2.n(iVar5);
                } else {
                    oVar2.l0();
                }
                l0.p.V(h0VarA6, hVar5, oVar2);
                l0.p.V(e1VarO6, hVar6, oVar2);
                if (oVar2.O) {
                    l.c.r(i11, oVar2, i11, hVar4);
                } else {
                    l.c.r(i11, oVar2, i11, hVar4);
                }
                l.c.v(oVar2, aVarH6, oVar2, 0, 2058660585);
                x.f0 f0Var2 = x.f0.f35158c;
                oVar3 = oVar2;
                of.l.b(qf.c.f(R.string.t_77dfd2135f, "Cancel"), aVar, f0Var2.b(1.0f, z10), of.a.Stone, null, z12, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, false, false, oVar3, 3072, 464);
                if (z11) {
                    i12 = R.string.t_56a2285c5b;
                    str2 = "Saving…";
                } else {
                    i12 = R.string.t_efc007a393;
                    str2 = "Save";
                }
                String strF17 = qf.c.f(i12, str2);
                oVar3.W(-1224400529);
                cVar = this.Y;
                gVar2 = gVar;
                boolean zG5 = oVar3.g(cVar) | oVar3.g(t0Var) | oVar3.g(gVar2) | oVar3.g(t0Var2) | oVar3.g(w0Var) | oVar3.e(i4) | oVar3.g(w0Var2);
                i13 = this.Z;
                boolean zE3 = zG5 | oVar3.e(i13) | oVar3.g(w0Var3);
                i14 = this.f27618a0;
                boolean zE4 = zE3 | oVar3.e(i14);
                t0Var11 = t0Var10;
                boolean zG6 = zE4 | oVar3.g(t0Var11);
                t0Var12 = t0Var9;
                zG2 = zG6 | oVar3.g(t0Var12) | oVar3.g(t0Var4) | oVar3.h(z2) | oVar3.g(t0Var5) | oVar3.g(t0Var6);
                objM2 = oVar3.M();
                if (zG2) {
                    objM2 = new f6(cVar, i4, i13, i14, z2, gVar2, t0Var, t0Var2, w0Var, w0Var2, w0Var3, t0Var11, t0Var12, t0Var4, t0Var5, t0Var6);
                    oVar3.i0(objM2);
                } else {
                    objM2 = new f6(cVar, i4, i13, i14, z2, gVar2, t0Var, t0Var2, w0Var, w0Var2, w0Var3, t0Var11, t0Var12, t0Var4, t0Var5, t0Var6);
                    oVar3.i0(objM2);
                }
                oVar3.s(false);
                of.l.b(strF17, (kg.a) ((qg.e) objM2), f0Var2.b(2.0f, true), of.a.Grass, cf.a5.m(), z12, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, false, false, oVar3, 3072, 448);
                l.c.w(oVar3, false, true, false, false);
                l.c.w(oVar3, false, true, false, false);
                return rVar;
        }
    }
}
