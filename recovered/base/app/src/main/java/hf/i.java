package hf;

import android.app.Activity;
import android.content.SharedPreferences;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f23412a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static long f23413b;

    public static l a(Activity activity, long j) {
        SharedPreferences sharedPreferences = activity.getSharedPreferences("rating_prompt", 0);
        if (sharedPreferences.contains("asked_count")) {
            return new l(sharedPreferences.getInt("asked_count", 0), sharedPreferences.getLong("last_asked_at", 0L));
        }
        l lVar = (sharedPreferences.getBoolean("offered", false) || sharedPreferences.getBoolean("review_requested", false)) ? new l(1, j - 2592000000L) : new l(0, 0L);
        sharedPreferences.edit().putInt("asked_count", lVar.f23423a).putLong("last_asked_at", lVar.f23424b).apply();
        return lVar;
    }
}
