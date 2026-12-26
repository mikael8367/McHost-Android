package g4;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d0 implements Parcelable {
    public static final Parcelable.Creator<d0> CREATOR = new a8.q(11);
    public ArrayList C;
    public ArrayList D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f21950a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList f21951b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b[] f21952c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f21953d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f21954e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList f21955f;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeStringList(this.f21950a);
        parcel.writeStringList(this.f21951b);
        parcel.writeTypedArray(this.f21952c, i4);
        parcel.writeInt(this.f21953d);
        parcel.writeString(this.f21954e);
        parcel.writeStringList(this.f21955f);
        parcel.writeTypedList(this.C);
        parcel.writeTypedList(this.D);
    }
}
