package com.google.android.gms.internal.ads;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorManager;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class wf0 extends ux0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SensorManager f14187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Sensor f14188b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f14189c = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Float f14190d = Float.valueOf(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f14191e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f14192f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f14193g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f14194h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public gg0 f14195i;
    public boolean j;

    public wf0(Context context) {
        u7.k.C.f33316k.getClass();
        this.f14191e = System.currentTimeMillis();
        this.f14192f = 0;
        this.f14193g = false;
        this.f14194h = false;
        this.f14195i = null;
        this.j = false;
        SensorManager sensorManager = (SensorManager) context.getSystemService("sensor");
        this.f14187a = sensorManager;
        if (sensorManager != null) {
            this.f14188b = sensorManager.getDefaultSensor(4);
        } else {
            this.f14188b = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.ux0
    public final void a(SensorEvent sensorEvent) {
        ul ulVar = yl.La;
        v7.r rVar = v7.r.f34166e;
        wl wlVar = rVar.f34169c;
        wl wlVar2 = rVar.f34169c;
        if (((Boolean) wlVar.a(ulVar)).booleanValue()) {
            u7.k.C.f33316k.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (this.f14191e + ((long) ((Integer) wlVar2.a(yl.Na)).intValue()) < jCurrentTimeMillis) {
                this.f14192f = 0;
                this.f14191e = jCurrentTimeMillis;
                this.f14193g = false;
                this.f14194h = false;
                this.f14189c = this.f14190d.floatValue();
            }
            float fFloatValue = this.f14190d.floatValue() + (sensorEvent.values[1] * 4.0f);
            this.f14190d = Float.valueOf(fFloatValue);
            float f10 = this.f14189c;
            ul ulVar2 = yl.Ma;
            if (fFloatValue > ((Float) wlVar2.a(ulVar2)).floatValue() + f10) {
                this.f14189c = this.f14190d.floatValue();
                this.f14194h = true;
            } else if (this.f14190d.floatValue() < this.f14189c - ((Float) wlVar2.a(ulVar2)).floatValue()) {
                this.f14189c = this.f14190d.floatValue();
                this.f14193g = true;
            }
            if (this.f14190d.isInfinite()) {
                this.f14190d = Float.valueOf(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                this.f14189c = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            }
            if (this.f14193g && this.f14194h) {
                z7.z.k("Flick detected.");
                this.f14191e = jCurrentTimeMillis;
                int i4 = this.f14192f + 1;
                this.f14192f = i4;
                this.f14193g = false;
                this.f14194h = false;
                gg0 gg0Var = this.f14195i;
                if (gg0Var == null || i4 != ((Integer) wlVar2.a(yl.Oa)).intValue()) {
                    return;
                }
                gg0Var.e(new dg0(1), fg0.f8004c);
            }
        }
    }

    public final void b() {
        SensorManager sensorManager;
        Sensor sensor;
        synchronized (this) {
            try {
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.La)).booleanValue()) {
                    if (!this.j && (sensorManager = this.f14187a) != null && (sensor = this.f14188b) != null) {
                        sensorManager.registerListener(this, sensor, 2);
                        this.j = true;
                        z7.z.k("Listening for flick gestures.");
                    }
                    if (this.f14187a == null || this.f14188b == null) {
                        int i4 = z7.z.f37050b;
                        a8.m.f("Flick detection failed to initialize. Failed to obtain gyroscope.");
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
