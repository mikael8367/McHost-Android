package vc;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f34275a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicReference f34276b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final pc.a f34277c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final pc.a f34278d;

    public e(View view, pc.a aVar, pc.a aVar2) {
        this.f34276b = new AtomicReference(view);
        this.f34277c = aVar;
        this.f34278d = aVar2;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        View view = (View) this.f34276b.getAndSet(null);
        if (view == null) {
            return true;
        }
        view.getViewTreeObserver().removeOnPreDrawListener(this);
        pc.a aVar = this.f34277c;
        Handler handler = this.f34275a;
        handler.post(aVar);
        handler.postAtFrontOfQueue(this.f34278d);
        return true;
    }
}
