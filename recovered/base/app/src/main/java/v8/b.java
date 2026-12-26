package v8;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import cf.g1;
import java.util.Arrays;
import s1.v;
import w8.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b extends x8.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f34194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f34195b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PendingIntent f34196c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f34197d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Integer f34198e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b f34193f = new b(0, null, null);
    public static final Parcelable.Creator<b> CREATOR = new q8.d(12);

    public b(int i4, int i10, PendingIntent pendingIntent, String str, Integer num) {
        this.f34194a = i4;
        this.f34195b = i10;
        this.f34196c = pendingIntent;
        this.f34197d = str;
        this.f34198e = num;
    }

    public static String e(int i4) {
        if (i4 == 99) {
            return "UNFINISHED";
        }
        if (i4 == 1500) {
            return "DRIVE_EXTERNAL_STORAGE_REQUIRED";
        }
        switch (i4) {
            case -1:
                return "UNKNOWN";
            case 0:
                return "SUCCESS";
            case 1:
                return "SERVICE_MISSING";
            case 2:
                return "SERVICE_VERSION_UPDATE_REQUIRED";
            case 3:
                return "SERVICE_DISABLED";
            case 4:
                return "SIGN_IN_REQUIRED";
            case 5:
                return "INVALID_ACCOUNT";
            case 6:
                return "RESOLUTION_REQUIRED";
            case 7:
                return "NETWORK_ERROR";
            case 8:
                return "INTERNAL_ERROR";
            case 9:
                return "SERVICE_INVALID";
            case 10:
                return "DEVELOPER_ERROR";
            case 11:
                return "LICENSE_CHECK_FAILED";
            default:
                switch (i4) {
                    case 13:
                        return "CANCELED";
                    case 14:
                        return "TIMEOUT";
                    case 15:
                        return "INTERRUPTED";
                    case 16:
                        return "API_UNAVAILABLE";
                    case 17:
                        return "SIGN_IN_FAILED";
                    case 18:
                        return "SERVICE_UPDATING";
                    case 19:
                        return "SERVICE_MISSING_PERMISSION";
                    case 20:
                        return "RESTRICTED_PROFILE";
                    case 21:
                        return "API_VERSION_UPDATE_REQUIRED";
                    case 22:
                        return "RESOLUTION_ACTIVITY_NOT_FOUND";
                    case 23:
                        return "API_DISABLED";
                    case 24:
                        return "API_DISABLED_FOR_CONNECTION";
                    case 25:
                        return "API_INSTALL_REQUIRED";
                    default:
                        return x8.b.a(new StringBuilder(String.valueOf(i4).length() + 20), "UNKNOWN_ERROR_CODE(", i4, ")");
                }
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f34195b == bVar.f34195b && z.l(this.f34196c, bVar.f34196c) && z.l(this.f34197d, bVar.f34197d) && z.l(this.f34198e, bVar.f34198e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f34195b), this.f34196c, this.f34197d, this.f34198e});
    }

    public final String toString() {
        v vVar = new v(this);
        vVar.a(e(this.f34195b), "statusCode");
        vVar.a(this.f34196c, "resolution");
        vVar.a(this.f34197d, "message");
        vVar.a(this.f34198e, "clientMethodKey");
        return vVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = g1.K(parcel, 20293);
        g1.J(parcel, 1, 4);
        parcel.writeInt(this.f34194a);
        g1.J(parcel, 2, 4);
        parcel.writeInt(this.f34195b);
        g1.C(parcel, 3, this.f34196c, i4);
        g1.D(parcel, 4, this.f34197d);
        Integer num = this.f34198e;
        if (num != null) {
            g1.J(parcel, 5, 4);
            parcel.writeInt(num.intValue());
        }
        g1.L(parcel, iK);
    }

    public b(int i4, PendingIntent pendingIntent, String str) {
        this(1, i4, pendingIntent, str, null);
    }
}
