package com.google.android.gms.internal.ads;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.view.WindowManager;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class rl implements f90, ja1, ri0, j51 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12432a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f12433b;

    public /* synthetic */ rl(Context context, int i4) {
        this.f12432a = i4;
        this.f12433b = context;
    }

    public boolean a(Intent intent) {
        w8.z.i(intent, "Intent can not be null");
        return !this.f12433b.getPackageManager().queryIntentActivities(intent, 0).isEmpty();
    }

    @Override // com.google.android.gms.internal.ads.ja1
    public void g(Throwable th2) {
        if (((Boolean) wm.f14252h.o()).booleanValue() && (th2 instanceof z7.l)) {
            iz.H(this.f12433b);
        }
    }

    @Override // com.google.android.gms.internal.ads.ri0
    public Object zza() {
        switch (this.f12432a) {
            case 3:
                p6 p6Var = bp1.F;
                if (p6Var.f11534b) {
                    return Boolean.TRUE;
                }
                Context applicationContext = this.f12433b.getApplicationContext();
                if (applicationContext == null) {
                    throw new IllegalArgumentException("Application Context cannot be null");
                }
                if (!p6Var.f11534b) {
                    int i4 = 1;
                    p6Var.f11534b = true;
                    rv0 rv0VarB = rv0.b();
                    rv0VarB.getClass();
                    rv0VarB.f12540b = new hv0(new Handler(), applicationContext, rv0VarB);
                    jv0 jv0Var = jv0.f9498e;
                    boolean z2 = applicationContext instanceof Application;
                    if (z2) {
                        ((Application) applicationContext).registerActivityLifecycleCallbacks(jv0Var);
                    }
                    Context applicationContext2 = applicationContext.getApplicationContext();
                    yv0.f15394b = applicationContext2;
                    if (applicationContext2 == null) {
                        yv0.f15394b = applicationContext;
                    }
                    yv0.f15396c = 0;
                    ExecutorService executorService = aw0.f6348a;
                    aw0.f6353f = applicationContext.getResources().getDisplayMetrics().density;
                    aw0.f6349b = (WindowManager) applicationContext.getSystemService("window");
                    aw0.f6350c = null;
                    aw0.f6348a.submit(new df(7));
                    DisplayManager displayManager = (DisplayManager) applicationContext.getSystemService("display");
                    if (displayManager != null) {
                        zv0 zv0Var = aw0.f6351d;
                        if (zv0Var != null) {
                            displayManager.unregisterDisplayListener(zv0Var);
                            aw0.f6351d = null;
                        }
                        zv0 zv0Var2 = new zv0();
                        aw0.f6351d = zv0Var2;
                        displayManager.registerDisplayListener(zv0Var2, null);
                    }
                    applicationContext.registerReceiver(new com.google.android.gms.internal.measurement.xd(i4), new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"));
                    pv0.f11752b.f11753a = applicationContext.getApplicationContext();
                    iv0 iv0Var = iv0.f9182e;
                    if (!iv0Var.f9183a) {
                        mv0 mv0Var = (mv0) iv0Var.f9186d;
                        if (z2) {
                            ((Application) applicationContext).registerActivityLifecycleCallbacks(mv0Var);
                        }
                        mv0Var.f10696d = iv0Var;
                        mv0Var.f10694b = true;
                        mv0Var.f10695c = mv0Var.m();
                        iv0Var.f9184b = mv0Var.f10695c;
                        iv0Var.f9183a = true;
                    }
                    sv0.f12945d.f12946a = new WeakReference(applicationContext);
                    IntentFilter intentFilter = new IntentFilter("android.intent.action.SCREEN_OFF");
                    intentFilter.addAction("android.intent.action.SCREEN_ON");
                    applicationContext.registerReceiver(new lg(), intentFilter);
                    Executors.newSingleThreadExecutor().execute(new wr0(applicationContext, i4));
                }
                return Boolean.valueOf(p6Var.f11534b);
            default:
                int i10 = lu1.A;
                new m2();
                Context context = this.f12433b;
                new t5(6);
                context.getApplicationContext();
                qx1 qx1Var = new qx1(6);
                HashMap map = new HashMap();
                HashMap map2 = new HashMap();
                map.clear();
                map2.clear();
                return qx1Var;
        }
    }

    @Override // com.google.android.gms.internal.ads.ja1
    /* JADX INFO: renamed from: zzb */
    public /* bridge */ /* synthetic */ void mo41zzb(Object obj) {
        if (((Boolean) wm.j.o()).booleanValue()) {
            iz.H(this.f12433b);
        }
    }

    public rl(Context context) {
        this.f12432a = 0;
        w8.z.i(context, "Context can not be null");
        this.f12433b = context;
    }

    @Override // com.google.android.gms.internal.ads.f90
    /* JADX INFO: renamed from: zza */
    public /* synthetic */ void mo38zza(Object obj) {
        ((u70) obj).e(this.f12433b);
    }
}
