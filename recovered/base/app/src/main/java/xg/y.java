package xg;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class y extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f36211a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b5.k f36212b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f36213c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(b5.k kVar, ag.c cVar) {
        super(cVar);
        this.f36212b = kVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f36211a = obj;
        this.f36213c |= Integer.MIN_VALUE;
        return this.f36212b.emit(null, this);
    }
}
