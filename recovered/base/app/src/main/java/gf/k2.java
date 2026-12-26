package gf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class k2 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f22530a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f22531b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l2 f22532c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f22533d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k2(l2 l2Var, cg.c cVar) {
        super(cVar);
        this.f22532c = l2Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f22531b = obj;
        this.f22533d |= Integer.MIN_VALUE;
        return l2.h(this.f22532c, this);
    }
}
