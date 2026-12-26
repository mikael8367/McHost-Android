package okhttp3.internal.concurrent;

import a4.a;
import com.unity3d.services.UnityAdsConstants;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class TaskLoggerKt {
    public static final void a(Task task, TaskQueue taskQueue, String str) {
        TaskRunner.f29095h.getClass();
        TaskRunner.j.fine(taskQueue.f29088b + ' ' + String.format("%-22s", Arrays.copyOf(new Object[]{str}, 1)) + ": " + task.f29083a);
    }

    public static final String b(long j) {
        String strG;
        if (j <= -999500000) {
            strG = a.g((j - ((long) 500000000)) / ((long) 1000000000), " s ", new StringBuilder());
        } else if (j <= -999500) {
            strG = a.g((j - ((long) 500000)) / ((long) 1000000), " ms", new StringBuilder());
        } else if (j <= 0) {
            strG = a.g((j - ((long) UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE)) / ((long) 1000), " µs", new StringBuilder());
        } else if (j < 999500) {
            strG = a.g((j + ((long) UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE)) / ((long) 1000), " µs", new StringBuilder());
        } else if (j < 999500000) {
            strG = a.g((j + ((long) 500000)) / ((long) 1000000), " ms", new StringBuilder());
        } else {
            strG = a.g((j + ((long) 500000000)) / ((long) 1000000000), " s ", new StringBuilder());
        }
        return String.format("%6s", Arrays.copyOf(new Object[]{strG}, 1));
    }
}
