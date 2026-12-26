package v7;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z1 extends x8.a {
    public static final Parcelable.Creator<z1> CREATOR = new i1(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f34185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f34186b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f34187c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public z1 f34188d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public IBinder f34189e;

    public z1(int i4, String str, String str2, z1 z1Var, IBinder iBinder) {
        this.f34185a = i4;
        this.f34186b = str;
        this.f34187c = str2;
        this.f34188d = z1Var;
        this.f34189e = iBinder;
    }

    public final u8.m e() {
        u8.m mVar;
        z1 z1Var = this.f34188d;
        Object obj = null;
        if (z1Var == null) {
            mVar = null;
        } else {
            mVar = new u8.m(z1Var.f34185a, z1Var.f34186b, z1Var.f34187c, obj, 4);
        }
        return new u8.m(this.f34185a, this.f34186b, this.f34187c, mVar, 4);
    }

    public final p7.k f() {
        u8.m mVar;
        w1 v1Var;
        z1 z1Var = this.f34188d;
        p7.q qVar = null;
        if (z1Var == null) {
            mVar = null;
        } else {
            mVar = new u8.m(z1Var.f34185a, z1Var.f34186b, z1Var.f34187c, qVar, 4);
        }
        IBinder iBinder = this.f34189e;
        if (iBinder == null) {
            v1Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IResponseInfo");
            v1Var = iInterfaceQueryLocalInterface instanceof w1 ? (w1) iInterfaceQueryLocalInterface : new v1(iBinder);
        }
        return new p7.k(this.f34185a, this.f34186b, this.f34187c, mVar, v1Var != null ? new p7.q(v1Var) : null);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = cf.g1.K(parcel, 20293);
        cf.g1.J(parcel, 1, 4);
        parcel.writeInt(this.f34185a);
        cf.g1.D(parcel, 2, this.f34186b);
        cf.g1.D(parcel, 3, this.f34187c);
        cf.g1.C(parcel, 4, this.f34188d, i4);
        cf.g1.y(parcel, 5, this.f34189e);
        cf.g1.L(parcel, iK);
    }
}
