package aa;

import a8.q;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import cf.g1;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b extends x8.a implements n {
    public static final Parcelable.Creator<b> CREATOR = new q(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f324b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Intent f325c;

    public b(int i4, int i10, Intent intent) {
        this.f323a = i4;
        this.f324b = i10;
        this.f325c = intent;
    }

    @Override // com.google.android.gms.common.api.n
    public final Status b() {
        return this.f324b == 0 ? Status.f5936e : Status.E;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = g1.K(parcel, 20293);
        g1.J(parcel, 1, 4);
        parcel.writeInt(this.f323a);
        g1.J(parcel, 2, 4);
        parcel.writeInt(this.f324b);
        g1.C(parcel, 3, this.f325c, i4);
        g1.L(parcel, iK);
    }
}
