package da;

import android.os.Bundle;
import android.os.Parcel;
import com.google.android.gms.internal.ads.th;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e extends th implements g {
    /* JADX WARN: Multi-variable type inference failed */
    public final void i4(String str, String str2, String str3, Bundle bundle, h hVar) {
        Parcel parcelU0 = u0();
        parcelU0.writeString(str);
        parcelU0.writeString(str2);
        parcelU0.writeString(str3);
        int i4 = s9.a.f32076a;
        parcelU0.writeInt(1);
        bundle.writeToParcel(parcelU0, 0);
        if (hVar == 0) {
            parcelU0.writeStrongBinder(null);
        } else {
            parcelU0.writeStrongBinder(hVar);
        }
        B0(parcelU0, 2);
    }
}
