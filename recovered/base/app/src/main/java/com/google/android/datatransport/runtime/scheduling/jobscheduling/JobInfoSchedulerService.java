package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import androidx.room.z0;
import com.google.android.gms.internal.consent_sdk.d;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import d7.i;
import d7.r;
import java.util.concurrent.Executor;
import n7.a;
import ze.f;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class JobInfoSchedulerService extends JobService {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f5890a = 0;

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString(HandleInvocationsFromAdViewer.KEY_EXTRAS);
        int i4 = jobParameters.getExtras().getInt(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY);
        int i10 = jobParameters.getExtras().getInt("attemptNumber");
        r.b(getApplicationContext());
        f fVarA = i.a();
        fVarA.x(string);
        fVarA.f37298d = a.b(i4);
        if (string2 != null) {
            fVarA.f37297c = Base64.decode(string2, 0);
        }
        d dVar = r.a().f19477d;
        ((Executor) dVar.f15911e).execute(new j7.d(dVar, fVarA.b(), i10, new z0(17, this, jobParameters)));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
