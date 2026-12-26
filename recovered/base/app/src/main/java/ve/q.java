package ve;

import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q extends cg.c {
    public int C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Mutex f34401a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d0 f34402b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f34403c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f34404d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f34405e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d0 f34406f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(d0 d0Var, cg.c cVar) {
        super(cVar);
        this.f34406f = d0Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f34405e = obj;
        this.C |= Integer.MIN_VALUE;
        return this.f34406f.g(this);
    }
}
