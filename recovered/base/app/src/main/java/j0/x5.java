package j0;

import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x5 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public y5 f24729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public w5 f24730b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Mutex f24731c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f24732d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y5 f24733e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f24734f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x5(y5 y5Var, cg.c cVar) {
        super(cVar);
        this.f24733e = y5Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f24732d = obj;
        this.f24734f |= Integer.MIN_VALUE;
        return this.f24733e.a(null, this);
    }
}
