package cf;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class n4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f4389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4390b;

    public n4(String str, List list) {
        this.f4389a = list;
        this.f4390b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n4)) {
            return false;
        }
        n4 n4Var = (n4) obj;
        return kotlin.jvm.internal.m.a(this.f4389a, n4Var.f4389a) && kotlin.jvm.internal.m.a(this.f4390b, n4Var.f4390b);
    }

    public final int hashCode() {
        int iHashCode = this.f4389a.hashCode() * 31;
        String str = this.f4390b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PreparedPaperclipMetadata(requiredFiles=");
        sb2.append(this.f4389a);
        sb2.append(", minecraftVersion=");
        return l.c.m(sb2, this.f4390b, ')');
    }
}
