package w3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public x f34666a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public y0 f34667b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f34668c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f34669d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x f34670e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f34671f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(x xVar, ag.c cVar) {
        super(cVar);
        this.f34670e = xVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f34669d = obj;
        this.f34671f |= Integer.MIN_VALUE;
        return x.e(this.f34670e, false, this);
    }
}
