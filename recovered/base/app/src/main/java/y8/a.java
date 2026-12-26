package y8;

import android.os.IBinder;
import android.os.IInterface;
import w8.h;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a extends h {
    @Override // w8.e, com.google.android.gms.common.api.c
    public final int a() {
        return 253600000;
    }

    @Override // w8.e
    public final IInterface d(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientNotificationTelemetryService");
        return iInterfaceQueryLocalInterface instanceof b ? (b) iInterfaceQueryLocalInterface : new b(iBinder, "com.google.android.gms.common.internal.service.IClientNotificationTelemetryService", 5);
    }

    @Override // w8.e
    public final v8.d[] h() {
        return n9.b.f28421c;
    }

    @Override // w8.e
    public final String n() {
        return "com.google.android.gms.common.internal.service.IClientNotificationTelemetryService";
    }

    @Override // w8.e
    public final String o() {
        return "com.google.android.gms.common.telemetry.notification.service.START";
    }

    @Override // w8.e
    public final boolean p() {
        return true;
    }
}
