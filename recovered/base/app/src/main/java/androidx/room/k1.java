package androidx.room;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k1 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a5.a f1669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f1670b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m1 f1671c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1672d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(m1 m1Var, cg.c cVar) {
        super(cVar);
        this.f1671c = m1Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f1670b = obj;
        this.f1672d |= Integer.MIN_VALUE;
        return this.f1671c.f(this);
    }
}
