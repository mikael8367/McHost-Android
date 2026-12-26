package j0;

import cf.pc;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r6 extends kotlin.jvm.internal.n implements kg.j {
    public final /* synthetic */ String C;
    public final /* synthetic */ kg.e D;
    public final /* synthetic */ kg.e E;
    public final /* synthetic */ kg.e F;
    public final /* synthetic */ kg.e G;
    public final /* synthetic */ kg.e H;
    public final /* synthetic */ boolean I;
    public final /* synthetic */ x.t0 J;
    public final /* synthetic */ boolean K;
    public final /* synthetic */ a2.b0 L;
    public final /* synthetic */ a2.b0 M;
    public final /* synthetic */ t0.a N;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kg.e f24532a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m6 f24533b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f24534c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f24535d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w.k f24536e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kg.e f24537f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r6(kg.e eVar, m6 m6Var, boolean z2, boolean z8, w.k kVar, kg.e eVar2, String str, kg.e eVar3, kg.e eVar4, kg.e eVar5, kg.e eVar6, kg.e eVar7, boolean z10, x.t0 t0Var, boolean z11, a2.b0 b0Var, a2.b0 b0Var2, t0.a aVar) {
        super(7);
        this.f24532a = eVar;
        this.f24533b = m6Var;
        this.f24534c = z2;
        this.f24535d = z8;
        this.f24536e = kVar;
        this.f24537f = eVar2;
        this.C = str;
        this.D = eVar3;
        this.E = eVar4;
        this.F = eVar5;
        this.G = eVar6;
        this.H = eVar7;
        this.I = z10;
        this.J = t0Var;
        this.K = z11;
        this.L = b0Var;
        this.M = b0Var2;
        this.N = aVar;
    }

    @Override // kg.j
    public final Object g(Float f10, d1.u uVar, d1.u uVar2, Float f11, Float f12, l0.o oVar, Integer num) throws Throwable {
        int i4;
        int i10;
        long j;
        long j10;
        long j11;
        long j12;
        long j13;
        long j14;
        t0.a aVarB;
        float fFloatValue = f10.floatValue();
        long j15 = uVar.f19351a;
        long j16 = uVar2.f19351a;
        float fFloatValue2 = f11.floatValue();
        float fFloatValue3 = f12.floatValue();
        int iIntValue = num.intValue();
        if ((iIntValue & 6) == 0) {
            i4 = (oVar.d(fFloatValue) ? 4 : 2) | iIntValue;
        } else {
            i4 = iIntValue;
        }
        if ((iIntValue & 48) == 0) {
            i4 |= oVar.f(j15) ? 32 : 16;
        }
        if ((iIntValue & 384) == 0) {
            i4 |= oVar.f(j16) ? 256 : 128;
        }
        if ((iIntValue & 3072) == 0) {
            i4 |= oVar.d(fFloatValue2) ? 2048 : 1024;
        }
        if ((iIntValue & 24576) == 0) {
            i4 |= oVar.d(fFloatValue3) ? 16384 : 8192;
        }
        int i11 = i4;
        if ((74899 & i11) == 74898 && oVar.E()) {
            oVar.Q();
        } else {
            kg.e eVar = this.f24532a;
            t0.a aVarB2 = eVar != null ? t0.f.b(oVar, -382297919, new n6(fFloatValue, j16, eVar, this.K, j15)) : null;
            oVar.W(653850713);
            w.k kVar = this.f24536e;
            l0.t0 t0VarE = pc.e(kVar, oVar, 0);
            boolean z2 = this.f24535d;
            boolean z8 = this.f24534c;
            m6 m6Var = this.f24533b;
            if (z8) {
                i10 = i11;
                if (z2) {
                    j = m6Var.E;
                } else {
                    j = ((Boolean) t0VarE.getValue()).booleanValue() ? m6Var.B : m6Var.C;
                }
            } else {
                i10 = i11;
                j = m6Var.D;
            }
            l0.t0 t0VarR = l0.p.R(new d1.u(j), oVar);
            oVar.s(false);
            long j17 = ((d1.u) t0VarR.getValue()).f19351a;
            kg.e eVar2 = this.f24537f;
            t0.a aVarB3 = (eVar2 == null || this.C.length() != 0 || fFloatValue2 <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) ? null : t0.f.b(oVar, -524658155, new p6(fFloatValue2, j17, eVar2));
            oVar.W(129569364);
            l0.t0 t0VarE2 = pc.e(kVar, oVar, 0);
            if (!z8) {
                j10 = m6Var.L;
            } else if (z2) {
                j10 = m6Var.M;
            } else {
                j10 = ((Boolean) t0VarE2.getValue()).booleanValue() ? m6Var.J : m6Var.K;
            }
            l0.t0 t0VarR2 = l0.p.R(new d1.u(j10), oVar);
            oVar.s(false);
            long j18 = ((d1.u) t0VarR2.getValue()).f19351a;
            oVar.W(1575329427);
            l0.t0 t0VarE3 = pc.e(kVar, oVar, 0);
            if (!z8) {
                j11 = m6Var.P;
            } else if (z2) {
                j11 = m6Var.Q;
            } else {
                j11 = ((Boolean) t0VarE3.getValue()).booleanValue() ? m6Var.N : m6Var.O;
            }
            l0.t0 t0VarR3 = l0.p.R(new d1.u(j11), oVar);
            oVar.s(false);
            long j19 = ((d1.u) t0VarR3.getValue()).f19351a;
            kg.e eVar3 = this.D;
            t0.a aVarB4 = (eVar3 == null || fFloatValue3 <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) ? null : t0.f.b(oVar, 907456412, new q6(fFloatValue3, j19, this.L, eVar3));
            oVar.W(925127045);
            l0.t0 t0VarE4 = pc.e(kVar, oVar, 0);
            if (!z8) {
                j12 = m6Var.f24385r;
            } else if (z2) {
                j12 = m6Var.f24386s;
            } else {
                j12 = ((Boolean) t0VarE4.getValue()).booleanValue() ? m6Var.f24383p : m6Var.f24384q;
            }
            l0.t0 t0VarR4 = l0.p.R(new d1.u(j12), oVar);
            oVar.s(false);
            long j20 = ((d1.u) t0VarR4.getValue()).f19351a;
            kg.e eVar4 = this.E;
            t0.a aVarB5 = eVar4 != null ? t0.f.b(oVar, 90769583, new o6(j20, eVar4, 0)) : null;
            oVar.W(-109504137);
            l0.t0 t0VarE5 = pc.e(kVar, oVar, 0);
            if (!z8) {
                j13 = m6Var.f24389v;
            } else if (z2) {
                j13 = m6Var.f24390w;
            } else {
                j13 = ((Boolean) t0VarE5.getValue()).booleanValue() ? m6Var.f24387t : m6Var.f24388u;
            }
            l0.t0 t0VarR5 = l0.p.R(new d1.u(j13), oVar);
            oVar.s(false);
            long j21 = ((d1.u) t0VarR5.getValue()).f19351a;
            kg.e eVar5 = this.F;
            t0.a aVarB6 = eVar5 != null ? t0.f.b(oVar, 2077796155, new o6(j21, eVar5, 1)) : null;
            oVar.W(1464709698);
            l0.t0 t0VarE6 = pc.e(kVar, oVar, 0);
            if (!z8) {
                j14 = m6Var.H;
            } else if (z2) {
                j14 = m6Var.I;
            } else {
                j14 = ((Boolean) t0VarE6.getValue()).booleanValue() ? m6Var.F : m6Var.G;
            }
            l0.t0 t0VarR6 = l0.p.R(new d1.u(j14), oVar);
            oVar.s(false);
            long j22 = ((d1.u) t0VarR6.getValue()).f19351a;
            kg.e eVar6 = this.G;
            if (eVar6 != null) {
                aVarB = t0.f.b(oVar, -1531019900, new s0(j22, this.M, eVar6, 1));
            } else {
                aVarB = null;
            }
            Object objC = t.f.c(404043576, 404043645, oVar);
            l0.o0 o0Var = l0.k.f26310a;
            if (objC == o0Var) {
                objC = l0.p.M(new c1.f(c1.f.f2954b), l0.o0.f26392e);
                oVar.i0(objC);
            }
            l0.t0 t0Var = (l0.t0) objC;
            oVar.s(false);
            t0.a aVarB7 = t0.f.b(oVar, 1902535592, new d0.m0(t0Var, this.J, this.N, 5));
            oVar.W(404044653);
            boolean z10 = (i10 & 14) == 4;
            Object objM = oVar.M();
            if (z10 || objM == o0Var) {
                objM = new y3(fFloatValue, t0Var, 1);
                oVar.i0(objM);
            }
            oVar.s(false);
            i4.b(this.H, aVarB3, aVarB2, aVarB5, aVarB6, null, aVarB4, this.I, fFloatValue, (kg.c) objM, aVarB7, aVarB, this.J, oVar, ((i10 << 27) & 1879048192) | 6);
            oVar.s(false);
        }
        return vf.r.f34459a;
    }
}
