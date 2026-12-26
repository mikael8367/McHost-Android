package z;

import l0.a1;
import l0.o0;
import l0.x0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f36868a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w f36869b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final x0 f36870c = l0.p.K(-1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final x0 f36871d = l0.p.K(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a1 f36872e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a1 f36873f;

    public v(Object obj, w wVar) {
        this.f36868a = obj;
        this.f36869b = wVar;
        o0 o0Var = o0.f26392e;
        this.f36872e = l0.p.M(null, o0Var);
        this.f36873f = l0.p.M(null, o0Var);
    }

    public final v a() {
        x0 x0Var = this.f36871d;
        if (x0Var.h() == 0) {
            this.f36869b.f36874a.add(this);
            v vVar = (v) this.f36873f.getValue();
            if (vVar != null) {
                vVar.a();
            } else {
                vVar = null;
            }
            this.f36872e.setValue(vVar);
        }
        x0Var.i(x0Var.h() + 1);
        return this;
    }

    public final void b() {
        x0 x0Var = this.f36871d;
        if (x0Var.h() <= 0) {
            throw new IllegalStateException("Release should only be called once");
        }
        x0Var.i(x0Var.h() - 1);
        if (x0Var.h() == 0) {
            this.f36869b.f36874a.remove(this);
            a1 a1Var = this.f36872e;
            v vVar = (v) a1Var.getValue();
            if (vVar != null) {
                vVar.b();
            }
            a1Var.setValue(null);
        }
    }
}
