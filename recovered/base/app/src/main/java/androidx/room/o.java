package androidx.room;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.internal.ads.cr0;
import df.h2;
import gf.l2;
import ug.b2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1707b;

    public /* synthetic */ o(Object obj, int i4) {
        this.f1706a = i4;
        this.f1707b = obj;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName name, IBinder service) {
        f fVar;
        int i4 = this.f1706a;
        Object obj = this.f1707b;
        switch (i4) {
            case 0:
                kotlin.jvm.internal.m.f(name, "name");
                kotlin.jvm.internal.m.f(service, "service");
                p pVar = (p) obj;
                int i10 = q.f1726b;
                IInterface iInterfaceQueryLocalInterface = service.queryLocalInterface(f.f1606h);
                if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof f)) {
                    e eVar = new e();
                    eVar.f1601a = service;
                    fVar = eVar;
                } else {
                    fVar = (f) iInterfaceQueryLocalInterface;
                }
                pVar.f1718g = fVar;
                try {
                    pVar.f1717f = fVar.R0(pVar.j, pVar.f1712a);
                } catch (RemoteException e10) {
                    Log.w("ROOM", "Cannot register multi-instance invalidation callback", e10);
                    return;
                }
                break;
            case 1:
                if (Log.isLoggable("ServiceConnMgrImpl", 4)) {
                    Log.i("ServiceConnMgrImpl", "onServiceConnected: ".concat(String.valueOf(name)));
                }
                ((ea.t) obj).c(new cr0(16, this, service));
                break;
            case 2:
                ga.h hVar = (ga.h) obj;
                hVar.f22182b.c("ServiceConnectionImpl.onServiceConnected(%s)", name);
                hVar.a().post(new fa.e(this, service));
                break;
            case 3:
                kotlin.jvm.internal.m.f(name, "name");
                kotlin.jvm.internal.m.f(service, "service");
                l2 l2Var = (l2) obj;
                l2Var.A = ((h2) service).f19901a;
                l2Var.B = true;
                b2 b2Var = l2Var.f22620w1;
                ag.c cVar = null;
                if (b2Var != null) {
                    b2Var.cancel(null);
                }
                l2Var.f22620w1 = ug.e0.D(androidx.lifecycle.t0.j(l2Var), null, null, new gf.m1(l2Var, cVar, 5), 3);
                xe.g gVar = l2Var.f22626y1;
                if (gVar != null) {
                    l2Var.f22626y1 = null;
                    l2.e(l2Var, gVar);
                }
                break;
            default:
                ia.c cVar2 = (ia.c) obj;
                cVar2.f23694b.b("ServiceConnectionImpl.onServiceConnected(%s)", name);
                cVar2.a().post(new ia.a(this, service));
                break;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName name) {
        switch (this.f1706a) {
            case 0:
                kotlin.jvm.internal.m.f(name, "name");
                ((p) this.f1707b).f1718g = null;
                break;
            case 1:
                if (Log.isLoggable("ServiceConnMgrImpl", 4)) {
                    Log.i("ServiceConnMgrImpl", "onServiceDisconnected: ".concat(String.valueOf(name)));
                }
                ((ea.t) this.f1707b).c(new androidx.lifecycle.a0(this, 7));
                break;
            case 2:
                ga.h hVar = (ga.h) this.f1707b;
                hVar.f22182b.c("ServiceConnectionImpl.onServiceDisconnected(%s)", name);
                hVar.a().post(new ga.g(this, 1));
                break;
            case 3:
                kotlin.jvm.internal.m.f(name, "name");
                l2 l2Var = (l2) this.f1707b;
                l2Var.B = false;
                l2Var.A = null;
                b2 b2Var = l2Var.f22620w1;
                if (b2Var != null) {
                    b2Var.cancel(null);
                }
                break;
            default:
                ia.c cVar = (ia.c) this.f1707b;
                cVar.f23694b.b("ServiceConnectionImpl.onServiceDisconnected(%s)", name);
                cVar.a().post(new ia.b(this, 0));
                break;
        }
    }
}
