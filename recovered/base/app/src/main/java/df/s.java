package df;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class s extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f20160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v f20161b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f20162c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(v vVar, cg.c cVar) {
        super(cVar);
        this.f20161b = vVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f20160a = obj;
        this.f20162c |= Integer.MIN_VALUE;
        Object objE = this.f20161b.e(null, this);
        return objE == bg.a.f2840a ? objE : new vf.i(objE);
    }
}
