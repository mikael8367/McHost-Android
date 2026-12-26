package x9;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.app.job.JobScheduler;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.internal.measurement.o6;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p3 extends u3 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AlarmManager f35685d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public j3 f35686e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Integer f35687f;

    public p3(z3 z3Var) {
        super(z3Var);
        this.f35685d = (AlarmManager) ((j1) this.f20791a).f35593a.getSystemService("alarm");
    }

    @Override // x9.u3
    public final void A() {
        AlarmManager alarmManager = this.f35685d;
        if (alarmManager != null) {
            Context context = ((j1) this.f20791a).f35593a;
            alarmManager.cancel(PendingIntent.getBroadcast(context, 0, new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementReceiver").setAction("com.google.android.gms.measurement.UPLOAD"), o6.f17509a));
        }
        E();
    }

    public final n B() {
        if (this.f35686e == null) {
            this.f35686e = new j3(this, this.f35702b.H, 1);
        }
        return this.f35686e;
    }

    public final void D() {
        y();
        j1 j1Var = (j1) this.f20791a;
        t0 t0Var = j1Var.f35599f;
        j1.l(t0Var);
        t0Var.J.e("Unscheduling upload");
        AlarmManager alarmManager = this.f35685d;
        if (alarmManager != null) {
            Context context = j1Var.f35593a;
            alarmManager.cancel(PendingIntent.getBroadcast(context, 0, new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementReceiver").setAction("com.google.android.gms.measurement.UPLOAD"), o6.f17509a));
        }
        B().c();
        E();
    }

    public final void E() {
        JobScheduler jobScheduler = (JobScheduler) ((j1) this.f20791a).f35593a.getSystemService("jobscheduler");
        if (jobScheduler != null) {
            jobScheduler.cancel(F());
        }
    }

    public final int F() {
        if (this.f35687f == null) {
            this.f35687f = Integer.valueOf("measurement".concat(String.valueOf(((j1) this.f20791a).f35593a.getPackageName())).hashCode());
        }
        return this.f35687f.intValue();
    }
}
