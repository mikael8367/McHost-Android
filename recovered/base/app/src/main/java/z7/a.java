package z7;

import android.content.Context;
import android.media.AudioManager;
import com.google.android.gms.internal.ads.ul;
import com.google.android.gms.internal.ads.yl;
import com.unity3d.services.UnityAdsConstants;
import com.unity3d.services.core.device.MimeTypes;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile float f36934c = -1.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile long f36935d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Object f36936e = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f36937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f36938b;

    public static float b(Context context) {
        ul ulVar = yl.f15025hg;
        v7.r rVar = v7.r.f34166e;
        boolean zBooleanValue = ((Boolean) rVar.f34169c.a(ulVar)).booleanValue();
        float f10 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        if (!zBooleanValue) {
            AudioManager audioManager = (AudioManager) context.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
            if (audioManager == null) {
                return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            }
            int streamMaxVolume = audioManager.getStreamMaxVolume(3);
            return streamMaxVolume == 0 ? UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT : audioManager.getStreamVolume(3) / streamMaxVolume;
        }
        u7.k kVar = u7.k.C;
        kVar.f33316k.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jIntValue = ((Integer) rVar.f34169c.a(yl.ig)).intValue();
        if (f36934c != -1.0f && jCurrentTimeMillis - f36935d < jIntValue) {
            return f36934c;
        }
        synchronized (f36936e) {
            try {
                kVar.f33316k.getClass();
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                if (f36934c != -1.0f && jCurrentTimeMillis2 - f36935d < jIntValue) {
                    return f36934c;
                }
                AudioManager audioManager2 = (AudioManager) context.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
                if (audioManager2 == null) {
                    f36934c = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                    f36935d = jCurrentTimeMillis2;
                    return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                }
                int streamMaxVolume2 = audioManager2.getStreamMaxVolume(3);
                int streamVolume = audioManager2.getStreamVolume(3);
                if (streamMaxVolume2 != 0) {
                    f10 = streamVolume / streamMaxVolume2;
                }
                f36934c = f10;
                f36935d = jCurrentTimeMillis2;
                return f36934c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final synchronized float a() {
        synchronized (this) {
            float f10 = this.f36938b;
            if (f10 >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                return f10;
            }
            return 1.0f;
        }
    }
}
