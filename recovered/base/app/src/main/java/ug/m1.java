package ug;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class m1 extends m {
    public final t1 E;

    public m1(ag.c cVar, t1 t1Var) {
        super(1, cVar);
        this.E = t1Var;
    }

    @Override // ug.m
    public final Throwable q(t1 t1Var) {
        Throwable thB;
        t1 t1Var2 = this.E;
        t1Var2.getClass();
        Object obj = t1.f33601a.get(t1Var2);
        if (!(obj instanceof o1) || (thB = ((o1) obj).b()) == null) {
            return obj instanceof w ? ((w) obj).f33614a : t1Var.getCancellationException();
        }
        return thB;
    }

    @Override // ug.m
    public final String y() {
        return "AwaitContinuation";
    }
}
