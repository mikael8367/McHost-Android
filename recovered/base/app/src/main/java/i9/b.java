package i9;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b implements d, IInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IBinder f23688a;

    public b(IBinder iBinder) {
        this.f23688a = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f23688a;
    }

    public final void m(Parcel parcel, int i4) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            this.f23688a.transact(i4, parcel, parcelObtain, 0);
            parcelObtain.readException();
        } finally {
            parcel.recycle();
            parcelObtain.recycle();
        }
    }
}
