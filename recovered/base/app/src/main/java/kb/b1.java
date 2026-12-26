package kb;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f25558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f25559b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f25560c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f25561d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f25562e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public byte f25563f;

    public final c1 a() {
        String str;
        if (this.f25563f == 7 && (str = this.f25559b) != null) {
            return new c1(this.f25558a, str, this.f25560c, this.f25561d, this.f25562e);
        }
        StringBuilder sb2 = new StringBuilder();
        if ((this.f25563f & 1) == 0) {
            sb2.append(" pc");
        }
        if (this.f25559b == null) {
            sb2.append(" symbol");
        }
        if ((this.f25563f & 2) == 0) {
            sb2.append(" offset");
        }
        if ((this.f25563f & 4) == 0) {
            sb2.append(" importance");
        }
        throw new IllegalStateException(com.google.android.recaptcha.internal.a.m("Missing required properties:", sb2));
    }
}
