package ve;

import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Mutex f34413a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f34414b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f34415c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f34416d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d0 f34417e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f34418f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(d0 d0Var, cg.c cVar) {
        super(cVar);
        this.f34417e = d0Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f34416d = obj;
        this.f34418f |= Integer.MIN_VALUE;
        return this.f34417e.l(this);
    }
}
