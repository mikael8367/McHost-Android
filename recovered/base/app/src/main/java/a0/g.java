package a0;

import a2.a0;
import a2.y;
import android.content.Context;
import android.content.SharedPreferences;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.room.z0;
import androidx.work.impl.WorkDatabase;
import cf.c1;
import cf.e1;
import cf.l3;
import cf.th;
import com.google.android.gms.internal.ads.b70;
import com.google.android.gms.internal.ads.c10;
import com.unity3d.services.UnityAdsConstants;
import d0.a2;
import d0.r0;
import d0.z1;
import d1.j0;
import ea.z;
import f0.k1;
import f0.m1;
import f0.s;
import f0.w0;
import f0.x0;
import f0.y0;
import g2.u;
import g2.v;
import g2.w;
import j0.b2;
import j0.f5;
import j0.g5;
import j0.q;
import j0.s5;
import j0.v5;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.UUID;
import kotlin.jvm.internal.c0;
import kotlin.jvm.internal.f0;
import l0.i1;
import l0.t;
import l0.t0;
import q1.o0;
import q1.p0;
import q1.r;
import s1.h1;
import s1.k0;
import s1.m0;
import s5.p;
import t1.d1;
import t1.y1;
import u.d0;
import ug.e0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g extends kotlin.jvm.internal.n implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f15b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f16c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(int i4, Object obj, Object obj2) {
        super(0);
        this.f14a = i4;
        this.f15b = obj;
        this.f16c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v124, types: [kg.a, kotlin.jvm.internal.n] */
    /* JADX WARN: Type inference failed for: r0v127, types: [kg.a, kotlin.jvm.internal.n] */
    /* JADX WARN: Type inference failed for: r2v60 */
    /* JADX WARN: Type inference failed for: r2v61, types: [x0.n] */
    /* JADX WARN: Type inference failed for: r2v63 */
    /* JADX WARN: Type inference failed for: r2v64, types: [x0.n] */
    /* JADX WARN: Type inference failed for: r2v65, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v66 */
    /* JADX WARN: Type inference failed for: r2v67 */
    /* JADX WARN: Type inference failed for: r2v68 */
    /* JADX WARN: Type inference failed for: r2v69 */
    /* JADX WARN: Type inference failed for: r2v83 */
    /* JADX WARN: Type inference failed for: r2v84 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17, types: [n0.f] */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20, types: [n0.f] */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r5v33, types: [kg.a, kotlin.jvm.internal.n] */
    /* JADX WARN: Type inference failed for: r7v11, types: [kg.a, kotlin.jvm.internal.n] */
    @Override // kg.a
    public final Object invoke() {
        long jR;
        long jA;
        long j;
        a2 a2VarD;
        z1 z1Var;
        a2.g gVar;
        t tVar;
        int iB;
        p0 placementScope;
        y1.n nVar;
        androidx.compose.ui.node.a aVar;
        int i4 = 3;
        boolean z2 = false;
        int i10 = 1;
        int i11 = 0;
        switch (this.f14a) {
            case 0:
                c1.d dVar = (c1.d) this.f15b;
                if (dVar != null) {
                    return dVar;
                }
                r rVar = ((h) this.f16c).K;
                if (rVar == null || !rVar.i()) {
                    rVar = null;
                }
                if (rVar != null) {
                    return z.b(c1.c.f2936b, e1.K(rVar.l()));
                }
                return null;
            case 1:
                ((a1.b) this.f15b).L.invoke((a1.c) this.f16c);
                return vf.r.f34459a;
            case 2:
                ((c0) this.f15b).f26126a = ((b1.o) this.f16c).z0();
                return vf.r.f34459a;
            case 3:
                p pVar = (p) this.f15b;
                WorkDatabase workDatabase = pVar.f32026c;
                kotlin.jvm.internal.m.e(workDatabase, "workManagerImpl.workDatabase");
                workDatabase.runInTransaction(new z0(i10, pVar, (UUID) this.f16c));
                s5.g.b(pVar.f32025b, pVar.f32026c, pVar.f32028e);
                return vf.r.f34459a;
            case 4:
                String name = (String) this.f15b;
                p pVar2 = (p) this.f16c;
                kotlin.jvm.internal.m.f(name, "name");
                WorkDatabase workDatabase2 = pVar2.f32026c;
                kotlin.jvm.internal.m.e(workDatabase2, "workManagerImpl.workDatabase");
                workDatabase2.runInTransaction(new b4.l(i10, workDatabase2, name, pVar2));
                s5.g.b(pVar2.f32025b, workDatabase2, pVar2.f32028e);
                return vf.r.f34459a;
            case 5:
                return ((b6.j) this.f15b).invoke((WorkDatabase) this.f16c);
            case 6:
                u uVar = (u) this.f15b;
                long j10 = uVar.f21873b;
                t0 t0Var = (t0) this.f16c;
                if (!a0.a(j10, ((u) t0Var.getValue()).f21873b) || !kotlin.jvm.internal.m.a(uVar.f21874c, ((u) t0Var.getValue()).f21874c)) {
                    t0Var.setValue(uVar);
                }
                return vf.r.f34459a;
            case 7:
                z1 z1Var2 = (z1) this.f15b;
                b1.k kVar = (b1.k) this.f16c;
                if (z1Var2.b()) {
                    t1.a2 a2Var = z1Var2.f19270c;
                    if (a2Var != null) {
                        v vVar = ((d1) a2Var).f32551a;
                        if (((g2.a0) vVar.f21876b.get()) != null) {
                            vVar.f21875a.a(w.f21879c);
                        }
                    }
                } else {
                    kVar.a();
                }
                return Boolean.TRUE;
            case 8:
                w0 w0Var = (w0) this.f15b;
                long j11 = ((m2.k) ((t0) this.f16c).getValue()).f28117a;
                s sVarF = w0Var.f();
                if (sVarF == null) {
                    jR = c1.c.f2938d;
                } else {
                    r0 r0VarD = w0Var.d();
                    int i12 = r0VarD == null ? -1 : x0.f21490a[r0VarD.ordinal()];
                    if (i12 == -1) {
                        jR = c1.c.f2938d;
                    } else if (i12 == 1) {
                        jR = y0.r(w0Var, j11, sVarF.f21439a);
                    } else {
                        if (i12 != 2) {
                            if (i12 != 3) {
                                throw new bb.m(false);
                            }
                            throw new IllegalStateException("SelectionContainer does not support cursor");
                        }
                        jR = y0.r(w0Var, j11, sVarF.f21440b);
                    }
                }
                return new c1.c(jR);
            case 9:
                k1 k1Var = (k1) this.f15b;
                long j12 = ((m2.k) ((t0) this.f16c).getValue()).f28117a;
                c1.c cVarG = k1Var.g();
                if (cVarG != null) {
                    long j13 = cVarG.f2940a;
                    z1 z1Var3 = k1Var.f21364d;
                    a2.g gVar2 = z1Var3 != null ? (a2.g) z1Var3.f19268a.f19065b : null;
                    if (gVar2 == null || gVar2.f79a.length() == 0) {
                        jA = c1.c.f2938d;
                    } else {
                        r0 r0Var = (r0) k1Var.f21374o.getValue();
                        int i13 = r0Var == null ? -1 : m1.f21390a[r0Var.ordinal()];
                        if (i13 != -1) {
                            if (i13 == 1 || i13 == 2) {
                                long j14 = k1Var.i().f21873b;
                                int i14 = a0.f51c;
                                j = j14 >> 32;
                            } else {
                                if (i13 != 3) {
                                    throw new bb.m(false);
                                }
                                long j15 = k1Var.i().f21873b;
                                int i15 = a0.f51c;
                                j = j15 & 4294967295L;
                            }
                            int i16 = (int) j;
                            z1 z1Var4 = k1Var.f21364d;
                            if (z1Var4 == null || (a2VarD = z1Var4.d()) == null || (z1Var = k1Var.f21364d) == null || (gVar = (a2.g) z1Var.f19268a.f19065b) == null) {
                                jA = c1.c.f2938d;
                            } else {
                                int iN = l3.n(k1Var.f21362b.e(i16), 0, gVar.f79a.length());
                                float fD = c1.c.d(a2VarD.d(j13));
                                y yVar = a2VarD.f18967a;
                                int iG = yVar.g(iN);
                                float fI = yVar.i(iG);
                                float fJ = yVar.j(iG);
                                float fM = l3.m(fD, Math.min(fI, fJ), Math.max(fI, fJ));
                                if (Math.abs(fD - fM) > ((int) (j12 >> 32)) / 2) {
                                    jA = c1.c.f2938d;
                                } else {
                                    float fL = yVar.l(iG);
                                    jA = d9.a.a(fM, ((yVar.e(iG) - fL) / 2) + fL);
                                }
                            }
                        } else {
                            jA = c1.c.f2938d;
                        }
                    }
                } else {
                    jA = c1.c.f2938d;
                }
                return new c1.c(jA);
            case 10:
                b70 b70Var = (b70) this.f15b;
                q qVar = (q) b70Var.f6497l;
                g5 g5Var = (g5) this.f16c;
                float fD2 = b70Var.d().d(g5Var);
                if (!Float.isNaN(fD2)) {
                    b70 b70Var2 = qVar.f24471a;
                    ((l0.w0) b70Var2.f6494h).i(fD2);
                    ((l0.w0) b70Var2.f6495i).i(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                    b70Var.h(null);
                }
                b70Var.g(g5Var);
                return vf.r.f34459a;
            case 11:
                ((f5) this.f15b).f24124c = (m2.b) this.f16c;
                return vf.r.f34459a;
            case 12:
                f5 f5Var = (f5) this.f15b;
                if (((Boolean) ((kg.c) f5Var.f24123b.f6489c).invoke(g5.f24161c)).booleanValue()) {
                    e0.D((zg.d) this.f16c, null, null, new j0.l3(f5Var, z2 ? 1 : 0, i4), 3);
                }
                return Boolean.TRUE;
            case 13:
                v5 v5Var = (v5) this.f15b;
                b2 b2Var = (b2) this.f16c;
                if (!kotlin.jvm.internal.m.a(v5Var, b2Var.f23945a)) {
                    ArrayList arrayList = b2Var.f23946b;
                    s5 s5Var = new s5(v5Var, i10);
                    kotlin.jvm.internal.m.f(arrayList, "<this>");
                    int iB2 = th.B(arrayList);
                    if (iB2 >= 0) {
                        int i17 = 0;
                        while (true) {
                            Object obj = arrayList.get(i11);
                            if (!((Boolean) s5Var.invoke(obj)).booleanValue()) {
                                if (i17 != i11) {
                                    arrayList.set(i17, obj);
                                }
                                i17++;
                            }
                            if (i11 != iB2) {
                                i11++;
                            } else {
                                i11 = i17;
                            }
                        }
                    }
                    if (i11 < arrayList.size() && i11 <= (iB = th.B(arrayList))) {
                        while (true) {
                            arrayList.remove(iB);
                            if (iB != i11) {
                                iB--;
                            }
                        }
                    }
                    i1 i1Var = b2Var.f23947c;
                    if (i1Var != null && (tVar = i1Var.f26294b) != null) {
                        tVar.p(i1Var, null);
                    }
                }
                return vf.r.f34459a;
            case 14:
                n0.b bVar = (n0.b) this.f15b;
                t tVar2 = (t) this.f16c;
                Object[] objArr = bVar.f28274b;
                int i18 = bVar.f28273a;
                while (i11 < i18) {
                    Object obj2 = objArr[i11];
                    kotlin.jvm.internal.m.d(obj2, "null cannot be cast to non-null type T of androidx.compose.runtime.collection.IdentityArraySet");
                    tVar2.x(obj2);
                    i11++;
                }
                return vf.r.f34459a;
            case 15:
                ((r4.m) this.f15b).d((r4.k) this.f16c);
                return vf.r.f34459a;
            case 16:
                c10 c10Var = ((androidx.compose.ui.node.a) this.f15b).S;
                c0 c0Var = (c0) this.f16c;
                if ((((x0.n) c10Var.f6750f).f35304d & 8) != 0) {
                    for (x0.n nVar2 = (s1.i1) c10Var.f6749e; nVar2 != null; nVar2 = nVar2.f35305e) {
                        if ((nVar2.f35303c & 8) != 0) {
                            ?? F = nVar2;
                            ?? fVar = 0;
                            while (F != 0) {
                                if (F instanceof h1) {
                                    h1 h1Var = (h1) F;
                                    if (h1Var.G()) {
                                        y1.j jVar = new y1.j();
                                        c0Var.f26126a = jVar;
                                        jVar.f36424c = true;
                                    }
                                    if (h1Var.l0()) {
                                        ((y1.j) c0Var.f26126a).f36423b = true;
                                    }
                                    h1Var.g0((y1.j) c0Var.f26126a);
                                } else if ((F.f35303c & 8) != 0 && (F instanceof s1.n)) {
                                    x0.n nVar3 = ((s1.n) F).K;
                                    int i19 = 0;
                                    F = F;
                                    fVar = fVar;
                                    while (nVar3 != null) {
                                        if ((nVar3.f35303c & 8) != 0) {
                                            i19++;
                                            fVar = fVar;
                                            if (i19 == 1) {
                                                F = nVar3;
                                            } else {
                                                if (fVar == 0) {
                                                    fVar = new n0.f(new x0.n[16]);
                                                }
                                                if (F != 0) {
                                                    fVar.b(F);
                                                    F = 0;
                                                }
                                                fVar.b(nVar3);
                                            }
                                        }
                                        nVar3 = nVar3.f35306f;
                                        F = F;
                                        fVar = fVar;
                                    }
                                    if (i19 == 1) {
                                    }
                                }
                                F = s1.f.f(fVar);
                            }
                        }
                    }
                }
                return vf.r.f34459a;
            case 17:
                m0 m0Var = (m0) this.f15b;
                s1.w0 w0Var2 = m0Var.a().G;
                if (w0Var2 == null || (placementScope = w0Var2.D) == null) {
                    placementScope = ((t1.s) s1.f.B(m0Var.f31859a)).getPlacementScope();
                }
                k0 k0Var = (k0) this.f16c;
                kg.c cVar = k0Var.W;
                if (cVar == null) {
                    s1.w0 w0VarA = m0Var.a();
                    long j16 = k0Var.X;
                    float f10 = k0Var.Y;
                    placementScope.getClass();
                    p0.e(w0VarA, j16, f10);
                } else {
                    s1.w0 w0VarA2 = m0Var.a();
                    long j17 = k0Var.X;
                    float f11 = k0Var.Y;
                    placementScope.getClass();
                    p0.k(w0VarA2, j17, f11, cVar);
                }
                return vf.r.f34459a;
            case 18:
                s1.w0 w0Var3 = (s1.w0) this.f15b;
                d1.s sVar = (d1.s) this.f16c;
                j0 j0Var = s1.w0.X;
                w0Var3.y0(sVar);
                return vf.r.f34459a;
            case 19:
                ((s4.l) this.f15b).e((r4.k) this.f16c, false);
                return vf.r.f34459a;
            case 20:
                ((wg.l) this.f15b).f(this.f16c);
                return vf.r.f34459a;
            case 21:
                t1.s sVar2 = (t1.s) this.f15b;
                t1.t0 androidViewsHandler$ui_release = sVar2.getAndroidViewsHandler$ui_release();
                p2.n nVar4 = (p2.n) this.f16c;
                androidViewsHandler$ui_release.removeViewInLayout(nVar4);
                f0.b(sVar2.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder()).remove(sVar2.getAndroidViewsHandler$ui_release().getHolderToLayoutNode().remove(nVar4));
                Field field = e3.e0.f20544a;
                nVar4.setImportantForAccessibility(0);
                return vf.r.f34459a;
            case 22:
                t1.e0 e0Var = (t1.e0) this.f16c;
                y1 y1Var = (y1) this.f15b;
                y1.h hVar = y1Var.f32746e;
                y1.h hVar2 = y1Var.f32747f;
                Float f12 = y1Var.f32744c;
                Float f13 = y1Var.f32745d;
                float fFloatValue = (hVar == null || f12 == null) ? 0.0f : ((Number) hVar.f36395a.invoke()).floatValue() - f12.floatValue();
                float fFloatValue2 = (hVar2 == null || f13 == null) ? 0.0f : ((Number) hVar2.f36395a.invoke()).floatValue() - f13.floatValue();
                if (fFloatValue != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || fFloatValue2 != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    int iB3 = e0Var.B(y1Var.f32742a);
                    t1.z1 z1Var5 = (t1.z1) e0Var.o().get(Integer.valueOf(e0Var.I));
                    if (z1Var5 != null) {
                        try {
                            AccessibilityNodeInfo accessibilityNodeInfo = e0Var.J;
                            if (accessibilityNodeInfo != null) {
                                accessibilityNodeInfo.setBoundsInScreen(e0Var.f(z1Var5));
                            }
                            break;
                        } catch (IllegalStateException unused) {
                        }
                    }
                    e0Var.f32556d.invalidate();
                    t1.z1 z1Var6 = (t1.z1) e0Var.o().get(Integer.valueOf(iB3));
                    if (z1Var6 != null && (nVar = z1Var6.f32758a) != null && (aVar = nVar.f36428c) != null) {
                        if (hVar != null) {
                            e0Var.L.put(Integer.valueOf(iB3), hVar);
                        }
                        if (hVar2 != null) {
                            e0Var.M.put(Integer.valueOf(iB3), hVar2);
                        }
                        e0Var.x(aVar);
                    }
                }
                if (hVar != null) {
                    y1Var.f32744c = (Float) hVar.f36395a.invoke();
                }
                if (hVar2 != null) {
                    y1Var.f32745d = (Float) hVar2.f36395a.invoke();
                }
                return vf.r.f34459a;
            case 23:
                ((c0) this.f15b).f26126a = s1.f.p((d0) this.f16c, o0.f30202a);
                return vf.r.f34459a;
            case 24:
                y5.e eVar = ((x5.b) this.f15b).f35335a;
                x5.a aVar2 = (x5.a) this.f16c;
                eVar.getClass();
                synchronized (eVar.f36505c) {
                    if (eVar.f36506d.remove(aVar2) && eVar.f36506d.isEmpty()) {
                        eVar.d();
                    }
                    break;
                }
                return vf.r.f34459a;
            case 25:
                SharedPreferences sharedPreferences = ((Context) this.f15b).getSharedPreferences((String) this.f16c, 0);
                kotlin.jvm.internal.m.e(sharedPreferences, "context.getSharedPrefere…me, Context.MODE_PRIVATE)");
                return sharedPreferences;
            default:
                Context applicationContext = (Context) this.f15b;
                kotlin.jvm.internal.m.e(applicationContext, "applicationContext");
                String name2 = (String) ((rf.d) this.f16c).f31588a;
                kotlin.jvm.internal.m.f(name2, "name");
                return c1.d(applicationContext, name2.concat(".preferences_pb"));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(r4.m mVar, r4.k kVar, boolean z2) {
        super(0);
        this.f14a = 15;
        this.f15b = mVar;
        this.f16c = kVar;
    }
}
