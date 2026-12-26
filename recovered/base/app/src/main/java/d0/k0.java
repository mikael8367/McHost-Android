package d0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k0 extends kotlin.jvm.internal.n implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g2.o f19104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f19105b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g2.u f19106c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0.k1 f19107d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z1 f19108e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(g2.o oVar, boolean z2, g2.u uVar, f0.k1 k1Var, z1 z1Var) {
        super(3);
        this.f19104a = oVar;
        this.f19105b = z2;
        this.f19106c = uVar;
        this.f19107d = k1Var;
        this.f19108e = z1Var;
    }

    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        g2.u uVar = this.f19106c;
        a2.g gVar = uVar.f21872a;
        g2.o oVar = this.f19104a;
        if (!zBooleanValue) {
            iIntValue = oVar.b(iIntValue);
        }
        if (!zBooleanValue) {
            iIntValue2 = oVar.b(iIntValue2);
        }
        boolean z2 = false;
        if (this.f19105b) {
            long j = uVar.f21873b;
            int i4 = a2.a0.f51c;
            if (iIntValue != ((int) (j >> 32)) || iIntValue2 != ((int) (j & 4294967295L))) {
                int iMin = Math.min(iIntValue, iIntValue2);
                s0 s0Var = s0.f19198a;
                f0.k1 k1Var = this.f19107d;
                if (iMin < 0 || Math.max(iIntValue, iIntValue2) > gVar.f79a.length()) {
                    k1Var.n(false);
                    k1Var.l(s0Var);
                } else {
                    if (zBooleanValue || iIntValue == iIntValue2) {
                        k1Var.n(false);
                        k1Var.l(s0Var);
                    } else {
                        k1Var.f(true);
                    }
                    this.f19108e.f19286t.invoke(new g2.u(gVar, cf.e1.b(iIntValue, iIntValue2), (a2.a0) null));
                    z2 = true;
                }
            }
        }
        return Boolean.valueOf(z2);
    }
}
