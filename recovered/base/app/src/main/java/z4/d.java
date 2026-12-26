package z4;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.profileinstaller.ProfileInstallerInitializer;
import com.unity3d.services.UnityAdsConstants;
import java.util.Random;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36915a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f36916b;

    public /* synthetic */ d(Context context, int i4) {
        this.f36915a = i4;
        this.f36916b = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f36915a) {
            case 0:
                (Build.VERSION.SDK_INT >= 28 ? f.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new d(this.f36916b, 1), new Random().nextInt(Math.max(1000, 1)) + UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_DURATION);
                break;
            case 1:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new d(this.f36916b, 2));
                break;
            default:
                c.s(this.f36916b, new i3.d(0), c.f36906a, false);
                break;
        }
    }

    public /* synthetic */ d(ProfileInstallerInitializer profileInstallerInitializer, Context context) {
        this.f36915a = 0;
        this.f36916b = context;
    }
}
