package gf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class a2 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ve.h f22297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f22298b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l2 f22299c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f22300d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(l2 l2Var, cg.c cVar) {
        super(cVar);
        this.f22299c = l2Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f22298b = obj;
        this.f22300d |= Integer.MIN_VALUE;
        return l2.g(this.f22299c, this);
    }
}
