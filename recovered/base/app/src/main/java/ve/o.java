package ve;

import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o extends cg.c {
    public final /* synthetic */ d0 C;
    public int D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f34389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f34390b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Mutex f34391c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d0 f34392d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f34393e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f34394f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(d0 d0Var, cg.c cVar) {
        super(cVar);
        this.C = d0Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f34394f = obj;
        this.D |= Integer.MIN_VALUE;
        return this.C.d(0L, this);
    }
}
