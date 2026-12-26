package ea;

import android.content.Context;
import android.util.Log;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t f20806b;

    public /* synthetic */ q(t tVar, int i4) {
        this.f20805a = i4;
        this.f20806b = tVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f20805a) {
            case 0:
                t tVar = this.f20806b;
                if (tVar.f20820k != null) {
                    if (Log.isLoggable("ServiceConnMgrImpl", 4)) {
                        Log.i("ServiceConnMgrImpl", "Unbind from service.");
                    }
                    Context context = tVar.f20812b;
                    androidx.room.o oVar = tVar.j;
                    oVar.getClass();
                    context.unbindService(oVar);
                    tVar.f20816f = false;
                    tVar.f20820k = null;
                    tVar.j = null;
                    ArrayList arrayList = tVar.f20814d;
                    synchronized (arrayList) {
                        arrayList.clear();
                        break;
                    }
                    Log.i("ServiceConnMgrImpl", "notifyOnDisconnected in unbind()");
                    tVar.b();
                    return;
                }
                return;
            default:
                t tVar2 = this.f20806b;
                if (tVar2.f20820k != null) {
                    tVar2.f20820k = null;
                    Log.i("ServiceConnMgrImpl", "notifyOnDisconnected in reportBinderDeath()");
                    tVar2.b();
                    return;
                }
                return;
        }
    }
}
