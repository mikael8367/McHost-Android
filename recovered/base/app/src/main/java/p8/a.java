package p8;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import cf.g1;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import w8.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a extends x8.a {
    public static final Parcelable.Creator<a> CREATOR = new h9.g(18);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29774a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f29775b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f29776c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f29777d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final GoogleSignInAccount f29778e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final PendingIntent f29779f;

    public a(String str, String str2, String str3, ArrayList arrayList, GoogleSignInAccount googleSignInAccount, PendingIntent pendingIntent) {
        this.f29774a = str;
        this.f29775b = str2;
        this.f29776c = str3;
        z.h(arrayList);
        this.f29777d = arrayList;
        this.f29779f = pendingIntent;
        this.f29778e = googleSignInAccount;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return z.l(this.f29774a, aVar.f29774a) && z.l(this.f29775b, aVar.f29775b) && z.l(this.f29776c, aVar.f29776c) && z.l(this.f29777d, aVar.f29777d) && z.l(this.f29779f, aVar.f29779f) && z.l(this.f29778e, aVar.f29778e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f29774a, this.f29775b, this.f29776c, this.f29777d, this.f29779f, this.f29778e});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = g1.K(parcel, 20293);
        g1.D(parcel, 1, this.f29774a);
        g1.D(parcel, 2, this.f29775b);
        g1.D(parcel, 3, this.f29776c);
        g1.F(parcel, 4, this.f29777d);
        g1.C(parcel, 5, this.f29778e, i4);
        g1.C(parcel, 6, this.f29779f, i4);
        g1.L(parcel, iK);
    }
}
