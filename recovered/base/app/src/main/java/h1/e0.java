package h1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e0 extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f0 f22955b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e0(f0 f0Var, int i4) {
        super(1);
        this.f22954a = i4;
        this.f22955b = f0Var;
    }

    /* JADX WARN: Type inference failed for: r10v3, types: [kg.a, kotlin.jvm.internal.n] */
    @Override // kg.c
    public final Object invoke(Object obj) {
        switch (this.f22954a) {
            case 0:
                f0 f0Var = this.f22955b;
                f0Var.f22969d = true;
                f0Var.f22971f.invoke();
                break;
            default:
                f1.d dVar = (f1.d) obj;
                f0 f0Var2 = this.f22955b;
                c cVar = f0Var2.f22967b;
                float f10 = f0Var2.f22975k;
                float f11 = f0Var2.f22976l;
                long j = c1.c.f2936b;
                com.google.android.gms.internal.p000firebaseauthapi.f fVarZ = dVar.Z();
                long jI = fVarZ.i();
                fVarZ.h().g();
                ((r8.i) fVarZ.f16406b).j(f10, f11, j);
                cVar.a(dVar);
                fVarZ.h().q();
                fVarZ.m(jI);
                break;
        }
        return vf.r.f34459a;
    }
}
