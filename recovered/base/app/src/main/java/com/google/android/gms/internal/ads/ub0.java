package com.google.android.gms.internal.ads;

import android.view.GestureDetector;
import android.view.MotionEvent;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ub0 implements GestureDetector.OnGestureListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final db0 f13562a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final pb0 f13563b;

    public ub0(db0 db0Var, pb0 pb0Var) {
        this.f13562a = db0Var;
        this.f13563b = pb0Var;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003e  */
    @Override // android.view.GestureDetector.OnGestureListener
    public final synchronized boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
        int y2;
        int iG;
        try {
            db0 db0Var = this.f13562a;
            if (db0Var != null) {
                int i4 = -1;
                if (Math.abs(f10) > Math.abs(f11)) {
                    if (f10 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                        y2 = (int) (((motionEvent2.getX() - motionEvent.getX()) / f10) * 1000.0f);
                        i4 = 1;
                    } else if (f10 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                        y2 = (int) (((motionEvent2.getX() - motionEvent.getX()) / f10) * 1000.0f);
                        i4 = 2;
                    } else {
                        y2 = 0;
                    }
                } else if (f11 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    y2 = (int) (((motionEvent2.getY() - motionEvent.getY()) / f11) * 1000.0f);
                    i4 = 8;
                } else if (f11 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    y2 = (int) (((motionEvent2.getY() - motionEvent.getY()) / f11) * 1000.0f);
                    i4 = 4;
                } else {
                    y2 = 0;
                }
                synchronized (db0Var) {
                    iG = db0Var.f7236n.g();
                }
                if (i4 == iG) {
                    db0Var.c(this.f13563b.f11588d, y2);
                    return false;
                }
            }
            return false;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final synchronized boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
