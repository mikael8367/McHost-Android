package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class x8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y8 f5253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f5254b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f5255c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f5256d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Long f5257e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f5258f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f5259g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final q7 f5260h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Integer f5261i;
    public final Integer j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f5262k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Integer f5263l;

    public x8(y8 y8Var, Integer num, Integer num2, String str, Long l10, String str2, String str3, q7 q7Var, Integer num3, Integer num4, String str4, Integer num5) {
        this.f5253a = y8Var;
        this.f5254b = num;
        this.f5255c = num2;
        this.f5256d = str;
        this.f5257e = l10;
        this.f5258f = str2;
        this.f5259g = str3;
        this.f5260h = q7Var;
        this.f5261i = num3;
        this.j = num4;
        this.f5262k = str4;
        this.f5263l = num5;
    }

    public final q7 a() {
        return this.f5260h;
    }

    public final String b() {
        return this.f5259g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x8)) {
            return false;
        }
        x8 x8Var = (x8) obj;
        return this.f5253a == x8Var.f5253a && kotlin.jvm.internal.m.a(this.f5254b, x8Var.f5254b) && kotlin.jvm.internal.m.a(this.f5255c, x8Var.f5255c) && kotlin.jvm.internal.m.a(this.f5256d, x8Var.f5256d) && kotlin.jvm.internal.m.a(this.f5257e, x8Var.f5257e) && kotlin.jvm.internal.m.a(this.f5258f, x8Var.f5258f) && kotlin.jvm.internal.m.a(this.f5259g, x8Var.f5259g) && this.f5260h == x8Var.f5260h && kotlin.jvm.internal.m.a(this.f5261i, x8Var.f5261i) && kotlin.jvm.internal.m.a(this.j, x8Var.j) && kotlin.jvm.internal.m.a(this.f5262k, x8Var.f5262k) && kotlin.jvm.internal.m.a(this.f5263l, x8Var.f5263l);
    }

    public final int hashCode() {
        int iHashCode = this.f5253a.hashCode() * 31;
        Integer num = this.f5254b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f5255c;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.f5256d;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        Long l10 = this.f5257e;
        int iHashCode5 = (iHashCode4 + (l10 == null ? 0 : l10.hashCode())) * 31;
        String str2 = this.f5258f;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f5259g;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        q7 q7Var = this.f5260h;
        int iHashCode8 = (iHashCode7 + (q7Var == null ? 0 : q7Var.hashCode())) * 31;
        Integer num3 = this.f5261i;
        int iHashCode9 = (iHashCode8 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.j;
        int iHashCode10 = (iHashCode9 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str4 = this.f5262k;
        int iHashCode11 = (iHashCode10 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num5 = this.f5263l;
        return iHashCode11 + (num5 != null ? num5.hashCode() : 0);
    }

    public final String toString() {
        return "Entry(verdict=" + this.f5253a + ", needGb=" + this.f5254b + ", refusedGb=" + this.f5255c + ", why=" + this.f5256d + ", fileId=" + this.f5257e + ", name=" + this.f5258f + ", minecraft=" + this.f5259g + ", loader=" + this.f5260h + ", mods=" + this.f5261i + ", blocked=" + this.j + ", blockedNames=" + this.f5262k + ", rank=" + this.f5263l + ')';
    }
}
