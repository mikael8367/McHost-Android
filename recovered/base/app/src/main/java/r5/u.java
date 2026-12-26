package r5;

import af.r0;
import android.content.Context;
import android.net.Network;
import android.net.Uri;
import androidx.work.WorkerParameters;
import cf.nj;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class u {
    private Context mAppContext;
    private final AtomicInteger mStopReason = new AtomicInteger(-256);
    private boolean mUsed;
    private WorkerParameters mWorkerParams;

    public u(Context context, WorkerParameters workerParameters) {
        this.mAppContext = context;
        this.mWorkerParams = workerParameters;
    }

    public final Context getApplicationContext() {
        return this.mAppContext;
    }

    public Executor getBackgroundExecutor() {
        return this.mWorkerParams.f1778f;
    }

    public abstract ListenableFuture getForegroundInfoAsync();

    public final UUID getId() {
        return this.mWorkerParams.f1773a;
    }

    public final i getInputData() {
        return this.mWorkerParams.f1774b;
    }

    public final Network getNetwork() {
        return (Network) this.mWorkerParams.f1776d.f2797d;
    }

    public final int getRunAttemptCount() {
        return this.mWorkerParams.f1777e;
    }

    public final int getStopReason() {
        return this.mStopReason.get();
    }

    public final Set<String> getTags() {
        return this.mWorkerParams.f1775c;
    }

    public c6.a getTaskExecutor() {
        return this.mWorkerParams.f1780h;
    }

    public final List<String> getTriggeredContentAuthorities() {
        return (List) this.mWorkerParams.f1776d.f2795b;
    }

    public final List<Uri> getTriggeredContentUris() {
        return (List) this.mWorkerParams.f1776d.f2796c;
    }

    public k0 getWorkerFactory() {
        return this.mWorkerParams.f1781i;
    }

    public final boolean isStopped() {
        return this.mStopReason.get() != -256;
    }

    public final boolean isUsed() {
        return this.mUsed;
    }

    public final ListenableFuture setForegroundAsync(m mVar) {
        b6.o oVar = this.mWorkerParams.f1782k;
        Context applicationContext = getApplicationContext();
        return nj.g(oVar.f2160a.f2971a, "setForegroundAsync", new af.j0(oVar, getId(), mVar, applicationContext, 2));
    }

    public ListenableFuture setProgressAsync(i iVar) {
        b6.p pVar = this.mWorkerParams.j;
        getApplicationContext();
        return nj.g(pVar.f2165b.f2971a, "updateProgress", new r0(1, pVar, getId(), iVar));
    }

    public final void setUsed() {
        this.mUsed = true;
    }

    public abstract ListenableFuture startWork();

    public final void stop(int i4) {
        if (this.mStopReason.compareAndSet(-256, i4)) {
            onStopped();
        }
    }

    public void onStopped() {
    }
}
