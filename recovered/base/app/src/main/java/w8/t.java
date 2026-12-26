package w8;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import cf.g1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t extends x8.a {
    public static final Parcelable.Creator<t> CREATOR = new q8.d(20);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f34843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final IBinder f34844b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final v8.b f34845c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f34846d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f34847e;

    public t(int i4, IBinder iBinder, v8.b bVar, boolean z2, boolean z8) {
        this.f34843a = i4;
        this.f34844b = iBinder;
        this.f34845c = bVar;
        this.f34846d = z2;
        this.f34847e = z8;
    }

    public final boolean equals(Object obj) {
        Object m0Var;
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        if (!this.f34845c.equals(tVar.f34845c)) {
            return false;
        }
        Object m0Var2 = null;
        IBinder iBinder = this.f34844b;
        if (iBinder == null) {
            m0Var = null;
        } else {
            int i4 = a.f34737b;
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            m0Var = iInterfaceQueryLocalInterface instanceof i ? (i) iInterfaceQueryLocalInterface : new m0(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", 6);
        }
        IBinder iBinder2 = tVar.f34844b;
        if (iBinder2 != null) {
            int i10 = a.f34737b;
            IInterface iInterfaceQueryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            m0Var2 = iInterfaceQueryLocalInterface2 instanceof i ? (i) iInterfaceQueryLocalInterface2 : new m0(iBinder2, "com.google.android.gms.common.internal.IAccountAccessor", 6);
        }
        return z.l(m0Var, m0Var2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = g1.K(parcel, 20293);
        g1.J(parcel, 1, 4);
        parcel.writeInt(this.f34843a);
        g1.y(parcel, 2, this.f34844b);
        g1.C(parcel, 3, this.f34845c, i4);
        g1.J(parcel, 4, 4);
        parcel.writeInt(this.f34846d ? 1 : 0);
        g1.J(parcel, 5, 4);
        parcel.writeInt(this.f34847e ? 1 : 0);
        g1.L(parcel, iK);
    }
}
