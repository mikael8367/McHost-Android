package x9;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.z6;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f4 implements x1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z6 f35527a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AppMeasurementDynamiteService f35528b;

    public f4(AppMeasurementDynamiteService appMeasurementDynamiteService, z6 z6Var) {
        this.f35528b = appMeasurementDynamiteService;
        this.f35527a = z6Var;
    }

    @Override // x9.x1
    public final void a(long j, Bundle bundle, String str, String str2) {
        try {
            this.f35527a.D0(j, bundle, str, str2);
        } catch (RemoteException e10) {
            j1 j1Var = this.f35528b.f18181a;
            if (j1Var != null) {
                t0 t0Var = j1Var.f35599f;
                j1.l(t0Var);
                t0Var.E.f(e10, "Event listener threw exception");
            }
        }
    }
}
