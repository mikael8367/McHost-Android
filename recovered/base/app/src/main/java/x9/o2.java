package x9;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.os.PersistableBundle;
import com.google.android.gms.internal.ads.hc;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o2 extends g0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public JobScheduler f35666c;

    @Override // x9.g0
    public final boolean A() {
        return true;
    }

    public final void B(long j) {
        j1 j1Var = (j1) this.f20791a;
        y();
        x();
        JobScheduler jobScheduler = this.f35666c;
        if (jobScheduler != null && jobScheduler.getPendingJob("measurement-client".concat(String.valueOf(j1Var.f35593a.getPackageName())).hashCode()) != null) {
            t0 t0Var = j1Var.f35599f;
            j1.l(t0Var);
            t0Var.J.e("[sgtm] There's an existing pending job, skip this schedule.");
            return;
        }
        int iD = D();
        if (iD != 2) {
            t0 t0Var2 = j1Var.f35599f;
            j1.l(t0Var2);
            t0Var2.J.f(hc.C(iD), "[sgtm] Not eligible for Scion upload");
            return;
        }
        t0 t0Var3 = j1Var.f35599f;
        j1.l(t0Var3);
        t0Var3.J.f(Long.valueOf(j), "[sgtm] Scheduling Scion upload, millis");
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString(HandleInvocationsFromAdViewer.KEY_ACTION, "com.google.android.gms.measurement.SCION_UPLOAD");
        JobInfo jobInfoBuild = new JobInfo.Builder("measurement-client".concat(String.valueOf(j1Var.f35593a.getPackageName())).hashCode(), new ComponentName(j1Var.f35593a, "com.google.android.gms.measurement.AppMeasurementJobService")).setRequiredNetworkType(1).setMinimumLatency(j).setOverrideDeadline(j + j).setExtras(persistableBundle).build();
        JobScheduler jobScheduler2 = this.f35666c;
        w8.z.h(jobScheduler2);
        int iSchedule = jobScheduler2.schedule(jobInfoBuild);
        t0 t0Var4 = j1Var.f35599f;
        j1.l(t0Var4);
        t0Var4.J.f(iSchedule == 1 ? "SUCCESS" : "FAILURE", "[sgtm] Scion upload job scheduled with result");
    }

    public final int D() {
        j1 j1Var = (j1) this.f20791a;
        y();
        x();
        if (this.f35666c == null) {
            return 7;
        }
        Boolean boolM = j1Var.f35597d.M("google_analytics_sgtm_upload_enabled");
        if (!(boolM == null ? false : boolM.booleanValue())) {
            return 8;
        }
        if (j1Var.q().F < 119000) {
            return 6;
        }
        if (e4.U(j1Var.f35593a)) {
            return !j1Var.o().F() ? 5 : 2;
        }
        return 3;
    }
}
