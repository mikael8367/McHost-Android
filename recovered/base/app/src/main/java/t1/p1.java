package t1;

import android.view.MotionEvent;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p1 f32636a = new p1();

    public final boolean a(MotionEvent motionEvent, int i4) {
        float rawX = motionEvent.getRawX(i4);
        if (Float.isInfinite(rawX) || Float.isNaN(rawX)) {
            return false;
        }
        float rawY = motionEvent.getRawY(i4);
        return (Float.isInfinite(rawY) || Float.isNaN(rawY)) ? false : true;
    }
}
