package kb;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f25823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f25824b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public k2 f25825c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public l2 f25826d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public m2 f25827e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p2 f25828f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte f25829g;

    public final t0 a() {
        String str;
        k2 k2Var;
        l2 l2Var;
        if (this.f25829g == 1 && (str = this.f25824b) != null && (k2Var = this.f25825c) != null && (l2Var = this.f25826d) != null) {
            return new t0(this.f25823a, str, k2Var, l2Var, this.f25827e, this.f25828f);
        }
        StringBuilder sb2 = new StringBuilder();
        if ((1 & this.f25829g) == 0) {
            sb2.append(" timestamp");
        }
        if (this.f25824b == null) {
            sb2.append(" type");
        }
        if (this.f25825c == null) {
            sb2.append(" app");
        }
        if (this.f25826d == null) {
            sb2.append(" device");
        }
        throw new IllegalStateException(com.google.android.recaptcha.internal.a.m("Missing required properties:", sb2));
    }
}
