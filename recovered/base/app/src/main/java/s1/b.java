package s1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b extends kotlin.jvm.internal.n implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31794a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f31795b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(c cVar, int i4) {
        super(0);
        this.f31794a = i4;
        this.f31795b = cVar;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f31794a) {
            case 0:
                this.f31795b.B0();
                break;
            default:
                c cVar = this.f31795b;
                x0.m mVar = cVar.J;
                kotlin.jvm.internal.m.d(mVar, "null cannot be cast to non-null type androidx.compose.ui.modifier.ModifierLocalConsumer");
                ((r1.c) mVar).l(cVar);
                break;
        }
        return vf.r.f34459a;
    }
}
