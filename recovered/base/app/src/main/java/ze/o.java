package ze;

import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o extends cg.c {
    public int C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f37401a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Mutex f37402b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f37403c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f37404d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f37405e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u f37406f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(u uVar, cg.c cVar) {
        super(cVar);
        this.f37406f = uVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f37405e = obj;
        this.C |= Integer.MIN_VALUE;
        return this.f37406f.c(null, this);
    }
}
