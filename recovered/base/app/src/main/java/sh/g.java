package sh;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final th.c f32242c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f32243a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final oj.a f32244b;

    static {
        th.c cVar = new th.c(new e(true));
        f32242c = cVar;
        cVar.f33026a = Integer.MAX_VALUE;
    }

    public g(a aVar, oj.a aVar2) {
        this.f32243a = aVar;
        this.f32244b = aVar2;
    }

    public abstract void a();
}
