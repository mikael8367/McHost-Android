package ve;

import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m extends cg.c {
    public final /* synthetic */ d0 C;
    public int D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f34377a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Mutex f34378b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f34379c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f34380d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f34381e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f34382f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(d0 d0Var, cg.c cVar) {
        super(cVar);
        this.C = d0Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f34382f = obj;
        this.D |= Integer.MIN_VALUE;
        return this.C.a(null, false, this);
    }
}
