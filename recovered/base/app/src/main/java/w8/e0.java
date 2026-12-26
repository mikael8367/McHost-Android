package w8;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e0 implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f34767a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f34768b;

    public e0(e eVar, int i4) {
        this.f34768b = eVar;
        this.f34767a = i4;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        int i4;
        int i10;
        e eVar = this.f34768b;
        if (iBinder == null) {
            synchronized (eVar.f34750g) {
                i4 = eVar.f34756n;
            }
            if (i4 == 3) {
                eVar.f34764v = true;
                i10 = 5;
            } else {
                i10 = 4;
            }
            c0 c0Var = eVar.f34749f;
            c0Var.sendMessage(c0Var.obtainMessage(i10, eVar.f34766x.get(), 16));
            return;
        }
        synchronized (eVar.f34751h) {
            try {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
                eVar.f34752i = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof v)) ? new v(iBinder) : (v) iInterfaceQueryLocalInterface;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        e eVar2 = this.f34768b;
        int i11 = this.f34767a;
        eVar2.getClass();
        g0 g0Var = new g0(eVar2, 0, null);
        c0 c0Var2 = eVar2.f34749f;
        c0Var2.sendMessage(c0Var2.obtainMessage(7, i11, -1, g0Var));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        e eVar = this.f34768b;
        synchronized (eVar.f34751h) {
            eVar.f34752i = null;
        }
        e eVar2 = this.f34768b;
        int i4 = this.f34767a;
        c0 c0Var = eVar2.f34749f;
        c0Var.sendMessage(c0Var.obtainMessage(6, i4, 1));
    }
}
