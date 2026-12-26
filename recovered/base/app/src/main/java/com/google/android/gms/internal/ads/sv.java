package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import com.unity3d.services.core.device.MimeTypes;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class sv {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12932a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12933b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f12934c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f12935d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f12936e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f12937f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f12938g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f12939h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f12940i;
    public final String j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f12941k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f12942l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f12943m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String f12944n;

    /* JADX WARN: Code duplicated, block: B:12:0x0064  */
    public sv(Context context) {
        ActivityInfo activityInfo;
        String string;
        DisplayMetrics displayMetrics;
        PackageManager packageManager = context.getPackageManager();
        yl.a(context);
        b(context);
        c(context);
        d(context);
        Locale locale = Locale.getDefault();
        this.f12934c = e(packageManager, "geo:0,0?q=donuts") != null;
        this.f12935d = e(packageManager, "http://www.google.com") != null;
        this.f12936e = locale.getCountry();
        z7.d0 d0Var = u7.k.C.f33309c;
        a8.f fVar = v7.p.f34156g.f34157a;
        this.f12937f = a8.f.t();
        this.f12938g = b9.b.k(context);
        this.f12939h = b9.b.p(context);
        this.f12940i = locale.getLanguage();
        ResolveInfo resolveInfoE = e(packageManager, "market://details?id=com.google.android.gms.ads");
        String string2 = null;
        if (resolveInfoE == null || (activityInfo = resolveInfoE.activityInfo) == null) {
            string = null;
        } else {
            try {
                PackageInfo packageInfoC = d9.b.a(context).c(0, activityInfo.packageName);
                if (packageInfoC != null) {
                    int i4 = packageInfoC.versionCode;
                    String str = activityInfo.packageName;
                    StringBuilder sb2 = new StringBuilder(String.valueOf(i4).length() + 1 + String.valueOf(str).length());
                    sb2.append(i4);
                    sb2.append(".");
                    sb2.append(str);
                    string = sb2.toString();
                } else {
                    string = null;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        this.j = string;
        try {
            PackageInfo packageInfoC2 = d9.b.a(context).c(128, "com.android.vending");
            if (packageInfoC2 != null) {
                int i10 = packageInfoC2.versionCode;
                String str2 = packageInfoC2.packageName;
                StringBuilder sb3 = new StringBuilder(String.valueOf(i10).length() + 1 + String.valueOf(str2).length());
                sb3.append(i10);
                sb3.append(".");
                sb3.append(str2);
                string2 = sb3.toString();
            }
        } catch (Exception unused2) {
        }
        this.f12944n = string2;
        Resources resources = context.getResources();
        if (resources == null || (displayMetrics = resources.getDisplayMetrics()) == null) {
            return;
        }
        this.f12941k = displayMetrics.density;
        this.f12942l = displayMetrics.widthPixels;
        this.f12943m = displayMetrics.heightPixels;
    }

    public static ResolveInfo e(PackageManager packageManager, String str) {
        try {
            return packageManager.resolveActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)), 65536);
        } catch (Throwable th2) {
            u7.k.C.f33314h.d("DeviceInfo.getResolveInfo", th2);
            return null;
        }
    }

    public final tv a() {
        return new tv(this.f12934c, this.f12935d, this.f12936e, this.f12937f, this.f12938g, this.f12939h, this.f12940i, this.j, this.f12944n, this.f12932a, this.f12933b, this.f12941k, this.f12942l, this.f12943m);
    }

    public final void b(Context context) {
        AudioManager audioManager = (AudioManager) context.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
        if (audioManager != null) {
            try {
                audioManager.getMode();
                audioManager.isMusicActive();
                audioManager.isSpeakerphoneOn();
                audioManager.getStreamVolume(3);
                audioManager.getRingerMode();
                audioManager.getStreamVolume(2);
            } catch (Throwable th2) {
                u7.k.C.f33314h.d("DeviceInfo.gatherAudioInfo", th2);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x002d  */
    public final void c(Context context) {
        int networkType;
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        telephonyManager.getNetworkOperator();
        if (b9.b.i()) {
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15004ga)).booleanValue()) {
                networkType = 0;
            } else {
                networkType = telephonyManager.getNetworkType();
            }
        } else {
            networkType = telephonyManager.getNetworkType();
        }
        this.f12933b = networkType;
        telephonyManager.getPhoneType();
        this.f12932a = -2;
        z7.d0 d0Var = u7.k.C.f33309c;
        if (z7.d0.c(context)) {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                this.f12932a = activeNetworkInfo.getType();
                activeNetworkInfo.getDetailedState().ordinal();
            } else {
                this.f12932a = -1;
            }
            connectivityManager.isActiveNetworkMetered();
        }
    }

    public final void d(Context context) {
        IntentFilter intentFilter = new IntentFilter("android.intent.action.BATTERY_CHANGED");
        Intent intentRegisterReceiver = (!((Boolean) v7.r.f34166e.f34169c.a(yl.Nc)).booleanValue() || Build.VERSION.SDK_INT < 33) ? context.registerReceiver(null, intentFilter) : context.registerReceiver(null, intentFilter, 4);
        if (intentRegisterReceiver != null) {
            intentRegisterReceiver.getIntExtra("status", -1);
            intentRegisterReceiver.getIntExtra("level", -1);
            intentRegisterReceiver.getIntExtra("scale", -1);
        }
    }

    public sv(Context context, tv tvVar) {
        yl.a(context);
        b(context);
        c(context);
        d(context);
        String str = Build.FINGERPRINT;
        String str2 = Build.DEVICE;
        im.a(context);
        this.f12934c = tvVar.f13325a;
        this.f12935d = tvVar.f13326b;
        this.f12936e = tvVar.f13327c;
        this.f12937f = tvVar.f13328d;
        this.f12938g = tvVar.f13329e;
        this.f12939h = tvVar.f13330f;
        this.f12940i = tvVar.f13331g;
        this.j = tvVar.f13332h;
        this.f12944n = tvVar.f13333i;
        this.f12941k = tvVar.f13335l;
        this.f12942l = tvVar.f13336m;
        this.f12943m = tvVar.f13337n;
    }
}
