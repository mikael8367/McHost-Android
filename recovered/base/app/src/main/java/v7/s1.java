package v7;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.internal.ads.th;
import com.google.android.gms.internal.ads.vh;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s1 extends th implements t1 {
    public s1(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IOutOfContextTester", 0);
    }

    @Override // v7.t1
    public final void W1(String str, e9.a aVar, e9.a aVar2) {
        Parcel parcelG1 = g1();
        parcelG1.writeString(str);
        vh.e(parcelG1, aVar);
        vh.e(parcelG1, aVar2);
        G1(parcelG1, 1);
    }
}
