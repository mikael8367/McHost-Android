package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class zd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5432a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5433b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5434c;

    public zd(String str, String str2, String str3) {
        this.f5432a = str;
        this.f5433b = str2;
        this.f5434c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zd)) {
            return false;
        }
        zd zdVar = (zd) obj;
        return kotlin.jvm.internal.m.a(this.f5432a, zdVar.f5432a) && kotlin.jvm.internal.m.a(this.f5433b, zdVar.f5433b) && kotlin.jvm.internal.m.a(this.f5434c, zdVar.f5434c);
    }

    public final int hashCode() {
        String str = this.f5432a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f5433b;
        return this.f5434c.hashCode() + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PluginDependency(project=");
        sb2.append(this.f5432a);
        sb2.append(", version=");
        sb2.append(this.f5433b);
        sb2.append(", kind=");
        return l.c.m(sb2, this.f5434c, ')');
    }
}
