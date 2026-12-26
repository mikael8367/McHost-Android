package u;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l1 extends kotlin.jvm.internal.n implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n1 f33126b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l1(n1 n1Var, int i4) {
        super(0);
        this.f33125a = i4;
        this.f33126b = n1Var;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f33125a) {
            case 0:
                return Float.valueOf(this.f33126b.f33134a.h());
            case 1:
                return Float.valueOf(this.f33126b.f33137d.h());
            case 2:
                return Boolean.valueOf(this.f33126b.f33134a.h() > 0);
            default:
                n1 n1Var = this.f33126b;
                return Boolean.valueOf(n1Var.f33134a.h() < n1Var.f33137d.h());
        }
    }
}
