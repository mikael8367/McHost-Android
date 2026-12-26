package v7;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.internal.ads.th;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u0 extends th implements v0 {
    public u0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IAppEventListener", 0);
    }

    @Override // v7.v0
    public final void I(String str, String str2) {
        Parcel parcelG1 = g1();
        parcelG1.writeString(str);
        parcelG1.writeString(str2);
        G1(parcelG1, 1);
    }
}
