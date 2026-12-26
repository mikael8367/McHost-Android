package f9;

import android.os.Parcel;
import com.google.android.gms.internal.ads.th;
import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i extends th {
    public final e9.a i4(e9.b bVar, String str, int i4) {
        Parcel parcelU0 = u0();
        p9.g.b(parcelU0, bVar);
        parcelU0.writeString(str);
        parcelU0.writeInt(i4);
        return f0.j(i0(parcelU0, 2));
    }

    public final e9.a j4(e9.b bVar, String str, int i4) {
        Parcel parcelU0 = u0();
        p9.g.b(parcelU0, bVar);
        parcelU0.writeString(str);
        parcelU0.writeInt(i4);
        return f0.j(i0(parcelU0, 4));
    }

    public final e9.a k4(e9.b bVar, String str, int i4, e9.b bVar2) {
        Parcel parcelU0 = u0();
        p9.g.b(parcelU0, bVar);
        parcelU0.writeString(str);
        parcelU0.writeInt(i4);
        p9.g.b(parcelU0, bVar2);
        return f0.j(i0(parcelU0, 8));
    }
}
