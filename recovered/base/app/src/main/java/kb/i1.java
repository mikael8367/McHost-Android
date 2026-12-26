package kb;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k1 f25673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f25674b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f25675c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f25676d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte f25677e;

    public final j1 a() {
        k1 k1Var;
        String str;
        String str2;
        if (this.f25677e == 1 && (k1Var = this.f25673a) != null && (str = this.f25674b) != null && (str2 = this.f25675c) != null) {
            return new j1(k1Var, str, str2, this.f25676d);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f25673a == null) {
            sb2.append(" rolloutVariant");
        }
        if (this.f25674b == null) {
            sb2.append(" parameterKey");
        }
        if (this.f25675c == null) {
            sb2.append(" parameterValue");
        }
        if ((1 & this.f25677e) == 0) {
            sb2.append(" templateVersion");
        }
        throw new IllegalStateException(com.google.android.recaptcha.internal.a.m("Missing required properties:", sb2));
    }
}
