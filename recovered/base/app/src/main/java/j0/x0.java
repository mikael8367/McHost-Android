package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f24701a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f24702b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f24703c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f24704d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f24705e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f24706f;

    public x0(float f10, float f11, float f12, float f13, float f14, float f15) {
        this.f24701a = f10;
        this.f24702b = f11;
        this.f24703c = f12;
        this.f24704d = f13;
        this.f24705e = f14;
        this.f24706f = f15;
    }

    public final l0.h2 a(boolean z2, w.k kVar, l0.o oVar, int i4) throws Throwable {
        t.b bVar;
        oVar.W(-1763481333);
        oVar.W(-1409178619);
        float f10 = this.f24701a;
        Object obj = l0.k.f26310a;
        if (kVar == null) {
            oVar.W(-1409178567);
            Object objM = oVar.M();
            if (objM == obj) {
                objM = l0.p.M(new m2.e(f10), l0.o0.f26392e);
                oVar.i0(objM);
            }
            l0.t0 t0Var = (l0.t0) objM;
            com.google.android.recaptcha.internal.a.t(oVar, false, false, false);
            return t0Var;
        }
        oVar.s(false);
        oVar.W(-1421890746);
        oVar.W(-748208142);
        Object objM2 = oVar.M();
        if (objM2 == obj) {
            objM2 = new v0.r();
            oVar.i0(objM2);
        }
        v0.r rVar = (v0.r) objM2;
        oVar.s(false);
        oVar.W(-748208053);
        boolean z8 = true;
        boolean z10 = (((i4 & 112) ^ 48) > 32 && oVar.g(kVar)) || (i4 & 48) == 32;
        Object objM3 = oVar.M();
        ag.c cVar = null;
        if (z10 || objM3 == obj) {
            objM3 = new p0(kVar, rVar, cVar, 1);
            oVar.i0(objM3);
        }
        oVar.s(false);
        l0.p.h(kVar, (kg.e) objM3, oVar);
        w.j jVar = (w.j) wf.m.u0(rVar);
        if (!z2) {
            f10 = this.f24706f;
        } else if (jVar instanceof w.m) {
            f10 = this.f24702b;
        } else if (jVar instanceof w.h) {
            f10 = this.f24704d;
        } else if (jVar instanceof w.d) {
            f10 = this.f24703c;
        } else if (jVar instanceof w.b) {
            f10 = this.f24705e;
        }
        oVar.W(-748206009);
        Object objM4 = oVar.M();
        if (objM4 == obj) {
            objM4 = new t.b(new m2.e(f10), t.d1.f32363c, null, 12);
            oVar.i0(objM4);
        }
        t.b bVar2 = (t.b) objM4;
        oVar.s(false);
        m2.e eVar = new m2.e(f10);
        oVar.W(-748205925);
        boolean zI = oVar.i(bVar2) | oVar.d(f10) | ((((i4 & 14) ^ 6) > 4 && oVar.h(z2)) || (i4 & 6) == 4);
        if ((((i4 & 896) ^ 384) <= 256 || !oVar.g(this)) && (i4 & 384) != 256) {
            z8 = false;
        }
        boolean zI2 = zI | z8 | oVar.i(jVar);
        Object objM5 = oVar.M();
        if (zI2 || objM5 == obj) {
            bVar = bVar2;
            Object w0Var = new w0(bVar, f10, z2, this, jVar, (ag.c) null);
            oVar.i0(w0Var);
            objM5 = w0Var;
        } else {
            bVar = bVar2;
        }
        oVar.s(false);
        l0.p.h(eVar, (kg.e) objM5, oVar);
        t.i iVar = bVar.f32329c;
        oVar.s(false);
        oVar.s(false);
        return iVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof x0)) {
            return false;
        }
        x0 x0Var = (x0) obj;
        return m2.e.a(this.f24701a, x0Var.f24701a) && m2.e.a(this.f24702b, x0Var.f24702b) && m2.e.a(this.f24703c, x0Var.f24703c) && m2.e.a(this.f24704d, x0Var.f24704d) && m2.e.a(this.f24706f, x0Var.f24706f);
    }

    public final int hashCode() {
        return Float.hashCode(this.f24706f) + s.f0.d(this.f24704d, s.f0.d(this.f24703c, s.f0.d(this.f24702b, Float.hashCode(this.f24701a) * 31, 31), 31), 31);
    }
}
