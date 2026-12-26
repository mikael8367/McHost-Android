package cf;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f4094a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4095b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f4096c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f4097d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f4098e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f4099f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f4100g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f4101h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f4102i;
    public final boolean j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f4103k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final List f4104l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final List f4105m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String f4106n;

    public k0(long j, int i4, String name, String str, String summary, String str2, String str3, String str4, long j10, boolean z2, long j11, List list, List list2, String str5) {
        kotlin.jvm.internal.m.f(name, "name");
        kotlin.jvm.internal.m.f(summary, "summary");
        this.f4094a = j;
        this.f4095b = i4;
        this.f4096c = name;
        this.f4097d = str;
        this.f4098e = summary;
        this.f4099f = str2;
        this.f4100g = str3;
        this.f4101h = str4;
        this.f4102i = j10;
        this.j = z2;
        this.f4103k = j11;
        this.f4104l = list;
        this.f4105m = list2;
        this.f4106n = str5;
    }

    public final int a() {
        return this.f4095b;
    }

    public final String b() {
        return this.f4097d;
    }

    public final String c() {
        return this.f4100g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k0)) {
            return false;
        }
        k0 k0Var = (k0) obj;
        return this.f4094a == k0Var.f4094a && this.f4095b == k0Var.f4095b && kotlin.jvm.internal.m.a(this.f4096c, k0Var.f4096c) && kotlin.jvm.internal.m.a(this.f4097d, k0Var.f4097d) && kotlin.jvm.internal.m.a(this.f4098e, k0Var.f4098e) && kotlin.jvm.internal.m.a(this.f4099f, k0Var.f4099f) && kotlin.jvm.internal.m.a(this.f4100g, k0Var.f4100g) && kotlin.jvm.internal.m.a(this.f4101h, k0Var.f4101h) && this.f4102i == k0Var.f4102i && this.j == k0Var.j && this.f4103k == k0Var.f4103k && kotlin.jvm.internal.m.a(this.f4104l, k0Var.f4104l) && kotlin.jvm.internal.m.a(this.f4105m, k0Var.f4105m) && kotlin.jvm.internal.m.a(this.f4106n, k0Var.f4106n);
    }

    public final int hashCode() {
        int iD = com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.u(this.f4095b, Long.hashCode(this.f4094a) * 31, 31), 31, this.f4096c), 31, this.f4097d), 31, this.f4098e), 31, this.f4099f), 31, this.f4100g);
        String str = this.f4101h;
        int iE = com.google.android.recaptcha.internal.a.e(this.f4105m, com.google.android.recaptcha.internal.a.e(this.f4104l, s.f0.g(s.f0.f(s.f0.g((iD + (str == null ? 0 : str.hashCode())) * 31, this.f4102i, 31), 31, this.j), this.f4103k, 31), 31), 31);
        String str2 = this.f4106n;
        return iE + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CfMod(id=");
        sb2.append(this.f4094a);
        sb2.append(", classId=");
        sb2.append(this.f4095b);
        sb2.append(", name=");
        sb2.append(this.f4096c);
        sb2.append(", slug=");
        sb2.append(this.f4097d);
        sb2.append(", summary=");
        sb2.append(this.f4098e);
        sb2.append(", author=");
        sb2.append(this.f4099f);
        sb2.append(", websiteUrl=");
        sb2.append(this.f4100g);
        sb2.append(", logo=");
        sb2.append(this.f4101h);
        sb2.append(", downloads=");
        sb2.append(this.f4102i);
        sb2.append(", distributionAllowed=");
        sb2.append(this.j);
        sb2.append(", mainFileId=");
        sb2.append(this.f4103k);
        sb2.append(", gameVersions=");
        sb2.append(this.f4104l);
        sb2.append(", loaders=");
        sb2.append(this.f4105m);
        sb2.append(", authorUrl=");
        return l.c.m(sb2, this.f4106n, ')');
    }
}
