package vc;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h implements Parcelable {
    public static final Parcelable.Creator<h> CREATOR = new q8.d(15);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f34281a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f34282b;

    public h() {
        this(e(), a());
    }

    public static long a() {
        return TimeUnit.NANOSECONDS.toMicros(SystemClock.elapsedRealtimeNanos());
    }

    public static long e() {
        return TimeUnit.MILLISECONDS.toMicros(System.currentTimeMillis());
    }

    public final long b() {
        return new h().f34282b - this.f34282b;
    }

    public final long c(h hVar) {
        return hVar.f34282b - this.f34282b;
    }

    public final void d() {
        this.f34281a = e();
        this.f34282b = a();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeLong(this.f34281a);
        parcel.writeLong(this.f34282b);
    }

    public h(long j, long j10) {
        this.f34281a = j;
        this.f34282b = j10;
    }
}
