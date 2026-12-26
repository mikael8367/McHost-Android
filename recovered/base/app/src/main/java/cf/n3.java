package cf;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class n3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set f4381b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4382c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f4383d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f4384e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f4385f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f4386g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f4387h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f4388i;
    public final String j;

    public n3(String str, Set set, int i4, long j, String str2, String str3, String str4, String str5, long j10, String str6) {
        this.f4380a = str;
        this.f4381b = set;
        this.f4382c = i4;
        this.f4383d = j;
        this.f4384e = str2;
        this.f4385f = str3;
        this.f4386g = str4;
        this.f4387h = str5;
        this.f4388i = j10;
        this.j = str6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n3)) {
            return false;
        }
        n3 n3Var = (n3) obj;
        return this.f4380a.equals(n3Var.f4380a) && this.f4381b.equals(n3Var.f4381b) && this.f4382c == n3Var.f4382c && this.f4383d == n3Var.f4383d && this.f4384e.equals(n3Var.f4384e) && this.f4385f.equals(n3Var.f4385f) && this.f4386g.equals(n3Var.f4386g) && this.f4387h.equals(n3Var.f4387h) && this.f4388i == n3Var.f4388i && kotlin.jvm.internal.m.a(this.j, n3Var.j);
    }

    public final int hashCode() {
        int iG = s.f0.g(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(s.f0.g(com.google.android.recaptcha.internal.a.u(this.f4382c, (this.f4381b.hashCode() + (this.f4380a.hashCode() * 31)) * 31, 31), this.f4383d, 31), 31, this.f4384e), 31, this.f4385f), 31, this.f4386g), 31, this.f4387h), this.f4388i, 31);
        String str = this.j;
        return iG + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Generation(minecraft=");
        sb2.append(this.f4380a);
        sb2.append(", loaders=");
        sb2.append(this.f4381b);
        sb2.append(", java=");
        sb2.append(this.f4382c);
        sb2.append(", size=");
        sb2.append(this.f4383d);
        sb2.append(", original=");
        sb2.append(this.f4384e);
        sb2.append(", resource=");
        sb2.append(this.f4385f);
        sb2.append(", own=");
        sb2.append(this.f4386g);
        sb2.append(", recipe=");
        sb2.append(this.f4387h);
        sb2.append(", requiredLibraryBytes=");
        sb2.append(this.f4388i);
        sb2.append(", requiredLibrarySha512=");
        return l.c.m(sb2, this.j, ')');
    }
}
