package x9;

import android.os.Parcel;
import com.google.android.gms.internal.ads.th;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i0 extends th implements j0 {
    @Override // x9.j0
    public final void A3(List list) {
        Parcel parcelU0 = u0();
        parcelU0.writeTypedList(list);
        J0(parcelU0);
    }
}
