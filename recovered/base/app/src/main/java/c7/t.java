package c7;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t extends f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f3055a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f3056b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n f3057c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f3058d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f3059e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f3060f;

    public t(long j, long j10, n nVar, Integer num, String str, ArrayList arrayList) {
        j0 j0Var = j0.f3023a;
        this.f3055a = j;
        this.f3056b = j10;
        this.f3057c = nVar;
        this.f3058d = num;
        this.f3059e = str;
        this.f3060f = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f0)) {
            return false;
        }
        t tVar = (t) ((f0) obj);
        Object obj2 = j0.f3023a;
        ArrayList arrayList = tVar.f3060f;
        String str = tVar.f3059e;
        Integer num = tVar.f3058d;
        n nVar = tVar.f3057c;
        if (this.f3055a != tVar.f3055a || this.f3056b != tVar.f3056b || !this.f3057c.equals(nVar)) {
            return false;
        }
        Integer num2 = this.f3058d;
        if (num2 == null) {
            if (num != null) {
                return false;
            }
        } else if (!num2.equals(num)) {
            return false;
        }
        String str2 = this.f3059e;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        return this.f3060f.equals(arrayList) && obj2.equals(obj2);
    }

    public final int hashCode() {
        long j = this.f3055a;
        long j10 = this.f3056b;
        int iHashCode = (((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j10 >>> 32) ^ j10))) * 1000003) ^ this.f3057c.hashCode()) * 1000003;
        Integer num = this.f3058d;
        int iHashCode2 = (iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003;
        String str = this.f3059e;
        return ((((iHashCode2 ^ (str != null ? str.hashCode() : 0)) * 1000003) ^ this.f3060f.hashCode()) * 1000003) ^ j0.f3023a.hashCode();
    }

    public final String toString() {
        return "LogRequest{requestTimeMs=" + this.f3055a + ", requestUptimeMs=" + this.f3056b + ", clientInfo=" + this.f3057c + ", logSource=" + this.f3058d + ", logSourceName=" + this.f3059e + ", logEvents=" + this.f3060f + ", qosTier=" + j0.f3023a + "}";
    }
}
