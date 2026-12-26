package com.google.android.gms.internal.ads;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorManager;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class qg0 extends ux0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f12049a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public SensorManager f12050b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Sensor f12051c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f12052d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12053e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public gg0 f12054f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f12055g;

    public qg0(Context context) {
        this.f12049a = context;
    }

    @Override // com.google.android.gms.internal.ads.ux0
    public final void a(SensorEvent sensorEvent) {
        ul ulVar = yl.Ga;
        v7.r rVar = v7.r.f34166e;
        wl wlVar = rVar.f34169c;
        wl wlVar2 = rVar.f34169c;
        if (((Boolean) wlVar.a(ulVar)).booleanValue()) {
            float[] fArr = sensorEvent.values;
            float f10 = fArr[0] / 9.80665f;
            float f11 = fArr[1] / 9.80665f;
            float f12 = fArr[2] / 9.80665f;
            if (((float) Math.sqrt((f12 * f12) + (f11 * f11) + (f10 * f10))) >= ((Float) wlVar2.a(yl.Ha)).floatValue()) {
                u7.k.C.f33316k.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (this.f12052d + ((long) ((Integer) wlVar2.a(yl.Ia)).intValue()) <= jCurrentTimeMillis) {
                    if (this.f12052d + ((long) ((Integer) wlVar2.a(yl.Ja)).intValue()) < jCurrentTimeMillis) {
                        this.f12053e = 0;
                    }
                    z7.z.k("Shake detected.");
                    this.f12052d = jCurrentTimeMillis;
                    int i4 = this.f12053e + 1;
                    this.f12053e = i4;
                    gg0 gg0Var = this.f12054f;
                    if (gg0Var == null || i4 != ((Integer) wlVar2.a(yl.Ka)).intValue()) {
                        return;
                    }
                    gg0Var.e(new dg0(0), fg0.f8004c);
                }
            }
        }
    }

    public final void b() {
        SensorManager sensorManager;
        Sensor sensor;
        synchronized (this) {
            try {
                ul ulVar = yl.Ga;
                v7.r rVar = v7.r.f34166e;
                if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
                    if (this.f12050b == null) {
                        SensorManager sensorManager2 = (SensorManager) this.f12049a.getSystemService("sensor");
                        this.f12050b = sensorManager2;
                        if (sensorManager2 == null) {
                            int i4 = z7.z.f37050b;
                            a8.m.f("Shake detection failed to initialize. Failed to obtain accelerometer.");
                            return;
                        }
                        this.f12051c = sensorManager2.getDefaultSensor(1);
                    }
                    if (!this.f12055g && (sensorManager = this.f12050b) != null && (sensor = this.f12051c) != null) {
                        sensorManager.registerListener(this, sensor, 2);
                        u7.k.C.f33316k.getClass();
                        this.f12052d = System.currentTimeMillis() - ((long) ((Integer) rVar.f34169c.a(yl.Ia)).intValue());
                        this.f12055g = true;
                        z7.z.k("Listening for shake gestures.");
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
