package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class fa extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f3688a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f3689b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ wa f3690c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3691d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fa(wa waVar, cg.c cVar) {
        super(cVar);
        this.f3690c = waVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f3689b = obj;
        this.f3691d |= Integer.MIN_VALUE;
        return this.f3690c.D(null, null, this);
    }
}
