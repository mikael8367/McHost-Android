package i0;

import cf.nj;
import com.unity3d.services.UnityAdsConstants;
import gf.m1;
import java.util.Iterator;
import java.util.Map;
import l0.n1;
import l0.t0;
import s1.h0;
import ug.c0;
import ug.e0;
import v0.u;
import v0.y;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b extends ea.l implements n1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f23535b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f23536c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t0 f23537d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final t0 f23538e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final u f23539f;

    public b(boolean z2, float f10, t0 t0Var, t0 t0Var2) {
        super(t0Var2, z2);
        this.f23535b = z2;
        this.f23536c = f10;
        this.f23537d = t0Var;
        this.f23538e = t0Var2;
        this.f23539f = new u();
    }

    @Override // l0.n1
    public final void a() {
        this.f23539f.clear();
    }

    @Override // u.r0
    public final void d(h0 h0Var) {
        b bVar = this;
        h0 h0Var2 = h0Var;
        f1.b bVar2 = h0Var2.f31833a;
        long j = ((d1.u) bVar.f23537d.getValue()).f19351a;
        h0Var2.a();
        bVar.n(h0Var2, bVar.f23536c, j);
        Iterator it = bVar.f23539f.f33970b.iterator();
        while (((y) it).hasNext()) {
            i iVar = (i) ((Map.Entry) ((y) it).next()).getValue();
            float f10 = ((e) bVar.f23538e.getValue()).f23547d;
            if (f10 != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                long jC = d1.u.c(f10, j);
                t.b bVar3 = iVar.f23566i;
                boolean z2 = iVar.f23560c;
                float f11 = iVar.f23559b;
                if (iVar.f23561d == null) {
                    long jF = bVar2.f();
                    float f12 = j.f23569a;
                    iVar.f23561d = Float.valueOf(Math.max(c1.f.d(jF), c1.f.b(jF)) * 0.3f);
                }
                if (iVar.f23562e == null) {
                    iVar.f23562e = Float.isNaN(f11) ? Float.valueOf(j.a(h0Var2, z2, bVar2.f())) : Float.valueOf(h0Var2.W(f11));
                }
                if (iVar.f23558a == null) {
                    iVar.f23558a = new c1.c(bVar2.e0());
                }
                if (iVar.f23563f == null) {
                    iVar.f23563f = new c1.c(d9.a.a(c1.f.d(bVar2.f()) / 2.0f, c1.f.b(bVar2.f()) / 2.0f));
                }
                float fFloatValue = (!((Boolean) iVar.f23568l.getValue()).booleanValue() || ((Boolean) iVar.f23567k.getValue()).booleanValue()) ? ((Number) iVar.f23564g.d()).floatValue() : 1.0f;
                Float f13 = iVar.f23561d;
                kotlin.jvm.internal.m.c(f13);
                float fFloatValue2 = f13.floatValue();
                Float f14 = iVar.f23562e;
                kotlin.jvm.internal.m.c(f14);
                float fP = nj.p(fFloatValue2, f14.floatValue(), ((Number) iVar.f23565h.d()).floatValue());
                c1.c cVar = iVar.f23558a;
                kotlin.jvm.internal.m.c(cVar);
                float fD = c1.c.d(cVar.f2940a);
                c1.c cVar2 = iVar.f23563f;
                kotlin.jvm.internal.m.c(cVar2);
                float fP2 = nj.p(fD, c1.c.d(cVar2.f2940a), ((Number) bVar3.d()).floatValue());
                c1.c cVar3 = iVar.f23558a;
                kotlin.jvm.internal.m.c(cVar3);
                float fE = c1.c.e(cVar3.f2940a);
                c1.c cVar4 = iVar.f23563f;
                kotlin.jvm.internal.m.c(cVar4);
                long jA = d9.a.a(fP2, nj.p(fE, c1.c.e(cVar4.f2940a), ((Number) bVar3.d()).floatValue()));
                long jC2 = d1.u.c(d1.u.e(jC) * fFloatValue, jC);
                if (z2) {
                    float fD2 = c1.f.d(bVar2.f());
                    float fB = c1.f.b(bVar2.f());
                    com.google.android.gms.internal.p000firebaseauthapi.f fVar = bVar2.f21508b;
                    long jI = fVar.i();
                    fVar.h().g();
                    ((com.google.android.gms.internal.p000firebaseauthapi.f) ((r8.i) fVar.f16406b).f31512a).h().n(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, fD2, fB, 1);
                    f1.d.z(h0Var, jC2, fP, jA, 120);
                    fVar.h().q();
                    fVar.m(jI);
                } else {
                    f1.d.z(h0Var, jC2, fP, jA, 120);
                }
            }
            bVar = this;
            h0Var2 = h0Var;
        }
    }

    @Override // l0.n1
    public final void e() {
        this.f23539f.clear();
    }

    @Override // ea.l
    public final void l(w.m mVar, c0 c0Var) {
        u uVar = this.f23539f;
        Iterator it = uVar.f33970b.iterator();
        while (it.hasNext()) {
            i iVar = (i) ((Map.Entry) it.next()).getValue();
            iVar.f23568l.setValue(Boolean.TRUE);
            iVar.j.G(vf.r.f34459a);
        }
        boolean z2 = this.f23535b;
        ag.c cVar = null;
        i iVar2 = new i(z2 ? new c1.c(mVar.f34484a) : null, this.f23536c, z2);
        uVar.put(mVar, iVar2);
        e0.D(c0Var, null, null, new m1(iVar2, this, mVar, cVar, 7), 3);
    }

    @Override // ea.l
    public final void p(w.m mVar) {
        i iVar = (i) this.f23539f.get(mVar);
        if (iVar != null) {
            iVar.f23568l.setValue(Boolean.TRUE);
            iVar.j.G(vf.r.f34459a);
        }
    }

    @Override // l0.n1
    public final void g() {
    }
}
