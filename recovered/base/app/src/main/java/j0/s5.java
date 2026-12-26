package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s5 extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v5 f24559b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s5(v5 v5Var, int i4) {
        super(1);
        this.f24558a = i4;
        this.f24559b = v5Var;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        switch (this.f24558a) {
            case 0:
                y1.j jVar = (y1.j) obj;
                y1.s.e(jVar);
                jVar.d(y1.i.f36415s, new y1.a(null, new a2.a(this.f24559b, 19)));
                return vf.r.f34459a;
            default:
                return Boolean.valueOf(kotlin.jvm.internal.m.a(((a2) obj).f23914a, this.f24559b));
        }
    }
}
