package ve;

import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c0 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Mutex f34307a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f34308b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f34309c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f34310d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d0 f34311e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f34312f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(d0 d0Var, cg.c cVar) {
        super(cVar);
        this.f34311e = d0Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f34310d = obj;
        this.f34312f |= Integer.MIN_VALUE;
        return this.f34311e.t(this);
    }
}
