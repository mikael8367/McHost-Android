package aa;

import a8.q;
import android.os.Parcel;
import android.os.Parcelable;
import cf.g1;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.n;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e extends x8.a implements n {
    public static final Parcelable.Creator<e> CREATOR = new q(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f327b;

    public e(String str, ArrayList arrayList) {
        this.f326a = arrayList;
        this.f327b = str;
    }

    @Override // com.google.android.gms.common.api.n
    public final Status b() {
        return this.f327b != null ? Status.f5936e : Status.E;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = g1.K(parcel, 20293);
        g1.F(parcel, 1, this.f326a);
        g1.D(parcel, 2, this.f327b);
        g1.L(parcel, iK);
    }
}
