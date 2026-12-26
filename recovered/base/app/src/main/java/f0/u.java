package f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u implements j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final u f21448b = new u(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final u f21449c = new u(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final t f21450d = new t(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final t f21451e = new t(1);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final t f21452f = new t(2);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final t f21453g = new t(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21454a;

    public /* synthetic */ u(int i4) {
        this.f21454a = i4;
    }

    @Override // f0.j
    public long a(q qVar, int i4) {
        switch (this.f21454a) {
            case 0:
                String str = qVar.f21429f.f155a.f146a.f79a;
                return cf.e1.b(d0.z0.q(str, i4), d0.z0.p(str, i4));
            default:
                return qVar.f21429f.p(i4);
        }
    }
}
