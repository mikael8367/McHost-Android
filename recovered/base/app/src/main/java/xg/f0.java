package xg;

/* JADX INFO: loaded from: classes2.dex */
public final class f0 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.room.l f36076a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f36077b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f36078c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.room.l f36079d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f36080e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(androidx.room.l lVar, ag.c cVar) {
        super(cVar);
        this.f36079d = lVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f36077b = obj;
        this.f36078c |= Integer.MIN_VALUE;
        return this.f36079d.emit(null, this);
    }
}
