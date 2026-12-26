package v7;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.ps;
import com.google.android.gms.internal.ads.uh;
import com.google.android.gms.internal.ads.vh;
import com.google.android.gms.internal.ads.zq0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s extends uh implements a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.ads.mediation.d f34172a;

    public s(com.google.ads.mediation.d dVar) {
        super("com.google.android.gms.ads.internal.client.IFullScreenContentCallback");
        this.f34172a = dVar;
    }

    @Override // v7.a1
    public final void h() {
        com.google.ads.mediation.d dVar = this.f34172a;
        if (dVar != null) {
            zq0 zq0Var = (zq0) dVar.f5847d;
            zq0Var.getClass();
            w8.z.d("#008 Must be called on the main UI thread.");
            a8.m.a("Adapter called onAdOpened.");
            try {
                ((ps) zq0Var.f15752b).zzi();
            } catch (RemoteException e10) {
                a8.m.i("#007 Could not call remote method.", e10);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.uh
    public final boolean h4(int i4, Parcel parcel, Parcel parcel2) {
        if (i4 == 1) {
            z1 z1Var = (z1) vh.b(parcel, z1.CREATOR);
            vh.f(parcel);
            m3(z1Var);
        } else if (i4 == 2) {
            h();
        } else if (i4 == 3) {
            l();
        } else if (i4 != 4 && i4 != 5) {
            return false;
        }
        parcel2.writeNoException();
        return true;
    }

    @Override // v7.a1
    public final void l() {
        com.google.ads.mediation.d dVar = this.f34172a;
        if (dVar != null) {
            zq0 zq0Var = (zq0) dVar.f5847d;
            zq0Var.getClass();
            w8.z.d("#008 Must be called on the main UI thread.");
            a8.m.a("Adapter called onAdClosed.");
            try {
                ((ps) zq0Var.f15752b).zzf();
            } catch (RemoteException e10) {
                a8.m.i("#007 Could not call remote method.", e10);
            }
        }
    }

    @Override // v7.a1
    public final void m3(z1 z1Var) {
        if (this.f34172a != null) {
            z1Var.e();
        }
    }

    @Override // v7.a1
    public final void zzd() {
    }

    @Override // v7.a1
    public final void zze() {
    }
}
