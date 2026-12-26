package g4;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c implements Parcelable {
    public static final Parcelable.Creator<c> CREATOR = new a8.q(9);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f21923a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f21924b;

    public c(Parcel parcel) {
        this.f21923a = parcel.createStringArrayList();
        this.f21924b = parcel.createTypedArrayList(b.CREATOR);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeStringList(this.f21923a);
        parcel.writeTypedList(this.f21924b);
    }
}
