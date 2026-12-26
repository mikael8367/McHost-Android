package d;

import android.window.BackEvent;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f18900a = new a();

    public final BackEvent a(float f10, float f11, float f12, int i4) {
        return new BackEvent(f10, f11, f12, i4);
    }

    public final float b(BackEvent backEvent) {
        kotlin.jvm.internal.m.f(backEvent, "backEvent");
        return backEvent.getProgress();
    }

    public final int c(BackEvent backEvent) {
        kotlin.jvm.internal.m.f(backEvent, "backEvent");
        return backEvent.getSwipeEdge();
    }

    public final float d(BackEvent backEvent) {
        kotlin.jvm.internal.m.f(backEvent, "backEvent");
        return backEvent.getTouchX();
    }

    public final float e(BackEvent backEvent) {
        kotlin.jvm.internal.m.f(backEvent, "backEvent");
        return backEvent.getTouchY();
    }
}
