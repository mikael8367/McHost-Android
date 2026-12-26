package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class x3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5235a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5236b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5237c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Long f5238d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Long f5239e;

    public x3(int i4, String reason, String str, Long l10, Long l11) {
        kotlin.jvm.internal.m.f(reason, "reason");
        this.f5235a = i4;
        this.f5236b = reason;
        this.f5237c = str;
        this.f5238d = l10;
        this.f5239e = l11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x3)) {
            return false;
        }
        x3 x3Var = (x3) obj;
        return this.f5235a == x3Var.f5235a && kotlin.jvm.internal.m.a(this.f5236b, x3Var.f5236b) && kotlin.jvm.internal.m.a(this.f5237c, x3Var.f5237c) && kotlin.jvm.internal.m.a(this.f5238d, x3Var.f5238d) && kotlin.jvm.internal.m.a(this.f5239e, x3Var.f5239e);
    }

    public final int hashCode() {
        int iD = com.google.android.recaptcha.internal.a.d(Integer.hashCode(this.f5235a) * 31, 31, this.f5236b);
        String str = this.f5237c;
        int iHashCode = (iD + (str == null ? 0 : str.hashCode())) * 31;
        Long l10 = this.f5238d;
        int iHashCode2 = (iHashCode + (l10 == null ? 0 : l10.hashCode())) * 31;
        Long l11 = this.f5239e;
        return iHashCode2 + (l11 != null ? l11.hashCode() : 0);
    }

    public final String toString() {
        return "Resolution(major=" + this.f5235a + ", reason=" + this.f5236b + ", artifact=" + this.f5237c + ", observed=" + this.f5238d + ", limit=" + this.f5239e + ')';
    }
}
