package lf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b6 implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26742a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f26743b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f26744c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f26745d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f26746e;

    public /* synthetic */ b6(int i4, int i10, boolean z2, kg.c cVar, int i11) {
        this.f26744c = i4;
        this.f26745d = i10;
        this.f26743b = z2;
        this.f26746e = cVar;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        switch (this.f26742a) {
            case 0:
                ((Integer) obj2).getClass();
                int iX = l0.p.X(49);
                g6.k(this.f26744c, this.f26745d, this.f26743b, (kg.c) this.f26746e, (l0.o) obj, iX);
                break;
            default:
                ((Integer) obj2).getClass();
                int iX2 = l0.p.X(this.f26744c | 1);
                q6.d((h1.f) this.f26746e, this.f26743b, (l0.o) obj, iX2, this.f26745d);
                break;
        }
        return vf.r.f34459a;
    }

    public /* synthetic */ b6(h1.f fVar, boolean z2, int i4, int i10) {
        this.f26746e = fVar;
        this.f26743b = z2;
        this.f26744c = i4;
        this.f26745d = i10;
    }
}
