package dc;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f19499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f19500b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f19501c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f19502d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f19503e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f19504f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f19505g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public byte f19506h;

    public final b a() {
        if (this.f19506h == 3 && this.f19500b != 0) {
            return new b(this.f19499a, this.f19500b, this.f19501c, this.f19502d, this.f19503e, this.f19504f, this.f19505g);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f19500b == 0) {
            sb2.append(" registrationStatus");
        }
        if ((this.f19506h & 1) == 0) {
            sb2.append(" expiresInSecs");
        }
        if ((this.f19506h & 2) == 0) {
            sb2.append(" tokenCreationEpochInSecs");
        }
        throw new IllegalStateException(com.google.android.recaptcha.internal.a.m("Missing required properties:", sb2));
    }
}
