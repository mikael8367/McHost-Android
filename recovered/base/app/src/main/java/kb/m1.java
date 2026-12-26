package kb;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25731a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f25732b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f25733c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f25734d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte f25735e;

    public final n1 a() {
        String str;
        String str2;
        if (this.f25735e == 3 && (str = this.f25732b) != null && (str2 = this.f25733c) != null) {
            return new n1(str, this.f25731a, str2, this.f25734d);
        }
        StringBuilder sb2 = new StringBuilder();
        if ((this.f25735e & 1) == 0) {
            sb2.append(" platform");
        }
        if (this.f25732b == null) {
            sb2.append(" version");
        }
        if (this.f25733c == null) {
            sb2.append(" buildVersion");
        }
        if ((this.f25735e & 2) == 0) {
            sb2.append(" jailbroken");
        }
        throw new IllegalStateException(com.google.android.recaptcha.internal.a.m("Missing required properties:", sb2));
    }
}
