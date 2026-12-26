package ab;

import android.os.Parcel;
import android.os.Parcelable;
import cf.g1;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e implements x8.d {
    public static final Parcelable.Creator<e> CREATOR = new b(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f338a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f339b;

    public e(long j, long j10) {
        this.f338a = j;
        this.f339b = j10;
    }

    public static e a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            return new e(jSONObject.getLong("lastSignInTimestamp"), jSONObject.getLong("creationTimestamp"));
        } catch (JSONException unused) {
            return null;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = g1.K(parcel, 20293);
        g1.J(parcel, 1, 8);
        parcel.writeLong(this.f338a);
        g1.J(parcel, 2, 8);
        parcel.writeLong(this.f339b);
        g1.L(parcel, iK);
    }
}
