package com.google.android.gms.measurement;

import android.app.Service;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import android.util.Log;
import androidx.room.n0;
import com.google.android.gms.internal.measurement.j7;
import com.google.android.gms.internal.measurement.v7;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.Objects;
import n6.d;
import u8.j;
import w8.z;
import x9.f2;
import x9.f3;
import x9.t0;
import x9.z3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class AppMeasurementJobService extends JobService implements f3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f18177a;

    @Override // x9.f3
    public final void b(JobParameters jobParameters) {
        jobFinished(jobParameters, false);
    }

    public final d c() {
        if (this.f18177a == null) {
            this.f18177a = new d(this);
        }
        return this.f18177a;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        Log.v("FA", ((Service) c().f28400a).getClass().getSimpleName().concat(" is starting up."));
    }

    @Override // android.app.Service
    public final void onDestroy() {
        Log.v("FA", ((Service) c().f28400a).getClass().getSimpleName().concat(" is shutting down."));
        super.onDestroy();
    }

    @Override // android.app.Service
    public final void onRebind(Intent intent) {
        c();
        if (intent == null) {
            Log.e("FA", "onRebind called with null intent");
        } else {
            Log.v("FA", "onRebind called. action: ".concat(String.valueOf(intent.getAction())));
        }
    }

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        d dVarC = c();
        Service service = (Service) dVarC.f28400a;
        String string = jobParameters.getExtras().getString(HandleInvocationsFromAdViewer.KEY_ACTION);
        Log.v("FA", "onStartJob received action: ".concat(String.valueOf(string)));
        if (Objects.equals(string, "com.google.android.gms.measurement.UPLOAD")) {
            z.h(string);
            z3 z3VarC = z3.C(service);
            t0 t0VarC = z3VarC.c();
            kj.d dVar = z3VarC.H.f35596c;
            t0VarC.J.f(string, "Local AppMeasurementJobService called. action");
            z3VarC.h().H(new j(dVarC, z3VarC, new n0(24, dVarC, t0VarC, jobParameters)));
        }
        if (!Objects.equals(string, "com.google.android.gms.measurement.SCION_UPLOAD")) {
            return true;
        }
        z.h(string);
        v7 v7VarE = v7.e(service, null);
        f2 f2Var = new f2(7, dVarC, jobParameters, false);
        v7VarE.getClass();
        v7VarE.c(new j7(v7VarE, f2Var, 1));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return false;
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        c();
        if (intent == null) {
            Log.e("FA", "onUnbind called with null intent");
            return true;
        }
        Log.v("FA", "onUnbind called for intent. action: ".concat(String.valueOf(intent.getAction())));
        return true;
    }

    @Override // x9.f3
    public final boolean zza(int i4) {
        throw new UnsupportedOperationException();
    }

    @Override // x9.f3
    public final void a(Intent intent) {
    }
}
