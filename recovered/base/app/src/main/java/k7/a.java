package k7;

import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f25474f = new a(10485760, 200, UnityAdsConstants.AdOperations.SHOW_TIMEOUT_MS, 604800000, 81920);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f25475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f25476b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f25477c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f25478d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f25479e;

    public a(long j, int i4, int i10, long j10, int i11) {
        this.f25475a = j;
        this.f25476b = i4;
        this.f25477c = i10;
        this.f25478d = j10;
        this.f25479e = i11;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f25475a == aVar.f25475a && this.f25476b == aVar.f25476b && this.f25477c == aVar.f25477c && this.f25478d == aVar.f25478d && this.f25479e == aVar.f25479e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f25475a;
        int i4 = (((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.f25476b) * 1000003) ^ this.f25477c) * 1000003;
        long j10 = this.f25478d;
        return ((i4 ^ ((int) ((j10 >>> 32) ^ j10))) * 1000003) ^ this.f25479e;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("EventStoreConfig{maxStorageSizeInBytes=");
        sb2.append(this.f25475a);
        sb2.append(", loadBatchSize=");
        sb2.append(this.f25476b);
        sb2.append(", criticalSectionEnterTimeoutMs=");
        sb2.append(this.f25477c);
        sb2.append(", eventCleanUpAge=");
        sb2.append(this.f25478d);
        sb2.append(", maxBlobByteSizePerRow=");
        return l.c.f(this.f25479e, "}", sb2);
    }
}
