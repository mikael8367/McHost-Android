package md;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.os.Handler;
import te.h;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b implements SensorEventListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h f28173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Handler f28174b;

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        Handler handler = this.f28174b;
        float f10 = sensorEvent.values[0];
        if (f10 <= 45.0f) {
            handler.post(new a(0, this, true));
        } else if (f10 >= 450.0f) {
            handler.post(new a(0, this, false));
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i4) {
    }
}
