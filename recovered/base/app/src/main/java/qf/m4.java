package qf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class m4 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f30829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f30830b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ o4 f30831c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f30832d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m4(o4 o4Var, cg.c cVar) {
        super(cVar);
        this.f30831c = o4Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f30830b = obj;
        this.f30832d |= Integer.MIN_VALUE;
        return this.f30831c.d(null, this);
    }
}
