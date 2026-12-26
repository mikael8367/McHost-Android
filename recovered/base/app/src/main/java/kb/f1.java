package kb;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Double f25640a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f25641b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f25642c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f25643d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f25644e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f25645f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte f25646g;

    public final g1 a() {
        if (this.f25646g == 31) {
            return new g1(this.f25640a, this.f25641b, this.f25642c, this.f25643d, this.f25644e, this.f25645f);
        }
        StringBuilder sb2 = new StringBuilder();
        if ((this.f25646g & 1) == 0) {
            sb2.append(" batteryVelocity");
        }
        if ((this.f25646g & 2) == 0) {
            sb2.append(" proximityOn");
        }
        if ((this.f25646g & 4) == 0) {
            sb2.append(" orientation");
        }
        if ((this.f25646g & 8) == 0) {
            sb2.append(" ramUsed");
        }
        if ((this.f25646g & 16) == 0) {
            sb2.append(" diskUsed");
        }
        throw new IllegalStateException(com.google.android.recaptcha.internal.a.m("Missing required properties:", sb2));
    }
}
