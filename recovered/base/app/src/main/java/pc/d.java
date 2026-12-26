package pc;

import android.os.Parcel;
import android.os.Parcelable;
import h9.g;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d implements Parcelable {
    public static final Parcelable.Creator<d> CREATOR = new g(26);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicLong f29918b;

    public d(String str) {
        this.f29917a = str;
        this.f29918b = new AtomicLong(0L);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeString(this.f29917a);
        parcel.writeLong(this.f29918b.get());
    }

    public d(Parcel parcel) {
        this.f29917a = parcel.readString();
        this.f29918b = new AtomicLong(parcel.readLong());
    }
}
