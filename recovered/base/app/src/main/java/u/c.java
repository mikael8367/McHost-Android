package u;

import af.x2;
import android.graphics.Bitmap;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.os.Build;
import bf.a3;
import cf.l3;
import cf.nj;
import com.unity3d.services.UnityAdsConstants;
import java.io.File;
import kb.a2;
import l0.b2;
import lf.p3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33054a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f33055b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(Object obj, int i4) {
        super(1);
        this.f33054a = i4;
        this.f33055b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:161:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:169:0x03f8  */
    @Override // kg.c
    public final Object invoke(Object obj) {
        float fCeil;
        int i4;
        d1.m mVar;
        boolean z2;
        Object objD;
        switch (this.f33054a) {
            case 0:
                long j = ((m2.k) obj).f28117a;
                long jK = cf.e1.K(j);
                d dVar = (d) this.f33055b;
                boolean zA = c1.f.a(jK, dVar.f33072p);
                dVar.f33072p = cf.e1.K(j);
                if (!zA) {
                    int i10 = (int) (j >> 32);
                    int i11 = (int) (j & 4294967295L);
                    dVar.f33060c.setSize(i10, i11);
                    dVar.f33061d.setSize(i10, i11);
                    dVar.f33062e.setSize(i11, i10);
                    dVar.f33063f.setSize(i11, i10);
                    dVar.f33065h.setSize(i10, i11);
                    dVar.f33066i.setSize(i10, i11);
                    dVar.j.setSize(i11, i10);
                    dVar.f33067k.setSize(i11, i10);
                }
                if (!zA) {
                    dVar.i();
                    dVar.e();
                }
                return vf.r.f34459a;
            case 1:
                a1.c cVar = (a1.c) obj;
                m mVar2 = (m) this.f33055b;
                if (cVar.b() * mVar2.M < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || c1.f.c(cVar.f40a.f()) <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    return cVar.a(k.f33099b);
                }
                if (m2.e.a(mVar2.M, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT)) {
                    fCeil = 1.0f;
                } else {
                    fCeil = (float) Math.ceil(cVar.b() * mVar2.M);
                }
                float f10 = 2;
                float fMin = Math.min(fCeil, (float) Math.ceil(c1.f.c(cVar.f40a.f()) / f10));
                float f11 = fMin / f10;
                long jA = d9.a.a(f11, f11);
                long jA2 = a2.a(c1.f.d(cVar.f40a.f()) - fMin, c1.f.b(cVar.f40a.f()) - fMin);
                float f12 = fMin * f10;
                boolean z8 = f12 > c1.f.c(cVar.f40a.f());
                d1.h0 h0VarE = mVar2.O.e(cVar.f40a.f(), cVar.f40a.getLayoutDirection(), cVar);
                if (!(h0VarE instanceof d1.d0)) {
                    if (!(h0VarE instanceof d1.f0)) {
                        boolean z10 = z8;
                        if (!(h0VarE instanceof d1.e0)) {
                            throw new bb.m(false);
                        }
                        d1.o0 o0Var = mVar2.N;
                        if (z10) {
                            jA = c1.c.f2936b;
                        }
                        long j10 = jA;
                        if (z10) {
                            jA2 = cVar.f40a.f();
                        }
                        return cVar.a(new s.y(o0Var, j10, jA2, z10 ? f1.g.f21512a : new f1.h(fMin, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0, 0, null, 30), 1));
                    }
                    d1.o0 o0Var2 = mVar2.N;
                    c1.e eVar = ((d1.f0) h0VarE).f19302e;
                    if (f9.f.m(eVar)) {
                        return cVar.a(new l(z8, o0Var2, eVar.f2950e, f11, fMin, jA, jA2, new f1.h(fMin, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0, 0, null, 30)));
                    }
                    boolean z11 = z8;
                    if (mVar2.L == null) {
                        mVar2.L = new j();
                    }
                    j jVar = mVar2.L;
                    kotlin.jvm.internal.m.c(jVar);
                    d1.i iVar = jVar.f33096d;
                    d1.i iVar2 = iVar;
                    if (iVar == null) {
                        d1.i iVarH = d1.h0.h();
                        jVar.f33096d = iVarH;
                        iVar2 = iVarH;
                    }
                    iVar2.e();
                    iVar2.b(eVar);
                    if (!z11) {
                        d1.i iVarH2 = d1.h0.h();
                        iVarH2.b(new c1.e(fMin, fMin, eVar.b() - fMin, eVar.a() - fMin, nj.w(fMin, eVar.f2950e), nj.w(fMin, eVar.f2951f), nj.w(fMin, eVar.f2952g), nj.w(fMin, eVar.f2953h)));
                        iVar2.d(iVar2, iVarH2, 0);
                    }
                    return cVar.a(new p3(26, iVar2, o0Var2));
                }
                d1.o0 o0Var3 = mVar2.N;
                d1.d0 d0Var = (d1.d0) h0VarE;
                d1.i iVar3 = d0Var.f19298e;
                if (z8) {
                    return cVar.a(new p3(25, d0Var, o0Var3));
                }
                if (o0Var3 != null) {
                    long j11 = o0Var3.f19337a;
                    mVar = new d1.m(j11, 5, Build.VERSION.SDK_INT >= 29 ? d1.o.f19336a.a(j11, 5) : new PorterDuffColorFilter(d1.h0.u(j11), d1.h0.w(5)));
                    i4 = 1;
                } else {
                    i4 = 0;
                    mVar = null;
                }
                if (iVar3.f19317b == null) {
                    iVar3.f19317b = new RectF();
                }
                RectF rectF = iVar3.f19317b;
                kotlin.jvm.internal.m.c(rectF);
                iVar3.f19316a.computeBounds(rectF, true);
                float f13 = rectF.left;
                float f14 = rectF.top;
                c1.d dVar2 = new c1.d(f13, f14, rectF.right, rectF.bottom);
                if (mVar2.L == null) {
                    mVar2.L = new j();
                }
                j jVar2 = mVar2.L;
                kotlin.jvm.internal.m.c(jVar2);
                d1.i iVar4 = jVar2.f33096d;
                d1.i iVar5 = iVar4;
                if (iVar4 == null) {
                    d1.i iVarH3 = d1.h0.h();
                    jVar2.f33096d = iVarH3;
                    iVar5 = iVarH3;
                }
                iVar5.e();
                iVar5.a(dVar2);
                iVar5.d(iVar5, iVar3, 0);
                kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
                long jA3 = cf.e1.a((int) Math.ceil(dVar2.d()), (int) Math.ceil(dVar2.c()));
                j jVar3 = mVar2.L;
                kotlin.jvm.internal.m.c(jVar3);
                d1.f fVarF = jVar3.f33093a;
                d1.d dVarA = jVar3.f33094b;
                d1.a0 a0Var = fVarF != null ? new d1.a0(fVarF.a()) : null;
                if (a0Var != null && a0Var.f19289a == 0) {
                    z2 = true;
                } else {
                    d1.a0 a0Var2 = fVarF != null ? new d1.a0(fVarF.a()) : null;
                    if (a0Var2 != null && i4 == a0Var2.f19289a) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
                if (fVarF == null || dVarA == null) {
                    fVarF = d1.h0.f((int) (jA3 >> 32), (int) (4294967295L & jA3), i4);
                    jVar3.f33093a = fVarF;
                    dVarA = d1.h0.a(fVarF);
                    jVar3.f33094b = dVarA;
                } else {
                    float fD = c1.f.d(cVar.f40a.f());
                    boolean z12 = z2;
                    Bitmap bitmap = fVarF.f19301a;
                    if (fD > bitmap.getWidth() || c1.f.b(cVar.f40a.f()) > bitmap.getHeight() || !z12) {
                        fVarF = d1.h0.f((int) (jA3 >> 32), (int) (4294967295L & jA3), i4);
                        jVar3.f33093a = fVarF;
                        dVarA = d1.h0.a(fVarF);
                        jVar3.f33094b = dVarA;
                    }
                }
                f1.b bVar = jVar3.f33095c;
                if (bVar == null) {
                    bVar = new f1.b();
                    jVar3.f33095c = bVar;
                }
                com.google.android.gms.internal.p000firebaseauthapi.f fVar = bVar.f21508b;
                f1.a aVar = bVar.f21507a;
                f1.b bVar2 = bVar;
                long jK2 = cf.e1.K(jA3);
                m2.l layoutDirection = cVar.f40a.getLayoutDirection();
                m2.b bVar3 = aVar.f21503a;
                d1.m mVar3 = mVar;
                m2.l lVar = aVar.f21504b;
                d1.s sVar = aVar.f21505c;
                long j12 = aVar.f21506d;
                aVar.f21503a = cVar;
                aVar.f21504b = layoutDirection;
                aVar.f21505c = dVarA;
                aVar.f21506d = jK2;
                dVarA.g();
                f1.d.s(bVar2, d1.u.f19344b, 0L, jK2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, 58);
                float f15 = -f13;
                float f16 = -f14;
                ((r8.i) fVar.f16406b).m(f15, f16);
                f1.d.m0(bVar2, iVar3, o0Var3, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, new f1.h(f12, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0, 0, null, 30), 52);
                float f17 = 1;
                float fD2 = (c1.f.d(bVar2.f()) + f17) / c1.f.d(bVar2.f());
                float fB = (c1.f.b(bVar2.f()) + f17) / c1.f.b(bVar2.f());
                long jE0 = bVar2.e0();
                d1.f fVar2 = fVarF;
                long jI = fVar.i();
                fVar.h().g();
                ((r8.i) fVar.f16406b).j(fD2, fB, jE0);
                f1.d.m0(bVar2, iVar5, o0Var3, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, 28);
                fVar.h().q();
                fVar.m(jI);
                ((r8.i) fVar.f16406b).m(-f15, -f16);
                dVarA.q();
                aVar.f21503a = bVar3;
                aVar.f21504b = lVar;
                aVar.f21505c = sVar;
                aVar.f21506d = j12;
                fVar2.f19301a.prepareToDraw();
                c0Var.f26126a = fVar2;
                return cVar.a(new a2.k(dVar2, c0Var, jA3, mVar3));
            case 2:
                long j13 = ((c1.c) obj).f2940a;
                t tVar = (t) this.f33055b;
                if (tVar.L) {
                    tVar.N.invoke();
                }
                return vf.r.f34459a;
            case 3:
                q1.r rVar = (q1.r) obj;
                i0 i0Var = (i0) this.f33055b;
                if (i0Var.I) {
                    i0Var.J.invoke(rVar);
                    kg.c cVar2 = i0Var.I ? (kg.c) i0Var.d(g0.f33087a) : null;
                    if (cVar2 != null) {
                        cVar2.invoke(rVar);
                    }
                }
                return vf.r.f34459a;
            case 4:
                float fFloatValue = ((Number) obj).floatValue();
                n1 n1Var = (n1) this.f33055b;
                l0.x0 x0Var = n1Var.f33134a;
                float fH = x0Var.h() + fFloatValue + n1Var.f33138e;
                float fM = l3.m(fH, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, n1Var.f33137d.h());
                boolean z13 = fH == fM;
                float fH2 = fM - x0Var.h();
                int iQ = x2.q(fH2);
                x0Var.i(x0Var.h() + iQ);
                n1Var.f33138e = fH2 - iQ;
                if (!z13) {
                    fFloatValue = fH2;
                }
                return Float.valueOf(fFloatValue);
            case 5:
                l0.t0 t0Var = (l0.t0) obj;
                if (!(t0Var instanceof v0.o)) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                if (t0Var.getValue() != null) {
                    u0.m mVar4 = (u0.m) this.f33055b;
                    Object value = t0Var.getValue();
                    kotlin.jvm.internal.m.c(value);
                    objD = mVar4.d(value);
                } else {
                    objD = null;
                }
                b2 b2VarC = ((v0.o) t0Var).c();
                kotlin.jvm.internal.m.d(b2VarC, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<T of androidx.compose.runtime.saveable.RememberSaveableKt.mutableStateSaver$lambda$2?>");
                return l0.p.M(objD, b2VarC);
            case 6:
                u0.j jVar4 = ((u0.g) this.f33055b).f33217c;
                return Boolean.valueOf(jVar4 != null ? jVar4.a(obj) : true);
            case 7:
                n1.q qVar = (n1.q) obj;
                ((d0.s) this.f33055b).invoke(qVar, new c1.c(n1.o.f(qVar, false)));
                qVar.a();
                return vf.r.f34459a;
            case 8:
                ((v.h1) this.f33055b).W.P = (q1.r) obj;
                return vf.r.f34459a;
            case 9:
                v0.w wVar = (v0.w) this.f33055b;
                synchronized (wVar.f33989f) {
                    v0.v vVar = wVar.f33991h;
                    kotlin.jvm.internal.m.c(vVar);
                    Object obj2 = vVar.f33974b;
                    kotlin.jvm.internal.m.c(obj2);
                    int i12 = vVar.f33976d;
                    q.o oVar = vVar.f33975c;
                    if (oVar == null) {
                        oVar = new q.o();
                        vVar.f33975c = oVar;
                        vVar.f33978f.i(obj2, oVar);
                    }
                    vVar.c(obj, i12, obj2, oVar);
                }
                return vf.r.f34459a;
            case 10:
                Throwable th2 = (Throwable) obj;
                w3.x xVar = (w3.x) this.f33055b;
                vf.k kVar = xVar.j;
                if (th2 != null) {
                    xVar.f34701h.d(new w3.h0(th2));
                }
                if (kVar.a()) {
                    ((w3.e0) kVar.getValue()).close();
                }
                return vf.r.f34459a;
            case 11:
                File it = (File) obj;
                kotlin.jvm.internal.m.f(it, "it");
                return new w3.p0(((zg.d) this.f33055b).f37523a, it);
            case 12:
                ((q1.q0[]) this.f33055b)[0] = (q1.q0) obj;
                return vf.r.f34459a;
            case 13:
                float fFloatValue2 = ((Number) obj).floatValue();
                y.v vVar2 = (y.v) this.f33055b;
                float f18 = -fFloatValue2;
                if ((f18 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && !vVar2.c()) || (f18 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && !vVar2.b())) {
                    f18 = 0.0f;
                } else {
                    if (Math.abs(vVar2.f36359g) > 0.5f) {
                        throw new IllegalStateException(("entered drag with non-zero pending scroll: " + vVar2.f36359g).toString());
                    }
                    float f19 = vVar2.f36359g + f18;
                    vVar2.f36359g = f19;
                    if (Math.abs(f19) > 0.5f) {
                        y.q qVar2 = (y.q) vVar2.f36357e.getValue();
                        float f20 = vVar2.f36359g;
                        int iQ2 = x2.q(f20);
                        y.q qVar3 = vVar2.f36354b;
                        boolean zC = qVar2.c(iQ2, !vVar2.f36353a);
                        if (zC && qVar3 != null) {
                            zC = qVar3.c(iQ2, true);
                        }
                        if (zC) {
                            vVar2.g(qVar2, vVar2.f36353a, true);
                            vVar2.f36374w.setValue(vf.r.f34459a);
                            vVar2.k(f20 - vVar2.f36359g, qVar2);
                        } else {
                            androidx.compose.ui.node.a aVar2 = vVar2.f36365n;
                            if (aVar2 != null) {
                                aVar2.j();
                            }
                            vVar2.k(f20 - vVar2.f36359g, vVar2.j());
                        }
                    }
                    if (Math.abs(vVar2.f36359g) > 0.5f) {
                        f18 -= vVar2.f36359g;
                        vVar2.f36359g = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                    }
                }
                return Float.valueOf(-f18);
            case 14:
                y1.s.f((y1.j) obj, ((y1.g) this.f33055b).f36394a);
                return vf.r.f34459a;
            case 15:
                return new a3((z.q) this.f33055b, 10);
            case 16:
                return new a3((z.v) this.f33055b, 11);
            default:
                ((z0.d) obj).B0((n6.a) this.f33055b);
                return Boolean.TRUE;
        }
    }
}
