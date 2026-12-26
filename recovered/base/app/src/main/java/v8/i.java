package v8;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Log;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f34212b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f34213c = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f34215e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicBoolean f34211a = new AtomicBoolean();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final AtomicBoolean f34214d = new AtomicBoolean();

    public static boolean a(Context context) {
        try {
            if (!f34213c) {
                PackageInfo packageInfoC = d9.b.a(context).c(Build.VERSION.SDK_INT >= 28 ? 134217792 : 64, "com.google.android.gms");
                j.a(context);
                if (packageInfoC == null || j.d(packageInfoC, false) || !j.d(packageInfoC, true)) {
                    f34212b = false;
                } else {
                    f34212b = true;
                }
            }
        } catch (PackageManager.NameNotFoundException e10) {
            Log.w("GooglePlayServicesUtil", "Cannot find Google Play services package name.", e10);
        } finally {
            f34213c = true;
        }
        return f34212b || !"user".equals(Build.TYPE);
    }
}
