package v7;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.internal.ads.qy0;
import com.google.android.gms.internal.ads.uh;
import com.google.android.gms.internal.ads.vh;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u2 extends uh implements r1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p7.n f34173a;

    public u2(p7.n nVar) {
        super("com.google.android.gms.ads.internal.client.IOnPaidEventListener");
        this.f34173a = nVar;
    }

    public static r1 i4(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IOnPaidEventListener");
        return iInterfaceQueryLocalInterface instanceof r1 ? (r1) iInterfaceQueryLocalInterface : new q1(iBinder);
    }

    @Override // v7.r1
    public final void X(f3 f3Var) {
        p7.n nVar = this.f34173a;
        if (nVar != null) {
            int i4 = f3Var.f34088b;
            nVar.a(new qy0(f3Var.f34089c, f3Var.f34090d));
        }
    }

    @Override // com.google.android.gms.internal.ads.uh
    public final boolean h4(int i4, Parcel parcel, Parcel parcel2) {
        if (i4 == 1) {
            f3 f3Var = (f3) vh.b(parcel, f3.CREATOR);
            vh.f(parcel);
            X(f3Var);
            parcel2.writeNoException();
            return true;
        }
        if (i4 != 2) {
            return false;
        }
        boolean zZzf = zzf();
        parcel2.writeNoException();
        ClassLoader classLoader = vh.f13893a;
        parcel2.writeInt(zZzf ? 1 : 0);
        return true;
    }

    @Override // v7.r1
    public final boolean zzf() {
        return this.f34173a == null;
    }
}
