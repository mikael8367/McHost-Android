package r5;

import android.net.NetworkRequest;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e {
    public static final e j = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f31425a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b6.f f31426b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f31427c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f31428d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f31429e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f31430f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f31431g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f31432h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Set f31433i;

    public e() {
        com.google.android.recaptcha.internal.a.r(1, "requiredNetworkType");
        this.f31426b = new b6.f(null);
        this.f31425a = 1;
        this.f31427c = false;
        this.f31428d = false;
        this.f31429e = false;
        this.f31430f = false;
        this.f31431g = -1L;
        this.f31432h = -1L;
        this.f31433i = wf.v.f35062a;
    }

    public final NetworkRequest a() {
        return (NetworkRequest) this.f31426b.f2146a;
    }

    public final boolean b() {
        return !this.f31433i.isEmpty();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !e.class.equals(obj.getClass())) {
            return false;
        }
        e eVar = (e) obj;
        if (this.f31427c == eVar.f31427c && this.f31428d == eVar.f31428d && this.f31429e == eVar.f31429e && this.f31430f == eVar.f31430f && this.f31431g == eVar.f31431g && this.f31432h == eVar.f31432h && kotlin.jvm.internal.m.a(a(), eVar.a()) && this.f31425a == eVar.f31425a) {
            return kotlin.jvm.internal.m.a(this.f31433i, eVar.f31433i);
        }
        return false;
    }

    public final int hashCode() {
        int iD = ((((((((t.f.d(this.f31425a) * 31) + (this.f31427c ? 1 : 0)) * 31) + (this.f31428d ? 1 : 0)) * 31) + (this.f31429e ? 1 : 0)) * 31) + (this.f31430f ? 1 : 0)) * 31;
        long j10 = this.f31431g;
        int i4 = (iD + ((int) (j10 ^ (j10 >>> 32)))) * 31;
        long j11 = this.f31432h;
        int iHashCode = (this.f31433i.hashCode() + ((i4 + ((int) (j11 ^ (j11 >>> 32)))) * 31)) * 31;
        NetworkRequest networkRequestA = a();
        return iHashCode + (networkRequestA != null ? networkRequestA.hashCode() : 0);
    }

    public final String toString() {
        return "Constraints{requiredNetworkType=" + l.c.A(this.f31425a) + ", requiresCharging=" + this.f31427c + ", requiresDeviceIdle=" + this.f31428d + ", requiresBatteryNotLow=" + this.f31429e + ", requiresStorageNotLow=" + this.f31430f + ", contentTriggerUpdateDelayMillis=" + this.f31431g + ", contentTriggerMaxDelayMillis=" + this.f31432h + ", contentUriTriggers=" + this.f31433i + ", }";
    }

    public e(b6.f fVar, int i4, boolean z2, boolean z8, boolean z10, boolean z11, long j10, long j11, Set set) {
        com.google.android.recaptcha.internal.a.r(i4, "requiredNetworkType");
        this.f31426b = fVar;
        this.f31425a = i4;
        this.f31427c = z2;
        this.f31428d = z8;
        this.f31429e = z10;
        this.f31430f = z11;
        this.f31431g = j10;
        this.f31432h = j11;
        this.f31433i = set;
    }

    public e(e other) {
        kotlin.jvm.internal.m.f(other, "other");
        this.f31427c = other.f31427c;
        this.f31428d = other.f31428d;
        this.f31426b = other.f31426b;
        this.f31425a = other.f31425a;
        this.f31429e = other.f31429e;
        this.f31430f = other.f31430f;
        this.f31433i = other.f31433i;
        this.f31431g = other.f31431g;
        this.f31432h = other.f31432h;
    }
}
