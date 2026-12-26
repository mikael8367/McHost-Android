package xg;

/* JADX INFO: loaded from: classes2.dex */
public final class t extends cg.c {
    public long C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f36176a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f36177b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.room.m f36178c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.room.m f36179d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public h f36180e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Throwable f36181f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(androidx.room.m mVar, ag.c cVar) {
        super(cVar);
        this.f36178c = mVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f36176a = obj;
        this.f36177b |= Integer.MIN_VALUE;
        return this.f36178c.collect(null, this);
    }
}
