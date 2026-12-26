package ug;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class n1 extends l1 {
    public final q C;
    public final Object D;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final t1 f33581e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final o1 f33582f;

    public n1(t1 t1Var, o1 o1Var, q qVar, Object obj) {
        this.f33581e = t1Var;
        this.f33582f = o1Var;
        this.C = qVar;
        this.D = obj;
    }

    @Override // ug.l1
    public final boolean j() {
        return false;
    }

    @Override // ug.l1
    public final void k(Throwable th2) {
        q qVar = this.C;
        q qVarJ = t1.J(qVar);
        t1 t1Var = this.f33581e;
        o1 o1Var = this.f33582f;
        Object obj = this.D;
        if (qVarJ == null || !t1Var.T(o1Var, qVarJ, obj)) {
            o1Var.f33589a.d(new zg.i(2), 2);
            q qVarJ2 = t1.J(qVar);
            if (qVarJ2 == null || !t1Var.T(o1Var, qVarJ2, obj)) {
                t1Var.j(t1Var.u(o1Var, obj));
            }
        }
    }
}
