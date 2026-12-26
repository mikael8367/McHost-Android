package androidx.room;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e1 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f1602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f1603b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f1 f1604c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1605d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(f1 f1Var, ag.c cVar) {
        super(cVar);
        this.f1604c = f1Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f1603b = obj;
        this.f1605d |= Integer.MIN_VALUE;
        return this.f1604c.a(null, this);
    }
}
