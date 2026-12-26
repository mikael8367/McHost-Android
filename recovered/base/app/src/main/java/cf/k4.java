package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class k4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4118a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4119b;

    public k4(String str, String str2) {
        this.f4118a = str;
        this.f4119b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k4)) {
            return false;
        }
        k4 k4Var = (k4) obj;
        return kotlin.jvm.internal.m.a(this.f4118a, k4Var.f4118a) && kotlin.jvm.internal.m.a(this.f4119b, k4Var.f4119b);
    }

    public final int hashCode() {
        return this.f4119b.hashCode() + (this.f4118a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PaperclipFileEntry(hash=");
        sb2.append(this.f4118a);
        sb2.append(", path=");
        return l.c.m(sb2, this.f4119b, ')');
    }
}
