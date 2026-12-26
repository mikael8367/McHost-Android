package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class m7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l7 f4309a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f4310b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f4311c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f4312d;

    public m7(l7 l7Var, Integer num, String str, Integer num2, int i4) {
        num = (i4 & 2) != 0 ? null : num;
        str = (i4 & 4) != 0 ? null : str;
        num2 = (i4 & 8) != 0 ? null : num2;
        this.f4309a = l7Var;
        this.f4310b = num;
        this.f4311c = str;
        this.f4312d = num2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m7)) {
            return false;
        }
        m7 m7Var = (m7) obj;
        return this.f4309a == m7Var.f4309a && kotlin.jvm.internal.m.a(this.f4310b, m7Var.f4310b) && kotlin.jvm.internal.m.a(this.f4311c, m7Var.f4311c) && kotlin.jvm.internal.m.a(this.f4312d, m7Var.f4312d);
    }

    public final int hashCode() {
        int iHashCode = this.f4309a.hashCode() * 31;
        Integer num = this.f4310b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.f4311c;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.f4312d;
        return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        return "Label(kind=" + this.f4309a + ", needGb=" + this.f4310b + ", why=" + this.f4311c + ", blocked=" + this.f4312d + ')';
    }
}
