package bf;

import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2404a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2405b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f2406c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f2407d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f2408e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f2409f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f2410g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f2411h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f2412i;
    public final Set j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f2413k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f2414l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long f2415m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final long f2416n;

    public e(String str, String str2, String str3, String str4, String str5, String str6, boolean z2, ArrayList arrayList, int i4, Set set, boolean z8, boolean z10, long j, long j10) {
        this.f2404a = str;
        this.f2405b = str2;
        this.f2406c = str3;
        this.f2407d = str4;
        this.f2408e = str5;
        this.f2409f = str6;
        this.f2410g = z2;
        this.f2411h = arrayList;
        this.f2412i = i4;
        this.j = set;
        this.f2413k = z8;
        this.f2414l = z10;
        this.f2415m = j;
        this.f2416n = j10;
    }

    public final boolean a() {
        if (!b() || this.f2410g) {
            return false;
        }
        long j = this.f2415m;
        return 1 <= j && j <= this.f2416n;
    }

    public final boolean b() {
        return kotlin.jvm.internal.m.a(this.f2407d, "RUNNING");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f2404a.equals(eVar.f2404a) && this.f2405b.equals(eVar.f2405b) && this.f2406c.equals(eVar.f2406c) && this.f2407d.equals(eVar.f2407d) && this.f2408e.equals(eVar.f2408e) && this.f2409f.equals(eVar.f2409f) && this.f2410g == eVar.f2410g && this.f2411h.equals(eVar.f2411h) && this.f2412i == eVar.f2412i && this.j.equals(eVar.j) && this.f2413k == eVar.f2413k && this.f2414l == eVar.f2414l && this.f2415m == eVar.f2415m && this.f2416n == eVar.f2416n;
    }

    public final int hashCode() {
        return Long.hashCode(this.f2416n) + s.f0.g(s.f0.f(s.f0.f((this.j.hashCode() + com.google.android.recaptcha.internal.a.u(this.f2412i, (this.f2411h.hashCode() + s.f0.f(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(this.f2404a.hashCode() * 31, 31, this.f2405b), 31, this.f2406c), 31, this.f2407d), 31, this.f2408e), 31, this.f2409f), 31, this.f2410g)) * 31, 31)) * 31, 31, this.f2413k), 31, this.f2414l), this.f2415m, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FriendServer(id=");
        sb2.append(this.f2404a);
        sb2.append(", name=");
        sb2.append(this.f2405b);
        sb2.append(", software=");
        sb2.append(this.f2406c);
        sb2.append(", state=");
        sb2.append(this.f2407d);
        sb2.append(", address=");
        sb2.append(this.f2408e);
        sb2.append(", bedrock=");
        sb2.append(this.f2409f);
        sb2.append(", homeWifi=");
        sb2.append(this.f2410g);
        sb2.append(", players=");
        sb2.append(this.f2411h);
        sb2.append(", maxPlayers=");
        sb2.append(this.f2412i);
        sb2.append(", permissions=");
        sb2.append(this.j);
        sb2.append(", ownerPremium=");
        sb2.append(this.f2413k);
        sb2.append(", notify=");
        sb2.append(this.f2414l);
        sb2.append(", windowLeft=");
        sb2.append(this.f2415m);
        sb2.append(", extendBefore=");
        return s.f0.p(sb2, this.f2416n, ')');
    }
}
