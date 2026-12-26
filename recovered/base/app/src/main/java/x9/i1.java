package x9;

import com.google.android.gms.internal.measurement.v6;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35578a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v6 f35579b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AppMeasurementDynamiteService f35580c;

    public /* synthetic */ i1(AppMeasurementDynamiteService appMeasurementDynamiteService, v6 v6Var, int i4) {
        this.f35578a = i4;
        this.f35579b = v6Var;
        this.f35580c = appMeasurementDynamiteService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f35578a) {
            case 0:
                c3 c3VarO = this.f35580c.f18181a.o();
                v6 v6Var = this.f35579b;
                c3VarO.x();
                c3VarO.y();
                c3VarO.N(new androidx.room.n0(22, c3VarO, c3VarO.P(false), v6Var, false));
                break;
            default:
                AppMeasurementDynamiteService appMeasurementDynamiteService = this.f35580c;
                e4 e4Var = appMeasurementDynamiteService.f18181a.E;
                j1.j(e4Var);
                j1 j1Var = appMeasurementDynamiteService.f18181a;
                e4Var.p0(this.f35579b, j1Var.U != null && j1Var.U.booleanValue());
                break;
        }
    }
}
