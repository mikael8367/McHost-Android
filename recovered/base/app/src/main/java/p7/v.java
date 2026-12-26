package p7;

import android.os.RemoteException;
import com.google.android.gms.internal.ads.dv;
import v7.f2;
import v7.k0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j f29773b;

    public /* synthetic */ v(j jVar, int i4) {
        this.f29772a = i4;
        this.f29773b = jVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f29772a) {
            case 0:
                j jVar = this.f29773b;
                try {
                    f2 f2Var = jVar.f29753a;
                    f2Var.getClass();
                    try {
                        k0 k0Var = f2Var.f34081i;
                        if (k0Var != null) {
                            k0Var.zze();
                        }
                    } catch (RemoteException e10) {
                        a8.m.i("#007 Could not call remote method.", e10);
                        return;
                    }
                } catch (IllegalStateException e11) {
                    dv.a(jVar.getContext()).b("BaseAdView.pause", e11);
                    return;
                }
                dv.a(jVar.getContext()).b("BaseAdView.pause", e11);
                break;
            case 1:
                j jVar2 = this.f29773b;
                try {
                    f2 f2Var2 = jVar2.f29753a;
                    f2Var2.getClass();
                    try {
                        k0 k0Var2 = f2Var2.f34081i;
                        if (k0Var2 != null) {
                            k0Var2.zzf();
                        }
                    } catch (RemoteException e12) {
                        a8.m.i("#007 Could not call remote method.", e12);
                    }
                } catch (IllegalStateException e13) {
                    dv.a(jVar2.getContext()).b("BaseAdView.resume", e13);
                    return;
                }
                break;
            default:
                j jVar3 = this.f29773b;
                try {
                    f2 f2Var3 = jVar3.f29753a;
                    f2Var3.getClass();
                    try {
                        k0 k0Var3 = f2Var3.f34081i;
                        if (k0Var3 != null) {
                            k0Var3.h();
                        }
                    } catch (RemoteException e14) {
                        a8.m.i("#007 Could not call remote method.", e14);
                        return;
                    }
                } catch (IllegalStateException e15) {
                    dv.a(jVar3.getContext()).b("BaseAdView.destroy", e15);
                }
                dv.a(jVar3.getContext()).b("BaseAdView.destroy", e15);
                break;
        }
    }
}
