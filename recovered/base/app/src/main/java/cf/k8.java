package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class k8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4129b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f4130c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f4131d;

    public k8(String str, String str2, String str3, boolean z2) {
        this.f4128a = str;
        this.f4129b = str2;
        this.f4130c = z2;
        this.f4131d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k8)) {
            return false;
        }
        k8 k8Var = (k8) obj;
        return kotlin.jvm.internal.m.a(this.f4128a, k8Var.f4128a) && kotlin.jvm.internal.m.a(this.f4129b, k8Var.f4129b) && this.f4130c == k8Var.f4130c && kotlin.jvm.internal.m.a(this.f4131d, k8Var.f4131d);
    }

    public final int hashCode() {
        int iHashCode = this.f4128a.hashCode() * 31;
        String str = this.f4129b;
        int iF = s.f0.f((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.f4130c);
        String str2 = this.f4131d;
        return iF + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Dependency(modId=");
        sb2.append(this.f4128a);
        sb2.append(", version=");
        sb2.append(this.f4129b);
        sb2.append(", exact=");
        sb2.append(this.f4130c);
        sb2.append(", requiredBy=");
        return l.c.m(sb2, this.f4131d, ')');
    }
}
