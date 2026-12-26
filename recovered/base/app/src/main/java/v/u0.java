package v;

import cf.n5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u0 implements m2.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m2.b f33835a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f33836b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f33837c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dh.b f33838d = new dh.b();

    public u0(m2.b bVar) {
        this.f33835a = bVar;
    }

    @Override // m2.b
    public final long H(float f10) {
        return this.f33835a.H(f10);
    }

    @Override // m2.b
    public final float N(int i4) {
        return this.f33835a.N(i4);
    }

    @Override // m2.b
    public final float O(float f10) {
        return this.f33835a.O(f10);
    }

    @Override // m2.b
    public final float W(float f10) {
        return this.f33835a.W(f10);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(cg.c cVar) {
        s0 s0Var;
        u0 u0Var;
        if (cVar instanceof s0) {
            s0Var = (s0) cVar;
            int i4 = s0Var.f33821d;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                s0Var.f33821d = i4 - Integer.MIN_VALUE;
            } else {
                s0Var = new s0(this, cVar);
            }
        } else {
            s0Var = new s0(this, cVar);
        }
        Object obj = s0Var.f33819b;
        bg.a aVar = bg.a.f2840a;
        int i10 = s0Var.f33821d;
        if (i10 == 0) {
            n5.y(obj);
            s0Var.f33818a = this;
            s0Var.f33821d = 1;
            if (this.f33838d.I(s0Var) == aVar) {
                return aVar;
            }
            u0Var = this;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            u0Var = s0Var.f33818a;
            n5.y(obj);
        }
        u0Var.f33836b = false;
        u0Var.f33837c = false;
        return vf.r.f34459a;
    }

    @Override // m2.b
    public final float b() {
        return this.f33835a.b();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(cg.c cVar) {
        t0 t0Var;
        u0 u0Var;
        if (cVar instanceof t0) {
            t0Var = (t0) cVar;
            int i4 = t0Var.f33828d;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                t0Var.f33828d = i4 - Integer.MIN_VALUE;
            } else {
                t0Var = new t0(this, cVar);
            }
        } else {
            t0Var = new t0(this, cVar);
        }
        Object obj = t0Var.f33826b;
        bg.a aVar = bg.a.f2840a;
        int i10 = t0Var.f33828d;
        if (i10 == 0) {
            n5.y(obj);
            if (this.f33836b || this.f33837c) {
                u0Var = this;
            } else {
                t0Var.f33825a = this;
                t0Var.f33828d = 1;
                if (this.f33838d.I(t0Var) == aVar) {
                    return aVar;
                }
                u0Var = this;
            }
            return Boolean.valueOf(u0Var.f33836b);
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        u0Var = t0Var.f33825a;
        n5.y(obj);
        u0Var.f33838d.Q(null);
        return Boolean.valueOf(u0Var.f33836b);
    }

    @Override // m2.b
    public final int d0(float f10) {
        return this.f33835a.d0(f10);
    }

    @Override // m2.b
    public final float getFontScale() {
        return this.f33835a.getFontScale();
    }

    @Override // m2.b
    public final long i0(long j) {
        return this.f33835a.i0(j);
    }

    @Override // m2.b
    public final float k0(long j) {
        return this.f33835a.k0(j);
    }

    @Override // m2.b
    public final long n(float f10) {
        return this.f33835a.n(f10);
    }

    @Override // m2.b
    public final long o(long j) {
        return this.f33835a.o(j);
    }

    @Override // m2.b
    public final float w(long j) {
        return this.f33835a.w(j);
    }
}
