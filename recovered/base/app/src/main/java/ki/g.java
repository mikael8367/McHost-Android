package ki;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class g implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f26091a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d f26092b;

    public static c a(String str, boolean z2) {
        if (!z2) {
            return new f(str, false);
        }
        if (str == null || str.isEmpty()) {
            str = "0";
        } else {
            for (int i4 = 0; i4 < str.length(); i4++) {
                if (str.charAt(i4) != '0') {
                    str = str.substring(i4);
                    break;
                }
            }
        }
        if (str.length() <= 9) {
            return new b(str);
        }
        return str.length() <= 18 ? new e(str) : new a(str);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f26092b.b(((g) obj).f26092b);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof g) && this.f26092b.equals(((g) obj).f26092b);
    }

    public final int hashCode() {
        return this.f26092b.hashCode();
    }

    public final String toString() {
        return this.f26091a;
    }
}
