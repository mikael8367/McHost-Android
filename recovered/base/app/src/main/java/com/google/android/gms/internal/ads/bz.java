package com.google.android.gms.internal.ads;

import android.content.Context;
import android.hardware.SensorEvent;
import android.hardware.SensorManager;
import android.view.Display;
import android.view.WindowManager;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class bz extends ux0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SensorManager f6710a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Display f6712c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float[] f6715f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public tx0 f6716g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public cz f6717h;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float[] f6713d = new float[9];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float[] f6714e = new float[9];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f6711b = new Object();

    public bz(Context context) {
        this.f6710a = (SensorManager) context.getSystemService("sensor");
        this.f6712c = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
    }

    @Override // com.google.android.gms.internal.ads.ux0
    public final void a(SensorEvent sensorEvent) {
        float[] fArr = sensorEvent.values;
        if (fArr[0] == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && fArr[1] == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && fArr[2] == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return;
        }
        synchronized (this.f6711b) {
            try {
                if (this.f6715f == null) {
                    this.f6715f = new float[9];
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        float[] fArr2 = this.f6713d;
        SensorManager.getRotationMatrixFromVector(fArr2, fArr);
        int rotation = this.f6712c.getRotation();
        if (rotation == 1) {
            SensorManager.remapCoordinateSystem(fArr2, 2, 129, this.f6714e);
        } else if (rotation == 2) {
            SensorManager.remapCoordinateSystem(fArr2, 129, 130, this.f6714e);
        } else if (rotation != 3) {
            System.arraycopy(fArr2, 0, this.f6714e, 0, 9);
        } else {
            SensorManager.remapCoordinateSystem(fArr2, 130, 1, this.f6714e);
        }
        float[] fArr3 = this.f6714e;
        float f10 = fArr3[1];
        fArr3[1] = fArr3[3];
        fArr3[3] = f10;
        float f11 = fArr3[2];
        fArr3[2] = fArr3[6];
        fArr3[6] = f11;
        float f12 = fArr3[5];
        fArr3[5] = fArr3[7];
        fArr3[7] = f12;
        synchronized (this.f6711b) {
            System.arraycopy(fArr3, 0, this.f6715f, 0, 9);
        }
        cz czVar = this.f6717h;
        if (czVar != null) {
            Object obj = czVar.Q;
            synchronized (obj) {
                obj.notifyAll();
            }
        }
    }

    public final void b() {
        if (this.f6716g == null) {
            return;
        }
        this.f6710a.unregisterListener(this);
        this.f6716g.post(new df(3));
        this.f6716g = null;
    }

    public final boolean c(float[] fArr) {
        synchronized (this.f6711b) {
            try {
                float[] fArr2 = this.f6715f;
                if (fArr2 == null) {
                    return false;
                }
                System.arraycopy(fArr2, 0, fArr, 0, 9);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
