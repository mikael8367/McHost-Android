package xg;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class s extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.room.l f36171a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f36172b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.room.l f36173c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f36174d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(androidx.room.l lVar, ag.c cVar) {
        super(cVar);
        this.f36173c = lVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f36172b = obj;
        this.f36174d |= Integer.MIN_VALUE;
        return this.f36173c.emit(null, this);
    }
}
