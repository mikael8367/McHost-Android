package i0;

import af.x2;
import android.view.View;
import android.view.ViewGroup;
import cf.th;
import d1.u;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import l0.a1;
import l0.n1;
import l0.o0;
import l0.t0;
import s1.h0;
import ug.c0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a extends ea.l implements n1 {
    public k C;
    public final a1 D;
    public final a1 E;
    public long F;
    public int G;
    public final a2.a H;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f23530b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f23531c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t0 f23532d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final t0 f23533e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ViewGroup f23534f;

    public a(boolean z2, float f10, t0 t0Var, t0 t0Var2, ViewGroup viewGroup) {
        super(t0Var2, z2);
        this.f23530b = z2;
        this.f23531c = f10;
        this.f23532d = t0Var;
        this.f23533e = t0Var2;
        this.f23534f = viewGroup;
        o0 o0Var = o0.f26392e;
        this.D = l0.p.M(null, o0Var);
        this.E = l0.p.M(Boolean.TRUE, o0Var);
        this.F = c1.f.f2954b;
        this.G = -1;
        this.H = new a2.a(this, 16);
    }

    @Override // l0.n1
    public final void a() {
        y();
    }

    @Override // u.r0
    public final void d(h0 h0Var) {
        f1.b bVar = h0Var.f31833a;
        this.F = bVar.f();
        float f10 = this.f23531c;
        this.G = Float.isNaN(f10) ? x2.q(j.a(h0Var, this.f23530b, bVar.f())) : bVar.d0(f10);
        long j = ((u) this.f23532d.getValue()).f19351a;
        float f11 = ((e) this.f23533e.getValue()).f23547d;
        h0Var.a();
        n(h0Var, f10, j);
        d1.s sVarH = bVar.f21508b.h();
        ((Boolean) this.E.getValue()).booleanValue();
        l lVar = (l) this.D.getValue();
        if (lVar != null) {
            lVar.e(f11, this.G, bVar.f(), j);
            lVar.draw(d1.e.a(sVarH));
        }
    }

    @Override // l0.n1
    public final void e() {
        y();
    }

    @Override // ea.l
    public final void l(w.m mVar, c0 c0Var) {
        k kVar = this.C;
        if (kVar == null) {
            ViewGroup viewGroup = this.f23534f;
            int childCount = viewGroup.getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = viewGroup.getChildAt(i4);
                if (childAt instanceof k) {
                    this.C = (k) childAt;
                    break;
                }
            }
            if (this.C == null) {
                k kVar2 = new k(viewGroup.getContext());
                viewGroup.addView(kVar2);
                this.C = kVar2;
            }
            kVar = this.C;
            kotlin.jvm.internal.m.c(kVar);
        }
        ArrayList arrayList = kVar.f23571b;
        com.google.android.gms.internal.p000firebaseauthapi.f fVar = kVar.f23573d;
        LinkedHashMap linkedHashMap = (LinkedHashMap) fVar.f16406b;
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) fVar.f16406b;
        LinkedHashMap linkedHashMap3 = (LinkedHashMap) fVar.f16407c;
        l lVar = (l) linkedHashMap.get(this);
        if (lVar == null) {
            ArrayList arrayList2 = kVar.f23572c;
            kotlin.jvm.internal.m.f(arrayList2, "<this>");
            lVar = (l) (arrayList2.isEmpty() ? null : arrayList2.remove(0));
            if (lVar == null) {
                if (kVar.f23574e > th.B(arrayList)) {
                    lVar = new l(kVar.getContext());
                    kVar.addView(lVar);
                    arrayList.add(lVar);
                } else {
                    lVar = (l) arrayList.get(kVar.f23574e);
                    a aVar = (a) linkedHashMap3.get(lVar);
                    if (aVar != null) {
                        aVar.D.setValue(null);
                        l lVar2 = (l) linkedHashMap2.get(aVar);
                        if (lVar2 != null) {
                        }
                        linkedHashMap2.remove(aVar);
                        lVar.c();
                    }
                }
                int i10 = kVar.f23574e;
                if (i10 < kVar.f23570a - 1) {
                    kVar.f23574e = i10 + 1;
                } else {
                    kVar.f23574e = 0;
                }
            }
            linkedHashMap2.put(this, lVar);
            linkedHashMap3.put(lVar, this);
        }
        l lVar3 = lVar;
        lVar3.b(mVar, this.f23530b, this.F, this.G, ((u) this.f23532d.getValue()).f19351a, ((e) this.f23533e.getValue()).f23547d, this.H);
        this.D.setValue(lVar3);
    }

    @Override // ea.l
    public final void p(w.m mVar) {
        l lVar = (l) this.D.getValue();
        if (lVar != null) {
            lVar.d();
        }
    }

    public final void y() {
        k kVar = this.C;
        if (kVar != null) {
            this.D.setValue(null);
            com.google.android.gms.internal.p000firebaseauthapi.f fVar = kVar.f23573d;
            l lVar = (l) ((LinkedHashMap) fVar.f16406b).get(this);
            if (lVar != null) {
                lVar.c();
                LinkedHashMap linkedHashMap = (LinkedHashMap) fVar.f16406b;
                l lVar2 = (l) linkedHashMap.get(this);
                if (lVar2 != null) {
                }
                linkedHashMap.remove(this);
                kVar.f23572c.add(lVar);
            }
        }
    }

    @Override // l0.n1
    public final void g() {
    }
}
