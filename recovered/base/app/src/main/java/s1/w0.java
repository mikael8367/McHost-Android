package s1;

import android.view.View;
import cf.th;
import com.google.android.gms.internal.ads.c10;
import com.google.android.gms.internal.p000firebaseauthapi.j7;
import com.unity3d.services.UnityAdsConstants;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.LinkedHashMap;
import kb.a2;
import t1.g2;
import t1.h2;
import t1.v1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class w0 extends o0 implements q1.g0, q1.r, c1 {
    public static final d1.j0 X;
    public static final w Y;
    public static final float[] Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final d f31927a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final d f31928b0;
    public final androidx.compose.ui.node.a E;
    public w0 F;
    public w0 G;
    public boolean H;
    public boolean I;
    public kg.c J;
    public m2.b K;
    public m2.l L;
    public q1.i0 N;
    public LinkedHashMap O;
    public float Q;
    public c1.b R;
    public w S;
    public boolean V;
    public a1 W;
    public float M = 0.8f;
    public long P = m2.i.f28110b;
    public final b0.d T = new b0.d(this, 26);
    public final f0 U = new f0(this, 3);

    static {
        d1.j0 j0Var = new d1.j0();
        j0Var.f19321b = 1.0f;
        j0Var.f19322c = 1.0f;
        j0Var.f19323d = 1.0f;
        long j = d1.z.f19358a;
        j0Var.f19325f = j;
        j0Var.C = j;
        j0Var.D = 8.0f;
        j0Var.E = d1.p0.f19338b;
        j0Var.F = d1.h0.f19312a;
        int i4 = c1.f.f2956d;
        j0Var.H = new m2.c(1.0f, 1.0f);
        X = j0Var;
        Y = new w();
        Z = d1.c0.a();
        f31927a0 = new d(1);
        f31928b0 = new d(2);
    }

    public w0(androidx.compose.ui.node.a aVar) {
        this.E = aVar;
        this.K = aVar.N;
        this.L = aVar.O;
    }

    public static w0 T0(q1.r rVar) {
        w0 w0Var;
        q1.f0 f0Var = rVar instanceof q1.f0 ? (q1.f0) rVar : null;
        if (f0Var != null && (w0Var = f0Var.f30183a.E) != null) {
            return w0Var;
        }
        kotlin.jvm.internal.m.d(rVar, "null cannot be cast to non-null type androidx.compose.ui.node.NodeCoordinator");
        return (w0) rVar;
    }

    public final w0 A0(w0 w0Var) {
        androidx.compose.ui.node.a aVarR = w0Var.E;
        androidx.compose.ui.node.a aVar = this.E;
        if (aVarR == aVar) {
            x0.n nVarE0 = w0Var.E0();
            x0.n nVar = E0().f35301a;
            if (!nVar.I) {
                throw new IllegalStateException("visitLocalAncestors called on an unattached node");
            }
            for (x0.n nVar2 = nVar.f35305e; nVar2 != null; nVar2 = nVar2.f35305e) {
                if ((nVar2.f35303c & 2) != 0 && nVar2 == nVarE0) {
                    return w0Var;
                }
            }
            return this;
        }
        while (aVarR.G > aVar.G) {
            aVarR = aVarR.r();
            kotlin.jvm.internal.m.c(aVarR);
        }
        androidx.compose.ui.node.a aVarR2 = aVar;
        while (aVarR2.G > aVarR.G) {
            aVarR2 = aVarR2.r();
            kotlin.jvm.internal.m.c(aVarR2);
        }
        while (aVarR != aVarR2) {
            aVarR = aVarR.r();
            aVarR2 = aVarR2.r();
            if (aVarR == null || aVarR2 == null) {
                throw new IllegalArgumentException("layouts are not part of the same hierarchy");
            }
        }
        if (aVarR2 != aVar) {
            if (aVarR != w0Var.E) {
                return (u) aVarR.S.f6747c;
            }
            return w0Var;
        }
        return this;
    }

    public final long B0(long j) {
        long j10 = this.P;
        float fD = c1.c.d(j);
        int i4 = m2.i.f28111c;
        long jA = d9.a.a(fD - ((int) (j10 >> 32)), c1.c.e(j) - ((int) (j10 & 4294967295L)));
        a1 a1Var = this.W;
        return a1Var != null ? a1Var.j(true, jA) : jA;
    }

    public abstract p0 C0();

    @Override // q1.r
    public final long D(long j) {
        if (!E0().I) {
            throw new IllegalStateException("LayoutCoordinate operations are only valid when isAttached is true");
        }
        q1.r rVarF = q1.v0.f(this);
        t1.s sVar = (t1.s) f.B(this.E);
        sVar.v();
        return k(rVarF, c1.c.f(d1.c0.b(sVar.f32689j0, j), q1.v0.j(rVarF)));
    }

    public final long D0() {
        return this.K.i0(this.E.P.c());
    }

    public abstract x0.n E0();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [x0.n] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [x0.n] */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [n0.f] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [n0.f] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v4 */
    @Override // q1.q0, q1.g0
    public final Object F() {
        androidx.compose.ui.node.a aVar = this.E;
        if (!aVar.S.e(64)) {
            return null;
        }
        E0();
        Object objN0 = null;
        for (x0.n nVar = (i1) aVar.S.f6749e; nVar != null; nVar = nVar.f35305e) {
            if ((nVar.f35303c & 64) != 0) {
                x0.n F = nVar;
                n0.f fVar = null;
                while (F != null) {
                    if (F instanceof e1) {
                        objN0 = ((e1) F).n0(objN0);
                    } else if ((F.f35303c & 64) != 0 && (F instanceof n)) {
                        x0.n nVar2 = ((n) F).K;
                        int i4 = 0;
                        F = F;
                        fVar = fVar;
                        while (nVar2 != null) {
                            if ((nVar2.f35303c & 64) != 0) {
                                i4++;
                                fVar = fVar;
                                if (i4 == 1) {
                                    F = nVar2;
                                } else {
                                    if (fVar == null) {
                                        fVar = new n0.f(new x0.n[16]);
                                    }
                                    if (F != null) {
                                        fVar.b(F);
                                        F = null;
                                    }
                                    fVar.b(nVar2);
                                }
                            }
                            nVar2 = nVar2.f35306f;
                            F = F;
                            fVar = fVar;
                        }
                        if (i4 == 1) {
                        }
                    }
                    F = f.f(fVar);
                }
            }
        }
        return objN0;
    }

    public final x0.n F0(int i4) {
        boolean zS = f.s(i4);
        x0.n nVarE0 = E0();
        if (!zS && (nVarE0 = nVarE0.f35305e) == null) {
            return null;
        }
        for (x0.n nVarG0 = G0(zS); nVarG0 != null && (nVarG0.f35304d & i4) != 0; nVarG0 = nVarG0.f35306f) {
            if ((nVarG0.f35303c & i4) != 0) {
                return nVarG0;
            }
            if (nVarG0 == nVarE0) {
                return null;
            }
        }
        return null;
    }

    @Override // q1.r
    public final q1.r G() {
        if (!E0().I) {
            throw new IllegalStateException("LayoutCoordinate operations are only valid when isAttached is true");
        }
        L0();
        return ((w0) this.E.S.f6748d).G;
    }

    public final x0.n G0(boolean z2) {
        x0.n nVarE0;
        c10 c10Var = this.E.S;
        if (((w0) c10Var.f6748d) == this) {
            return (x0.n) c10Var.f6750f;
        }
        if (!z2) {
            w0 w0Var = this.G;
            if (w0Var != null) {
                return w0Var.E0();
            }
            return null;
        }
        w0 w0Var2 = this.G;
        if (w0Var2 == null || (nVarE0 = w0Var2.E0()) == null) {
            return null;
        }
        return nVarE0.f35306f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x00e3, code lost:
    
        if (s1.f.o(r18.a(), s1.f.a(r9, r20)) > 0) goto L55;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void H0(s1.d r15, long r16, s1.s r18, boolean r19, boolean r20) {
        /*
            Method dump skipped, instruction units count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: s1.w0.H0(s1.d, long, s1.s, boolean, boolean):void");
    }

    public void I0(d dVar, long j, s sVar, boolean z2, boolean z8) {
        w0 w0Var = this.F;
        if (w0Var != null) {
            w0Var.H0(dVar, w0Var.B0(j), sVar, z2, z8);
        }
    }

    public final void J0() {
        a1 a1Var = this.W;
        if (a1Var != null) {
            a1Var.invalidate();
            return;
        }
        w0 w0Var = this.G;
        if (w0Var != null) {
            w0Var.J0();
        }
    }

    @Override // q1.r
    public final void K(q1.r rVar, float[] fArr) {
        w0 w0VarT0 = T0(rVar);
        w0VarT0.L0();
        w0 w0VarA0 = A0(w0VarT0);
        d1.c0.d(fArr);
        while (!w0VarT0.equals(w0VarA0)) {
            a1 a1Var = w0VarT0.W;
            if (a1Var != null) {
                a1Var.b(fArr);
            }
            long j = w0VarT0.P;
            if (!m2.i.a(j, m2.i.f28110b)) {
                float[] fArr2 = Z;
                d1.c0.d(fArr2);
                d1.c0.f(fArr2, (int) (j >> 32), (int) (j & 4294967295L));
                d1.c0.e(fArr, fArr2);
            }
            w0VarT0 = w0VarT0.G;
            kotlin.jvm.internal.m.c(w0VarT0);
        }
        V0(w0VarA0, fArr);
    }

    public final boolean K0() {
        if (this.W != null && this.M <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return true;
        }
        w0 w0Var = this.G;
        if (w0Var != null) {
            return w0Var.K0();
        }
        return false;
    }

    public final void L0() {
        m0 m0Var = this.E.T;
        int i4 = m0Var.f31859a.T.f31861c;
        if (i4 == 3 || i4 == 4) {
            if (m0Var.f31872o.S) {
                m0Var.d(true);
            } else {
                m0Var.c(true);
            }
        }
        if (i4 == 4) {
            j0 j0Var = m0Var.f31873p;
            if (j0Var == null || !j0Var.O) {
                m0Var.c(true);
            } else {
                m0Var.d(true);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [x0.n] */
    /* JADX WARN: Type inference failed for: r7v7, types: [x0.n] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2, types: [n0.f] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [n0.f] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v5 */
    public final void M0() {
        x0.n nVarE0;
        boolean zS = f.s(128);
        x0.n nVarG0 = G0(zS);
        if (nVarG0 == null || (nVarG0.f35301a.f35304d & 128) == 0) {
            return;
        }
        v0.g gVarH = v0.m.h((v0.g) v0.m.f33946a.l(), null, false);
        try {
            v0.g gVarJ = gVarH.j();
            try {
                if (!zS) {
                    nVarE0 = E0().f35305e;
                    if (nVarE0 == null) {
                    }
                    v0.g.p(gVarJ);
                    gVarH.c();
                }
                nVarE0 = E0();
                for (x0.n nVarG1 = G0(zS); nVarG1 != null && (nVarG1.f35304d & 128) != 0; nVarG1 = nVarG1.f35306f) {
                    if ((nVarG1.f35303c & 128) != 0) {
                        x0.n F = nVarG1;
                        n0.f fVar = null;
                        while (F != null) {
                            if (F instanceof x) {
                                ((x) F).m(this.f30210c);
                            } else if ((F.f35303c & 128) != 0 && (F instanceof n)) {
                                x0.n nVar = ((n) F).K;
                                int i4 = 0;
                                F = F;
                                fVar = fVar;
                                while (nVar != null) {
                                    if ((nVar.f35303c & 128) != 0) {
                                        i4++;
                                        fVar = fVar;
                                        if (i4 == 1) {
                                            F = nVar;
                                        } else {
                                            if (fVar == null) {
                                                fVar = new n0.f(new x0.n[16]);
                                            }
                                            if (F != null) {
                                                fVar.b(F);
                                                F = null;
                                            }
                                            fVar.b(nVar);
                                        }
                                    }
                                    nVar = nVar.f35306f;
                                    F = F;
                                    fVar = fVar;
                                }
                                if (i4 == 1) {
                                }
                            }
                            F = f.f(fVar);
                        }
                    }
                    if (nVarG1 == nVarE0) {
                        break;
                    }
                }
                v0.g.p(gVarJ);
                gVarH.c();
            } catch (Throwable th2) {
                v0.g.p(gVarJ);
                throw th2;
            }
        } catch (Throwable th3) {
            gVarH.c();
            throw th3;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [x0.n] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [x0.n] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [n0.f] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [n0.f] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v4 */
    public final void N0() {
        boolean zS = f.s(128);
        x0.n nVarE0 = E0();
        if (!zS && (nVarE0 = nVarE0.f35305e) == null) {
            return;
        }
        for (x0.n nVarG0 = G0(zS); nVarG0 != null && (nVarG0.f35304d & 128) != 0; nVarG0 = nVarG0.f35306f) {
            if ((nVarG0.f35303c & 128) != 0) {
                x0.n F = nVarG0;
                n0.f fVar = null;
                while (F != null) {
                    if (F instanceof x) {
                        ((x) F).a0(this);
                    } else if ((F.f35303c & 128) != 0 && (F instanceof n)) {
                        x0.n nVar = ((n) F).K;
                        int i4 = 0;
                        F = F;
                        fVar = fVar;
                        while (nVar != null) {
                            if ((nVar.f35303c & 128) != 0) {
                                i4++;
                                fVar = fVar;
                                if (i4 == 1) {
                                    F = nVar;
                                } else {
                                    if (fVar == null) {
                                        fVar = new n0.f(new x0.n[16]);
                                    }
                                    if (F != null) {
                                        fVar.b(F);
                                        F = null;
                                    }
                                    fVar.b(nVar);
                                }
                            }
                            nVar = nVar.f35306f;
                            F = F;
                            fVar = fVar;
                        }
                        if (i4 == 1) {
                        }
                    }
                    F = f.f(fVar);
                }
            }
            if (nVarG0 == nVarE0) {
                return;
            }
        }
    }

    public abstract void O0(d1.s sVar);

    public final void P0(long j, float f10, kg.c cVar) {
        W0(cVar, false);
        if (!m2.i.a(this.P, j)) {
            this.P = j;
            androidx.compose.ui.node.a aVar = this.E;
            aVar.T.f31872o.n0();
            a1 a1Var = this.W;
            if (a1Var != null) {
                a1Var.h(j);
            } else {
                w0 w0Var = this.G;
                if (w0Var != null) {
                    w0Var.J0();
                }
            }
            o0.q0(this);
            b1 b1Var = aVar.E;
            if (b1Var != null) {
                ((t1.s) b1Var).s(aVar);
            }
        }
        this.Q = f10;
    }

    @Override // q1.r
    public final long Q(long j) {
        if (!E0().I) {
            throw new IllegalStateException("LayoutCoordinate operations are only valid when isAttached is true");
        }
        L0();
        for (w0 w0Var = this; w0Var != null; w0Var = w0Var.G) {
            j = w0Var.U0(j);
        }
        return j;
    }

    public final void Q0(c1.b bVar, boolean z2, boolean z8) {
        a1 a1Var = this.W;
        if (a1Var != null) {
            if (this.I) {
                if (z8) {
                    long jD0 = D0();
                    float fD = c1.f.d(jD0) / 2.0f;
                    float fB = c1.f.b(jD0) / 2.0f;
                    long j = this.f30210c;
                    bVar.a(-fD, -fB, ((int) (j >> 32)) + fD, ((int) (j & 4294967295L)) + fB);
                } else if (z2) {
                    long j10 = this.f30210c;
                    bVar.a(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, (int) (j10 >> 32), (int) (j10 & 4294967295L));
                }
                if (bVar.b()) {
                    return;
                }
            }
            a1Var.k(bVar, false);
        }
        long j11 = this.P;
        int i4 = m2.i.f28111c;
        float f10 = (int) (j11 >> 32);
        bVar.f2932a += f10;
        bVar.f2934c += f10;
        float f11 = (int) (j11 & 4294967295L);
        bVar.f2933b += f11;
        bVar.f2935d += f11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [x0.n] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [x0.n] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [n0.f] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [n0.f] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v4 */
    public final void R0(q1.i0 i0Var) {
        q1.i0 i0Var2 = this.N;
        if (i0Var != i0Var2) {
            this.N = i0Var;
            androidx.compose.ui.node.a aVar = this.E;
            if (i0Var2 == null || i0Var.getWidth() != i0Var2.getWidth() || i0Var.getHeight() != i0Var2.getHeight()) {
                int width = i0Var.getWidth();
                int height = i0Var.getHeight();
                a1 a1Var = this.W;
                if (a1Var != null) {
                    a1Var.f(cf.e1.a(width, height));
                } else {
                    w0 w0Var = this.G;
                    if (w0Var != null) {
                        w0Var.J0();
                    }
                }
                f0(cf.e1.a(width, height));
                X0(false);
                boolean zS = f.s(4);
                x0.n nVarE0 = E0();
                if (zS || (nVarE0 = nVarE0.f35305e) != null) {
                    for (x0.n nVarG0 = G0(zS); nVarG0 != null && (nVarG0.f35304d & 4) != 0; nVarG0 = nVarG0.f35306f) {
                        if ((nVarG0.f35303c & 4) != 0) {
                            x0.n F = nVarG0;
                            n0.f fVar = null;
                            while (F != null) {
                                if (F instanceof o) {
                                    ((o) F).L();
                                } else if ((F.f35303c & 4) != 0 && (F instanceof n)) {
                                    x0.n nVar = ((n) F).K;
                                    int i4 = 0;
                                    F = F;
                                    fVar = fVar;
                                    while (nVar != null) {
                                        if ((nVar.f35303c & 4) != 0) {
                                            i4++;
                                            fVar = fVar;
                                            if (i4 == 1) {
                                                F = nVar;
                                            } else {
                                                if (fVar == null) {
                                                    fVar = new n0.f(new x0.n[16]);
                                                }
                                                if (F != null) {
                                                    fVar.b(F);
                                                    F = null;
                                                }
                                                fVar.b(nVar);
                                            }
                                        }
                                        nVar = nVar.f35306f;
                                        F = F;
                                        fVar = fVar;
                                    }
                                    if (i4 == 1) {
                                    }
                                }
                                F = f.f(fVar);
                            }
                        }
                        if (nVarG0 == nVarE0) {
                            break;
                        }
                    }
                }
                b1 b1Var = aVar.E;
                if (b1Var != null) {
                    ((t1.s) b1Var).s(aVar);
                }
            }
            LinkedHashMap linkedHashMap = this.O;
            if (((linkedHashMap == null || linkedHashMap.isEmpty()) && i0Var.a().isEmpty()) || kotlin.jvm.internal.m.a(i0Var.a(), this.O)) {
                return;
            }
            aVar.T.f31872o.P.f();
            LinkedHashMap linkedHashMap2 = this.O;
            if (linkedHashMap2 == null) {
                linkedHashMap2 = new LinkedHashMap();
                this.O = linkedHashMap2;
            }
            linkedHashMap2.clear();
            linkedHashMap2.putAll(i0Var.a());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [x0.n] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [x0.n] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [n0.f] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [n0.f] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r5v4 */
    public final void S0(x0.n nVar, d dVar, long j, s sVar, boolean z2, boolean z8, float f10) {
        boolean z10;
        if (nVar == null) {
            I0(dVar, j, sVar, z2, z8);
            return;
        }
        switch (dVar.f31796a) {
            case 1:
                x0.n F = nVar;
                n0.f fVar = null;
                while (true) {
                    int i4 = 0;
                    if (F == null) {
                        z10 = false;
                    } else {
                        if (F instanceof f1) {
                            ((f1) F).M();
                        } else if ((F.f35303c & 16) != 0 && (F instanceof n)) {
                            x0.n nVar2 = ((n) F).K;
                            F = F;
                            fVar = fVar;
                            while (nVar2 != null) {
                                if ((nVar2.f35303c & 16) != 0) {
                                    i4++;
                                    fVar = fVar;
                                    if (i4 == 1) {
                                        F = nVar2;
                                    } else {
                                        if (fVar == null) {
                                            fVar = new n0.f(new x0.n[16]);
                                        }
                                        if (F != null) {
                                            fVar.b(F);
                                            F = null;
                                        }
                                        fVar.b(nVar2);
                                    }
                                }
                                nVar2 = nVar2.f35306f;
                                F = F;
                                fVar = fVar;
                            }
                            if (i4 == 1) {
                            }
                        }
                        F = f.f(fVar);
                    }
                    break;
                }
                break;
            default:
                z10 = false;
                break;
        }
        if (!z10) {
            S0(f.e(nVar, dVar.a()), dVar, j, sVar, z2, z8, f10);
            return;
        }
        v0 v0Var = new v0(this, nVar, dVar, j, sVar, z2, z8, f10, 1);
        if (sVar.f31903c == th.B(sVar)) {
            sVar.d(nVar, f10, z8, v0Var);
            if (sVar.f31903c + 1 == th.B(sVar)) {
                sVar.e();
                return;
            }
            return;
        }
        long jA = sVar.a();
        int i10 = sVar.f31903c;
        sVar.f31903c = th.B(sVar);
        sVar.d(nVar, f10, z8, v0Var);
        if (sVar.f31903c + 1 < th.B(sVar) && f.o(jA, sVar.a()) > 0) {
            int i11 = sVar.f31903c + 1;
            int i12 = i10 + 1;
            Object[] objArr = sVar.f31901a;
            wf.l.y(i12, i11, sVar.f31904d, objArr, objArr);
            long[] jArr = sVar.f31902b;
            System.arraycopy(jArr, i11, jArr, i12, sVar.f31904d - i11);
            sVar.f31903c = ((sVar.f31904d + i10) - sVar.f31903c) - 1;
        }
        sVar.e();
        sVar.f31903c = i10;
    }

    public final long U0(long j) {
        a1 a1Var = this.W;
        if (a1Var != null) {
            j = a1Var.j(false, j);
        }
        long j10 = this.P;
        float fD = c1.c.d(j);
        int i4 = m2.i.f28111c;
        return d9.a.a(fD + ((int) (j10 >> 32)), c1.c.e(j) + ((int) (j10 & 4294967295L)));
    }

    public final void V0(w0 w0Var, float[] fArr) {
        if (kotlin.jvm.internal.m.a(w0Var, this)) {
            return;
        }
        w0 w0Var2 = this.G;
        kotlin.jvm.internal.m.c(w0Var2);
        w0Var2.V0(w0Var, fArr);
        if (!m2.i.a(this.P, m2.i.f28110b)) {
            float[] fArr2 = Z;
            d1.c0.d(fArr2);
            long j = this.P;
            d1.c0.f(fArr2, -((int) (j >> 32)), -((int) (j & 4294967295L)));
            d1.c0.e(fArr, fArr2);
        }
        a1 a1Var = this.W;
        if (a1Var != null) {
            a1Var.g(fArr);
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x008d  */
    /* JADX WARN: Code duplicated, block: B:42:0x0091  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ab  */
    public final void W0(kg.c cVar, boolean z2) {
        b1 b1Var;
        Reference referencePoll;
        t1.i1 h2Var;
        androidx.compose.ui.node.a aVar = this.E;
        boolean z8 = (!z2 && this.J == cVar && kotlin.jvm.internal.m.a(this.K, aVar.N) && this.L == aVar.O) ? false : true;
        this.J = cVar;
        this.K = aVar.N;
        this.L = aVar.O;
        boolean zC = aVar.C();
        f0 f0Var = this.U;
        Object obj = null;
        if (!zC || cVar == null) {
            a1 a1Var = this.W;
            if (a1Var != null) {
                a1Var.destroy();
                aVar.W = true;
                f0Var.invoke();
                if (E0().I && (b1Var = aVar.E) != null) {
                    ((t1.s) b1Var).s(aVar);
                }
            }
            this.W = null;
            this.V = false;
            return;
        }
        if (this.W != null) {
            if (z8) {
                X0(true);
                return;
            }
            return;
        }
        t1.s sVar = (t1.s) f.B(aVar);
        j7 j7Var = sVar.I0;
        n0.f fVar = (n0.f) j7Var.f16542b;
        do {
            referencePoll = ((ReferenceQueue) j7Var.f16543c).poll();
            if (referencePoll != null) {
                ((n0.f) j7Var.f16542b).l(referencePoll);
            }
        } while (referencePoll != null);
        while (fVar.k()) {
            Object obj2 = ((Reference) fVar.m(fVar.f28283c - 1)).get();
            if (obj2 != null) {
                obj = obj2;
                break;
            }
        }
        a1 g2Var = (a1) obj;
        b0.d dVar = this.T;
        if (g2Var != null) {
            g2Var.a(dVar, f0Var);
        } else if (sVar.isHardwareAccelerated() && sVar.f32693n0) {
            try {
                g2Var = new v1(sVar, dVar, f0Var);
            } catch (Throwable unused) {
                sVar.f32693n0 = false;
                if (sVar.f32677a0 == null) {
                    if (!g2.O) {
                        t1.f0.B(new View(sVar.getContext()));
                    }
                    if (g2.P) {
                        h2Var = new t1.i1(sVar.getContext());
                    } else {
                        h2Var = new h2(sVar.getContext());
                    }
                    sVar.f32677a0 = h2Var;
                    sVar.addView(h2Var);
                }
                t1.i1 i1Var = sVar.f32677a0;
                kotlin.jvm.internal.m.c(i1Var);
                g2Var = new g2(sVar, i1Var, dVar, f0Var);
            }
        } else {
            if (sVar.f32677a0 == null) {
                if (!g2.O) {
                    t1.f0.B(new View(sVar.getContext()));
                }
                if (g2.P) {
                    h2Var = new t1.i1(sVar.getContext());
                } else {
                    h2Var = new h2(sVar.getContext());
                }
                sVar.f32677a0 = h2Var;
                sVar.addView(h2Var);
            }
            t1.i1 i1Var2 = sVar.f32677a0;
            kotlin.jvm.internal.m.c(i1Var2);
            g2Var = new g2(sVar, i1Var2, dVar, f0Var);
        }
        g2Var.f(this.f30210c);
        g2Var.h(this.P);
        this.W = g2Var;
        X0(true);
        aVar.W = true;
        f0Var.invoke();
    }

    public final void X0(boolean z2) {
        b1 b1Var;
        a1 a1Var = this.W;
        if (a1Var == null) {
            if (this.J != null) {
                throw new IllegalStateException("null layer with a non-null layerBlock");
            }
            return;
        }
        kg.c cVar = this.J;
        if (cVar == null) {
            throw new IllegalStateException("updateLayerParameters requires a non-null layerBlock");
        }
        d1.j0 j0Var = X;
        j0Var.d(1.0f);
        j0Var.e(1.0f);
        j0Var.a(1.0f);
        j0Var.g(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        long j = d1.z.f19358a;
        j0Var.c(j);
        j0Var.i(j);
        if (j0Var.D != 8.0f) {
            j0Var.f19320a |= 2048;
            j0Var.D = 8.0f;
        }
        j0Var.k(d1.p0.f19338b);
        j0Var.h(d1.h0.f19312a);
        if (j0Var.G) {
            j0Var.f19320a |= 16384;
            j0Var.G = false;
        }
        int i4 = c1.f.f2956d;
        j0Var.f19320a = 0;
        androidx.compose.ui.node.a aVar = this.E;
        j0Var.H = aVar.N;
        cf.e1.K(this.f30210c);
        ((t1.s) f.B(aVar)).getSnapshotObserver().a(this, e.f31808d, new f0(cVar, 4));
        w wVar = this.S;
        if (wVar == null) {
            wVar = new w();
            this.S = wVar;
        }
        wVar.f31923a = j0Var.f19321b;
        wVar.f31924b = j0Var.f19322c;
        wVar.f31925c = j0Var.D;
        wVar.f31926d = j0Var.E;
        a1Var.e(j0Var, aVar.O, aVar.N);
        this.I = j0Var.G;
        this.M = j0Var.f19323d;
        if (!z2 || (b1Var = aVar.E) == null) {
            return;
        }
        ((t1.s) b1Var).s(aVar);
    }

    @Override // m2.b
    public final float b() {
        return this.E.N.b();
    }

    @Override // q1.r
    public final long d(long j) {
        long jQ = Q(j);
        t1.s sVar = (t1.s) f.B(this.E);
        sVar.v();
        return d1.c0.b(sVar.f32688i0, jQ);
    }

    @Override // m2.b
    public final float getFontScale() {
        return this.E.N.getFontScale();
    }

    @Override // q1.o
    public final m2.l getLayoutDirection() {
        return this.E.O;
    }

    @Override // q1.r
    public final boolean i() {
        return E0().I;
    }

    @Override // s1.o0
    public final o0 j0() {
        return this.F;
    }

    @Override // q1.r
    public final long k(q1.r rVar, long j) {
        if (rVar instanceof q1.f0) {
            long jK = ((q1.f0) rVar).k(this, d9.a.a(-c1.c.d(j), -c1.c.e(j)));
            return d9.a.a(-c1.c.d(jK), -c1.c.e(jK));
        }
        w0 w0VarT0 = T0(rVar);
        w0VarT0.L0();
        w0 w0VarA0 = A0(w0VarT0);
        while (w0VarT0 != w0VarA0) {
            j = w0VarT0.U0(j);
            w0VarT0 = w0VarT0.G;
            kotlin.jvm.internal.m.c(w0VarT0);
        }
        return t0(w0VarA0, j);
    }

    @Override // q1.r
    public final long l() {
        return this.f30210c;
    }

    @Override // s1.o0
    public final boolean l0() {
        return this.N != null;
    }

    @Override // s1.o0
    public final androidx.compose.ui.node.a n0() {
        return this.E;
    }

    @Override // s1.o0
    public final q1.i0 o0() {
        q1.i0 i0Var = this.N;
        if (i0Var != null) {
            return i0Var;
        }
        throw new IllegalStateException("Asking for measurement result of unmeasured layout modifier");
    }

    @Override // s1.c1
    public final boolean p() {
        return (this.W == null || this.H || !this.E.C()) ? false : true;
    }

    @Override // s1.o0
    public final long p0() {
        return this.P;
    }

    @Override // s1.o0
    public final void r0() {
        c0(this.P, this.Q, this.J);
    }

    public final void s0(w0 w0Var, c1.b bVar, boolean z2) {
        if (w0Var == this) {
            return;
        }
        w0 w0Var2 = this.G;
        if (w0Var2 != null) {
            w0Var2.s0(w0Var, bVar, z2);
        }
        long j = this.P;
        int i4 = m2.i.f28111c;
        float f10 = (int) (j >> 32);
        bVar.f2932a -= f10;
        bVar.f2934c -= f10;
        float f11 = (int) (j & 4294967295L);
        bVar.f2933b -= f11;
        bVar.f2935d -= f11;
        a1 a1Var = this.W;
        if (a1Var != null) {
            a1Var.k(bVar, true);
            if (this.I && z2) {
                long j10 = this.f30210c;
                bVar.a(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, (int) (j10 >> 32), (int) (j10 & 4294967295L));
            }
        }
    }

    public final long t0(w0 w0Var, long j) {
        if (w0Var == this) {
            return j;
        }
        w0 w0Var2 = this.G;
        return (w0Var2 == null || kotlin.jvm.internal.m.a(w0Var, w0Var2)) ? B0(j) : B0(w0Var2.t0(w0Var, j));
    }

    public final long u0(long j) {
        return a2.a(Math.max(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, (c1.f.d(j) - a0()) / 2.0f), Math.max(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, (c1.f.b(j) - X()) / 2.0f));
    }

    public final float v0(long j, long j10) {
        if (a0() >= c1.f.d(j10) && X() >= c1.f.b(j10)) {
            return Float.POSITIVE_INFINITY;
        }
        long jU0 = u0(j10);
        float fD = c1.f.d(jU0);
        float fB = c1.f.b(jU0);
        float fD2 = c1.c.d(j);
        float fMax = Math.max(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, fD2 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? -fD2 : fD2 - a0());
        float fE = c1.c.e(j);
        long jA = d9.a.a(fMax, Math.max(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, fE < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? -fE : fE - X()));
        if ((fD > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || fB > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) && c1.c.d(jA) <= fD && c1.c.e(jA) <= fB) {
            return (c1.c.e(jA) * c1.c.e(jA)) + (c1.c.d(jA) * c1.c.d(jA));
        }
        return Float.POSITIVE_INFINITY;
    }

    public final void w0(d1.s sVar) {
        a1 a1Var = this.W;
        if (a1Var != null) {
            a1Var.c(sVar);
            return;
        }
        long j = this.P;
        int i4 = m2.i.f28111c;
        float f10 = (int) (j >> 32);
        float f11 = (int) (j & 4294967295L);
        sVar.o(f10, f11);
        y0(sVar);
        sVar.o(-f10, -f11);
    }

    public final void x0(d1.s sVar, d1.g gVar) {
        long j = this.f30210c;
        sVar.getClass();
        sVar.a(0.5f, 0.5f, ((int) (j >> 32)) - 0.5f, ((int) (j & 4294967295L)) - 0.5f, gVar);
    }

    @Override // q1.r
    public final c1.d y(q1.r rVar, boolean z2) {
        if (!E0().I) {
            throw new IllegalStateException("LayoutCoordinate operations are only valid when isAttached is true");
        }
        if (!rVar.i()) {
            throw new IllegalStateException(("LayoutCoordinates " + rVar + " is not attached!").toString());
        }
        w0 w0VarT0 = T0(rVar);
        w0VarT0.L0();
        w0 w0VarA0 = A0(w0VarT0);
        c1.b bVar = this.R;
        if (bVar == null) {
            bVar = new c1.b();
            bVar.f2932a = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            bVar.f2933b = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            bVar.f2934c = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            bVar.f2935d = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            this.R = bVar;
        }
        bVar.f2932a = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        bVar.f2933b = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        bVar.f2934c = (int) (rVar.l() >> 32);
        bVar.f2935d = (int) (rVar.l() & 4294967295L);
        while (w0VarT0 != w0VarA0) {
            w0VarT0.Q0(bVar, z2, false);
            if (bVar.b()) {
                return c1.d.f2941e;
            }
            w0VarT0 = w0VarT0.G;
            kotlin.jvm.internal.m.c(w0VarT0);
        }
        s0(w0VarA0, bVar, z2);
        return new c1.d(bVar.f2932a, bVar.f2933b, bVar.f2934c, bVar.f2935d);
    }

    public final void y0(d1.s sVar) {
        d1.s sVar2;
        x0.n nVarF0 = F0(4);
        if (nVarF0 == null) {
            O0(sVar);
            return;
        }
        androidx.compose.ui.node.a aVar = this.E;
        aVar.getClass();
        h0 sharedDrawScope = ((t1.s) f.B(aVar)).getSharedDrawScope();
        long jK = cf.e1.K(this.f30210c);
        sharedDrawScope.getClass();
        n0.f fVar = null;
        while (nVarF0 != null) {
            if (nVarF0 instanceof o) {
                sVar2 = sVar;
                sharedDrawScope.c(sVar2, jK, this, (o) nVarF0);
            } else {
                sVar2 = sVar;
                if ((nVarF0.f35303c & 4) != 0 && (nVarF0 instanceof n)) {
                    int i4 = 0;
                    for (x0.n nVar = ((n) nVarF0).K; nVar != null; nVar = nVar.f35306f) {
                        if ((nVar.f35303c & 4) != 0) {
                            i4++;
                            if (i4 == 1) {
                                nVarF0 = nVar;
                            } else {
                                if (fVar == null) {
                                    fVar = new n0.f(new x0.n[16]);
                                }
                                if (nVarF0 != null) {
                                    fVar.b(nVarF0);
                                    nVarF0 = null;
                                }
                                fVar.b(nVar);
                            }
                        }
                    }
                    if (i4 == 1) {
                    }
                }
                sVar = sVar2;
            }
            nVarF0 = f.f(fVar);
            sVar = sVar2;
        }
    }

    public abstract void z0();
}
