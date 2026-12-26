package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3338a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3339b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3340c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d0 f3341d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f3342e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f3343f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f3344g;

    public c0(String text, int i4, int i10, d0 d0Var, String str, String str2, boolean z2) {
        kotlin.jvm.internal.m.f(text, "text");
        this.f3338a = text;
        this.f3339b = i4;
        this.f3340c = i10;
        this.f3341d = d0Var;
        this.f3342e = str;
        this.f3343f = str2;
        this.f3344g = z2;
    }

    public static c0 a(c0 c0Var, String str, int i4, d0 d0Var, String str2, String str3, boolean z2, int i10) {
        if ((i10 & 1) != 0) {
            str = c0Var.f3338a;
        }
        String text = str;
        int i11 = c0Var.f3340c;
        if ((i10 & 8) != 0) {
            d0Var = c0Var.f3341d;
        }
        d0 sort = d0Var;
        if ((i10 & 16) != 0) {
            str2 = c0Var.f3342e;
        }
        String str4 = str2;
        if ((i10 & 32) != 0) {
            str3 = c0Var.f3343f;
        }
        String str5 = str3;
        if ((i10 & 64) != 0) {
            z2 = c0Var.f3344g;
        }
        c0Var.getClass();
        kotlin.jvm.internal.m.f(text, "text");
        kotlin.jvm.internal.m.f(sort, "sort");
        return new c0(text, i4, i11, sort, str4, str5, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return kotlin.jvm.internal.m.a(this.f3338a, c0Var.f3338a) && this.f3339b == c0Var.f3339b && this.f3340c == c0Var.f3340c && this.f3341d == c0Var.f3341d && kotlin.jvm.internal.m.a(this.f3342e, c0Var.f3342e) && kotlin.jvm.internal.m.a(this.f3343f, c0Var.f3343f) && this.f3344g == c0Var.f3344g;
    }

    public final int hashCode() {
        int iHashCode = (this.f3341d.hashCode() + com.google.android.recaptcha.internal.a.u(this.f3340c, com.google.android.recaptcha.internal.a.u(this.f3339b, this.f3338a.hashCode() * 31, 31), 31)) * 31;
        String str = this.f3342e;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f3343f;
        return Boolean.hashCode(this.f3344g) + ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CatalogQuery(text=");
        sb2.append(this.f3338a);
        sb2.append(", offset=");
        sb2.append(this.f3339b);
        sb2.append(", limit=");
        sb2.append(this.f3340c);
        sb2.append(", sort=");
        sb2.append(this.f3341d);
        sb2.append(", minecraft=");
        sb2.append(this.f3342e);
        sb2.append(", loader=");
        sb2.append(this.f3343f);
        sb2.append(", tested=");
        return l.c.o(sb2, this.f3344g, ')');
    }

    public /* synthetic */ c0(String str, boolean z2, int i4) {
        this((i4 & 1) != 0 ? "" : str, 0, 20, d0.f3465a, null, null, (i4 & 64) != 0 ? false : z2);
    }
}
