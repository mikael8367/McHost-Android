package ic;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import cf.g1;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u extends x8.a {
    public static final Parcelable.Creator<u> CREATOR = new h9.g(13);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bundle f23809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public q.e f23810b;

    public u(Bundle bundle) {
        this.f23809a = bundle;
    }

    public final HashMap e() {
        if (this.f23810b == null) {
            q.e eVar = new q.e(0);
            Bundle bundle = this.f23809a;
            for (String str : bundle.keySet()) {
                Object obj = bundle.get(str);
                if (obj instanceof String) {
                    String str2 = (String) obj;
                    if (!str.startsWith("google.") && !str.startsWith("gcm.") && !str.equals("from") && !str.equals("message_type") && !str.equals("collapse_key")) {
                        eVar.put(str, str2);
                    }
                }
            }
            this.f23810b = eVar;
        }
        return new HashMap(this.f23810b);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = g1.K(parcel, 20293);
        g1.v(parcel, 2, this.f23809a);
        g1.L(parcel, iK);
    }
}
