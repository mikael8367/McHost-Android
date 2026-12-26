package d0;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e0 extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19013a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z1 f19014b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e0(z1 z1Var, int i4) {
        super(1);
        this.f19013a = i4;
        this.f19014b = z1Var;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        boolean z2;
        t1.a2 a2Var;
        switch (this.f19013a) {
            case 0:
                q1.r rVar = (q1.r) obj;
                a2 a2VarD = this.f19014b.d();
                if (a2VarD != null) {
                    a2VarD.f18969c = rVar;
                }
                return vf.r.f34459a;
            case 1:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                this.f19014b.f19283q.setValue(bool);
                return vf.r.f34459a;
            case 2:
                List list = (List) obj;
                z1 z1Var = this.f19014b;
                if (z1Var.d() != null) {
                    a2 a2VarD2 = z1Var.d();
                    kotlin.jvm.internal.m.c(a2VarD2);
                    list.add(a2VarD2.f18967a);
                    z2 = true;
                } else {
                    z2 = false;
                }
                return Boolean.valueOf(z2);
            case 3:
                int i4 = ((g2.l) obj).f21854a;
                k9.e eVar = this.f19014b.f19284r;
                eVar.getClass();
                if (i4 == 7 || i4 == 2 || i4 == 6 || i4 == 5 || i4 == 3 || i4 == 4) {
                    eVar.k();
                } else if (i4 != 1 && i4 != 0) {
                    throw new IllegalStateException("invalid ImeAction");
                }
                if (i4 == 6) {
                    b1.d dVar = (b1.d) eVar.f25508d;
                    if (dVar == null) {
                        kotlin.jvm.internal.m.l("focusManager");
                        throw null;
                    }
                    ((b1.f) dVar).b(1);
                } else if (i4 == 5) {
                    b1.d dVar2 = (b1.d) eVar.f25508d;
                    if (dVar2 == null) {
                        kotlin.jvm.internal.m.l("focusManager");
                        throw null;
                    }
                    ((b1.f) dVar2).b(2);
                } else if (i4 == 7 && (a2Var = (t1.a2) eVar.f25506b) != null) {
                    ((t1.d1) a2Var).f32551a.f21875a.a(g2.w.f21880d);
                }
                return vf.r.f34459a;
            default:
                g2.u uVar = (g2.u) obj;
                String str = uVar.f21872a.f79a;
                z1 z1Var2 = this.f19014b;
                a2.g gVar = z1Var2.j;
                if (!kotlin.jvm.internal.m.a(str, gVar != null ? gVar.f79a : null)) {
                    z1Var2.f19277k.setValue(s0.f19198a);
                }
                z1Var2.f19285s.invoke(uVar);
                l0.i1 i1Var = z1Var2.f19269b;
                l0.t tVar = i1Var.f26294b;
                if (tVar != null) {
                    tVar.p(i1Var, null);
                }
                return vf.r.f34459a;
        }
    }
}
