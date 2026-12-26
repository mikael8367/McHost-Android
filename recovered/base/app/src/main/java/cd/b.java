package cd;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f3157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f3158b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f3159c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f3160d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f3161e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public byte f3162f;

    public final c a() {
        if (this.f3162f == 1 && this.f3157a != null && this.f3158b != null && this.f3159c != null && this.f3160d != null) {
            return new c(this.f3157a, this.f3158b, this.f3159c, this.f3160d, this.f3161e);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f3157a == null) {
            sb2.append(" rolloutId");
        }
        if (this.f3158b == null) {
            sb2.append(" variantId");
        }
        if (this.f3159c == null) {
            sb2.append(" parameterKey");
        }
        if (this.f3160d == null) {
            sb2.append(" parameterValue");
        }
        if ((1 & this.f3162f) == 0) {
            sb2.append(" templateVersion");
        }
        throw new IllegalStateException(com.google.android.recaptcha.internal.a.m("Missing required properties:", sb2));
    }
}
