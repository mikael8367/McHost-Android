package androidx.versionedparcelable;

import android.os.Parcel;
import android.os.Parcelable;
import h9.g;
import o5.b;
import o5.c;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class ParcelImpl implements Parcelable {
    public static final Parcelable.Creator<ParcelImpl> CREATOR = new g(16);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f1771a;

    public ParcelImpl(Parcel parcel) {
        this.f1771a = new b(parcel).g();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        new b(parcel).i(this.f1771a);
    }
}
