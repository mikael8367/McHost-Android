package fa;

import android.app.Activity;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.m;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.android.play.core.common.PlayCoreDialogWrapperActivity;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f21697a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f21698b = new Handler(Looper.getMainLooper());

    public d(g gVar) {
        this.f21697a = gVar;
    }

    public final Task a(Activity activity, a aVar) {
        b bVar = (b) aVar;
        if (bVar.f21694b) {
            return Tasks.forResult(null);
        }
        Intent intent = new Intent(activity, (Class<?>) PlayCoreDialogWrapperActivity.class);
        intent.putExtra("confirmation_intent", bVar.f21693a);
        intent.putExtra("window_flags", activity.getWindow().getDecorView().getWindowSystemUiVisibility());
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        intent.putExtra("result_receiver", new c(this.f21698b, taskCompletionSource));
        activity.startActivity(intent);
        return taskCompletionSource.getTask();
    }

    public final Task b() {
        String str;
        g gVar = this.f21697a;
        String str2 = gVar.f21707b;
        a8.h hVar = g.f21705c;
        hVar.c("requestInAppReview (%s)", str2);
        ga.h hVar2 = gVar.f21706a;
        if (hVar2 != null) {
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            hVar2.a().post(new ga.f(hVar2, taskCompletionSource, taskCompletionSource, new e(gVar, taskCompletionSource, taskCompletionSource)));
            return taskCompletionSource.getTask();
        }
        Object[] objArr = new Object[0];
        if (Log.isLoggable("PlayCore", 6)) {
            Log.e("PlayCore", a8.h.f(hVar.f297a, "Play Store app is either not installed or not the official version", objArr));
        }
        Locale locale = Locale.getDefault();
        HashMap map = ha.a.f23247a;
        if (map.containsKey(-1)) {
            str = ((String) map.get(-1)) + " (https://developer.android.com/reference/com/google/android/play/core/review/model/ReviewErrorCode.html#" + ((String) ha.a.f23248b.get(-1)) + ")";
        } else {
            str = "";
        }
        return Tasks.forException(new m(new Status(-1, String.format(locale, "Review Error(%d): %s", -1, str), null, null)));
    }
}
