package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m3 extends kotlin.jvm.internal.n implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f5 f24356b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ zg.d f24357c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kg.a f24358d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m3(f5 f5Var, zg.d dVar, kg.a aVar, int i4) {
        super(0);
        this.f24355a = i4;
        this.f24356b = f5Var;
        this.f24357c = dVar;
        this.f24358d = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0067  */
    @Override // kg.a
    public final Object invoke() {
        switch (this.f24355a) {
            case 0:
                f5 f5Var = this.f24356b;
                g5 g5Var = (g5) ((l0.a1) f5Var.f24123b.f6492f).getValue();
                g5 g5Var2 = g5.f24160b;
                zg.d dVar = this.f24357c;
                if (g5Var == g5Var2) {
                    y2 y2VarD = f5Var.f24123b.d();
                    if (y2VarD.f24761a.containsKey(g5.f24161c)) {
                        ug.e0.D(dVar, null, null, new l3(f5Var, null, 0), 3);
                    } else {
                        ug.e0.D(dVar, null, null, new l3(f5Var, null, 1), 3).invokeOnCompletion(new f0.z0(2, this.f24358d));
                    }
                } else {
                    ug.e0.D(dVar, null, null, new l3(f5Var, null, 1), 3).invokeOnCompletion(new f0.z0(2, this.f24358d));
                }
                break;
            default:
                f5 f5Var2 = this.f24356b;
                if (((Boolean) ((kg.c) f5Var2.f24123b.f6489c).invoke(g5.f24159a)).booleanValue()) {
                    ug.e0.D(this.f24357c, null, null, new l3(f5Var2, null, 5), 3).invokeOnCompletion(new t3(f5Var2, this.f24358d, 0));
                }
                break;
        }
        return vf.r.f34459a;
    }
}
