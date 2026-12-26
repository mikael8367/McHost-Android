package w8;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f0 extends u {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final IBinder f34775g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ e f34776h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(e eVar, int i4, IBinder iBinder, Bundle bundle) {
        super(eVar, i4, bundle);
        this.f34776h = eVar;
        this.f34775g = iBinder;
    }

    @Override // w8.u
    public final boolean a() {
        IBinder iBinder = this.f34775g;
        try {
            z.h(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            e eVar = this.f34776h;
            if (!eVar.n().equals(interfaceDescriptor)) {
                String strN = eVar.n();
                Log.w("GmsClient", s.f0.q(new StringBuilder(strN.length() + 34 + String.valueOf(interfaceDescriptor).length()), "service descriptor mismatch: ", strN, " vs. ", interfaceDescriptor));
                return false;
            }
            IInterface iInterfaceD = eVar.d(iBinder);
            if (iInterfaceD == null || !(eVar.t(2, 4, iInterfaceD) || eVar.t(3, 4, iInterfaceD))) {
                return false;
            }
            eVar.f34763u = null;
            b bVar = eVar.f34757o;
            if (bVar == null) {
                return true;
            }
            bVar.onConnected();
            return true;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }

    @Override // w8.u
    public final void b(v8.b bVar) {
        c cVar = this.f34776h.f34758p;
        if (cVar != null) {
            cVar.M(bVar);
        }
        System.currentTimeMillis();
    }
}
