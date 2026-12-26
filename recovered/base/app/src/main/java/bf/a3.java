package bf;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class a3 implements l0.c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2343b;

    public /* synthetic */ a3(Object obj, int i4) {
        this.f2342a = i4;
        this.f2343b = obj;
    }

    @Override // l0.c0
    public final void a() {
        vf.r rVar;
        switch (this.f2342a) {
            case 0:
                ((p3) this.f2343b).c();
                return;
            case 1:
                ((f0.k1) this.f2343b).j();
                return;
            case 2:
                g.h hVar = ((e.a) this.f2343b).f20345a;
                if (hVar != null) {
                    hVar.b();
                    rVar = vf.r.f34459a;
                } else {
                    rVar = null;
                }
                if (rVar == null) {
                    throw new IllegalStateException("Launcher has not been initialized");
                }
                return;
            case 3:
                Iterator it = ((e.e) this.f2343b).f18943b.iterator();
                while (it.hasNext()) {
                    ((d.c) it.next()).cancel();
                }
                return;
            case 4:
                f0.w0 w0Var = (f0.w0) this.f2343b;
                w0Var.h();
                w0Var.f21475i.setValue(Boolean.FALSE);
                return;
            case 5:
                j0.k3 k3Var = (j0.k3) this.f2343b;
                k3Var.c();
                k3Var.getClass();
                androidx.lifecycle.t0.l(k3Var, null);
                cf.j3.w(k3Var, null);
                k3Var.G.getViewTreeObserver().removeOnGlobalLayoutListener(k3Var);
                k3Var.I.removeViewImmediate(k3Var);
                return;
            case 6:
                ((gf.u) this.f2343b).c();
                return;
            case 7:
                q2.s sVar = (q2.s) this.f2343b;
                sVar.dismiss();
                sVar.C.c();
                return;
            case 8:
                q2.u uVar = (q2.u) this.f2343b;
                uVar.c();
                uVar.getClass();
                androidx.lifecycle.t0.l(uVar, null);
                uVar.J.removeViewImmediate(uVar);
                return;
            case 9:
                ((t1.f1) this.f2343b).f32569a.invoke();
                return;
            case 10:
                ((z.q) this.f2343b).f36857d = null;
                return;
            default:
                z.v vVar = (z.v) this.f2343b;
                int iH = vVar.f36871d.h();
                for (int i4 = 0; i4 < iH; i4++) {
                    vVar.b();
                }
                return;
        }
    }
}
