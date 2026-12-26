package lf;

import android.content.Context;
import android.view.Choreographer;
import android.view.MotionEvent;
import com.google.common.util.concurrent.ListenableFuture;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class p3 extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f27328b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f27329c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p3(int i4, Object obj, Object obj2) {
        super(1);
        this.f27327a = i4;
        this.f27329c = obj;
        this.f27328b = obj2;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        t.w wVar;
        androidx.lifecycle.p lifecycle;
        int i4 = 7;
        int i10 = 1;
        switch (this.f27327a) {
            case 0:
                return ((kf.e0) this.f27329c).invoke(((List) this.f27328b).get(((Number) obj).intValue()));
            case 1:
                return ((kf.e0) this.f27329c).invoke(((List) this.f27328b).get(((Number) obj).intValue()));
            case 2:
                return ((kf.e0) this.f27329c).invoke(((List) this.f27328b).get(((Number) obj).intValue()));
            case 3:
                return ((e4) this.f27329c).invoke(((List) this.f27328b).get(((Number) obj).intValue()));
            case 4:
                return ((e4) this.f27329c).invoke(((List) this.f27328b).get(((Number) obj).intValue()));
            case 5:
                return ((e4) this.f27329c).invoke(((List) this.f27328b).get(((Number) obj).intValue()));
            case 6:
                return ((e4) this.f27329c).invoke(((ArrayList) this.f27328b).get(((Number) obj).intValue()));
            case 7:
                return ((e4) this.f27329c).invoke(((List) this.f27328b).get(((Number) obj).intValue()));
            case 8:
                MotionEvent motionEvent = (MotionEvent) obj;
                n1.u uVar = (n1.u) this.f27328b;
                if (motionEvent.getActionMasked() == 0) {
                    com.google.android.gms.common.api.internal.j0 j0Var = (com.google.android.gms.common.api.internal.j0) this.f27329c;
                    n1.v vVar = uVar.f28344a;
                    if (vVar == null) {
                        kotlin.jvm.internal.m.l("onTouchEvent");
                        throw null;
                    }
                    j0Var.f6013b = ((Boolean) vVar.invoke(motionEvent)).booleanValue() ? 2 : 3;
                } else {
                    n1.v vVar2 = uVar.f28344a;
                    if (vVar2 == null) {
                        kotlin.jvm.internal.m.l("onTouchEvent");
                        throw null;
                    }
                    vVar2.invoke(motionEvent);
                }
                return vf.r.f34459a;
            case 9:
                ((androidx.compose.ui.node.a) this.f27329c).W(((x0.o) obj).j((x0.o) this.f27328b));
                return vf.r.f34459a;
            case 10:
                q2.u uVar2 = (q2.u) this.f27329c;
                uVar2.setPositionProvider((q2.x) this.f27328b);
                uVar2.m();
                return new q2.g();
            case 11:
                r4.e0 navOptions = (r4.e0) obj;
                r4.a0 a0Var = (r4.a0) this.f27328b;
                kotlin.jvm.internal.m.f(navOptions, "$this$navOptions");
                r4.c0 c0Var = navOptions.f31318a;
                c0Var.f31306c = 0;
                c0Var.f31307d = 0;
                r4.v vVar3 = (r4.v) this.f27329c;
                if (vVar3 instanceof r4.x) {
                    int i11 = r4.v.D;
                    for (r4.v vVar4 : r4.g.c(vVar3)) {
                        r4.v vVarF = a0Var.f();
                        if (kotlin.jvm.internal.m.a(vVar4, vVarF != null ? vVarF.f31389b : null)) {
                        }
                    }
                    int i12 = r4.x.I;
                    r4.x xVar = a0Var.f31274c;
                    if (xVar == null) {
                        throw new IllegalStateException("You must call setGraph() before calling getGraph()");
                    }
                    navOptions.f31321d = r4.g.a(xVar).f31393f;
                    navOptions.f31323f = true;
                }
                return vf.r.f34459a;
            case 12:
                q1.q0 q0Var = (q1.q0) this.f27329c;
                float fH = ((s.t) this.f27328b).f31762c.h();
                ((q1.p0) obj).getClass();
                q1.p0.c(q0Var, 0, 0, fH);
                return vf.r.f34459a;
            case 13:
                t.u0 u0Var = (t.u0) obj;
                LinkedHashMap linkedHashMap = ((s.l) this.f27329c).f31732d;
                l0.h2 h2Var = (l0.h2) linkedHashMap.get(u0Var.a());
                long j = h2Var != null ? ((m2.k) h2Var.getValue()).f28117a : 0L;
                l0.h2 h2Var2 = (l0.h2) linkedHashMap.get(u0Var.c());
                long j10 = h2Var2 != null ? ((m2.k) h2Var2.getValue()).f28117a : 0L;
                s.k0 k0Var = (s.k0) ((s.k) this.f27328b).f31726b.getValue();
                return (k0Var == null || (wVar = (t.w) k0Var.f31728a.invoke(new m2.k(j), new m2.k(j10))) == null) ? t.c.o(7, null) : wVar;
            case 14:
                r4.a0 a0Var2 = (r4.a0) this.f27329c;
                androidx.lifecycle.v owner = (androidx.lifecycle.v) this.f27328b;
                a0Var2.getClass();
                kotlin.jvm.internal.m.f(owner, "owner");
                f5.c cVar = a0Var2.f31289s;
                if (!owner.equals(a0Var2.f31285o)) {
                    androidx.lifecycle.v vVar5 = a0Var2.f31285o;
                    if (vVar5 != null && (lifecycle = vVar5.getLifecycle()) != null) {
                        lifecycle.c(cVar);
                    }
                    a0Var2.f31285o = owner;
                    owner.getLifecycle().a(cVar);
                }
                return new s4.o();
            case 15:
                return new d0.q1(5, (l0.h2) this.f27329c, (s4.i) this.f27328b);
            case 16:
                Throwable th2 = (Throwable) obj;
                if (th2 instanceof s5.s) {
                    ((r5.u) this.f27329c).stop(((s5.s) th2).f32043a);
                }
                ((ListenableFuture) this.f27328b).cancel(false);
                return vf.r.f34459a;
            case 17:
                t.d0 d0Var = (t.d0) this.f27329c;
                t.b0 b0Var = (t.b0) this.f27328b;
                d0Var.f32357a.b(b0Var);
                d0Var.f32358b.setValue(Boolean.TRUE);
                return new d0.q1(6, d0Var, b0Var);
            case 18:
                t.y0 y0Var = (t.y0) this.f27329c;
                t.y0 y0Var2 = (t.y0) this.f27328b;
                y0Var.f32487i.add(y0Var2);
                return new d0.q1(i4, y0Var, y0Var2);
            case 19:
                return new d0.q1(8, (t.y0) this.f27329c, (t.t0) this.f27328b);
            case 20:
                t.y0 y0Var3 = (t.y0) this.f27329c;
                t.w0 w0Var = (t.w0) this.f27328b;
                y0Var3.f32486h.add(w0Var);
                return new d0.q1(9, y0Var3, w0Var);
            case 21:
                Context context = (Context) this.f27329c;
                Context applicationContext = context.getApplicationContext();
                t1.m0 m0Var = (t1.m0) this.f27328b;
                applicationContext.registerComponentCallbacks(m0Var);
                return new d0.q1(10, context, m0Var);
            case 22:
                t1.q0 q0Var2 = (t1.q0) this.f27329c;
                l0.x xVar2 = (l0.x) this.f27328b;
                synchronized (q0Var2.f32641d) {
                    q0Var2.f32643f.remove(xVar2);
                }
                return vf.r.f34459a;
            case 23:
                ((Choreographer) ((l0.c1) this.f27329c).f26242b).removeFrameCallback((l0.x) this.f27328b);
                return vf.r.f34459a;
            case 24:
                t1.m mVar = (t1.m) obj;
                kg.e eVar = (kg.e) this.f27328b;
                t1.u2 u2Var = (t1.u2) this.f27329c;
                if (!u2Var.f32720c) {
                    androidx.lifecycle.p lifecycle2 = mVar.f32606a.getLifecycle();
                    u2Var.f32722e = eVar;
                    if (u2Var.f32721d == null) {
                        u2Var.f32721d = lifecycle2;
                        lifecycle2.a(u2Var);
                    } else if (lifecycle2.b().compareTo(androidx.lifecycle.o.f1480c) >= 0) {
                        u2Var.f32719b.j(new t0.a(-2000640158, new t1.t2(u2Var, eVar, i10), true));
                    }
                }
                return vf.r.f34459a;
            case 25:
                s1.h0 h0Var = (s1.h0) obj;
                h0Var.a();
                f1.d.m0(h0Var, ((d1.d0) this.f27329c).f19298e, (d1.q) this.f27328b, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, 60);
                return vf.r.f34459a;
            case 26:
                s1.h0 h0Var2 = (s1.h0) obj;
                h0Var2.a();
                f1.d.m0(h0Var2, (d1.i) this.f27329c, (d1.q) this.f27328b, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, 60);
                return vf.r.f34459a;
            case 27:
                Throwable th3 = (Throwable) obj;
                r2.h hVar = (r2.h) this.f27329c;
                if (th3 == null) {
                    hVar.a(((ug.i0) this.f27328b).v());
                } else if (th3 instanceof CancellationException) {
                    hVar.f31262d = true;
                    r2.k kVar = hVar.f31260b;
                    if (kVar != null && kVar.f31264b.cancel(true)) {
                        hVar.f31259a = null;
                        hVar.f31260b = null;
                        hVar.f31261c = null;
                    }
                } else {
                    hVar.b(th3);
                }
                return vf.r.f34459a;
            case 28:
                ((n1.g) this.f27329c).f28304a.l((v.k) this.f27328b);
                return vf.r.f34459a;
            default:
                long jH = ((c1.c) obj).f2940a;
                v.o1 o1Var = (v.o1) this.f27329c;
                v.y0 y0Var4 = (v.y0) this.f27328b;
                if (o1Var.f33789d) {
                    jH = c1.c.h(-1.0f, jH);
                }
                long jA = o1Var.a(y0Var4, jH, 2);
                if (o1Var.f33789d) {
                    jA = c1.c.h(-1.0f, jA);
                }
                return new c1.c(jA);
        }
    }
}
