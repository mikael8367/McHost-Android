package f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t0 extends kotlin.jvm.internal.n implements kg.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w0 f21447a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(w0 w0Var) {
        super(6);
        this.f21447a = w0Var;
    }

    @Override // kg.i
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        q1.r rVar = (q1.r) obj2;
        long j = ((c1.c) obj3).f2940a;
        long j10 = ((c1.c) obj4).f2940a;
        w0 w0Var = this.f21447a;
        long jA = w0.a(w0Var, rVar, j);
        long jA2 = w0.a(w0Var, rVar, j10);
        w0Var.j(zBooleanValue);
        return Boolean.valueOf(w0Var.m(jA, jA2, ((Boolean) obj5).booleanValue(), (t) obj6));
    }
}
