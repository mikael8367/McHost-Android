package cf;

import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class f9 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Mutex f3682a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3683b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f3684c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f3685d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h9 f3686e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3687f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f9(h9 h9Var, cg.c cVar) {
        super(cVar);
        this.f3686e = h9Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f3685d = obj;
        this.f3687f |= Integer.MIN_VALUE;
        return this.f3686e.k(this);
    }
}
