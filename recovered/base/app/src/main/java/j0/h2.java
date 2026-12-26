package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f24176a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f24177b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f24178c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f24179d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final t.b f24180e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public w.j f24181f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public w.j f24182g;

    public h2(float f10, float f11, float f12, float f13) {
        this.f24176a = f10;
        this.f24177b = f11;
        this.f24178c = f12;
        this.f24179d = f13;
        this.f24180e = new t.b(new m2.e(f10), t.d1.f32363c, null, 12);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object a(w.j jVar, cg.c cVar) throws Throwable {
        f2 f2Var;
        float f10;
        h2 h2Var;
        t.b bVar = this.f24180e;
        if (cVar instanceof f2) {
            f2Var = (f2) cVar;
            int i4 = f2Var.f24115e;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                f2Var.f24115e = i4 - Integer.MIN_VALUE;
            } else {
                f2Var = new f2(this, cVar);
            }
        } else {
            f2Var = new f2(this, cVar);
        }
        Object obj = f2Var.f24113c;
        bg.a aVar = bg.a.f2840a;
        int i10 = f2Var.f24115e;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jVar = f2Var.f24112b;
            h2Var = f2Var.f24111a;
            try {
                cf.n5.y(obj);
                h2Var.f24181f = jVar;
                return vf.r.f34459a;
            } catch (Throwable th2) {
                th = th2;
                h2Var.f24181f = jVar;
                throw th;
            }
        }
        cf.n5.y(obj);
        if (jVar instanceof w.m) {
            f10 = this.f24177b;
        } else if (jVar instanceof w.h) {
            f10 = this.f24178c;
        } else {
            f10 = jVar instanceof w.d ? this.f24179d : this.f24176a;
        }
        this.f24182g = jVar;
        try {
            if (!m2.e.a(((m2.e) bVar.f32331e.getValue()).f28101a, f10)) {
                w.j jVar2 = this.f24181f;
                f2Var.f24111a = this;
                f2Var.f24112b = jVar;
                f2Var.f24115e = 1;
                if (z1.a(bVar, f10, jVar2, jVar, f2Var) == aVar) {
                    return aVar;
                }
            }
            h2Var = this;
            h2Var.f24181f = jVar;
            return vf.r.f34459a;
        } catch (Throwable th3) {
            th = th3;
            h2Var = this;
            h2Var.f24181f = jVar;
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(cg.c cVar) throws Throwable {
        g2 g2Var;
        float f10;
        h2 h2Var;
        if (cVar instanceof g2) {
            g2Var = (g2) cVar;
            int i4 = g2Var.f24148d;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                g2Var.f24148d = i4 - Integer.MIN_VALUE;
            } else {
                g2Var = new g2(this, cVar);
            }
        } else {
            g2Var = new g2(this, cVar);
        }
        Object obj = g2Var.f24146b;
        bg.a aVar = bg.a.f2840a;
        int i10 = g2Var.f24148d;
        if (i10 == 0) {
            cf.n5.y(obj);
            w.j jVar = this.f24182g;
            if (jVar instanceof w.m) {
                f10 = this.f24177b;
            } else if (jVar instanceof w.h) {
                f10 = this.f24178c;
            } else {
                f10 = jVar instanceof w.d ? this.f24179d : this.f24176a;
            }
            t.b bVar = this.f24180e;
            if (!m2.e.a(((m2.e) bVar.f32331e.getValue()).f28101a, f10)) {
                try {
                    m2.e eVar = new m2.e(f10);
                    g2Var.f24145a = this;
                    g2Var.f24148d = 1;
                    if (bVar.e(g2Var, eVar) == aVar) {
                        return aVar;
                    }
                    h2Var = this;
                    h2Var.f24181f = h2Var.f24182g;
                } catch (Throwable th2) {
                    th = th2;
                    h2Var = this;
                    h2Var.f24181f = h2Var.f24182g;
                    throw th;
                }
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            h2Var = g2Var.f24145a;
            try {
                cf.n5.y(obj);
                h2Var.f24181f = h2Var.f24182g;
            } catch (Throwable th3) {
                th = th3;
                h2Var.f24181f = h2Var.f24182g;
                throw th;
            }
        }
        return vf.r.f34459a;
    }
}
