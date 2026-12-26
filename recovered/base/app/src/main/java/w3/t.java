package w3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public x f34661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f34662b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f34663c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f34664d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f34665e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(x xVar, cg.c cVar) {
        super(cVar);
        this.f34664d = xVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f34663c = obj;
        this.f34665e |= Integer.MIN_VALUE;
        return this.f34664d.h(this);
    }
}
