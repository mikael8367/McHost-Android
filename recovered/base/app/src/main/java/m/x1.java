package m;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x1 implements Parcelable.ClassLoaderCreator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27991a;

    public /* synthetic */ x1(int i4) {
        this.f27991a = i4;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f27991a) {
            case 0:
                return new y1(parcel, null);
            default:
                if (parcel.readParcelable(null) == null) {
                    return u3.b.f33229b;
                }
                throw new IllegalStateException("superState must be null");
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i4) {
        switch (this.f27991a) {
            case 0:
                return new y1[i4];
            default:
                return new u3.b[i4];
        }
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        switch (this.f27991a) {
            case 0:
                return new y1(parcel, classLoader);
            default:
                if (parcel.readParcelable(classLoader) == null) {
                    return u3.b.f33229b;
                }
                throw new IllegalStateException("superState must be null");
        }
    }
}
