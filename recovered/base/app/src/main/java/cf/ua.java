package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class ua extends cg.c {
    public int C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public xe.g f5001a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5002b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5003c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f5004d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f5005e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ wa f5006f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ua(wa waVar, cg.c cVar) {
        super(cVar);
        this.f5006f = waVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f5005e = obj;
        this.C |= Integer.MIN_VALUE;
        return this.f5006f.Q(null, null, 0, false, this);
    }
}
