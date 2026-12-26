package ch;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class d extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f5479a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f5480b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f5481c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5482d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar, cg.c cVar) {
        super(cVar);
        this.f5481c = eVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f5480b = obj;
        this.f5482d |= Integer.MIN_VALUE;
        return this.f5481c.d(this);
    }
}
