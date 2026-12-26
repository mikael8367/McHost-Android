package x9;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z3 f35859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f35860b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f35861c = a();

    public y3(z3 z3Var) {
        this.f35859a = z3Var;
    }

    public final long a() {
        z3 z3Var = this.f35859a;
        w8.z.h(z3Var);
        long jLongValue = ((Long) e0.f35498v.a(null)).longValue();
        long jLongValue2 = ((Long) e0.f35500w.a(null)).longValue();
        for (int i4 = 1; i4 < this.f35860b; i4++) {
            jLongValue += jLongValue;
            if (jLongValue >= jLongValue2) {
                break;
            }
        }
        z3Var.f().getClass();
        return Math.min(jLongValue, jLongValue2) + System.currentTimeMillis();
    }
}
