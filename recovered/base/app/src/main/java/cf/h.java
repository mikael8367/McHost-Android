package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ug.i1 f3830b;

    public /* synthetic */ h(ug.i1 i1Var, int i4) {
        this.f3829a = i4;
        this.f3830b = i1Var;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f3829a) {
            case 0:
                ug.i1 i1Var = this.f3830b;
                return Boolean.valueOf((i1Var == null || i1Var.isActive()) ? false : true);
            case 1:
                ug.i1 i1Var2 = this.f3830b;
                return Boolean.valueOf((i1Var2 == null || i1Var2.isActive()) ? false : true);
            default:
                ug.i1 i1Var3 = this.f3830b;
                return Boolean.valueOf((i1Var3 == null || i1Var3.isActive()) ? false : true);
        }
    }
}
