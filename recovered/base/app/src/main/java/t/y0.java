package t;

import com.unity3d.services.UnityAdsConstants;
import l0.i1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g0 f32479a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f32480b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l0.a1 f32481c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l0.a1 f32482d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final l0.y0 f32483e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final l0.y0 f32484f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final l0.a1 f32485g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final v0.r f32486h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final v0.r f32487i;
    public final l0.a1 j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final l0.a0 f32488k;

    public y0(g0 g0Var, String str, int i4) {
        this.f32479a = g0Var;
        this.f32480b = str;
        Object objB = b();
        l0.o0 o0Var = l0.o0.f26392e;
        this.f32481c = l0.p.M(objB, o0Var);
        this.f32482d = l0.p.M(new v0(b(), b()), o0Var);
        this.f32483e = l0.p.L(0L);
        this.f32484f = l0.p.L(Long.MIN_VALUE);
        this.f32485g = l0.p.M(Boolean.TRUE, o0Var);
        this.f32486h = new v0.r();
        this.f32487i = new v0.r();
        this.j = l0.p.M(Boolean.FALSE, o0Var);
        this.f32488k = l0.p.D(new s.n(this, 1));
    }

    public final void a(Object obj, l0.o oVar, int i4) {
        int i10;
        oVar.X(-1493585151);
        if ((i4 & 14) == 0) {
            i10 = (oVar.g(obj) ? 4 : 2) | i4;
        } else {
            i10 = i4;
        }
        if ((i4 & 112) == 0) {
            i10 |= oVar.g(this) ? 32 : 16;
        }
        if ((i10 & 91) == 18 && oVar.E()) {
            oVar.Q();
        } else if (!d()) {
            h(obj, oVar, i10 & 126);
            if (!kotlin.jvm.internal.m.a(obj, b()) || this.f32484f.h() != Long.MIN_VALUE || ((Boolean) this.f32485g.getValue()).booleanValue()) {
                oVar.W(1951115890);
                boolean zG = oVar.g(this);
                Object objM = oVar.M();
                if (zG || objM == l0.k.f26310a) {
                    objM = new qf.q0(this, (ag.c) null, 2);
                    oVar.i0(objM);
                }
                oVar.s(false);
                l0.p.h(this, (kg.e) objM, oVar);
            }
        }
        i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new x0(this, obj, i4, 0);
        }
    }

    public final Object b() {
        return this.f32479a.f32384b.getValue();
    }

    public final u0 c() {
        return (u0) this.f32482d.getValue();
    }

    public final boolean d() {
        return ((Boolean) this.j.getValue()).booleanValue();
    }

    public final void e(float f10, long j) {
        long j10;
        l0.y0 y0Var = this.f32484f;
        if (y0Var.h() == Long.MIN_VALUE) {
            y0Var.i(j);
            this.f32479a.f32383a.setValue(Boolean.TRUE);
        }
        this.f32485g.setValue(Boolean.FALSE);
        long jH = j - y0Var.h();
        l0.y0 y0Var2 = this.f32483e;
        y0Var2.i(jH);
        v0.r rVar = this.f32486h;
        int size = rVar.size();
        boolean z2 = true;
        for (int i4 = 0; i4 < size; i4++) {
            w0 w0Var = (w0) rVar.get(i4);
            l0.a1 a1Var = w0Var.f32471e;
            l0.a1 a1Var2 = w0Var.f32471e;
            l0.y0 y0Var3 = w0Var.f32472f;
            if (!((Boolean) a1Var.getValue()).booleanValue()) {
                long jH2 = y0Var2.h();
                if (f10 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    float fH = (jH2 - y0Var3.h()) / f10;
                    if (Float.isNaN(fH)) {
                        throw new IllegalStateException(("Duration scale adjusted time is NaN. Duration scale: " + f10 + ",playTimeNanos: " + jH2 + ", offsetTimeNanos: " + y0Var3.h()).toString());
                    }
                    j10 = (long) fH;
                } else {
                    j10 = w0Var.a().D;
                }
                w0Var.D.setValue(w0Var.a().f(j10));
                w0Var.E = w0Var.a().d(j10);
                if (w0Var.a().e(j10)) {
                    a1Var2.setValue(Boolean.TRUE);
                    y0Var3.i(0L);
                }
            }
            if (!((Boolean) a1Var2.getValue()).booleanValue()) {
                z2 = false;
            }
        }
        v0.r rVar2 = this.f32487i;
        int size2 = rVar2.size();
        for (int i10 = 0; i10 < size2; i10++) {
            y0 y0Var4 = (y0) rVar2.get(i10);
            if (!kotlin.jvm.internal.m.a(y0Var4.f32481c.getValue(), y0Var4.b())) {
                y0Var4.e(f10, y0Var2.h());
            }
            if (!kotlin.jvm.internal.m.a(y0Var4.f32481c.getValue(), y0Var4.b())) {
                z2 = false;
            }
        }
        if (z2) {
            f();
        }
    }

    public final void f() {
        this.f32484f.i(Long.MIN_VALUE);
        g0 g0Var = this.f32479a;
        if (g0Var != null) {
            g0Var.f32384b.setValue(this.f32481c.getValue());
        }
        this.f32483e.i(0L);
        g0Var.f32383a.setValue(Boolean.FALSE);
    }

    public final void g(Object obj, Object obj2) {
        this.f32484f.i(Long.MIN_VALUE);
        g0 g0Var = this.f32479a;
        g0Var.f32383a.setValue(Boolean.FALSE);
        boolean zD = d();
        l0.a1 a1Var = this.f32481c;
        if (!zD || !kotlin.jvm.internal.m.a(b(), obj) || !kotlin.jvm.internal.m.a(a1Var.getValue(), obj2)) {
            if (!kotlin.jvm.internal.m.a(b(), obj)) {
                g0Var.f32384b.setValue(obj);
            }
            a1Var.setValue(obj2);
            this.j.setValue(Boolean.TRUE);
            this.f32482d.setValue(new v0(obj, obj2));
        }
        v0.r rVar = this.f32487i;
        int size = rVar.size();
        for (int i4 = 0; i4 < size; i4++) {
            y0 y0Var = (y0) rVar.get(i4);
            kotlin.jvm.internal.m.d(y0Var, "null cannot be cast to non-null type androidx.compose.animation.core.Transition<kotlin.Any>");
            if (y0Var.d()) {
                y0Var.g(y0Var.b(), y0Var.f32481c.getValue());
            }
        }
        v0.r rVar2 = this.f32486h;
        int size2 = rVar2.size();
        for (int i10 = 0; i10 < size2; i10++) {
            w0 w0Var = (w0) rVar2.get(i10);
            w0Var.D.setValue(w0Var.a().f(0L));
            w0Var.E = w0Var.a().d(0L);
        }
    }

    public final void h(Object obj, l0.o oVar, int i4) {
        oVar.X(-583974681);
        int i10 = (i4 & 14) == 0 ? (oVar.g(obj) ? 4 : 2) | i4 : i4;
        if ((i4 & 112) == 0) {
            i10 |= oVar.g(this) ? 32 : 16;
        }
        if ((i10 & 91) == 18 && oVar.E()) {
            oVar.Q();
        } else if (!d()) {
            l0.a1 a1Var = this.f32481c;
            if (!kotlin.jvm.internal.m.a(a1Var.getValue(), obj)) {
                this.f32482d.setValue(new v0(a1Var.getValue(), obj));
                if (!kotlin.jvm.internal.m.a(b(), a1Var.getValue())) {
                    g0 g0Var = this.f32479a;
                    if (g0Var == null) {
                        throw new IllegalStateException("Can only update the current state with MutableTransitionState");
                    }
                    g0Var.f32384b.setValue(a1Var.getValue());
                }
                a1Var.setValue(obj);
                if (this.f32484f.h() == Long.MIN_VALUE) {
                    this.f32485g.setValue(Boolean.TRUE);
                }
                v0.r rVar = this.f32486h;
                int size = rVar.size();
                for (int i11 = 0; i11 < size; i11++) {
                    ((w0) rVar.get(i11)).C.setValue(Boolean.TRUE);
                }
            }
        }
        i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new x0(this, obj, i4, 1);
        }
    }

    public final String toString() {
        v0.r rVar = this.f32486h;
        int size = rVar.size();
        String str = "Transition animation values: ";
        for (int i4 = 0; i4 < size; i4++) {
            str = str + ((w0) rVar.get(i4)) + ", ";
        }
        return str;
    }
}
