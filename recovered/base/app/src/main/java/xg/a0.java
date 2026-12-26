package xg;

/* JADX INFO: loaded from: classes2.dex */
public final class a0 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.room.l f36041a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f36042b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f36043c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.room.l f36044d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f36045e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(androidx.room.l lVar, ag.c cVar) {
        super(cVar);
        this.f36044d = lVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f36042b = obj;
        this.f36043c |= Integer.MIN_VALUE;
        return this.f36044d.emit(null, this);
    }
}
