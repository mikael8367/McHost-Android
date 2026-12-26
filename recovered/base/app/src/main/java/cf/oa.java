package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class oa extends cg.c {
    public final /* synthetic */ wa C;
    public int D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f4501a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ke f4502b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public xd f4503c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public wa f4504d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4505e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f4506f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oa(wa waVar, cg.c cVar) {
        super(cVar);
        this.C = waVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f4506f = obj;
        this.D |= Integer.MIN_VALUE;
        return this.C.L(null, null, 0, null, null, this);
    }
}
