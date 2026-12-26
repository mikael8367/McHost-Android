package qf;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class j1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f30739a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f30740b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f30741c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f30742d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f30743e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f30744f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f30745g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f30746h;

    public j1(String str, List list, boolean z2, boolean z8, boolean z10, boolean z11, String str2, long j) {
        this.f30739a = str;
        this.f30740b = list;
        this.f30741c = z2;
        this.f30742d = z8;
        this.f30743e = z10;
        this.f30744f = z11;
        this.f30745g = str2;
        this.f30746h = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j1)) {
            return false;
        }
        j1 j1Var = (j1) obj;
        return kotlin.jvm.internal.m.a(this.f30739a, j1Var.f30739a) && kotlin.jvm.internal.m.a(this.f30740b, j1Var.f30740b) && this.f30741c == j1Var.f30741c && this.f30742d == j1Var.f30742d && this.f30743e == j1Var.f30743e && this.f30744f == j1Var.f30744f && kotlin.jvm.internal.m.a(this.f30745g, j1Var.f30745g) && this.f30746h == j1Var.f30746h;
    }

    public final int hashCode() {
        int iF = s.f0.f(s.f0.f(s.f0.f(s.f0.f(com.google.android.recaptcha.internal.a.e(this.f30740b, this.f30739a.hashCode() * 31, 31), 31, this.f30741c), 31, this.f30742d), 31, this.f30743e), 31, this.f30744f);
        String str = this.f30745g;
        return Long.hashCode(this.f30746h) + ((iF + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PlayPurchaseInfo(token=");
        sb2.append(this.f30739a);
        sb2.append(", products=");
        sb2.append(this.f30740b);
        sb2.append(", purchased=");
        sb2.append(this.f30741c);
        sb2.append(", pending=");
        sb2.append(this.f30742d);
        sb2.append(", acknowledged=");
        sb2.append(this.f30743e);
        sb2.append(", suspended=");
        sb2.append(this.f30744f);
        sb2.append(", accountId=");
        sb2.append(this.f30745g);
        sb2.append(", purchaseTimeMs=");
        return s.f0.p(sb2, this.f30746h, ')');
    }
}
