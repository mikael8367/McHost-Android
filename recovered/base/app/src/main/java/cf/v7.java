package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class v7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5076a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q7 f5077b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5078c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f5079d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Boolean f5080e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Integer f5081f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Boolean f5082g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Integer f5083h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f5084i;

    public v7(String str, q7 q7Var, String str2, Integer num, Boolean bool, Integer num2, Boolean bool2, Integer num3, String str3) {
        this.f5076a = str;
        this.f5077b = q7Var;
        this.f5078c = str2;
        this.f5079d = num;
        this.f5080e = bool;
        this.f5081f = num2;
        this.f5082g = bool2;
        this.f5083h = num3;
        this.f5084i = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v7)) {
            return false;
        }
        v7 v7Var = (v7) obj;
        return kotlin.jvm.internal.m.a(this.f5076a, v7Var.f5076a) && this.f5077b == v7Var.f5077b && kotlin.jvm.internal.m.a(this.f5078c, v7Var.f5078c) && kotlin.jvm.internal.m.a(this.f5079d, v7Var.f5079d) && kotlin.jvm.internal.m.a(this.f5080e, v7Var.f5080e) && kotlin.jvm.internal.m.a(this.f5081f, v7Var.f5081f) && kotlin.jvm.internal.m.a(this.f5082g, v7Var.f5082g) && kotlin.jvm.internal.m.a(this.f5083h, v7Var.f5083h) && kotlin.jvm.internal.m.a(this.f5084i, v7Var.f5084i);
    }

    public final int hashCode() {
        String str = this.f5076a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        q7 q7Var = this.f5077b;
        int iHashCode2 = (iHashCode + (q7Var == null ? 0 : q7Var.hashCode())) * 31;
        String str2 = this.f5078c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.f5079d;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.f5080e;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num2 = this.f5081f;
        int iHashCode6 = (iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool2 = this.f5082g;
        int iHashCode7 = (iHashCode6 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Integer num3 = this.f5083h;
        int iHashCode8 = (iHashCode7 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str3 = this.f5084i;
        return iHashCode8 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Hint(minecraft=");
        sb2.append(this.f5076a);
        sb2.append(", loader=");
        sb2.append(this.f5077b);
        sb2.append(", loaderVersion=");
        sb2.append(this.f5078c);
        sb2.append(", mods=");
        sb2.append(this.f5079d);
        sb2.append(", phonePassed=");
        sb2.append(this.f5080e);
        sb2.append(", phoneHeapMb=");
        sb2.append(this.f5081f);
        sb2.append(", pcPassed=");
        sb2.append(this.f5082g);
        sb2.append(", blocked=");
        sb2.append(this.f5083h);
        sb2.append(", blockedNames=");
        return l.c.m(sb2, this.f5084i, ')');
    }
}
