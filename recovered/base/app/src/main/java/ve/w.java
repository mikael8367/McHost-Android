package ve;

import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Mutex f34425a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f34426b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f34427c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f34428d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d0 f34429e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f34430f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(d0 d0Var, cg.c cVar) {
        super(cVar);
        this.f34429e = d0Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f34428d = obj;
        this.f34430f |= Integer.MIN_VALUE;
        return this.f34429e.o(this);
    }
}
