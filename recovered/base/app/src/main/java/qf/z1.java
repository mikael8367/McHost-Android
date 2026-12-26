package qf;

import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class z1 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Mutex f31161a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f31162b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f31163c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p2 f31164d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f31165e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(p2 p2Var, cg.c cVar) {
        super(cVar);
        this.f31164d = p2Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f31163c = obj;
        this.f31165e |= Integer.MIN_VALUE;
        return this.f31164d.f(this);
    }
}
