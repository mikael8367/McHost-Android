package f0;

import bf.a3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b0 extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w0 f21258b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b0(w0 w0Var, int i4) {
        super(1);
        this.f21257a = i4;
        this.f21258b = w0Var;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        r rVar;
        r rVar2;
        boolean z2;
        switch (this.f21257a) {
            case 0:
                return new a3(this.f21258b, 4);
            case 1:
                Long lValueOf = Long.valueOf(((Number) obj).longValue());
                w0 w0Var = this.f21258b;
                if (w0Var.f21467a.a().containsKey(lValueOf)) {
                    w0Var.l();
                    w0Var.n();
                }
                return vf.r.f34459a;
            case 2:
                long jLongValue = ((Number) obj).longValue();
                w0 w0Var2 = this.f21258b;
                s sVarF = w0Var2.f();
                if (sVarF != null && (rVar2 = sVarF.f21439a) != null && jLongValue == rVar2.f21434c) {
                    w0Var2.f21479n.setValue(null);
                }
                s sVarF2 = w0Var2.f();
                if (sVarF2 != null && (rVar = sVarF2.f21440b) != null && jLongValue == rVar.f21434c) {
                    w0Var2.f21480o.setValue(null);
                }
                if (w0Var2.f21467a.a().containsKey(Long.valueOf(jLongValue))) {
                    w0Var2.n();
                }
                return vf.r.f34459a;
            case 3:
                q1.r rVar3 = (q1.r) obj;
                w0 w0Var3 = this.f21258b;
                w0Var3.f21476k = rVar3;
                if (w0Var3.e() && w0Var3.f() != null) {
                    c1.c cVar = rVar3 != null ? new c1.c(rVar3.d(c1.c.f2936b)) : null;
                    if (!kotlin.jvm.internal.m.a(w0Var3.j, cVar)) {
                        w0Var3.j = cVar;
                        w0Var3.l();
                        w0Var3.n();
                    }
                }
                return vf.r.f34459a;
            case 4:
                b1.n nVar = (b1.n) obj;
                boolean zA = nVar.a();
                w0 w0Var4 = this.f21258b;
                if (!zA && w0Var4.e()) {
                    w0Var4.h();
                }
                w0Var4.f21475i.setValue(Boolean.valueOf(nVar.a()));
                return vf.r.f34459a;
            case 5:
                this.f21258b.j(((Boolean) obj).booleanValue());
                return vf.r.f34459a;
            case 6:
                if (d0.z0.f19266a.a(((l1.b) obj).f26498a) == 17) {
                    this.f21258b.b();
                    z2 = true;
                } else {
                    z2 = false;
                }
                return Boolean.valueOf(z2);
            default:
                s sVar = (s) obj;
                w0 w0Var5 = this.f21258b;
                w0Var5.f21468b.setValue(sVar);
                if (sVar != null) {
                    w0Var5.l();
                }
                return vf.r.f34459a;
        }
    }
}
