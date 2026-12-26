package r4;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31358a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a0 f31359b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n(a0 a0Var, int i4) {
        super(1);
        this.f31358a = i4;
        this.f31359b = a0Var;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        switch (this.f31358a) {
            case 0:
                v destination = (v) obj;
                kotlin.jvm.internal.m.f(destination, "destination");
                return Boolean.valueOf(!this.f31359b.f31283m.containsKey(Integer.valueOf(destination.f31393f)));
            default:
                v destination2 = (v) obj;
                kotlin.jvm.internal.m.f(destination2, "destination");
                return Boolean.valueOf(!this.f31359b.f31283m.containsKey(Integer.valueOf(destination2.f31393f)));
        }
    }
}
