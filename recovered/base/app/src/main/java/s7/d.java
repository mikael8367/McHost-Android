package s7;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import cf.g1;
import com.google.android.gms.internal.ads.ji;
import v7.u0;
import v7.v0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d extends x8.a {
    public static final Parcelable.Creator<d> CREATOR = new q8.d(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f32071a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v0 f32072b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final IBinder f32073c;

    public d(boolean z2, IBinder iBinder, IBinder iBinder2) {
        v0 u0Var;
        this.f32071a = z2;
        if (iBinder != null) {
            int i4 = ji.f9399b;
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAppEventListener");
            u0Var = iInterfaceQueryLocalInterface instanceof v0 ? (v0) iInterfaceQueryLocalInterface : new u0(iBinder);
        } else {
            u0Var = null;
        }
        this.f32072b = u0Var;
        this.f32073c = iBinder2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = g1.K(parcel, 20293);
        g1.J(parcel, 1, 4);
        parcel.writeInt(this.f32071a ? 1 : 0);
        v0 v0Var = this.f32072b;
        g1.y(parcel, 2, v0Var == null ? null : v0Var.asBinder());
        g1.y(parcel, 3, this.f32073c);
        g1.L(parcel, iK);
    }
}
