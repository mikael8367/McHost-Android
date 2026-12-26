package mi;

import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class n implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f28220b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ x f28221c;

    public /* synthetic */ n(p pVar, x xVar, int i4) {
        this.f28219a = i4;
        this.f28220b = pVar;
        this.f28221c = xVar;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        m mVar;
        int i4 = this.f28219a;
        x xVar = this.f28221c;
        p pVar = this.f28220b;
        switch (i4) {
            case 0:
                b0 b0Var = pVar.f28225b;
                b0 b0Var2 = b0.f28192b;
                if (b0Var.ordinal() > 1) {
                    mVar = new m(true);
                } else {
                    k kVar = new k(true);
                    kVar.f28215c = null;
                    mVar = kVar;
                }
                return new o(mVar, xVar);
            default:
                return new o(new p(pVar.f28225b), xVar);
        }
    }
}
