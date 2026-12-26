package e1;

import cf.l3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f20487b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o(p pVar, int i4) {
        super(1);
        this.f20486a = i4;
        this.f20487b = pVar;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        switch (this.f20486a) {
            case 0:
                double dDoubleValue = ((Number) obj).doubleValue();
                p pVar = this.f20487b;
                return Double.valueOf(pVar.f20498n.d(l3.l(dDoubleValue, pVar.f20490e, pVar.f20491f)));
            default:
                double dDoubleValue2 = ((Number) obj).doubleValue();
                p pVar2 = this.f20487b;
                return Double.valueOf(l3.l(pVar2.f20495k.d(dDoubleValue2), pVar2.f20490e, pVar2.f20491f));
        }
    }
}
