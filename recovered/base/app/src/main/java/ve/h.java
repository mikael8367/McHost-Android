package ve;

import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f34359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f34360b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f34361c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f34362d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f34363e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f34364f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f34365g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f34366h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f34367i;

    public h(i tier, String str, String str2, String str3, String str4, String str5, int i4, int i10, long j) {
        kotlin.jvm.internal.m.f(tier, "tier");
        this.f34359a = tier;
        this.f34360b = str;
        this.f34361c = str2;
        this.f34362d = str3;
        this.f34363e = str4;
        this.f34364f = str5;
        this.f34365g = i4;
        this.f34366h = i10;
        this.f34367i = j;
    }

    public final boolean a() {
        return (this.f34359a == i.f34368a || sg.k.s0(this.f34363e)) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f34359a == hVar.f34359a && kotlin.jvm.internal.m.a(this.f34360b, hVar.f34360b) && kotlin.jvm.internal.m.a(this.f34361c, hVar.f34361c) && kotlin.jvm.internal.m.a(this.f34362d, hVar.f34362d) && kotlin.jvm.internal.m.a(this.f34363e, hVar.f34363e) && kotlin.jvm.internal.m.a(this.f34364f, hVar.f34364f) && this.f34365g == hVar.f34365g && this.f34366h == hVar.f34366h && this.f34367i == hVar.f34367i;
    }

    public final int hashCode() {
        return Long.hashCode(this.f34367i) + com.google.android.recaptcha.internal.a.u(this.f34366h, com.google.android.recaptcha.internal.a.u(this.f34365g, com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(this.f34359a.hashCode() * 31, 31, this.f34360b), 31, this.f34361c), 31, this.f34362d), 31, this.f34363e), 31, this.f34364f), 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AccountState(tier=");
        sb2.append(this.f34359a);
        sb2.append(", displayName=");
        sb2.append(this.f34360b);
        sb2.append(", email=");
        sb2.append(this.f34361c);
        sb2.append(", photoUrl=");
        sb2.append(this.f34362d);
        sb2.append(", googleUserId=");
        sb2.append(this.f34363e);
        sb2.append(", deviceId=");
        sb2.append(this.f34364f);
        sb2.append(", trustScore=");
        sb2.append(this.f34365g);
        sb2.append(", dailyAdCount=");
        sb2.append(this.f34366h);
        sb2.append(", restrictedUntilMs=");
        return f0.p(sb2, this.f34367i, ')');
    }
}
