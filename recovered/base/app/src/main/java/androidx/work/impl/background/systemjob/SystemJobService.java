package androidx.work.impl.background.systemjob;

import a3.e;
import a6.j;
import android.app.Application;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.os.Build;
import android.os.Looper;
import android.os.PersistableBundle;
import b4.l;
import bf.x0;
import java.util.Arrays;
import java.util.HashMap;
import r5.v;
import s.f0;
import s5.a;
import s5.c;
import s5.h;
import s5.p;
import t2.o;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class SystemJobService extends JobService implements a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f1788e = v.g("SystemJobService");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p f1789a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f1790b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final oj.a f1791c = new oj.a(7, (byte) 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public s1.v f1792d;

    public static void a(String str) {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException(f0.o("Cannot invoke ", str, " on a background thread"));
        }
    }

    public static j b(JobParameters jobParameters) {
        try {
            PersistableBundle extras = jobParameters.getExtras();
            if (extras == null || !extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new j(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION"));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    @Override // s5.a
    public final void d(j jVar, boolean z2) {
        a("onExecuted");
        v.e().a(f1788e, jVar.f195a + " executed on JobScheduler");
        JobParameters jobParameters = (JobParameters) this.f1790b.remove(jVar);
        this.f1791c.k(jVar);
        if (jobParameters != null) {
            jobFinished(jobParameters, z2);
        }
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        try {
            p pVarD = p.d(getApplicationContext());
            this.f1789a = pVarD;
            c cVar = pVarD.f32029f;
            this.f1792d = new s1.v(cVar, pVarD.f32027d);
            cVar.a(this);
        } catch (IllegalStateException e10) {
            if (!Application.class.equals(getApplication().getClass())) {
                throw new IllegalStateException("WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e10);
            }
            v.e().h(f1788e, "Could not find WorkManager instance; this may be because an auto-backup is in progress. Ignoring JobScheduler commands for now. Please make sure that you are initializing WorkManager if you have manually disabled WorkManagerInitializer.");
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        p pVar = this.f1789a;
        if (pVar != null) {
            pVar.f32029f.f(this);
        }
    }

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        a("onStartJob");
        p pVar = this.f1789a;
        String str = f1788e;
        if (pVar == null) {
            v.e().a(str, "WorkManager is not initialized; requesting retry.");
            jobFinished(jobParameters, true);
            return false;
        }
        j jVarB = b(jobParameters);
        if (jVarB == null) {
            v.e().c(str, "WorkSpec id not found!");
            return false;
        }
        HashMap map = this.f1790b;
        if (map.containsKey(jVarB)) {
            v.e().a(str, "Job is already being executed by SystemJobService: " + jVarB);
            return false;
        }
        v.e().a(str, "onStartJob for " + jVarB);
        map.put(jVarB, jobParameters);
        int i4 = Build.VERSION.SDK_INT;
        x0 x0Var = new x0(14);
        if (jobParameters.getTriggeredContentUris() != null) {
            x0Var.f2796c = Arrays.asList(jobParameters.getTriggeredContentUris());
        }
        if (jobParameters.getTriggeredContentAuthorities() != null) {
            x0Var.f2795b = Arrays.asList(jobParameters.getTriggeredContentAuthorities());
        }
        if (i4 >= 28) {
            x0Var.f2797d = e.e(jobParameters);
        }
        s1.v vVar = this.f1792d;
        h hVarM = this.f1791c.m(jVarB);
        vVar.getClass();
        ((c6.a) vVar.f31916c).a(new l(9, vVar, hVarM, x0Var));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        boolean zContains;
        a("onStopJob");
        if (this.f1789a == null) {
            v.e().a(f1788e, "WorkManager is not initialized; requesting retry.");
            return true;
        }
        j jVarB = b(jobParameters);
        if (jVarB == null) {
            v.e().c(f1788e, "WorkSpec id not found!");
            return false;
        }
        v.e().a(f1788e, "onStopJob for " + jVarB);
        this.f1790b.remove(jVarB);
        h hVarK = this.f1791c.k(jVarB);
        if (hVarK != null) {
            int iA = Build.VERSION.SDK_INT >= 31 ? o.a(jobParameters) : -512;
            s1.v vVar = this.f1792d;
            vVar.getClass();
            vVar.j(hVarK, iA);
        }
        c cVar = this.f1789a.f32029f;
        String str = jVarB.f195a;
        synchronized (cVar.f31995k) {
            zContains = cVar.f31994i.contains(str);
        }
        return !zContains;
    }
}
