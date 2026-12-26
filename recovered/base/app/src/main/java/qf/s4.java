package qf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class s4 extends cg.c {
    public int C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f31004a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f31005b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public af.i1 f31006c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public kg.c f31007d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f31008e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c f31009f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s4(c cVar, cg.c cVar2) {
        super(cVar2);
        this.f31009f = cVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f31008e = obj;
        this.C |= Integer.MIN_VALUE;
        return this.f31009f.e(false, false, null, null, null, this);
    }
}
