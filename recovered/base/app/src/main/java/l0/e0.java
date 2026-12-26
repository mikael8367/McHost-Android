package l0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e0 extends g1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b2 f26259b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(kg.a aVar) {
        super(aVar);
        o0 o0Var = o0.f26392e;
        this.f26259b = o0Var;
    }

    @Override // l0.g1
    public final h2 b(Object obj, h2 h2Var) {
        if (h2Var == null || !(h2Var instanceof t0)) {
            return p.M(obj, this.f26259b);
        }
        ((t0) h2Var).setValue(obj);
        return h2Var;
    }
}
