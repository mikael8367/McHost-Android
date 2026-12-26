package y;

import u.x0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public v f36347a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public x0 f36348b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public cg.i f36349c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f36350d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v f36351e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f36352f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(v vVar, cg.c cVar) {
        super(cVar);
        this.f36351e = vVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f36350d = obj;
        this.f36352f |= Integer.MIN_VALUE;
        return this.f36351e.e(null, null, this);
    }
}
