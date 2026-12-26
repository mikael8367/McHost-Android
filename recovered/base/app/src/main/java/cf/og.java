package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class og extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public jb f4521a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f4522b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f4523c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4524d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public og(d dVar, cg.c cVar) {
        super(cVar);
        this.f4523c = dVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f4522b = obj;
        this.f4524d |= Integer.MIN_VALUE;
        return this.f4523c.q0(null, null, null, null, null, this);
    }
}
