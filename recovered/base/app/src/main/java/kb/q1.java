package kb;

import com.google.android.gms.internal.p000firebaseauthapi.j7;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f25792a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f25793b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f25794c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f25795d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f25796e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final j7 f25797f;

    public q1(String str, String str2, String str3, String str4, int i4, j7 j7Var) {
        if (str == null) {
            throw new NullPointerException("Null appIdentifier");
        }
        this.f25792a = str;
        if (str2 == null) {
            throw new NullPointerException("Null versionCode");
        }
        this.f25793b = str2;
        if (str3 == null) {
            throw new NullPointerException("Null versionName");
        }
        this.f25794c = str3;
        if (str4 == null) {
            throw new NullPointerException("Null installUuid");
        }
        this.f25795d = str4;
        this.f25796e = i4;
        this.f25797f = j7Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof q1)) {
            return false;
        }
        q1 q1Var = (q1) obj;
        return this.f25792a.equals(q1Var.f25792a) && this.f25793b.equals(q1Var.f25793b) && this.f25794c.equals(q1Var.f25794c) && this.f25795d.equals(q1Var.f25795d) && this.f25796e == q1Var.f25796e && this.f25797f.equals(q1Var.f25797f);
    }

    public final int hashCode() {
        return ((((((((((this.f25792a.hashCode() ^ 1000003) * 1000003) ^ this.f25793b.hashCode()) * 1000003) ^ this.f25794c.hashCode()) * 1000003) ^ this.f25795d.hashCode()) * 1000003) ^ this.f25796e) * 1000003) ^ this.f25797f.hashCode();
    }

    public final String toString() {
        return "AppData{appIdentifier=" + this.f25792a + ", versionCode=" + this.f25793b + ", versionName=" + this.f25794c + ", installUuid=" + this.f25795d + ", deliveryMechanism=" + this.f25796e + ", developmentPlatformProvider=" + this.f25797f + "}";
    }
}
