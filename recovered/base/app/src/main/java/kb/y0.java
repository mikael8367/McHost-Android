package kb;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y0 extends e2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f25892a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f25893b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f25894c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e2 f25895d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f25896e;

    public y0(String str, String str2, List list, e2 e2Var, int i4) {
        this.f25892a = str;
        this.f25893b = str2;
        this.f25894c = list;
        this.f25895d = e2Var;
        this.f25896e = i4;
    }

    public final boolean equals(Object obj) {
        String str;
        e2 e2Var;
        if (obj == this) {
            return true;
        }
        if (obj instanceof e2) {
            y0 y0Var = (y0) ((e2) obj);
            e2 e2Var2 = y0Var.f25895d;
            String str2 = y0Var.f25893b;
            if (this.f25892a.equals(y0Var.f25892a) && ((str = this.f25893b) != null ? str.equals(str2) : str2 == null) && this.f25894c.equals(y0Var.f25894c) && ((e2Var = this.f25895d) != null ? e2Var.equals(e2Var2) : e2Var2 == null) && this.f25896e == y0Var.f25896e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f25892a.hashCode() ^ 1000003) * 1000003;
        String str = this.f25893b;
        int iHashCode2 = (((iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.f25894c.hashCode()) * 1000003;
        e2 e2Var = this.f25895d;
        return ((iHashCode2 ^ (e2Var != null ? e2Var.hashCode() : 0)) * 1000003) ^ this.f25896e;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Exception{type=");
        sb2.append(this.f25892a);
        sb2.append(", reason=");
        sb2.append(this.f25893b);
        sb2.append(", frames=");
        sb2.append(this.f25894c);
        sb2.append(", causedBy=");
        sb2.append(this.f25895d);
        sb2.append(", overflowCount=");
        return l.c.f(this.f25896e, "}", sb2);
    }
}
