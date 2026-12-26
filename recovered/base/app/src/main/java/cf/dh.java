package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class dh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3549b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3550c;

    public dh(String str, String str2, String str3) {
        this.f3548a = str;
        this.f3549b = str2;
        this.f3550c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dh)) {
            return false;
        }
        dh dhVar = (dh) obj;
        return kotlin.jvm.internal.m.a(this.f3548a, dhVar.f3548a) && kotlin.jvm.internal.m.a(this.f3549b, dhVar.f3549b) && kotlin.jvm.internal.m.a(this.f3550c, dhVar.f3550c);
    }

    public final int hashCode() {
        return this.f3550c.hashCode() + com.google.android.recaptcha.internal.a.d(this.f3548a.hashCode() * 31, 31, this.f3549b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Pin(id=");
        sb2.append(this.f3548a);
        sb2.append(", original=");
        sb2.append(this.f3549b);
        sb2.append(", derived=");
        return l.c.m(sb2, this.f3550c, ')');
    }
}
