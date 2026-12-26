package g2;

import cf.th;
import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final m f21855c = new m(1, false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f21856a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f21857b;

    public m(int i4, boolean z2) {
        this.f21856a = z2;
        this.f21857b = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f21856a == mVar.f21856a && this.f21857b == mVar.f21857b;
    }

    public final int hashCode() {
        return com.google.android.recaptcha.internal.a.u(1, com.google.android.recaptcha.internal.a.u(this.f21857b, f0.f(com.google.android.recaptcha.internal.a.u(0, Boolean.hashCode(this.f21856a) * 31, 31), 31, true), 31), 31);
    }

    public final String toString() {
        return "ImeOptions(singleLine=" + this.f21856a + ", capitalization=None, autoCorrect=true, keyboardType=" + ((Object) th.Q(this.f21857b)) + ", imeAction=" + ((Object) l.a(1)) + ", platformImeOptions=null)";
    }
}
