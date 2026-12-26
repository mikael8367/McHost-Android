package gf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class n0 extends kotlin.jvm.internal.k implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f22668a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(String str) {
        super(0, kotlin.jvm.internal.l.class, "idle", "prefetchPaperFirstStart$idle(Ljava/lang/String;)Z", 0);
        this.f22668a = str;
    }

    @Override // kg.a
    public final Object invoke() {
        return Boolean.valueOf(z.e(this.f22668a));
    }
}
