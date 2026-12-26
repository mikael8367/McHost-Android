package ve;

/* JADX INFO: loaded from: classes.dex */
public final class e extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f34340a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f34341b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.room.l f34342c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(androidx.room.l lVar, ag.c cVar) {
        super(cVar);
        this.f34342c = lVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f34340a = obj;
        this.f34341b |= Integer.MIN_VALUE;
        return this.f34342c.emit(null, this);
    }
}
