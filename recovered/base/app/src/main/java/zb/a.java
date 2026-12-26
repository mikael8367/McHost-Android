package zb;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37133a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f37134b;

    public a(String str, ArrayList arrayList) {
        if (str == null) {
            throw new NullPointerException("Null userAgent");
        }
        this.f37133a = str;
        this.f37134b = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f37133a.equals(aVar.f37133a) && this.f37134b.equals(aVar.f37134b);
    }

    public final int hashCode() {
        return ((this.f37133a.hashCode() ^ 1000003) * 1000003) ^ this.f37134b.hashCode();
    }

    public final String toString() {
        return "HeartBeatResult{userAgent=" + this.f37133a + ", usedDates=" + this.f37134b + "}";
    }
}
