package df;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class u extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f20193a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v f20194b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f20195c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(v vVar, cg.c cVar) {
        super(cVar);
        this.f20194b = vVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f20193a = obj;
        this.f20195c |= Integer.MIN_VALUE;
        return this.f20194b.i(null, 0, null, this);
    }
}
