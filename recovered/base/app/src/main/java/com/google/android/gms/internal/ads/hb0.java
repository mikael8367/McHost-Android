package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class hb0 extends v7.y1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f8606a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v7.a2 f8607b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final us f8608c;

    public hb0(v7.a2 a2Var, us usVar) {
        this.f8607b = a2Var;
        this.f8608c = usVar;
    }

    @Override // v7.a2
    public final void S(boolean z2) throws RemoteException {
        throw new RemoteException();
    }

    @Override // v7.a2
    public final void a() throws RemoteException {
        throw new RemoteException();
    }

    @Override // v7.a2
    public final void q3(v7.b2 b2Var) {
        synchronized (this.f8606a) {
            try {
                v7.a2 a2Var = this.f8607b;
                if (a2Var != null) {
                    a2Var.q3(b2Var);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // v7.a2
    public final void zze() throws RemoteException {
        throw new RemoteException();
    }

    @Override // v7.a2
    public final void zzf() throws RemoteException {
        throw new RemoteException();
    }

    @Override // v7.a2
    public final boolean zzh() throws RemoteException {
        throw new RemoteException();
    }

    @Override // v7.a2
    public final int zzi() throws RemoteException {
        throw new RemoteException();
    }

    @Override // v7.a2
    public final float zzj() {
        us usVar = this.f8608c;
        return usVar != null ? usVar.s() : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    @Override // v7.a2
    public final float zzk() {
        us usVar = this.f8608c;
        return usVar != null ? usVar.H() : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    @Override // v7.a2
    public final float zzm() throws RemoteException {
        throw new RemoteException();
    }

    @Override // v7.a2
    public final boolean zzn() throws RemoteException {
        throw new RemoteException();
    }

    @Override // v7.a2
    public final v7.b2 zzo() {
        synchronized (this.f8606a) {
            try {
                v7.a2 a2Var = this.f8607b;
                if (a2Var == null) {
                    return null;
                }
                return a2Var.zzo();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // v7.a2
    public final boolean zzp() throws RemoteException {
        throw new RemoteException();
    }
}
