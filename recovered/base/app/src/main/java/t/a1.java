package t;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a1 extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y0 f32326b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a1(y0 y0Var, int i4) {
        super(1);
        this.f32325a = i4;
        this.f32326b = y0Var;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        switch (this.f32325a) {
            case 0:
                return new z0(this.f32326b, 0);
            default:
                return new z0(this.f32326b, 1);
        }
    }
}
