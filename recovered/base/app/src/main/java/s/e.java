package s;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f31707b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(Object obj, int i4) {
        super(1);
        this.f31706a = i4;
        this.f31707b = obj;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        switch (this.f31706a) {
            case 0:
                return Boolean.valueOf(kotlin.jvm.internal.m.a(obj, this.f31707b));
            default:
                ((Number) obj).intValue();
                return this.f31707b;
        }
    }
}
