package gd;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f22263a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m f22264b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f22265c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(m mVar, cg.c cVar) {
        super(cVar);
        this.f22264b = mVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f22263a = obj;
        this.f22265c |= Integer.MIN_VALUE;
        return this.f22264b.c(null, this);
    }
}
