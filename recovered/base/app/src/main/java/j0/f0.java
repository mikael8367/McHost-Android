package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f0 extends kotlin.jvm.internal.n implements kg.c {
    public final /* synthetic */ q1.j0 C;
    public final /* synthetic */ x.g D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q1.q0 f24099a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f24100b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q1.q0 f24101c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x.e f24102d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f24103e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q1.q0 f24104f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(q1.q0 q0Var, int i4, q1.q0 q0Var2, x.e eVar, long j, q1.q0 q0Var3, q1.j0 j0Var, x.g gVar, int i10) {
        super(1);
        this.f24099a = q0Var;
        this.f24100b = i4;
        this.f24101c = q0Var2;
        this.f24102d = eVar;
        this.f24103e = j;
        this.f24104f = q0Var3;
        this.C = j0Var;
        this.D = gVar;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        int iH;
        int iH2;
        q1.p0 p0Var = (q1.p0) obj;
        q1.q0 q0Var = this.f24099a;
        int i4 = q0Var.f30209b;
        int i10 = this.f24100b;
        int i11 = 0;
        q1.p0.g(p0Var, q0Var, 0, (i10 - i4) / 2);
        x.c cVar = x.i.f35178e;
        x.e eVar = this.f24102d;
        boolean zA = kotlin.jvm.internal.m.a(eVar, cVar);
        q1.q0 q0Var2 = this.f24104f;
        long j = this.f24103e;
        q1.q0 q0Var3 = this.f24101c;
        if (zA) {
            int iH3 = m2.a.h(j);
            int i12 = q0Var3.f30208a;
            iH = (iH3 - i12) / 2;
            int i13 = q0Var.f30208a;
            if (iH < i13) {
                iH2 = i13 - iH;
            } else if (i12 + iH > m2.a.h(j) - q0Var2.f30208a) {
                iH2 = (m2.a.h(j) - q0Var2.f30208a) - (q0Var3.f30208a + iH);
            }
            iH += iH2;
        } else {
            iH = kotlin.jvm.internal.m.a(eVar, x.i.f35175b) ? (m2.a.h(j) - q0Var3.f30208a) - q0Var2.f30208a : Math.max(this.C.d0(i0.f24200b), q0Var.f30208a);
        }
        x.g gVar = this.D;
        if (kotlin.jvm.internal.m.a(gVar, cVar)) {
            i11 = (i10 - q0Var3.f30209b) / 2;
        } else if (kotlin.jvm.internal.m.a(gVar, x.i.f35177d)) {
            i11 = i10 - q0Var3.f30209b;
        }
        q1.p0.g(p0Var, q0Var3, iH, i11);
        q1.p0.g(p0Var, q0Var2, m2.a.h(j) - q0Var2.f30208a, (i10 - q0Var2.f30209b) / 2);
        return vf.r.f34459a;
    }
}
