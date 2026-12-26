package s0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31789a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f31789a == ((a) obj).f31789a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f31789a);
    }

    public final String toString() {
        return com.google.android.recaptcha.internal.a.n(new StringBuilder("DeltaCounter(count="), this.f31789a, ')');
    }
}
