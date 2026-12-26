package ea;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c extends com.google.android.gms.internal.play_billing.h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f20763b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ oj.a f20764c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(f fVar, oj.a aVar) {
        super("com.google.android.play.core.hsdp.protocol.IHsdpServicePrewarmListener", 7);
        this.f20764c = aVar;
        this.f20763b = fVar;
    }

    @Override // com.google.android.gms.internal.play_billing.h
    public final boolean g1(Parcel parcel, int i4) {
        if (i4 != 1) {
            if (i4 != 2) {
                return false;
            }
            Parcelable.Creator creator = Bundle.CREATOR;
            s9.a.b(parcel);
            t tVar = this.f20763b.f20773b;
            tVar.getClass();
            tVar.c(new q(tVar, 0));
            return true;
        }
        Parcelable.Creator creator2 = Bundle.CREATOR;
        Bundle bundle = (Bundle) s9.a.a(parcel);
        s9.a.b(parcel);
        w7.e eVar = (w7.e) this.f20764c.f28842b;
        int i10 = bundle.getInt("hsdpPrewarmStatusCode", 1);
        if (!bundle.containsKey("hsdpPrewarmStatusCode")) {
            Log.w("HsdpClientImpl", "HsdpServicePrewarmListener.onStateChange: cannot find status code");
        }
        if (Log.isLoggable("HsdpClientImpl", 3)) {
            Log.d("HsdpClientImpl", "HsdpServicePrewarmListener.onStateChange: " + i10);
        }
        String string = bundle.getString("errorMessage", "");
        if (i10 != 2) {
            if (i10 != 6) {
                Bundle bundle2 = new Bundle();
                bundle2.putInt("errorCode", i10);
                bundle2.putString("errorMessage", string);
                if (eVar != null) {
                    try {
                        eVar.r(bundle2);
                    } catch (RemoteException e10) {
                        a8.m.d("RemoteException in HsdpPrewarmListener.onError", e10);
                    }
                }
            } else {
                Bundle bundle3 = new Bundle();
                if (eVar != null) {
                    try {
                        eVar.J2(bundle3);
                    } catch (RemoteException e11) {
                        a8.m.d("RemoteException in HsdpPrewarmListener.onCompleted", e11);
                    }
                }
            }
        }
        return true;
    }
}
