package x9;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t extends x8.a implements Iterable {
    public static final Parcelable.Creator<t> CREATOR = new q8.d(29);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bundle f35746a;

    public t(Bundle bundle) {
        this.f35746a = bundle;
    }

    public final Object e(String str) {
        return this.f35746a.get(str);
    }

    public final Double f() {
        return Double.valueOf(this.f35746a.getDouble("value"));
    }

    public final String g() {
        return this.f35746a.getString(InAppPurchaseMetaData.KEY_CURRENCY);
    }

    public final Bundle h() {
        return new Bundle(this.f35746a);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new s(this);
    }

    public final String toString() {
        return this.f35746a.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = cf.g1.K(parcel, 20293);
        cf.g1.v(parcel, 2, h());
        cf.g1.L(parcel, iK);
    }
}
