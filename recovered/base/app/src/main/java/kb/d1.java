package kb;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f25607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f25608b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f25609c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f25610d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte f25611e;

    public final e1 a() {
        String str;
        if (this.f25611e == 7 && (str = this.f25607a) != null) {
            return new e1(this.f25608b, this.f25609c, str, this.f25610d);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f25607a == null) {
            sb2.append(" processName");
        }
        if ((this.f25611e & 1) == 0) {
            sb2.append(" pid");
        }
        if ((this.f25611e & 2) == 0) {
            sb2.append(" importance");
        }
        if ((this.f25611e & 4) == 0) {
            sb2.append(" defaultProcess");
        }
        throw new IllegalStateException(com.google.android.recaptcha.internal.a.m("Missing required properties:", sb2));
    }
}
