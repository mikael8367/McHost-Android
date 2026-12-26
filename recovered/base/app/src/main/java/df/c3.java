package df;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class c3 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public xe.i f19791a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f19792b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d3 f19793c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f19794d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c3(d3 d3Var, ag.c cVar) {
        super(cVar);
        this.f19793c = d3Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f19792b = obj;
        this.f19794d |= Integer.MIN_VALUE;
        return this.f19793c.emit(null, this);
    }
}
