package xg;

/* JADX INFO: loaded from: classes2.dex */
public final class q extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f36162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f36163b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p f36164c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p f36165d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public h f36166e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(p pVar, ag.c cVar) {
        super(cVar);
        this.f36164c = pVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f36162a = obj;
        this.f36163b |= Integer.MIN_VALUE;
        return this.f36164c.collect(null, this);
    }
}
