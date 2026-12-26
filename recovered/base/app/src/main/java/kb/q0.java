package kb;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25783a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f25784b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f25785c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f25786d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f25787e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f25788f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f25789g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f25790h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f25791i;
    public byte j;

    public final r0 a() {
        String str;
        String str2;
        String str3;
        if (this.j == 63 && (str = this.f25784b) != null && (str2 = this.f25790h) != null && (str3 = this.f25791i) != null) {
            return new r0(this.f25783a, str, this.f25785c, this.f25786d, this.f25787e, this.f25788f, this.f25789g, str2, str3);
        }
        StringBuilder sb2 = new StringBuilder();
        if ((this.j & 1) == 0) {
            sb2.append(" arch");
        }
        if (this.f25784b == null) {
            sb2.append(" model");
        }
        if ((this.j & 2) == 0) {
            sb2.append(" cores");
        }
        if ((this.j & 4) == 0) {
            sb2.append(" ram");
        }
        if ((this.j & 8) == 0) {
            sb2.append(" diskSpace");
        }
        if ((this.j & 16) == 0) {
            sb2.append(" simulator");
        }
        if ((this.j & 32) == 0) {
            sb2.append(" state");
        }
        if (this.f25790h == null) {
            sb2.append(" manufacturer");
        }
        if (this.f25791i == null) {
            sb2.append(" modelClass");
        }
        throw new IllegalStateException(com.google.android.recaptcha.internal.a.m("Missing required properties:", sb2));
    }
}
