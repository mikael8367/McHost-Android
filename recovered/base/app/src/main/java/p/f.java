package p;

import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import com.google.android.gms.internal.ads.yo0;
import m.u;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f extends Binder implements b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f29535a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a f29536b;

    public f(a aVar) {
        this.f29536b = aVar;
        attachInterface(this, b.a.f1800i);
        this.f29535a = new Handler(Looper.getMainLooper());
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i4, Parcel parcel, Parcel parcel2, int i10) {
        String str = b.a.f1800i;
        if (i4 >= 1 && i4 <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i4 == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        Handler handler = this.f29535a;
        a aVar = this.f29536b;
        switch (i4) {
            case 2:
                int i11 = parcel.readInt();
                Bundle bundle = (Bundle) a.a.a(parcel, Bundle.CREATOR);
                if (aVar != null) {
                    handler.post(new u(i11, bundle, this));
                    return true;
                }
                return true;
            case 3:
                String string = parcel.readString();
                Bundle bundle2 = (Bundle) a.a.a(parcel, Bundle.CREATOR);
                if (aVar != null) {
                    handler.post(new c(this, string, bundle2, 0));
                    return true;
                }
                return true;
            case 4:
                Bundle bundle3 = (Bundle) a.a.a(parcel, Bundle.CREATOR);
                if (aVar != null) {
                    handler.post(new yo0(this, bundle3));
                }
                parcel2.writeNoException();
                return true;
            case 5:
                String string2 = parcel.readString();
                Bundle bundle4 = (Bundle) a.a.a(parcel, Bundle.CREATOR);
                if (aVar != null) {
                    handler.post(new c(this, string2, bundle4, 1));
                }
                parcel2.writeNoException();
                return true;
            case 6:
                int i12 = parcel.readInt();
                Uri uri = (Uri) a.a.a(parcel, Uri.CREATOR);
                boolean z2 = parcel.readInt() != 0;
                Bundle bundle5 = (Bundle) a.a.a(parcel, Bundle.CREATOR);
                if (aVar != null) {
                    handler.post(new d(this, i12, uri, z2, bundle5));
                    return true;
                }
                return true;
            case 7:
                Bundle bundleB = aVar == null ? null : aVar.b((Bundle) a.a.a(parcel, Bundle.CREATOR), parcel.readString());
                parcel2.writeNoException();
                if (bundleB == null) {
                    parcel2.writeInt(0);
                    return true;
                }
                parcel2.writeInt(1);
                bundleB.writeToParcel(parcel2, 1);
                return true;
            case 8:
                int i13 = parcel.readInt();
                int i14 = parcel.readInt();
                Bundle bundle6 = (Bundle) a.a.a(parcel, Bundle.CREATOR);
                if (aVar != null) {
                    handler.post(new e(this, i13, i14, bundle6));
                    return true;
                }
                return true;
            case 9:
                Bundle bundle7 = (Bundle) a.a.a(parcel, Bundle.CREATOR);
                if (aVar != null) {
                    handler.post(new b(1, bundle7, this));
                    return true;
                }
                return true;
            case 10:
                int i15 = parcel.readInt();
                int i16 = parcel.readInt();
                int i17 = parcel.readInt();
                int i18 = parcel.readInt();
                int i19 = parcel.readInt();
                Bundle bundle8 = (Bundle) a.a.a(parcel, Bundle.CREATOR);
                if (aVar != null) {
                    handler.post(new b(this, i15, i16, i17, i18, i19, bundle8));
                    return true;
                }
                return true;
            case 11:
                Bundle bundle9 = (Bundle) a.a.a(parcel, Bundle.CREATOR);
                if (aVar != null) {
                    handler.post(new b(3, bundle9, this));
                    return true;
                }
                return true;
            case 12:
                Bundle bundle10 = (Bundle) a.a.a(parcel, Bundle.CREATOR);
                if (aVar != null) {
                    handler.post(new b(0, bundle10, this));
                    return true;
                }
                return true;
            default:
                return super.onTransact(i4, parcel, parcel2, i10);
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
