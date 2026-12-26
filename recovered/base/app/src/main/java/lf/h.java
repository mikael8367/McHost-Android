package lf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f26981b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f26982c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f26983d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f26984e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f26985f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f26986g;

    public /* synthetic */ h(String str, int i4) {
        this((i4 & 1) != 0 ? null : str, false, false, null, null, false, false);
    }

    public static h a(h hVar, boolean z2, boolean z8, String str, String str2, boolean z10, boolean z11, int i4) {
        boolean z12 = z2;
        String str3 = hVar.f26980a;
        if ((i4 & 2) != 0) {
            z12 = hVar.f26981b;
        }
        if ((i4 & 4) != 0) {
            z8 = hVar.f26982c;
        }
        if ((i4 & 8) != 0) {
            str = hVar.f26983d;
        }
        if ((i4 & 16) != 0) {
            str2 = hVar.f26984e;
        }
        if ((i4 & 32) != 0) {
            z10 = hVar.f26985f;
        }
        if ((i4 & 64) != 0) {
            z11 = hVar.f26986g;
        }
        boolean z13 = z11;
        hVar.getClass();
        boolean z14 = z10;
        String str4 = str2;
        String str5 = str;
        return new h(str3, z12, z8, str5, str4, z14, z13);
    }

    public final boolean b() {
        return this.f26981b;
    }

    public final String c() {
        return this.f26980a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return kotlin.jvm.internal.m.a(this.f26980a, hVar.f26980a) && this.f26981b == hVar.f26981b && this.f26982c == hVar.f26982c && kotlin.jvm.internal.m.a(this.f26983d, hVar.f26983d) && kotlin.jvm.internal.m.a(this.f26984e, hVar.f26984e) && this.f26985f == hVar.f26985f && this.f26986g == hVar.f26986g;
    }

    public final int hashCode() {
        String str = this.f26980a;
        int iF = s.f0.f(s.f0.f((str == null ? 0 : str.hashCode()) * 31, 31, this.f26981b), 31, this.f26982c);
        String str2 = this.f26983d;
        int iHashCode = (iF + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f26984e;
        return Boolean.hashCode(this.f26986g) + s.f0.f((iHashCode + (str3 != null ? str3.hashCode() : 0)) * 31, 31, this.f26985f);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BedrockUiState(serverId=");
        sb2.append(this.f26980a);
        sb2.append(", enabled=");
        sb2.append(this.f26981b);
        sb2.append(", busy=");
        sb2.append(this.f26982c);
        sb2.append(", message=");
        sb2.append(this.f26983d);
        sb2.append(", error=");
        sb2.append(this.f26984e);
        sb2.append(", pending=");
        sb2.append(this.f26985f);
        sb2.append(", staged=");
        return l.c.o(sb2, this.f26986g, ')');
    }

    public h(String str, boolean z2, boolean z8, String str2, String str3, boolean z10, boolean z11) {
        this.f26980a = str;
        this.f26981b = z2;
        this.f26982c = z8;
        this.f26983d = str2;
        this.f26984e = str3;
        this.f26985f = z10;
        this.f26986g = z11;
    }
}
