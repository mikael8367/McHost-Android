package d;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b0 extends r {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f18912d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f18913e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b0(Object obj, int i4) {
        super(false);
        this.f18912d = i4;
        this.f18913e = obj;
    }

    @Override // d.r
    public final void a() {
        switch (this.f18912d) {
            case 0:
                ((kg.c) this.f18913e).invoke(this);
                break;
            case 1:
                g4.c0 c0Var = (g4.c0) this.f18913e;
                c0Var.y(true);
                if (!c0Var.f21932h.f18942a) {
                    c0Var.f21931g.c();
                } else {
                    c0Var.N();
                }
                break;
            default:
                ((r4.a0) this.f18913e).l();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(kg.c cVar) {
        super(true);
        this.f18912d = 0;
        this.f18913e = cVar;
    }
}
