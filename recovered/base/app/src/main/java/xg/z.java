package xg;

/* JADX INFO: loaded from: classes2.dex */
public final class z extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f36218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f36219b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.room.m f36220c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.room.l f36221d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(androidx.room.m mVar, ag.c cVar) {
        super(cVar);
        this.f36220c = mVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f36218a = obj;
        this.f36219b |= Integer.MIN_VALUE;
        return this.f36220c.collect(null, this);
    }
}
