package w8;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d0 extends com.google.android.gms.internal.play_billing.h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public e f34741b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f34742c;

    public d0(e eVar, int i4) {
        super("com.google.android.gms.common.internal.IGmsCallbacks", 5);
        this.f34741b = eVar;
        this.f34742c = i4;
    }

    @Override // com.google.android.gms.internal.play_billing.h
    public final boolean J0(int i4, Parcel parcel, Parcel parcel2) {
        if (i4 == 1) {
            int i10 = parcel.readInt();
            IBinder strongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) p9.g.a(parcel, Bundle.CREATOR);
            p9.g.c(parcel);
            z.i(this.f34741b, "onPostInitComplete can be called only once per call to getRemoteService");
            e eVar = this.f34741b;
            int i11 = this.f34742c;
            eVar.getClass();
            f0 f0Var = new f0(eVar, i10, strongBinder, bundle);
            c0 c0Var = eVar.f34749f;
            c0Var.sendMessage(c0Var.obtainMessage(1, i11, -1, f0Var));
            this.f34741b = null;
        } else if (i4 == 2) {
            parcel.readInt();
            p9.g.c(parcel);
            Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
        } else {
            if (i4 != 3) {
                return false;
            }
            int i12 = parcel.readInt();
            IBinder strongBinder2 = parcel.readStrongBinder();
            h0 h0Var = (h0) p9.g.a(parcel, h0.CREATOR);
            p9.g.c(parcel);
            e eVar2 = this.f34741b;
            z.i(eVar2, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
            z.h(h0Var);
            eVar2.f34765w = h0Var;
            if (eVar2.s()) {
                f fVar = h0Var.f34788d;
                l lVarB = l.b();
                m mVar = fVar == null ? null : fVar.f34769a;
                synchronized (lVarB) {
                    try {
                        if (mVar == null) {
                            mVar = l.f34809c;
                        } else {
                            m mVar2 = (m) lVarB.f34810a;
                            if (mVar2 == null || mVar2.f34820a < mVar.f34820a) {
                            }
                        }
                        lVarB.f34810a = mVar;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            Bundle bundle2 = h0Var.f34785a;
            z.i(this.f34741b, "onPostInitComplete can be called only once per call to getRemoteService");
            e eVar3 = this.f34741b;
            int i13 = this.f34742c;
            eVar3.getClass();
            f0 f0Var2 = new f0(eVar3, i12, strongBinder2, bundle2);
            c0 c0Var2 = eVar3.f34749f;
            c0Var2.sendMessage(c0Var2.obtainMessage(1, i13, -1, f0Var2));
            this.f34741b = null;
        }
        parcel2.writeNoException();
        return true;
    }
}
