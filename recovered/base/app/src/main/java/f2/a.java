package f2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21518a;

    public a(int i4) {
        this.f21518a = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f21518a == ((a) obj).f21518a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f21518a);
    }

    public final String toString() {
        return com.google.android.recaptcha.internal.a.n(new StringBuilder("AndroidFontResolveInterceptor(fontWeightAdjustment="), this.f21518a, ')');
    }
}
