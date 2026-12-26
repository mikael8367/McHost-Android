package b0;

import af.x1;
import android.os.Bundle;
import bf.a3;
import cf.c1;
import cf.l3;
import com.google.common.util.concurrent.ListenableFuture;
import com.unity3d.services.UnityAdsConstants;
import d0.w1;
import d1.c0;
import d1.h0;
import d1.j0;
import d1.n0;
import d1.u;
import f0.z;
import f2.b0;
import g2.g;
import g2.h;
import g2.i;
import g2.k;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kj.e;
import kotlin.jvm.internal.d0;
import kotlin.jvm.internal.n;
import l0.h2;
import l0.j1;
import l0.m1;
import l0.w0;
import l0.x;
import l0.y;
import lf.o1;
import q1.v0;
import qg.p;
import r4.a0;
import r4.v;
import s.l;
import s1.d1;
import s1.g0;
import sg.f;
import t1.f1;
import ug.i1;
import ug.m;
import vf.r;
import xg.h1;
import y1.j;
import y1.q;
import y1.s;
import y1.t;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d extends n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1812b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(int i4, Object obj, Object obj2) {
        super(1);
        this.f1811a = i4;
        this.f1812b = obj;
    }

    /* JADX WARN: Type inference failed for: r0v56, types: [java.lang.Object, vf.d] */
    /* JADX WARN: Type inference failed for: r1v38, types: [q1.q0, s1.a] */
    /* JADX WARN: Type inference failed for: r2v21, types: [java.lang.Object, vf.d] */
    @Override // kg.c
    public final Object invoke(Object obj) {
        String strConcat;
        boolean z2 = true;
        switch (this.f1811a) {
            case 0:
                z1.a aVar = (z1.a) this.f1812b;
                p[] pVarArr = s.f36466a;
                t tVar = q.B;
                p pVar = s.f36466a[20];
                tVar.a((j) obj, aVar);
                return r.f34459a;
            case 1:
                ((f) this.f1812b).get(((Number) obj).intValue());
                return null;
            case 2:
                float[] fArr = ((c0) obj).f19294a;
                q1.r rVar = (q1.r) this.f1812b;
                v0.f(rVar).K(rVar, fArr);
                return r.f34459a;
            case 3:
                float fFloatValue = ((Number) obj).floatValue();
                w1 w1Var = (w1) this.f1812b;
                w0 w0Var = w1Var.f19234a;
                w0 w0Var2 = w1Var.f19234a;
                float fH = w0Var.h() + fFloatValue;
                w0 w0Var3 = w1Var.f19235b;
                if (fH > w0Var3.h()) {
                    fFloatValue = w0Var3.h() - w0Var2.h();
                } else if (fH < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    fFloatValue = -w0Var2.h();
                }
                w0Var2.i(w0Var2.h() + fFloatValue);
                return Float.valueOf(fFloatValue);
            case 4:
                j0 j0Var = (j0) obj;
                n0 n0Var = (n0) this.f1812b;
                j0Var.d(n0Var.J);
                j0Var.e(n0Var.K);
                j0Var.a(n0Var.L);
                j0Var.g(n0Var.M);
                float f10 = n0Var.N;
                if (j0Var.D != f10) {
                    j0Var.f19320a |= 2048;
                    j0Var.D = f10;
                }
                j0Var.k(n0Var.O);
                j0Var.h(n0Var.P);
                boolean z8 = n0Var.Q;
                if (j0Var.G != z8) {
                    j0Var.f19320a |= 16384;
                    j0Var.G = z8;
                }
                j0Var.c(n0Var.R);
                j0Var.i(n0Var.S);
                return r.f34459a;
            case 5:
                long j = ((c1.c) obj).f2940a;
                ((z) this.f1812b).invoke();
                return r.f34459a;
            case 6:
                b0 b0Var = (b0) obj;
                return ((f2.j) this.f1812b).a(new b0(null, b0Var.f21527b, b0Var.f21528c, b0Var.f21529d, b0Var.f21530e)).getValue();
            case 7:
                g2.j jVar = (g2.j) obj;
                String str = ((g2.j) this.f1812b) == jVar ? " > " : "   ";
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                if (jVar instanceof g2.a) {
                    StringBuilder sb3 = new StringBuilder("CommitTextCommand(text.length=");
                    g2.a aVar2 = (g2.a) jVar;
                    sb3.append(aVar2.f21820a.f79a.length());
                    sb3.append(", newCursorPosition=");
                    strConcat = com.google.android.recaptcha.internal.a.n(sb3, aVar2.f21821b, ')');
                } else if (jVar instanceof g2.s) {
                    StringBuilder sb4 = new StringBuilder("SetComposingTextCommand(text.length=");
                    g2.s sVar = (g2.s) jVar;
                    sb4.append(sVar.f21868a.f79a.length());
                    sb4.append(", newCursorPosition=");
                    strConcat = com.google.android.recaptcha.internal.a.n(sb4, sVar.f21869b, ')');
                } else if ((jVar instanceof g2.r) || (jVar instanceof h) || (jVar instanceof i) || (jVar instanceof g2.t)) {
                    strConcat = jVar.toString();
                } else if (jVar instanceof k) {
                    strConcat = "FinishComposingTextCommand()";
                } else if (jVar instanceof g) {
                    strConcat = "DeleteAllCommand()";
                } else {
                    String strC = d0.a(jVar.getClass()).c();
                    if (strC == null) {
                        strC = "{anonymous EditCommand}";
                    }
                    strConcat = "Unknown EditCommand: ".concat(strC);
                }
                sb2.append(strConcat);
                return sb2.toString();
            case 8:
                h1.d0 d0Var = (h1.d0) obj;
                h1.c cVar = (h1.c) this.f1812b;
                cVar.g(d0Var);
                kg.c cVar2 = cVar.f22922i;
                if (cVar2 != null) {
                    cVar2.invoke(d0Var);
                }
                return r.f34459a;
            case 9:
                ((h6.d) this.f1812b).G = true;
                return r.f34459a;
            case 10:
                y.f26475b.removeFrameCallback((x) this.f1812b);
                return r.f34459a;
            case 11:
                Throwable th2 = (Throwable) obj;
                CancellationException cancellationException = new CancellationException("Recomposer effect job completed");
                cancellationException.initCause(th2);
                m1 m1Var = (m1) this.f1812b;
                synchronized (m1Var.f26342b) {
                    try {
                        i1 i1Var = m1Var.f26343c;
                        if (i1Var != null) {
                            h1 h1Var = m1Var.f26357r;
                            j1 j1Var = j1.f26304b;
                            h1Var.getClass();
                            h1Var.k(null, j1Var);
                            h1 h1Var2 = m1.f26339v;
                            i1Var.cancel(cancellationException);
                            m1Var.f26354o = null;
                            i1Var.invokeOnCompletion(new x1(22, m1Var, th2));
                        } else {
                            m1Var.f26344d = cancellationException;
                            h1 h1Var3 = m1Var.f26357r;
                            j1 j1Var2 = j1.f26303a;
                            h1Var3.getClass();
                            h1Var3.k(null, j1Var2);
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                return r.f34459a;
            case 12:
                ((l0.t) this.f1812b).w(obj);
                return r.f34459a;
            case 13:
                n1.k kVar = (n1.k) obj;
                kotlin.jvm.internal.c0 c0Var = (kotlin.jvm.internal.c0) this.f1812b;
                Object obj2 = c0Var.f26126a;
                if (obj2 == null && kVar.J) {
                    c0Var.f26126a = kVar;
                } else if (obj2 != null) {
                    kVar.getClass();
                }
                return Boolean.TRUE;
            case 14:
                Throwable th4 = (Throwable) obj;
                n1.z zVar = (n1.z) this.f1812b;
                m mVar = zVar.f28358c;
                if (mVar != null) {
                    mVar.h(th4);
                }
                zVar.f28358c = null;
                return r.f34459a;
            case 15:
                ((androidx.compose.ui.node.a) this.f1812b).T((m2.b) obj);
                return r.f34459a;
            case 16:
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                q1.w0 w0Var4 = (q1.w0) entry.getValue();
                q1.d0 d0Var2 = (q1.d0) this.f1812b;
                int i4 = d0Var2.I.i(key);
                if (i4 < 0 || i4 >= d0Var2.f30175e) {
                    w0Var4.a();
                } else {
                    z2 = false;
                }
                return Boolean.valueOf(z2);
            case 17:
                ((ListenableFuture) this.f1812b).cancel(false);
                return r.f34459a;
            case 18:
                String key2 = (String) obj;
                kotlin.jvm.internal.m.f(key2, "key");
                r4.t tVar2 = (r4.t) this.f1812b;
                ArrayList arrayList = tVar2.f31373b;
                Collection collectionValues = ((Map) tVar2.f31377f.getValue()).values();
                ArrayList arrayList2 = new ArrayList();
                Iterator it = collectionValues.iterator();
                while (it.hasNext()) {
                    wf.r.Y(((r4.q) it.next()).f31365b, arrayList2);
                }
                return Boolean.valueOf(!wf.m.A0((List) tVar2.f31380i.getValue(), wf.m.A0(arrayList2, arrayList)).contains(key2));
            case 19:
                r4.k backStackEntry = (r4.k) obj;
                r4.j0 j0Var2 = (r4.j0) this.f1812b;
                kotlin.jvm.internal.m.f(backStackEntry, "backStackEntry");
                v vVar = backStackEntry.f31339b;
                if (vVar == null) {
                    vVar = null;
                }
                if (vVar == null) {
                    return null;
                }
                backStackEntry.a();
                v vVarC = j0Var2.c(vVar);
                if (vVarC == null) {
                    return null;
                }
                if (vVarC.equals(vVar)) {
                    return backStackEntry;
                }
                r4.m mVarB = j0Var2.b();
                Bundle bundleD = vVarC.d(backStackEntry.a());
                a0 a0Var = mVarB.f31357h;
                return e.k(a0Var.f31272a, vVarC, bundleD, a0Var.g(), a0Var.f31286p);
            case 20:
                h2 h2Var = (h2) ((l) this.f1812b).f31732d.get(obj);
                return new m2.k(h2Var != null ? ((m2.k) h2Var.getValue()).f28117a : 0L);
            case 21:
                t.m mVar2 = (t.m) obj;
                return new u(u.b(h0.b(l3.m(mVar2.f32419b, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f), l3.m(mVar2.f32420c, -0.5f, 0.5f), l3.m(mVar2.f32421d, -0.5f, 0.5f), l3.m(mVar2.f32418a, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f), e1.d.f20459t), (e1.c) this.f1812b));
            case 22:
                return new m2.i(c1.a(((Number) ((o1) this.f1812b).invoke(Integer.valueOf((int) (((m2.k) obj).f28117a >> 32)))).intValue(), 0));
            case 23:
                return new m2.i(c1.a(((Number) ((o1) this.f1812b).invoke(Integer.valueOf((int) (((m2.k) obj).f28117a >> 32)))).intValue(), 0));
            case 24:
                s1.a aVar3 = (s1.a) obj;
                g0 g0Var = (g0) this.f1812b;
                if (aVar3.M()) {
                    if (aVar3.a().f31820b) {
                        aVar3.L();
                    }
                    for (Map.Entry entry2 : aVar3.a().f31827i.entrySet()) {
                        g0.a(g0Var, (q1.n) entry2.getKey(), ((Number) entry2.getValue()).intValue(), aVar3.g());
                    }
                    s1.w0 w0Var5 = aVar3.g().G;
                    kotlin.jvm.internal.m.c(w0Var5);
                    while (!w0Var5.equals(g0Var.f31819a.g())) {
                        for (q1.n nVar : g0Var.b(w0Var5).keySet()) {
                            g0.a(g0Var, nVar, g0Var.c(w0Var5, nVar), w0Var5);
                        }
                        w0Var5 = w0Var5.G;
                        kotlin.jvm.internal.m.c(w0Var5);
                    }
                }
                return r.f34459a;
            case 25:
                ((n0.f) this.f1812b).b((x0.m) obj);
                return Boolean.TRUE;
            case 26:
                d1.s sVar2 = (d1.s) obj;
                s1.w0 w0Var6 = (s1.w0) this.f1812b;
                androidx.compose.ui.node.a aVar4 = w0Var6.E;
                if (aVar4.D()) {
                    d1 snapshotObserver = ((t1.s) s1.f.B(aVar4)).getSnapshotObserver();
                    j0 j0Var3 = s1.w0.X;
                    snapshotObserver.a(w0Var6, s1.e.f31807c, new a0.g(18, w0Var6, sVar2));
                    w0Var6.V = false;
                } else {
                    w0Var6.V = true;
                }
                return r.f34459a;
            case 27:
                t.g gVar = (t.g) obj;
                kg.e eVar = (kg.e) this.f1812b;
                Object value = gVar.f32378e.getValue();
                t.c1 c1Var = t.d1.f32361a;
                eVar.invoke(value, Float.valueOf(((t.j) gVar.f32379f).f32396a));
                return r.f34459a;
            case 28:
                return new a3((f1) this.f1812b, 9);
            default:
                r rVar2 = r.f34459a;
                if (t1.j1.f32593b.compareAndSet(false, true)) {
                    ((wg.h) this.f1812b).f(rVar2);
                }
                return rVar2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(Object obj, int i4) {
        super(1);
        this.f1811a = i4;
        this.f1812b = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(kg.e eVar) {
        super(1);
        this.f1811a = 27;
        t.c1 c1Var = t.d1.f32361a;
        this.f1812b = eVar;
    }
}
