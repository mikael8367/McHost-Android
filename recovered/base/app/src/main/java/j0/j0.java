package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j0 extends kotlin.jvm.internal.n implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f24245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f24246b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(float f10, float f11) {
        super(2);
        this.f24245a = f10;
        this.f24246b = f11;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        l0.o oVar = (l0.o) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && oVar.E()) {
            oVar.Q();
        } else {
            x.n.a(androidx.compose.foundation.layout.c.m(x0.l.f35300a, this.f24245a, this.f24246b), oVar, 0);
        }
        return vf.r.f34459a;
    }
}
