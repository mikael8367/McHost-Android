package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.unity3d.services.UnityAdsConstants;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w31 implements q31 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f14057a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f14058b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f14059c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f14060d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f14061e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f14062f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f14063g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f14064h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f14065i = SystemClock.uptimeMillis();

    public static boolean d(View view) {
        try {
            if (view.getClass().getName().contains("DebugGestureViewWrapper")) {
                view = ((ViewGroup) view).getChildAt(0);
            }
            Object objInvoke = view.getClass().getMethod("getAdConfiguration", null).invoke(view, null);
            Integer num = (Integer) objInvoke.getClass().getField("adType").get(objInvoke);
            num.intValue();
            String str = (String) objInvoke.getClass().getMethod("adTypeToString", Integer.TYPE).invoke(null, num);
            return str.contains("INTERSTITIAL") || str.contains("APP_OPEN") || str.contains("REWARDED");
        } catch (NullPointerException | ReflectiveOperationException | SecurityException unused) {
            return false;
        }
    }

    @Override // com.google.android.gms.internal.ads.q31
    public final synchronized void a(HashMap map) {
        this.f14064h = this.f14063g;
        this.f14063g = SystemClock.uptimeMillis();
        e(map);
    }

    @Override // com.google.android.gms.internal.ads.q31
    public final synchronized void b(HashMap map) {
        this.f14058b = this.f14057a;
        this.f14057a = SystemClock.uptimeMillis();
        e(map);
    }

    @Override // com.google.android.gms.internal.ads.q31
    public final synchronized void c(HashMap map, Context context, View view) {
        WindowManager windowManager;
        try {
            this.f14060d = this.f14059c;
            this.f14059c = SystemClock.uptimeMillis();
            long j = this.f14061e;
            if (j != -1) {
                this.f14062f = j;
            }
            DisplayMetrics displayMetrics = null;
            if ((Build.VERSION.SDK_INT < 33 || context.isUiContext()) && (windowManager = (WindowManager) context.getSystemService("window")) != null) {
                Display defaultDisplay = windowManager.getDefaultDisplay();
                displayMetrics = new DisplayMetrics();
                try {
                    defaultDisplay.getRealMetrics(displayMetrics);
                } catch (NoSuchMethodError unused) {
                    defaultDisplay.getMetrics(displayMetrics);
                }
            }
            if (displayMetrics != null) {
                int i4 = displayMetrics.widthPixels * displayMetrics.heightPixels;
                if (view != null && view.getVisibility() == 0 && view.getAlpha() > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && (!view.isShown() || view.getGlobalVisibleRect(new Rect()))) {
                    int iMin = Math.min(view.getWidth(), displayMetrics.widthPixels) * Math.min(view.getHeight(), displayMetrics.heightPixels);
                    if (iMin + iMin >= i4 || (iMin == 0 && d(view))) {
                        this.f14061e = this.f14059c;
                    }
                }
                e(map);
            }
            this.f14061e = -1L;
            e(map);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void e(HashMap map) {
        map.put("tcq", Long.valueOf(this.f14057a));
        map.put("tpq", Long.valueOf(this.f14058b));
        map.put("tcc", Long.valueOf(this.f14063g));
        map.put("tpc", Long.valueOf(this.f14064h));
        map.put("tpv", Long.valueOf(this.f14060d));
        map.put("tcv", Long.valueOf(this.f14059c));
        map.put("tchv", Long.valueOf(this.f14061e));
        map.put("tphv", Long.valueOf(this.f14062f));
        map.put("tst", Long.valueOf(this.f14065i));
    }
}
