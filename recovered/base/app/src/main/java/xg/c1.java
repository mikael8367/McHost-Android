package xg;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class c1 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f36058a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.room.l f36059b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f36060c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(androidx.room.l lVar, ag.c cVar) {
        super(cVar);
        this.f36059b = lVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f36058a = obj;
        this.f36060c |= Integer.MIN_VALUE;
        return this.f36059b.a(0, this);
    }
}
