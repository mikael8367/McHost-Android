package kf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class u implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26053a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f26054b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f26055c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f26056d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f26057e;

    public /* synthetic */ u(long j, boolean z2, kg.a aVar, kg.a aVar2, int i4) {
        this.f26054b = j;
        this.f26055c = z2;
        this.f26056d = aVar;
        this.f26057e = aVar2;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        switch (this.f26053a) {
            case 0:
                ((Integer) obj2).getClass();
                h0.x((String) this.f26057e, this.f26054b, this.f26055c, (kg.a) this.f26056d, (l0.o) obj, l0.p.X(1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                i0.b(this.f26054b, this.f26055c, (kg.a) this.f26056d, (kg.a) this.f26057e, (l0.o) obj, l0.p.X(1));
                break;
            default:
                h1.f fVar = (h1.f) this.f26056d;
                String str = (String) this.f26057e;
                l0.o oVar = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    boolean z2 = this.f26055c;
                    long jC = this.f26054b;
                    if (!z2) {
                        jC = d1.u.c(0.35f, jC);
                    }
                    of.f0.g(fVar, str, androidx.compose.foundation.layout.c.l(x0.l.f35300a, 19), jC, oVar, 384, 0);
                }
                return vf.r.f34459a;
        }
        return vf.r.f34459a;
    }

    public /* synthetic */ u(String str, long j, boolean z2, kg.a aVar, int i4) {
        this.f26057e = str;
        this.f26054b = j;
        this.f26055c = z2;
        this.f26056d = aVar;
    }

    public /* synthetic */ u(boolean z2, long j, h1.f fVar, String str) {
        this.f26055c = z2;
        this.f26054b = j;
        this.f26056d = fVar;
        this.f26057e = str;
    }
}
