package bb;

import cf.ii;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f2257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2258b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2259c;

    public k(int i4, int i10, Class cls) {
        this(u.a(cls), i4, i10);
    }

    public static k a(Class cls) {
        return new k(0, 1, cls);
    }

    public static k b(u uVar) {
        return new k(uVar, 1, 0);
    }

    public static k c(Class cls) {
        return new k(1, 0, cls);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f2257a.equals(kVar.f2257a) && this.f2258b == kVar.f2258b && this.f2259c == kVar.f2259c;
    }

    public final int hashCode() {
        return ((((this.f2257a.hashCode() ^ 1000003) * 1000003) ^ this.f2258b) * 1000003) ^ this.f2259c;
    }

    public final String toString() {
        String str;
        String str2;
        StringBuilder sb2 = new StringBuilder("Dependency{anInterface=");
        sb2.append(this.f2257a);
        sb2.append(", type=");
        int i4 = this.f2258b;
        if (i4 == 1) {
            str = "required";
        } else {
            str = i4 == 0 ? "optional" : "set";
        }
        sb2.append(str);
        sb2.append(", injection=");
        int i10 = this.f2259c;
        if (i10 == 0) {
            str2 = "direct";
        } else if (i10 == 1) {
            str2 = "provider";
        } else {
            if (i10 != 2) {
                throw new AssertionError(l.c.e(i10, "Unsupported injection: "));
            }
            str2 = "deferred";
        }
        return l.c.n(sb2, str2, "}");
    }

    public k(u uVar, int i4, int i10) {
        ii.e(uVar, "Null dependency anInterface.");
        this.f2257a = uVar;
        this.f2258b = i4;
        this.f2259c = i10;
    }
}
