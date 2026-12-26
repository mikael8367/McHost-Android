package w3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public x f34651a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public dh.b f34652b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f34653c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f34654d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f34655e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(x xVar, cg.c cVar) {
        super(cVar);
        this.f34654d = xVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f34653c = obj;
        this.f34655e |= Integer.MIN_VALUE;
        return x.d(this.f34654d, this);
    }
}
