package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class x4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5241b;

    public x4(String str, String str2) {
        this.f5240a = str;
        this.f5241b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x4)) {
            return false;
        }
        x4 x4Var = (x4) obj;
        return kotlin.jvm.internal.m.a(this.f5240a, x4Var.f5240a) && kotlin.jvm.internal.m.a(this.f5241b, x4Var.f5241b);
    }

    public final int hashCode() {
        return this.f5241b.hashCode() + (this.f5240a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Requirement(id=");
        sb2.append(this.f5240a);
        sb2.append(", range=");
        return l.c.m(sb2, this.f5241b, ')');
    }
}
