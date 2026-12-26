package ic;

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static WeakReference f23825c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public we.d f23826a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ScheduledThreadPoolExecutor f23827b;

    public y(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.f23827b = scheduledThreadPoolExecutor;
    }

    public final synchronized x a() {
        String str;
        x xVar;
        we.d dVar = this.f23826a;
        synchronized (((ArrayDeque) dVar.f34993e)) {
            str = (String) ((ArrayDeque) dVar.f34993e).peek();
        }
        Pattern pattern = x.f23821d;
        xVar = null;
        if (!TextUtils.isEmpty(str)) {
            String[] strArrSplit = str.split("!", -1);
            if (strArrSplit.length == 2) {
                xVar = new x(strArrSplit[0], strArrSplit[1]);
            }
        }
        return xVar;
    }
}
