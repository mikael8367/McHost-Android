package qf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class n4 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j1 f30847a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p4 f30848b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f30849c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o4 f30850d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f30851e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n4(o4 o4Var, cg.c cVar) {
        super(cVar);
        this.f30850d = o4Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f30849c = obj;
        this.f30851e |= Integer.MIN_VALUE;
        return this.f30850d.e(null, null, this);
    }
}
