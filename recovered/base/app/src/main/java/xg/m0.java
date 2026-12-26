package xg;

/* JADX INFO: loaded from: classes2.dex */
public final class m0 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f36137a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f36138b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.room.l f36139c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f36140d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public h f36141e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(androidx.room.l lVar, ag.c cVar) {
        super(cVar);
        this.f36139c = lVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f36137a = obj;
        this.f36138b |= Integer.MIN_VALUE;
        return this.f36139c.emit(null, this);
    }
}
