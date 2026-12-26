package y8;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.api.internal.p;
import v7.n;
import w8.h;
import w8.o;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e extends h {
    public final o A;

    public e(Context context, Looper looper, n nVar, o oVar, p pVar, p pVar2) {
        super(context, looper, 270, nVar, pVar, pVar2, 0);
        this.A = oVar;
    }

    @Override // w8.e, com.google.android.gms.common.api.c
    public final int a() {
        return 203400000;
    }

    @Override // w8.e
    public final IInterface d(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        return iInterfaceQueryLocalInterface instanceof c ? (c) iInterfaceQueryLocalInterface : new c(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService", 5);
    }

    @Override // w8.e
    public final v8.d[] h() {
        return n9.b.f28421c;
    }

    @Override // w8.e
    public final Bundle j() {
        o oVar = this.A;
        oVar.getClass();
        Bundle bundle = new Bundle();
        String str = oVar.f34828a;
        if (str != null) {
            bundle.putString("api", str);
        }
        return bundle;
    }

    @Override // w8.e
    public final String n() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    @Override // w8.e
    public final String o() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    @Override // w8.e
    public final boolean p() {
        return true;
    }
}
