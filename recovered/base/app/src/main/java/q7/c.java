package q7;

import a8.m;
import android.os.RemoteException;
import p7.g;
import p7.j;
import p7.s;
import p7.t;
import v7.f2;
import v7.k0;
import v7.y2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c extends j {
    public g[] getAdSizes() {
        return this.f29753a.f34079g;
    }

    public d getAppEventListener() {
        return this.f29753a.f34080h;
    }

    public s getVideoController() {
        return this.f29753a.f34075c;
    }

    public t getVideoOptions() {
        return this.f29753a.j;
    }

    public void setAdSizes(g... gVarArr) {
        if (gVarArr == null || gVarArr.length <= 0) {
            throw new IllegalArgumentException("The supported ad sizes must contain at least one valid ad size.");
        }
        this.f29753a.d(gVarArr);
    }

    public void setAppEventListener(d dVar) {
        this.f29753a.e(dVar);
    }

    public void setManualImpressionsEnabled(boolean z2) {
        f2 f2Var = this.f29753a;
        f2Var.f34084m = z2;
        try {
            k0 k0Var = f2Var.f34081i;
            if (k0Var != null) {
                k0Var.h2(z2);
            }
        } catch (RemoteException e10) {
            m.i("#007 Could not call remote method.", e10);
        }
    }

    public void setVideoOptions(t tVar) {
        f2 f2Var = this.f29753a;
        f2Var.j = tVar;
        try {
            k0 k0Var = f2Var.f34081i;
            if (k0Var != null) {
                k0Var.D1(tVar == null ? null : new y2(tVar));
            }
        } catch (RemoteException e10) {
            m.i("#007 Could not call remote method.", e10);
        }
    }
}
