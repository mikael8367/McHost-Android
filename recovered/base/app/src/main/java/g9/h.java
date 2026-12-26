package g9;

import a8.q;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;
import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public enum h implements Parcelable {
    NOT_SUPPORTED_ERR(9),
    INVALID_STATE_ERR(11),
    SECURITY_ERR(18),
    NETWORK_ERR(19),
    ABORT_ERR(20),
    TIMEOUT_ERR(23),
    ENCODING_ERR(27),
    UNKNOWN_ERR(28),
    CONSTRAINT_ERR(29),
    DATA_ERR(30),
    NOT_ALLOWED_ERR(35),
    ATTESTATION_NOT_PRIVATE_ERR(36);

    public static final Parcelable.Creator<h> CREATOR = new q(23);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f22156a;

    h(int i4) {
        this.f22156a = i4;
    }

    public static h a(int i4) throws g {
        for (h hVar : values()) {
            if (i4 == hVar.f22156a) {
                return hVar;
            }
        }
        Locale locale = Locale.US;
        throw new g(f0.n("Error code ", i4, " is not supported"));
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeInt(this.f22156a);
    }
}
