package androidx.room;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f1745a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v f1746b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1747c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(v vVar, cg.c cVar) {
        super(cVar);
        this.f1746b = vVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        this.f1745a = obj;
        this.f1747c |= Integer.MIN_VALUE;
        this.f1746b.a(null, this);
        return bg.a.f2840a;
    }
}
