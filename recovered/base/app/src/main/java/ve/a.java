package ve;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kotlin.jvm.internal.x f34286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f34287b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f34288c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f34289d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(f fVar, cg.c cVar) {
        super(cVar);
        this.f34288c = fVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f34287b = obj;
        this.f34289d |= Integer.MIN_VALUE;
        return this.f34288c.a(this);
    }
}
