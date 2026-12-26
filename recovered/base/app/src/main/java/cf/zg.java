package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class zg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5441b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5442c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f5443d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f5444e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f5445f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f5446g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f5447h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f5448i;

    public zg(String str, String str2, String str3, int i4, long j, String str4, String str5, String str6, String str7) {
        this.f5440a = str;
        this.f5441b = str2;
        this.f5442c = str3;
        this.f5443d = i4;
        this.f5444e = j;
        this.f5445f = str4;
        this.f5446g = str5;
        this.f5447h = str6;
        this.f5448i = str7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zg)) {
            return false;
        }
        zg zgVar = (zg) obj;
        return this.f5440a.equals(zgVar.f5440a) && this.f5441b.equals(zgVar.f5441b) && this.f5442c.equals(zgVar.f5442c) && this.f5443d == zgVar.f5443d && this.f5444e == zgVar.f5444e && this.f5445f.equals(zgVar.f5445f) && this.f5446g.equals(zgVar.f5446g) && this.f5447h.equals(zgVar.f5447h) && this.f5448i.equals(zgVar.f5448i);
    }

    public final int hashCode() {
        return this.f5448i.hashCode() + com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(s.f0.g(com.google.android.recaptcha.internal.a.u(this.f5443d, com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(this.f5440a.hashCode() * 31, 31, this.f5441b), 31, this.f5442c), 31), this.f5444e, 31), 31, this.f5445f), 31, this.f5446g), 31, this.f5447h);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Recipe(id=");
        sb2.append(this.f5440a);
        sb2.append(", minecraft=");
        sb2.append(this.f5441b);
        sb2.append(", fabric=");
        sb2.append(this.f5442c);
        sb2.append(", java=");
        sb2.append(this.f5443d);
        sb2.append(", ownerBytes=");
        sb2.append(this.f5444e);
        sb2.append(", ownerSha512=");
        sb2.append(this.f5445f);
        sb2.append(", resource=");
        sb2.append(this.f5446g);
        sb2.append(", bridgeSha256=");
        sb2.append(this.f5447h);
        sb2.append(", destination=");
        return l.c.m(sb2, this.f5448i, ')');
    }
}
