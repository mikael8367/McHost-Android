package af;

import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t extends cg.c {
    public int C;
    public /* synthetic */ Object D;
    public final /* synthetic */ x E;
    public int F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f831a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f832b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f833c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Mutex f834d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f835e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f836f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(x xVar, cg.c cVar) {
        super(cVar);
        this.E = xVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.D = obj;
        this.F |= Integer.MIN_VALUE;
        return this.E.k(null, null, 0, 0, null, this);
    }
}
