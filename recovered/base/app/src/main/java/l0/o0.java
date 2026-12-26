package l0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o0 implements ag.g, b2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ o0 f26389b = new o0(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final o0 f26390c = new o0(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final o0 f26391d = new o0(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final o0 f26392e = new o0(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26393a;

    public /* synthetic */ o0(int i4) {
        this.f26393a = i4;
    }

    public static final void b(o0 o0Var) {
        xg.h1 h1Var;
        o0.e eVar;
        r0.b bVar;
        xg.h1 h1Var2 = m1.f26339v;
        do {
            h1Var = m1.f26339v;
            eVar = (o0.e) h1Var.getValue();
            bVar = (r0.b) eVar;
            q0.c cVarC = bVar.f31220c;
            r0.a aVar = (r0.a) cVarC.get(o0Var);
            if (aVar != null) {
                Object obj = aVar.f31215a;
                Object obj2 = aVar.f31216b;
                q0.m mVar = cVarC.f30131a;
                q0.m mVarV = mVar.v(o0Var != null ? o0Var.hashCode() : 0, o0Var, 0);
                if (mVar != mVarV) {
                    cVarC = mVarV == null ? q0.c.f30130c : new q0.c(mVarV, cVarC.f30132b - 1);
                }
                s0.b bVar2 = s0.b.f31790a;
                if (obj != bVar2) {
                    Object obj3 = cVarC.get(obj);
                    kotlin.jvm.internal.m.c(obj3);
                    cVarC = cVarC.c(obj, new r0.a(((r0.a) obj3).f31215a, obj2));
                }
                if (obj2 != bVar2) {
                    Object obj4 = cVarC.get(obj2);
                    kotlin.jvm.internal.m.c(obj4);
                    cVarC = cVarC.c(obj2, new r0.a(obj, ((r0.a) obj4).f31216b));
                }
                Object obj5 = obj != bVar2 ? bVar.f31218a : obj2;
                if (obj2 != bVar2) {
                    obj = bVar.f31219b;
                }
                bVar = new r0.b(obj5, obj, cVarC);
            }
            if (eVar == bVar) {
                return;
            }
        } while (!h1Var.i(eVar, bVar));
    }

    @Override // l0.b2
    public boolean a(Object obj, Object obj2) {
        switch (this.f26393a) {
            case 1:
                return false;
            case 2:
                return obj == obj2;
            default:
                return kotlin.jvm.internal.m.a(obj, obj2);
        }
    }

    public String toString() {
        switch (this.f26393a) {
            case 1:
                return "NeverEqualPolicy";
            case 2:
                return "ReferentialEqualityPolicy";
            case 3:
                return "StructuralEqualityPolicy";
            case 4:
                return "Empty";
            default:
                return super.toString();
        }
    }
}
