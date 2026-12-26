package e0;

import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f20425a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f20426b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f20427c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public e f20428d = null;

    public n(String str, String str2) {
        this.f20425a = str;
        this.f20426b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return kotlin.jvm.internal.m.a(this.f20425a, nVar.f20425a) && kotlin.jvm.internal.m.a(this.f20426b, nVar.f20426b) && this.f20427c == nVar.f20427c && kotlin.jvm.internal.m.a(this.f20428d, nVar.f20428d);
    }

    public final int hashCode() {
        int iF = f0.f(com.google.android.recaptcha.internal.a.d(this.f20425a.hashCode() * 31, 31, this.f20426b), 31, this.f20427c);
        e eVar = this.f20428d;
        return iF + (eVar == null ? 0 : eVar.hashCode());
    }

    public final String toString() {
        return "TextSubstitutionValue(original=" + this.f20425a + ", substitution=" + this.f20426b + ", isShowingSubstitution=" + this.f20427c + ", layoutCache=" + this.f20428d + ')';
    }
}
