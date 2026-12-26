package y7;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import cf.g1;
import x9.v;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e extends x8.a {
    public static final Parcelable.Creator<e> CREATOR = new v(7);
    public final String C;
    public final Intent D;
    public final a E;
    public final boolean F;
    public final Bundle G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f36532a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f36533b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f36534c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f36535d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f36536e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f36537f;

    public e(String str, String str2, String str3, String str4, String str5, String str6, String str7, Intent intent, IBinder iBinder, boolean z2, Bundle bundle) {
        this.f36532a = str;
        this.f36533b = str2;
        this.f36534c = str3;
        this.f36535d = str4;
        this.f36536e = str5;
        this.f36537f = str6;
        this.C = str7;
        this.D = intent;
        this.E = (a) e9.b.G1(e9.b.z1(iBinder));
        this.F = z2;
        this.G = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = g1.K(parcel, 20293);
        g1.D(parcel, 2, this.f36532a);
        g1.D(parcel, 3, this.f36533b);
        g1.D(parcel, 4, this.f36534c);
        g1.D(parcel, 5, this.f36535d);
        g1.D(parcel, 6, this.f36536e);
        g1.D(parcel, 7, this.f36537f);
        g1.D(parcel, 8, this.C);
        g1.C(parcel, 9, this.D, i4);
        g1.y(parcel, 10, new e9.b(this.E));
        g1.J(parcel, 11, 4);
        parcel.writeInt(this.F ? 1 : 0);
        g1.v(parcel, 12, this.G);
        g1.L(parcel, iK);
    }

    public e(Intent intent, a aVar) {
        this(null, null, null, null, null, null, null, intent, new e9.b(aVar), false, new Bundle());
    }

    public e(String str, String str2, String str3, String str4, String str5, String str6, String str7, a aVar) {
        this(str, str2, str3, str4, str5, str6, str7, null, new e9.b(aVar), false, new Bundle());
    }
}
