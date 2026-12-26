package m;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y1 extends u3.b {
    public static final Parcelable.Creator<y1> CREATOR = new x1(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f28006c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f28007d;

    public y1(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f28006c = parcel.readInt();
        this.f28007d = parcel.readInt() != 0;
    }

    @Override // u3.b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        super.writeToParcel(parcel, i4);
        parcel.writeInt(this.f28006c);
        parcel.writeInt(this.f28007d ? 1 : 0);
    }
}
