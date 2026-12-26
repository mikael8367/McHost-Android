package d;

import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.lifecycle.h0;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l implements k, ViewTreeObserver.OnDrawListener, Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f18929a = SystemClock.uptimeMillis() + ((long) UnityAdsConstants.AdOperations.SHOW_TIMEOUT_MS);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Runnable f18930b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f18931c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f18932d;

    public l(o oVar) {
        this.f18932d = oVar;
    }

    public final void a(View view) {
        if (this.f18931c) {
            return;
        }
        this.f18931c = true;
        view.getViewTreeObserver().addOnDrawListener(this);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        kotlin.jvm.internal.m.f(runnable, "runnable");
        this.f18930b = runnable;
        View decorView = this.f18932d.getWindow().getDecorView();
        kotlin.jvm.internal.m.e(decorView, "window.decorView");
        if (!this.f18931c) {
            decorView.postOnAnimation(new h0(this, 4));
        } else if (kotlin.jvm.internal.m.a(Looper.myLooper(), Looper.getMainLooper())) {
            decorView.invalidate();
        } else {
            decorView.postInvalidate();
        }
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        boolean z2;
        Runnable runnable = this.f18930b;
        if (runnable == null) {
            if (SystemClock.uptimeMillis() > this.f18929a) {
                this.f18931c = false;
                this.f18932d.getWindow().getDecorView().post(this);
                return;
            }
            return;
        }
        runnable.run();
        this.f18930b = null;
        q fullyDrawnReporter = this.f18932d.getFullyDrawnReporter();
        synchronized (fullyDrawnReporter.f18939a) {
            z2 = fullyDrawnReporter.f18940b;
        }
        if (z2) {
            this.f18931c = false;
            this.f18932d.getWindow().getDecorView().post(this);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f18932d.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
    }
}
