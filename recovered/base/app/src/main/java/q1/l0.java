package q1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l0 implements b1, j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l0 f30196b = new l0(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30197a;

    public /* synthetic */ l0(int i4) {
        this.f30197a = i4;
    }

    @Override // q1.j
    public long a(long j, long j10) {
        switch (this.f30197a) {
            case 1:
                float fMax = Math.max(c1.f.d(j10) / c1.f.d(j), c1.f.b(j10) / c1.f.b(j));
                return v0.a(fMax, fMax);
            case 2:
                float fMin = Math.min(c1.f.d(j10) / c1.f.d(j), c1.f.b(j10) / c1.f.b(j));
                return v0.a(fMin, fMin);
            default:
                if (c1.f.d(j) <= c1.f.d(j10) && c1.f.b(j) <= c1.f.b(j10)) {
                    return v0.a(1.0f, 1.0f);
                }
                float fMin2 = Math.min(c1.f.d(j10) / c1.f.d(j), c1.f.b(j10) / c1.f.b(j));
                return v0.a(fMin2, fMin2);
        }
    }

    @Override // q1.b1
    public void b(a1 a1Var) {
        a1Var.clear();
    }

    @Override // q1.b1
    public boolean c(Object obj, Object obj2) {
        return false;
    }

    public String toString() {
        switch (this.f30197a) {
            case 4:
                return "ReusedSlotId";
            default:
                return super.toString();
        }
    }
}
