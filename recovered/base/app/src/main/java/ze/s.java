package ze;

import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s extends cg.c {
    public final /* synthetic */ u C;
    public int D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f37442a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Mutex f37443b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f37444c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f37445d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f37446e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f37447f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(u uVar, cg.c cVar) {
        super(cVar);
        this.C = uVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f37447f = obj;
        this.D |= Integer.MIN_VALUE;
        return this.C.n(null, false, this);
    }
}
