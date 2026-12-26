package kb;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f25567a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f25568b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f25569c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f25570d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f25571e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f25572f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f25573g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f25574h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f25575i;
    public t2 j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public x1 f25576k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public u1 f25577l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public byte f25578m;

    public final d0 a() {
        if (this.f25578m == 1 && this.f25567a != null && this.f25568b != null && this.f25570d != null && this.f25574h != null && this.f25575i != null) {
            return new d0(this.f25567a, this.f25568b, this.f25569c, this.f25570d, this.f25571e, this.f25572f, this.f25573g, this.f25574h, this.f25575i, this.j, this.f25576k, this.f25577l);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f25567a == null) {
            sb2.append(" sdkVersion");
        }
        if (this.f25568b == null) {
            sb2.append(" gmpAppId");
        }
        if ((1 & this.f25578m) == 0) {
            sb2.append(" platform");
        }
        if (this.f25570d == null) {
            sb2.append(" installationUuid");
        }
        if (this.f25574h == null) {
            sb2.append(" buildVersion");
        }
        if (this.f25575i == null) {
            sb2.append(" displayVersion");
        }
        throw new IllegalStateException(com.google.android.recaptcha.internal.a.m("Missing required properties:", sb2));
    }
}
