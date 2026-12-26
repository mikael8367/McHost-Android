package ve;

import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n extends cg.c {
    public long C;
    public /* synthetic */ Object D;
    public final /* synthetic */ d0 E;
    public int F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f34383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Mutex f34384b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f34385c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d0 f34386d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f34387e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f34388f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(d0 d0Var, cg.c cVar) {
        super(cVar);
        this.E = d0Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.D = obj;
        this.F |= Integer.MIN_VALUE;
        return this.E.c(null, this);
    }
}
