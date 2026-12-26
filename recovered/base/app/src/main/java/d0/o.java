package d0;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o extends kotlin.jvm.internal.n implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f19149b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o(l0.t0 t0Var, int i4) {
        super(0);
        this.f19148a = i4;
        this.f19149b = t0Var;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f19148a) {
            case 0:
                return (List) this.f19149b.getValue();
            case 1:
                Boolean bool = (Boolean) this.f19149b.getValue();
                bool.getClass();
                return bool;
            case 2:
                kg.a aVar = (kg.a) this.f19149b.getValue();
                if (aVar != null) {
                    aVar.invoke();
                }
                return vf.r.f34459a;
            case 3:
                return new y.f((kg.c) this.f19149b.getValue());
            default:
                return (y.k) ((kg.a) this.f19149b.getValue()).invoke();
        }
    }
}
