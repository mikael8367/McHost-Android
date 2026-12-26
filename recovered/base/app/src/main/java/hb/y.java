package hb;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f23358a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f23359b;

    public y(String str, String str2) {
        this.f23358a = str;
        this.f23359b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return kotlin.jvm.internal.m.a(this.f23358a, yVar.f23358a) && kotlin.jvm.internal.m.a(this.f23359b, yVar.f23359b);
    }

    public final int hashCode() {
        String str = this.f23358a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f23359b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FirebaseInstallationId(fid=");
        sb2.append(this.f23358a);
        sb2.append(", authToken=");
        return l.c.m(sb2, this.f23359b, ')');
    }
}
