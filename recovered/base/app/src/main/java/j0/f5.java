package j0;

import com.google.android.gms.internal.ads.b70;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f24122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b70 f24123b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public m2.b f24124c;

    public f5(boolean z2, m2.b bVar, g5 g5Var, kg.c cVar) {
        this.f24122a = z2;
        if (z2 && g5Var == g5.f24161c) {
            throw new IllegalArgumentException("The initial value must not be set to PartiallyExpanded if skipPartiallyExpanded is set to true.");
        }
        t.k0 k0Var = j.f24244a;
        this.f24123b = new b70(g5Var, new n3(this, 1), new a2.a(this, 17), cVar);
        this.f24124c = bVar;
    }

    public static Object a(f5 f5Var, g5 g5Var, cg.i iVar) throws Throwable {
        b70 b70Var = f5Var.f24123b;
        Object objT = t1.t(b70Var, g5Var, ((l0.w0) b70Var.f6495i).h(), iVar);
        return objT == bg.a.f2840a ? objT : vf.r.f34459a;
    }

    public final Object b(cg.i iVar) throws Throwable {
        Object objA = a(this, g5.f24159a, iVar);
        return objA == bg.a.f2840a ? objA : vf.r.f34459a;
    }

    public final boolean c() {
        return ((l0.a1) this.f24123b.f6492f).getValue() != g5.f24159a;
    }

    public final Object d(cg.i iVar) throws Throwable {
        if (this.f24122a) {
            throw new IllegalStateException("Attempted to animate to partial expanded when skipPartiallyExpanded was enabled. Set skipPartiallyExpanded to false to use this function.");
        }
        Object objA = a(this, g5.f24161c, iVar);
        return objA == bg.a.f2840a ? objA : vf.r.f34459a;
    }
}
