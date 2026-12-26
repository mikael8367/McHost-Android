package b5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f2066a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2067b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public xg.h f2068c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f2069d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k kVar, ag.c cVar) {
        super(cVar);
        this.f2069d = kVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f2066a = obj;
        this.f2067b |= Integer.MIN_VALUE;
        return this.f2069d.emit(null, this);
    }
}
