package ab;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import cf.g1;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y implements x8.d {
    public static final Parcelable.Creator<y> CREATOR = new b(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public x f385b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public za.z f386c;

    public y(d dVar) {
        this.f384a = dVar;
        ArrayList arrayList = dVar.f336e;
        this.f385b = null;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            if (!TextUtils.isEmpty(((z) arrayList.get(i4)).E)) {
                this.f385b = new x(((z) arrayList.get(i4)).f388b, ((z) arrayList.get(i4)).E, dVar.F);
            }
        }
        if (this.f385b == null) {
            this.f385b = new x(dVar.F);
        }
        this.f386c = dVar.G;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = g1.K(parcel, 20293);
        g1.C(parcel, 1, this.f384a, i4);
        g1.C(parcel, 2, this.f385b, i4);
        g1.C(parcel, 3, this.f386c, i4);
        g1.L(parcel, iK);
    }
}
