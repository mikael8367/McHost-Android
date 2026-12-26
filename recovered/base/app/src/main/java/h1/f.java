package h1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final oc.b f22956k = new oc.b(21);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static int f22957l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f22958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f22959b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f22960c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f22961d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f22962e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h0 f22963f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f22964g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f22965h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f22966i;
    public final int j;

    public f(String str, float f10, float f11, float f12, float f13, h0 h0Var, long j, int i4, boolean z2) {
        int i10;
        synchronized (f22956k) {
            i10 = f22957l;
            f22957l = i10 + 1;
        }
        this.f22958a = str;
        this.f22959b = f10;
        this.f22960c = f11;
        this.f22961d = f12;
        this.f22962e = f13;
        this.f22963f = h0Var;
        this.f22964g = j;
        this.f22965h = i4;
        this.f22966i = z2;
        this.j = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return kotlin.jvm.internal.m.a(this.f22958a, fVar.f22958a) && m2.e.a(this.f22959b, fVar.f22959b) && m2.e.a(this.f22960c, fVar.f22960c) && this.f22961d == fVar.f22961d && this.f22962e == fVar.f22962e && this.f22963f.equals(fVar.f22963f) && d1.u.d(this.f22964g, fVar.f22964g) && this.f22965h == fVar.f22965h && this.f22966i == fVar.f22966i;
    }

    public final int hashCode() {
        int iHashCode = (this.f22963f.hashCode() + s.f0.d(this.f22962e, s.f0.d(this.f22961d, s.f0.d(this.f22960c, s.f0.d(this.f22959b, this.f22958a.hashCode() * 31, 31), 31), 31), 31)) * 31;
        int i4 = d1.u.f19350h;
        return Boolean.hashCode(this.f22966i) + com.google.android.recaptcha.internal.a.u(this.f22965h, s.f0.g(iHashCode, this.f22964g, 31), 31);
    }
}
