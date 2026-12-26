package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.ConditionVariable;
import android.os.StrictMode;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class wl implements SharedPreferences.OnSharedPreferenceChangeListener {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Context f14233g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f14227a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConditionVariable f14228b = new ConditionVariable();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile boolean f14229c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile boolean f14230d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public SharedPreferences f14231e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Bundle f14232f = new Bundle();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public JSONObject f14234h = new JSONObject();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f14235i = false;
    public boolean j = false;

    public final Object a(ul ulVar) {
        if (!this.f14228b.block(5000L)) {
            synchronized (this.f14227a) {
                try {
                    if (!this.f14230d) {
                        throw new IllegalStateException("Flags.initialize() was not called!");
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        if (!this.f14229c || this.f14231e == null || this.j) {
            synchronized (this.f14227a) {
                if (this.f14229c && this.f14231e != null && !this.j) {
                }
                return ulVar.c();
            }
        }
        int i4 = ulVar.f13608a;
        if (i4 != 2) {
            if (i4 == 1 && this.f14234h.has(ulVar.f13609b)) {
                return ulVar.a(this.f14234h);
            }
            StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
            try {
                StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitDiskReads().permitDiskWrites().build());
                return ulVar.b(this.f14231e);
            } finally {
                StrictMode.setThreadPolicy(threadPolicy);
            }
        }
        Bundle bundle = this.f14232f;
        if (bundle == null) {
            return ulVar.c();
        }
        switch (ulVar.f13612e) {
            case 0:
                String str = ulVar.f13609b;
                return bundle.containsKey("com.google.android.gms.ads.flag.".concat(str)) ? Boolean.valueOf(bundle.getBoolean("com.google.android.gms.ads.flag.".concat(str))) : (Boolean) ulVar.c();
            case 1:
                String str2 = ulVar.f13609b;
                return bundle.containsKey("com.google.android.gms.ads.flag.".concat(str2)) ? Integer.valueOf(bundle.getInt("com.google.android.gms.ads.flag.".concat(str2))) : (Integer) ulVar.c();
            case 2:
                String str3 = ulVar.f13609b;
                return bundle.containsKey("com.google.android.gms.ads.flag.".concat(str3)) ? Long.valueOf(bundle.getLong("com.google.android.gms.ads.flag.".concat(str3))) : (Long) ulVar.c();
            case 3:
                String str4 = ulVar.f13609b;
                return bundle.containsKey("com.google.android.gms.ads.flag.".concat(str4)) ? Float.valueOf(bundle.getFloat("com.google.android.gms.ads.flag.".concat(str4))) : (Float) ulVar.c();
            default:
                String str5 = ulVar.f13609b;
                return bundle.containsKey("com.google.android.gms.ads.flag.".concat(str5)) ? bundle.getString("com.google.android.gms.ads.flag.".concat(str5)) : (String) ulVar.c();
        }
    }

    public final Object b(ul ulVar) {
        return (this.f14229c || this.f14230d) ? a(ulVar) : ulVar.c();
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        if (!"flag_configuration".equals(str) || sharedPreferences == null) {
            return;
        }
        try {
            StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
            try {
                StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitDiskReads().permitDiskWrites().build());
                String string = sharedPreferences.getString("flag_configuration", "{}");
                StrictMode.setThreadPolicy(threadPolicy);
                this.f14234h = new JSONObject(string);
            } catch (Throwable th2) {
                StrictMode.setThreadPolicy(threadPolicy);
                throw th2;
            }
        } catch (JSONException unused) {
        }
    }
}
