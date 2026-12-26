package b1;

import a2.a0;
import a2.v;
import a2.y;
import af.w1;
import android.graphics.Canvas;
import android.view.DragEvent;
import bf.a3;
import cf.j3;
import com.google.android.gms.internal.ads.c10;
import d0.a2;
import d0.z1;
import d1.j0;
import d1.l0;
import d1.p0;
import d1.s;
import ea.z;
import g2.u;
import j0.f5;
import j0.t3;
import j0.u3;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.c0;
import kotlin.jvm.internal.x;
import l0.a1;
import l0.h2;
import l0.t0;
import q1.q0;
import s.d0;
import s.n0;
import s1.b1;
import s1.i1;
import s1.j1;
import t1.h1;
import ug.e0;
import v.k1;
import v.y0;
import x.r0;
import x.s0;
import x.v0;
import x.w0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1815b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1816c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f1817d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(int i4, Object obj, Object obj2, Object obj3) {
        super(1);
        this.f1814a = i4;
        this.f1815b = obj;
        this.f1816c = obj2;
        this.f1817d = obj3;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        x0.n nVar;
        boolean zT;
        c10 c10Var;
        int iE;
        int iE2;
        switch (this.f1814a) {
            case 0:
                o oVar = (o) obj;
                if (kotlin.jvm.internal.m.a(oVar, (o) this.f1815b)) {
                    return Boolean.FALSE;
                }
                x0.n nVar2 = oVar.f35301a;
                if (!nVar2.I) {
                    throw new IllegalStateException("visitAncestors called on an unattached node");
                }
                x0.n nVar3 = nVar2.f35305e;
                androidx.compose.ui.node.a aVarA = s1.f.A(oVar);
                while (true) {
                    nVar = null;
                    zT = true;
                    if (aVarA != null) {
                        if ((((x0.n) aVarA.S.f6750f).f35304d & 1024) != 0) {
                            while (true) {
                                if (nVar3 != null) {
                                    if ((nVar3.f35303c & 1024) != 0) {
                                        x0.n nVarF = nVar3;
                                        n0.f fVar = null;
                                        while (true) {
                                            if (nVarF == null) {
                                                continue;
                                            } else if (nVarF instanceof o) {
                                                nVar = nVarF;
                                            } else {
                                                if ((nVarF.f35303c & 1024) != 0 && (nVarF instanceof s1.n)) {
                                                    int i4 = 0;
                                                    for (x0.n nVar4 = ((s1.n) nVarF).K; nVar4 != null; nVar4 = nVar4.f35306f) {
                                                        if ((nVar4.f35303c & 1024) != 0) {
                                                            i4++;
                                                            if (i4 == 1) {
                                                                nVarF = nVar4;
                                                            } else {
                                                                if (fVar == null) {
                                                                    fVar = new n0.f(new x0.n[16]);
                                                                }
                                                                if (nVarF != null) {
                                                                    fVar.b(nVarF);
                                                                    nVarF = null;
                                                                }
                                                                fVar.b(nVar4);
                                                            }
                                                        }
                                                    }
                                                    if (i4 == 1) {
                                                    }
                                                }
                                                nVarF = s1.f.f(fVar);
                                            }
                                        }
                                    }
                                    nVar3 = nVar3.f35305e;
                                }
                            }
                        }
                        aVarA = aVarA.r();
                        nVar3 = (aVarA == null || (c10Var = aVarA.S) == null) ? null : (i1) c10Var.f6749e;
                    }
                }
                if (nVar == null) {
                    throw new IllegalStateException("Focus search landed at the root.");
                }
                p pVar = ((f) this.f1816c).f1820c;
                x xVar = (x) this.f1817d;
                try {
                    if (pVar.f1846a) {
                        p.a(pVar);
                    }
                    pVar.f1846a = true;
                    int iD = t.f.d(j3.s(oVar));
                    if (iD == 0) {
                        zT = j3.t(oVar);
                    } else if (iD == 1) {
                        xVar.f26132a = true;
                    } else if (iD != 2) {
                        if (iD != 3) {
                            throw new bb.m(false);
                        }
                        xVar.f26132a = true;
                    }
                    Boolean boolValueOf = Boolean.valueOf(zT);
                    p.b(pVar);
                    return boolValueOf;
                } catch (Throwable th2) {
                    p.b(pVar);
                    throw th2;
                }
            case 1:
                u uVar = (u) obj;
                ((t0) this.f1816c).setValue(uVar);
                t0 t0Var = (t0) this.f1817d;
                boolean zA = kotlin.jvm.internal.m.a((String) t0Var.getValue(), uVar.f21872a.f79a);
                a2.g gVar = uVar.f21872a;
                t0Var.setValue(gVar.f79a);
                if (!zA) {
                    ((kg.c) this.f1815b).invoke(gVar.f79a);
                }
                return vf.r.f34459a;
            case 2:
                f1.d dVar = (f1.d) obj;
                z1 z1Var = (z1) this.f1815b;
                a2 a2VarD = z1Var.d();
                if (a2VarD != null) {
                    u uVar2 = (u) this.f1816c;
                    g2.o oVar2 = (g2.o) this.f1817d;
                    s sVarH = dVar.Z().h();
                    y yVar = a2VarD.f18967a;
                    a2.l lVar = yVar.f156b;
                    d1.g gVar2 = z1Var.f19288v;
                    long j = uVar2.f21873b;
                    if (!a0.b(j) && (iE = oVar2.e(a0.e(j))) != (iE2 = oVar2.e(a0.d(j)))) {
                        sVarH.k(yVar.o(iE, iE2), gVar2);
                    }
                    boolean zD = yVar.d();
                    a2.x xVar2 = yVar.f155a;
                    boolean z2 = zD && xVar2.f151f != 3;
                    if (z2) {
                        long j10 = yVar.f157c;
                        c1.d dVarB = z.b(c1.c.f2936b, kb.a2.a((int) (j10 >> 32), (int) (j10 & 4294967295L)));
                        sVarH.g();
                        s.d(sVarH, dVarB);
                    }
                    v vVar = xVar2.f147b.f61a;
                    l2.j jVar = vVar.f137m;
                    l2.o oVar3 = vVar.f126a;
                    if (jVar == null) {
                        jVar = l2.j.f26516b;
                    }
                    l2.j jVar2 = jVar;
                    l0 l0Var = vVar.f138n;
                    if (l0Var == null) {
                        l0Var = l0.f19329d;
                    }
                    l0 l0Var2 = l0Var;
                    f1.e eVar = vVar.f140p;
                    if (eVar == null) {
                        eVar = f1.g.f21512a;
                    }
                    f1.e eVar2 = eVar;
                    try {
                        d1.q qVarC = oVar3.c();
                        l2.m mVar = l2.m.f26521a;
                        if (qVarC != null) {
                            a2.l.b(lVar, sVarH, qVarC, oVar3 != mVar ? oVar3.a() : 1.0f, l0Var2, jVar2, eVar2);
                        } else {
                            a2.l.a(lVar, sVarH, oVar3 != mVar ? oVar3.b() : d1.u.f19344b, l0Var2, jVar2, eVar2);
                        }
                    } finally {
                        if (z2) {
                            sVarH.q();
                        }
                    }
                }
                return vf.r.f34459a;
            case 3:
                com.google.android.gms.internal.p000firebaseauthapi.f fVar2 = (com.google.android.gms.internal.p000firebaseauthapi.f) this.f1815b;
                kg.c cVar = (kg.c) this.f1816c;
                g2.a0 a0Var = (g2.a0) ((c0) this.f1817d).f26126a;
                u uVarF = fVar2.f((List) obj);
                if (a0Var != null) {
                    a0Var.a(null, uVarF);
                }
                cVar.invoke(uVarF);
                return vf.r.f34459a;
            case 4:
                d.a0 a0Var2 = (d.a0) this.f1815b;
                androidx.lifecycle.v vVar2 = (androidx.lifecycle.v) this.f1816c;
                e.e eVar3 = (e.e) this.f1817d;
                a0Var2.a(vVar2, eVar3);
                return new a3(eVar3, 3);
            case 5:
                j0 j0Var = (j0) obj;
                h2 h2Var = (h2) this.f1816c;
                j0Var.d(((Number) h2Var.getValue()).floatValue());
                j0Var.e(((Number) h2Var.getValue()).floatValue());
                j0Var.a(((Number) ((h2) this.f1817d).getValue()).floatValue());
                j0Var.k(((p0) ((t0) this.f1815b).getValue()).f19340a);
                return vf.r.f34459a;
            case 6:
                float fFloatValue = ((Number) obj).floatValue();
                zg.d dVar2 = (zg.d) this.f1815b;
                f5 f5Var = (f5) this.f1816c;
                e0.D(dVar2, null, null, new u3(f5Var, fFloatValue, null, 0), 3).invokeOnCompletion(new t3(f5Var, (kg.a) this.f1817d, 1));
                return vf.r.f34459a;
            case 7:
                p2.n nVar5 = (p2.n) this.f1815b;
                androidx.compose.ui.node.a aVar = (androidx.compose.ui.node.a) this.f1816c;
                p2.n nVar6 = (p2.n) this.f1817d;
                s sVarH2 = ((f1.d) obj).Z().h();
                if (nVar5.getView().getVisibility() != 8) {
                    nVar5.Q = true;
                    b1 b1Var = aVar.E;
                    t1.s sVar = b1Var instanceof t1.s ? (t1.s) b1Var : null;
                    if (sVar != null) {
                        Canvas canvasA = d1.e.a(sVarH2);
                        sVar.getAndroidViewsHandler$ui_release().getClass();
                        nVar6.draw(canvasA);
                    }
                    nVar5.Q = false;
                }
                return vf.r.f34459a;
            case 8:
                return new w1(1, (v0.r) this.f1815b, this.f1816c, (s.l) this.f1817d);
            case 9:
                j0 j0Var2 = (j0) obj;
                h2 h2Var2 = (h2) this.f1816c;
                h2 h2Var3 = (h2) this.f1815b;
                j0Var2.a(h2Var3 != null ? ((Number) h2Var3.getValue()).floatValue() : 1.0f);
                j0Var2.d(h2Var2 != null ? ((Number) h2Var2.getValue()).floatValue() : 1.0f);
                j0Var2.e(h2Var2 != null ? ((Number) h2Var2.getValue()).floatValue() : 1.0f);
                h2 h2Var4 = (h2) this.f1817d;
                j0Var2.k(h2Var4 != null ? ((p0) h2Var4.getValue()).f19340a : p0.f19338b);
                return vf.r.f34459a;
            case 10:
                d0 d0Var = (d0) this.f1817d;
                int iOrdinal = ((s.u) obj).ordinal();
                p0 p0Var = null;
                if (iOrdinal == 0) {
                    n0 n0Var = d0Var.f31705a;
                } else if (iOrdinal == 1) {
                    p0Var = (p0) this.f1815b;
                } else {
                    if (iOrdinal != 2) {
                        throw new bb.m(false);
                    }
                    n0 n0Var2 = d0Var.f31705a;
                }
                return new p0(p0Var != null ? p0Var.f19340a : p0.f19338b);
            case 11:
                v0.r rVar = (v0.r) this.f1815b;
                r4.k kVar = (r4.k) this.f1816c;
                rVar.add(kVar);
                return new w1(2, (s4.l) this.f1817d, kVar, rVar);
            case 12:
                t.g gVar3 = (t.g) obj;
                t.b bVar = (t.b) this.f1815b;
                t.c.q(gVar3, bVar.f32329c);
                a1 a1Var = gVar3.f32378e;
                Object objA = t.b.a(bVar, a1Var.getValue());
                if (!kotlin.jvm.internal.m.a(objA, a1Var.getValue())) {
                    bVar.f32329c.f32389b.setValue(objA);
                    ((t.i) this.f1816c).f32389b.setValue(objA);
                    gVar3.a();
                    ((x) this.f1817d).f26132a = true;
                }
                return vf.r.f34459a;
            case 13:
                u0.f fVar3 = (u0.f) this.f1817d;
                u0.g gVar4 = (u0.g) this.f1815b;
                LinkedHashMap linkedHashMap = gVar4.f33216b;
                Object obj2 = this.f1816c;
                if (!linkedHashMap.containsKey(obj2)) {
                    gVar4.f33215a.remove(obj2);
                    linkedHashMap.put(obj2, fVar3);
                    return new w1(3, fVar3, gVar4, obj2);
                }
                throw new IllegalArgumentException(("Key " + obj2 + " was used multiple times ").toString());
            case 14:
                float fFloatValue2 = ((Number) obj).floatValue();
                float f10 = ((v.l) this.f1815b).L ? 1.0f : -1.0f;
                float fA = ((y0) this.f1816c).a(f10 * fFloatValue2) * f10;
                if (Math.abs(fA) < Math.abs(fFloatValue2)) {
                    ug.i1 i1Var = (ug.i1) this.f1817d;
                    CancellationException cancellationException = new CancellationException("Scroll animation cancelled because scroll was not consumed (" + fA + " < " + fFloatValue2 + ')');
                    cancellationException.initCause(null);
                    i1Var.cancel(cancellationException);
                }
                return vf.r.f34459a;
            case 15:
                t.g gVar5 = (t.g) obj;
                float fFloatValue3 = ((Number) gVar5.f32378e.getValue()).floatValue();
                kotlin.jvm.internal.z zVar = (kotlin.jvm.internal.z) this.f1815b;
                float f11 = fFloatValue3 - zVar.f26134a;
                float fA2 = ((k1) this.f1816c).a(f11);
                zVar.f26134a = ((Number) gVar5.f32378e.getValue()).floatValue();
                ((kotlin.jvm.internal.z) this.f1817d).f26134a = ((Number) gVar5.f32374a.f32355b.invoke(gVar5.f32379f)).floatValue();
                if (Math.abs(f11 - fA2) > 0.5f) {
                    gVar5.a();
                }
                return vf.r.f34459a;
            case 16:
                q0 q0Var = (q0) this.f1816c;
                q1.p0 p0Var2 = (q1.p0) obj;
                q1.j0 j0Var3 = (q1.j0) this.f1817d;
                x.q0 q0Var2 = (x.q0) this.f1815b;
                if (q0Var2.L) {
                    q1.p0.g(p0Var2, q0Var, j0Var3.d0(q0Var2.J), j0Var3.d0(q0Var2.K));
                } else {
                    q1.p0.d(p0Var2, q0Var, j0Var3.d0(q0Var2.J), j0Var3.d0(q0Var2.K));
                }
                return vf.r.f34459a;
            case 17:
                q0 q0Var3 = (q0) this.f1817d;
                q1.p0 p0Var3 = (q1.p0) obj;
                r0 r0Var = (r0) this.f1815b;
                long j11 = ((m2.i) r0Var.J.invoke((q1.j0) this.f1816c)).f28112a;
                if (r0Var.K) {
                    q1.p0.h(p0Var3, q0Var3, (int) (j11 >> 32), (int) (j11 & 4294967295L));
                } else {
                    q1.p0.j(p0Var3, q0Var3, (int) (j11 >> 32), (int) (j11 & 4294967295L), null, 12);
                }
                return vf.r.f34459a;
            case 18:
                q0 q0Var4 = (q0) this.f1816c;
                q1.p0 p0Var4 = (q1.p0) obj;
                q1.j0 j0Var4 = (q1.j0) this.f1817d;
                s0 s0Var = (s0) this.f1815b;
                if (s0Var.N) {
                    q1.p0.g(p0Var4, q0Var4, j0Var4.d0(s0Var.J), j0Var4.d0(s0Var.K));
                } else {
                    q1.p0.d(p0Var4, q0Var4, j0Var4.d0(s0Var.J), j0Var4.d0(s0Var.K));
                }
                return vf.r.f34459a;
            case 19:
                q0 q0Var5 = (q0) this.f1815b;
                q1.j0 j0Var5 = (q1.j0) this.f1816c;
                v0 v0Var = (v0) this.f1817d;
                q1.p0.d((q1.p0) obj, q0Var5, j0Var5.d0(v0Var.J.b(j0Var5.getLayoutDirection())), j0Var5.d0(v0Var.J.d()));
                return vf.r.f34459a;
            case 20:
                ((x.y0) this.f1815b).b((q1.p0) obj, (w0) this.f1816c, 0, ((q1.j0) this.f1817d).getLayoutDirection());
                return vf.r.f34459a;
            case 21:
                q1.p0 p0Var5 = (q1.p0) obj;
                ArrayList arrayList = (ArrayList) this.f1815b;
                y.r rVar2 = (y.r) this.f1816c;
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    y.r rVar3 = (y.r) arrayList.get(i10);
                    if (rVar3 != rVar2) {
                        rVar3.b(p0Var5);
                    }
                }
                if (rVar2 != null) {
                    rVar2.b(p0Var5);
                }
                ((t0) this.f1817d).getValue();
                return vf.r.f34459a;
            case 22:
                int iIntValue = ((Number) obj).intValue();
                y.k kVar2 = (y.k) ((kg.a) this.f1815b).invoke();
                if (iIntValue >= 0 && iIntValue < kVar2.c()) {
                    e0.D((zg.d) this.f1816c, null, null, new z.c0((y.d) this.f1817d, iIntValue, null), 3);
                    return Boolean.TRUE;
                }
                StringBuilder sbD = x8.b.d("Can't scroll to index ", iIntValue, ", it is out of bounds [0, ");
                sbD.append(kVar2.c());
                sbD.append(')');
                throw new IllegalArgumentException(sbD.toString().toString());
            case 23:
                z0.d dVar3 = (z0.d) obj;
                x xVar3 = (x) this.f1817d;
                boolean z8 = xVar3.f26132a;
                boolean zZ0 = dVar3.z0((n6.a) this.f1815b);
                z0.d dVar4 = (z0.d) this.f1816c;
                if (zZ0) {
                    ((h1) ((t1.s) s1.f.C(dVar4)).getDragAndDropManager()).f32585b.add(dVar3);
                }
                xVar3.f26132a = z8 | zZ0;
                return Boolean.TRUE;
            default:
                s1.k1 k1Var = (s1.k1) obj;
                if (k1Var instanceof z0.d) {
                    z0.d dVar5 = (z0.d) k1Var;
                    if (((h1) ((t1.s) s1.f.C((z0.d) this.f1816c)).getDragAndDropManager()).f32585b.contains(dVar5)) {
                        DragEvent dragEvent = (DragEvent) ((n6.a) this.f1817d).f28395b;
                        if (d9.a.b(dVar5, d9.a.a(dragEvent.getX(), dragEvent.getY()))) {
                            ((c0) this.f1815b).f26126a = k1Var;
                            return j1.f31852c;
                        }
                    }
                }
                return j1.f31850a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(o oVar, f fVar, int i4, x xVar) {
        super(1);
        this.f1814a = 0;
        this.f1815b = oVar;
        this.f1816c = fVar;
        this.f1817d = xVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(ArrayList arrayList, y.r rVar, boolean z2, a1 a1Var) {
        super(1);
        this.f1814a = 21;
        this.f1815b = arrayList;
        this.f1816c = rVar;
        this.f1817d = a1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(x xVar, n6.a aVar, z0.d dVar) {
        super(1);
        this.f1814a = 23;
        this.f1817d = xVar;
        this.f1815b = aVar;
        this.f1816c = dVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(kotlin.jvm.internal.z zVar, k1 k1Var, kotlin.jvm.internal.z zVar2, v.n nVar) {
        super(1);
        this.f1814a = 15;
        this.f1815b = zVar;
        this.f1816c = k1Var;
        this.f1817d = zVar2;
    }
}
