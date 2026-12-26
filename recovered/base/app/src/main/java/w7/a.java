package w7;

import android.os.Bundle;
import android.os.Parcel;
import com.google.android.gms.internal.ads.th;
import com.google.android.gms.internal.ads.vh;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a extends th implements c {
    @Override // w7.c
    public final void endSession(e9.a aVar, String str) {
        Parcel parcelG1 = g1();
        vh.e(parcelG1, aVar);
        parcelG1.writeString(str);
        G1(parcelG1, 2);
    }

    @Override // w7.c
    public final void open(e9.a aVar, String str, String str2, Bundle bundle, boolean z2, g gVar) {
        Parcel parcelG1 = g1();
        vh.e(parcelG1, aVar);
        parcelG1.writeString(str);
        parcelG1.writeString(str2);
        vh.c(parcelG1, bundle);
        parcelG1.writeInt(z2 ? 1 : 0);
        vh.e(parcelG1, gVar);
        G1(parcelG1, 3);
    }

    @Override // w7.c
    public final void prewarm(e9.a aVar, List list, e eVar) {
        Parcel parcelG1 = g1();
        vh.e(parcelG1, aVar);
        parcelG1.writeTypedList(list);
        vh.e(parcelG1, eVar);
        G1(parcelG1, 1);
    }
}
