package androidx.room;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j1 extends cg.c {
    public final /* synthetic */ m1 C;
    public int D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public x f1654a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f1655b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String[] f1656c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1657d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1658e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f1659f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(m1 m1Var, cg.c cVar) {
        super(cVar);
        this.C = m1Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f1659f = obj;
        this.D |= Integer.MIN_VALUE;
        return m1.d(this.C, null, 0, this);
    }
}
