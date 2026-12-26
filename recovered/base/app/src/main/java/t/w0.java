package t;

import l0.h2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w0 implements h2 {
    public final l0.a1 C;
    public final l0.a1 D;
    public n E;
    public final k0 F;
    public final /* synthetic */ y0 G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c1 f32467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l0.a1 f32468b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l0.a1 f32469c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l0.a1 f32470d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final l0.a1 f32471e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final l0.y0 f32472f;

    /* JADX WARN: Type inference failed for: r10v3, types: [java.lang.Object, java.util.Map] */
    public w0(y0 y0Var, Object obj, n nVar, c1 c1Var) {
        this.G = y0Var;
        this.f32467a = c1Var;
        l0.o0 o0Var = l0.o0.f26392e;
        l0.a1 a1VarM = l0.p.M(obj, o0Var);
        this.f32468b = a1VarM;
        Object objInvoke = null;
        this.f32469c = l0.p.M(c.o(7, null), o0Var);
        this.f32470d = l0.p.M(new r0(d(), c1Var, obj, a1VarM.getValue(), nVar), o0Var);
        this.f32471e = l0.p.M(Boolean.TRUE, o0Var);
        this.f32472f = l0.p.L(0L);
        this.C = l0.p.M(Boolean.FALSE, o0Var);
        this.D = l0.p.M(obj, o0Var);
        this.E = nVar;
        Float f10 = (Float) h1.f32387a.get(c1Var);
        if (f10 != null) {
            float fFloatValue = f10.floatValue();
            n nVar2 = (n) c1Var.f32354a.invoke(obj);
            int iB = nVar2.b();
            for (int i4 = 0; i4 < iB; i4++) {
                nVar2.e(i4, fFloatValue);
            }
            objInvoke = this.f32467a.f32355b.invoke(nVar2);
        }
        this.F = c.o(3, objInvoke);
    }

    public static void e(w0 w0Var, Object obj, boolean z2, int i4) {
        if ((i4 & 1) != 0) {
            obj = w0Var.D.getValue();
        }
        Object obj2 = obj;
        int i10 = i4 & 2;
        if (i10 != 0) {
            z2 = false;
        }
        w wVarD = (!z2 || (w0Var.d() instanceof k0)) ? w0Var.d() : w0Var.F;
        w0Var.f32470d.setValue(new r0(wVarD, w0Var.f32467a, obj2, w0Var.f32468b.getValue(), w0Var.E));
        y0 y0Var = w0Var.G;
        l0.a1 a1Var = y0Var.f32485g;
        a1Var.setValue(Boolean.TRUE);
        if (y0Var.d()) {
            v0.r rVar = y0Var.f32486h;
            int size = rVar.size();
            long jMax = 0;
            for (int i11 = 0; i11 < size; i11++) {
                w0 w0Var2 = (w0) rVar.get(i11);
                jMax = Math.max(jMax, w0Var2.a().D);
                w0Var2.D.setValue(w0Var2.a().f(0L));
                w0Var2.E = w0Var2.a().d(0L);
            }
            a1Var.setValue(Boolean.FALSE);
        }
    }

    public final r0 a() {
        return (r0) this.f32470d.getValue();
    }

    public final w d() {
        return (w) this.f32469c.getValue();
    }

    public final void f(Object obj, Object obj2, w wVar) {
        this.f32468b.setValue(obj2);
        this.f32469c.setValue(wVar);
        if (kotlin.jvm.internal.m.a(a().f32450c, obj) && kotlin.jvm.internal.m.a(a().f32451d, obj2)) {
            return;
        }
        e(this, obj, false, 2);
    }

    public final void g(Object obj, w wVar) {
        l0.a1 a1Var = this.f32468b;
        boolean zA = kotlin.jvm.internal.m.a(a1Var.getValue(), obj);
        l0.a1 a1Var2 = this.C;
        if (!zA || ((Boolean) a1Var2.getValue()).booleanValue()) {
            a1Var.setValue(obj);
            this.f32469c.setValue(wVar);
            l0.a1 a1Var3 = this.f32471e;
            e(this, null, !((Boolean) a1Var3.getValue()).booleanValue(), 1);
            Boolean bool = Boolean.FALSE;
            a1Var3.setValue(bool);
            this.f32472f.i(this.G.f32483e.h());
            a1Var2.setValue(bool);
        }
    }

    @Override // l0.h2
    public final Object getValue() {
        return this.D.getValue();
    }

    public final String toString() {
        return "current value: " + this.D.getValue() + ", target: " + this.f32468b.getValue() + ", spec: " + d();
    }
}
