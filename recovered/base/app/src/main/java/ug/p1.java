package ug;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class p1 extends l1 {
    public final /* synthetic */ t1 C;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f33591e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ch.f f33592f;

    public /* synthetic */ p1(t1 t1Var, ch.f fVar, int i4) {
        this.f33591e = i4;
        this.C = t1Var;
        this.f33592f = fVar;
    }

    @Override // ug.l1
    public final boolean j() {
        switch (this.f33591e) {
        }
        return false;
    }

    @Override // ug.l1
    public final void k(Throwable th2) {
        switch (this.f33591e) {
            case 0:
                t1 t1Var = this.C;
                t1Var.getClass();
                Object objN = t1.f33601a.get(t1Var);
                if (!(objN instanceof w)) {
                    objN = e0.N(objN);
                }
                ((ch.e) this.f33592f).h(t1Var, objN);
                break;
            default:
                ((ch.e) this.f33592f).h(this.C, vf.r.f34459a);
                break;
        }
    }
}
