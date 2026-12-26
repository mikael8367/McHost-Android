package gf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class m2 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f22662a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n2 f22663b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f22664c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m2(n2 n2Var, cg.c cVar) {
        super(cVar);
        this.f22663b = n2Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f22662a = obj;
        this.f22664c |= Integer.MIN_VALUE;
        return this.f22663b.a(null, 0L, null, this);
    }
}
