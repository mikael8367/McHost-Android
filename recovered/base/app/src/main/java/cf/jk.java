package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class jk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4088b;

    public jk(String str, String str2) {
        this.f4087a = str;
        this.f4088b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jk)) {
            return false;
        }
        jk jkVar = (jk) obj;
        return kotlin.jvm.internal.m.a(this.f4087a, jkVar.f4087a) && kotlin.jvm.internal.m.a(this.f4088b, jkVar.f4088b);
    }

    public final int hashCode() {
        return this.f4088b.hashCode() + (this.f4087a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("WhitelistPlayer(name=");
        sb2.append(this.f4087a);
        sb2.append(", uuid=");
        return l.c.m(sb2, this.f4088b, ')');
    }
}
