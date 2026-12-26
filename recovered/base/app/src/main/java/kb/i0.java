package kb;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i0 extends x1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f25671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f25672b;

    public i0(String str, List list) {
        this.f25671a = list;
        this.f25672b = str;
    }

    public final boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof x1) {
            i0 i0Var = (i0) ((x1) obj);
            String str2 = i0Var.f25672b;
            if (this.f25671a.equals(i0Var.f25671a) && ((str = this.f25672b) != null ? str.equals(str2) : str2 == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f25671a.hashCode() ^ 1000003) * 1000003;
        String str = this.f25672b;
        return iHashCode ^ (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FilesPayload{files=");
        sb2.append(this.f25671a);
        sb2.append(", orgId=");
        return l.c.n(sb2, this.f25672b, "}");
    }
}
