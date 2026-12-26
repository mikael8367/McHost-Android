package t1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g1 extends kotlin.jvm.internal.n implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f32573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f5.f f32574b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f32575c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(boolean z2, f5.f fVar, String str) {
        super(0);
        this.f32573a = z2;
        this.f32574b = fVar;
        this.f32575c = str;
    }

    @Override // kg.a
    public final Object invoke() {
        if (this.f32573a) {
            f5.f fVar = this.f32574b;
            fVar.getClass();
            String key = this.f32575c;
            kotlin.jvm.internal.m.f(key, "key");
            fVar.f21596a.b(key);
        }
        return vf.r.f34459a;
    }
}
