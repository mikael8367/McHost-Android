package d0;

import cf.th;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b1 f18978b = new b1(0, 31);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f18979a;

    public b1(int i4, int i10) {
        this.f18979a = (i10 & 4) != 0 ? 1 : i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b1) && this.f18979a == ((b1) obj).f18979a;
    }

    public final int hashCode() {
        return com.google.android.recaptcha.internal.a.u(1, com.google.android.recaptcha.internal.a.u(this.f18979a, s.f0.f(Integer.hashCode(0) * 31, 31, true), 31), 31);
    }

    public final String toString() {
        return "KeyboardOptions(capitalization=None, autoCorrect=true, keyboardType=" + ((Object) th.Q(this.f18979a)) + ", imeAction=" + ((Object) g2.l.a(1)) + ", platformImeOptions=null)";
    }
}
