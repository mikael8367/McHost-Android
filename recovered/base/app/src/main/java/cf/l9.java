package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class l9 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f4236a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f4237b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f4238c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wa f4239d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4240e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l9(wa waVar, cg.c cVar) {
        super(cVar);
        this.f4239d = waVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f4238c = obj;
        this.f4240e |= Integer.MIN_VALUE;
        return this.f4239d.h(null, null, null, false, this);
    }
}
