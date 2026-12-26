package df;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class d4 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f19819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f19820b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l4 f19821c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f19822d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d4(l4 l4Var, cg.c cVar) {
        super(cVar);
        this.f19821c = l4Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f19820b = obj;
        this.f19822d |= Integer.MIN_VALUE;
        return l4.p(this.f19821c, null, null, this);
    }
}
