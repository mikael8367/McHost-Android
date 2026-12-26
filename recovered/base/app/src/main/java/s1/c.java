package s1;

import android.os.SystemClock;
import android.view.MotionEvent;
import cf.rc;
import com.google.android.gms.internal.ads.c10;
import com.unity3d.services.UnityAdsConstants;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c extends x0.n implements y, o, h1, f1, r1.e, r1.g, e1, x, p, b1.c, b1.j, b1.l, c1, a1.a {
    public x0.m J;
    public r1.a K;
    public HashSet L;

    public final void A0() {
        if (!this.I) {
            throw new IllegalStateException("unInitializeModifier called on unattached node");
        }
        x0.m mVar = this.J;
        if ((this.f35303c & 32) != 0) {
            if (mVar instanceof r1.f) {
                r1.d modifierLocalManager = ((t1.s) f.C(this)).getModifierLocalManager();
                r1.h key = ((r1.f) mVar).getKey();
                modifierLocalManager.f31230d.b(f.A(this));
                modifierLocalManager.f31231e.b(key);
                modifierLocalManager.a();
            }
            if (mVar instanceof r1.c) {
                ((r1.c) mVar).l(f.f31813a);
            }
        }
        if ((this.f35303c & 8) != 0) {
            ((t1.s) f.C(this)).u();
        }
    }

    public final void B0() {
        if (this.I) {
            this.L.clear();
            ((t1.s) f.C(this)).getSnapshotObserver().a(this, e.f31806b, new b(this, 1));
        }
    }

    @Override // s1.p
    public final void D(w0 w0Var) {
        x0.m mVar = this.J;
        kotlin.jvm.internal.m.d(mVar, "null cannot be cast to non-null type androidx.compose.ui.layout.OnGloballyPositionedModifier");
        z.b bVar = (z.b) mVar;
        if (bVar.f36805a) {
            return;
        }
        bVar.f36805a = true;
        ag.j jVar = bVar.f36806b;
        if (jVar != null) {
            jVar.resumeWith(vf.r.f34459a);
        }
        bVar.f36806b = null;
    }

    @Override // s1.f1
    public final void F() {
        x0.m mVar = this.J;
        kotlin.jvm.internal.m.d(mVar, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        com.google.android.gms.common.api.internal.j0 j0Var = ((n1.u) mVar).f28347d;
        n1.u uVar = (n1.u) j0Var.f6015d;
        if (j0Var.f6013b == 2) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            n1.t tVar = new n1.t(uVar, 1);
            MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0);
            motionEventObtain.setSource(0);
            tVar.invoke(motionEventObtain);
            motionEventObtain.recycle();
            j0Var.f6013b = 1;
            uVar.f28346c = false;
        }
    }

    @Override // s1.o
    public final void L() {
        f.t(this);
    }

    @Override // s1.f1
    public final void M() {
        x0.m mVar = this.J;
        kotlin.jvm.internal.m.d(mVar, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
    }

    @Override // r1.e
    public final rc R() {
        r1.a aVar = this.K;
        return aVar != null ? aVar : r1.b.f31226e;
    }

    @Override // b1.j
    public final void T(b1.g gVar) {
        throw new IllegalStateException("applyFocusProperties called on wrong node");
    }

    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Object, java.util.List] */
    @Override // s1.f1
    public final void X(n1.h hVar, n1.i iVar, long j) {
        boolean z2;
        x0.m mVar = this.J;
        kotlin.jvm.internal.m.d(mVar, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        com.google.android.gms.common.api.internal.j0 j0Var = ((n1.u) mVar).f28347d;
        java.util.List r11 = (java.util.List) hVar.f28305a;
        n1.u uVar = (n1.u) j0Var.f6015d;
        if (uVar.f28346c) {
            z2 = true;
            break;
        }
        int size = r11.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                z2 = false;
                break;
            }
            n1.q qVar = (n1.q) r11.get(i4);
            if (n1.o.a(qVar) || n1.o.c(qVar)) {
                z2 = true;
                break;
            }
            i4++;
        }
        int i10 = j0Var.f6013b;
        n1.i iVar2 = n1.i.f28311c;
        if (i10 != 3) {
            if (iVar == n1.i.f28309a && z2) {
                j0Var.g(hVar);
            }
            if (iVar == iVar2 && !z2) {
                j0Var.g(hVar);
            }
        }
        if (iVar == iVar2) {
            int size2 = r11.size();
            for (int i11 = 0; i11 < size2; i11++) {
                if (!n1.o.c((n1.q) r11.get(i11))) {
                    return;
                }
            }
            j0Var.f6013b = 1;
            uVar.f28346c = false;
        }
    }

    @Override // s1.y
    public final int a(o0 o0Var, q1.g0 g0Var, int i4) {
        x0.m mVar = this.J;
        kotlin.jvm.internal.m.d(mVar, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((q1.t) mVar).a(o0Var, g0Var, i4);
    }

    @Override // a1.a
    public final m2.b b() {
        return f.A(this).N;
    }

    @Override // s1.y
    public final int c(o0 o0Var, q1.g0 g0Var, int i4) {
        x0.m mVar = this.J;
        kotlin.jvm.internal.m.d(mVar, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((q1.t) mVar).c(o0Var, g0Var, i4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2, types: [kg.a, kotlin.jvm.internal.n] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11, types: [x0.n] */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [x0.n] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [n0.f] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [n0.f] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v6 */
    @Override // r1.e, r1.g
    public final Object d(r1.h hVar) {
        c10 c10Var;
        this.L.add(hVar);
        x0.n nVar = this.f35301a;
        if (!nVar.I) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        x0.n nVar2 = nVar.f35305e;
        androidx.compose.ui.node.a aVarA = f.A(this);
        while (aVarA != null) {
            if ((((x0.n) aVarA.S.f6750f).f35304d & 32) != 0) {
                while (nVar2 != null) {
                    if ((nVar2.f35303c & 32) != 0) {
                        x0.n F = nVar2;
                        n0.f fVar = null;
                        while (F != null) {
                            if (F instanceof r1.e) {
                                r1.e eVar = (r1.e) F;
                                if (eVar.R().f(hVar)) {
                                    return eVar.R().l(hVar);
                                }
                            } else if ((F.f35303c & 32) != 0 && (F instanceof n)) {
                                x0.n nVar3 = ((n) F).K;
                                int i4 = 0;
                                F = F;
                                fVar = fVar;
                                while (nVar3 != null) {
                                    if ((nVar3.f35303c & 32) != 0) {
                                        i4++;
                                        fVar = fVar;
                                        if (i4 == 1) {
                                            F = nVar3;
                                        } else {
                                            if (fVar == null) {
                                                fVar = new n0.f(new x0.n[16]);
                                            }
                                            if (F != null) {
                                                fVar.b(F);
                                                F = null;
                                            }
                                            fVar.b(nVar3);
                                        }
                                    }
                                    nVar3 = nVar3.f35306f;
                                    F = F;
                                    fVar = fVar;
                                }
                                if (i4 == 1) {
                                }
                            }
                            F = f.f(fVar);
                        }
                    }
                    nVar2 = nVar2.f35305e;
                }
            }
            aVarA = aVarA.r();
            nVar2 = (aVarA == null || (c10Var = aVarA.S) == null) ? null : (i1) c10Var.f6749e;
        }
        return hVar.f31233a.invoke();
    }

    @Override // s1.y
    public final q1.i0 e(q1.j0 j0Var, q1.g0 g0Var, long j) {
        x0.m mVar = this.J;
        kotlin.jvm.internal.m.d(mVar, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((q1.t) mVar).e(j0Var, g0Var, j);
    }

    @Override // a1.a
    public final long f() {
        return cf.e1.K(f.z(this, 128).f30210c);
    }

    @Override // s1.f1
    public final boolean f0() {
        x0.m mVar = this.J;
        kotlin.jvm.internal.m.d(mVar, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        ((n1.u) mVar).f28347d.getClass();
        return true;
    }

    @Override // s1.y
    public final int g(o0 o0Var, q1.g0 g0Var, int i4) {
        x0.m mVar = this.J;
        kotlin.jvm.internal.m.d(mVar, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((q1.t) mVar).g(o0Var, g0Var, i4);
    }

    @Override // s1.h1
    public final void g0(y1.j jVar) {
        x0.m mVar = this.J;
        kotlin.jvm.internal.m.d(mVar, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsModifier");
        y1.j jVarK = ((y1.k) mVar).k();
        kotlin.jvm.internal.m.d(jVar, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsConfiguration");
        LinkedHashMap linkedHashMap = jVar.f36422a;
        if (jVarK.f36423b) {
            jVar.f36423b = true;
        }
        if (jVarK.f36424c) {
            jVar.f36424c = true;
        }
        for (Map.Entry entry : jVarK.f36422a.entrySet()) {
            y1.t tVar = (y1.t) entry.getKey();
            Object value = entry.getValue();
            if (!linkedHashMap.containsKey(tVar)) {
                linkedHashMap.put(tVar, value);
            } else if (value instanceof y1.a) {
                Object obj = linkedHashMap.get(tVar);
                kotlin.jvm.internal.m.d(obj, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
                y1.a aVar = (y1.a) obj;
                String str = aVar.f36387a;
                if (str == null) {
                    str = ((y1.a) value).f36387a;
                }
                vf.a aVar2 = aVar.f36388b;
                if (aVar2 == null) {
                    aVar2 = ((y1.a) value).f36388b;
                }
                linkedHashMap.put(tVar, new y1.a(str, aVar2));
            }
        }
    }

    @Override // a1.a
    public final m2.l getLayoutDirection() {
        return f.A(this).O;
    }

    @Override // s1.y
    public final int h(o0 o0Var, q1.g0 g0Var, int i4) {
        x0.m mVar = this.J;
        kotlin.jvm.internal.m.d(mVar, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((q1.t) mVar).h(o0Var, g0Var, i4);
    }

    @Override // s1.o
    public final void i(h0 h0Var) {
        x0.m mVar = this.J;
        kotlin.jvm.internal.m.d(mVar, "null cannot be cast to non-null type androidx.compose.ui.draw.DrawModifier");
        ((a1.e) mVar).i(h0Var);
    }

    @Override // s1.x
    public final void m(long j) {
        x0.m mVar = this.J;
        if (mVar instanceof q1.n0) {
            q1.n0 n0Var = (q1.n0) mVar;
            if (m2.k.a(n0Var.f30201d, j)) {
                return;
            }
            n0Var.f30200c.invoke(new m2.k(j));
            n0Var.f30201d = j;
        }
    }

    @Override // s1.e1
    public final Object n0(Object obj) {
        x0.m mVar = this.J;
        kotlin.jvm.internal.m.d(mVar, "null cannot be cast to non-null type androidx.compose.ui.layout.ParentDataModifier");
        return (s.j) mVar;
    }

    @Override // s1.c1
    public final boolean p() {
        return this.I;
    }

    @Override // x0.n
    public final void s0() {
        z0(true);
    }

    @Override // x0.n
    public final void t0() {
        A0();
    }

    public final String toString() {
        return this.J.toString();
    }

    @Override // b1.c
    public final void y(b1.n nVar) {
        throw new IllegalStateException("onFocusEvent called on wrong node");
    }

    public final void z0(boolean z2) {
        if (!this.I) {
            throw new IllegalStateException("initializeModifier called on unattached node");
        }
        x0.m mVar = this.J;
        if ((this.f35303c & 32) != 0) {
            if (mVar instanceof r1.c) {
                b bVar = new b(this, 0);
                n0.f fVar = ((t1.s) f.C(this)).J0;
                if (!fVar.g(bVar)) {
                    fVar.b(bVar);
                }
            }
            if (mVar instanceof r1.f) {
                r1.f fVar2 = (r1.f) mVar;
                r1.a aVar = this.K;
                if (aVar == null || !aVar.f(fVar2.getKey())) {
                    r1.a aVar2 = new r1.a();
                    aVar2.f31225e = fVar2;
                    this.K = aVar2;
                    if (f.d(this)) {
                        r1.d modifierLocalManager = ((t1.s) f.C(this)).getModifierLocalManager();
                        r1.h key = fVar2.getKey();
                        modifierLocalManager.f31228b.b(this);
                        modifierLocalManager.f31229c.b(key);
                        modifierLocalManager.a();
                    }
                } else {
                    aVar.f31225e = fVar2;
                    r1.d modifierLocalManager2 = ((t1.s) f.C(this)).getModifierLocalManager();
                    r1.h key2 = fVar2.getKey();
                    modifierLocalManager2.f31228b.b(this);
                    modifierLocalManager2.f31229c.b(key2);
                    modifierLocalManager2.a();
                }
            }
        }
        if ((this.f35303c & 4) != 0 && !z2) {
            f.z(this, 2).J0();
        }
        if ((this.f35303c & 2) != 0) {
            if (f.d(this)) {
                w0 w0Var = this.D;
                kotlin.jvm.internal.m.c(w0Var);
                ((a0) w0Var).f31792c0 = this;
                a1 a1Var = w0Var.W;
                if (a1Var != null) {
                    a1Var.invalidate();
                }
            }
            if (!z2) {
                f.z(this, 2).J0();
                f.A(this).z();
            }
        }
        if (mVar instanceof y.t) {
            ((y.t) mVar).f36346a.f36365n = f.A(this);
        }
        if ((this.f35303c & 128) != 0 && (mVar instanceof q1.n0) && f.d(this)) {
            f.A(this).z();
        }
        if ((this.f35303c & 256) != 0 && (mVar instanceof z.b) && f.d(this)) {
            f.A(this).z();
        }
        int i4 = this.f35303c;
        if ((i4 & 16) != 0 && (mVar instanceof n1.u)) {
            ((n1.u) mVar).f28347d.f6014c = this.D;
        }
        if ((i4 & 8) != 0) {
            ((t1.s) f.C(this)).u();
        }
    }

    @Override // s1.x
    public final void a0(q1.r rVar) {
    }
}
