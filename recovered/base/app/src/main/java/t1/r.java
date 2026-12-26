package t1;

import android.os.SystemClock;
import android.view.MotionEvent;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r extends kotlin.jvm.internal.n implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32665a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f32666b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r(s sVar, int i4) {
        super(0);
        this.f32665a = i4;
        this.f32666b = sVar;
    }

    @Override // kg.a
    public final Object invoke() {
        int actionMasked;
        switch (this.f32665a) {
            case 0:
                s sVar = this.f32666b;
                MotionEvent motionEvent = sVar.G0;
                if (motionEvent != null && ((actionMasked = motionEvent.getActionMasked()) == 7 || actionMasked == 9)) {
                    sVar.H0 = SystemClock.uptimeMillis();
                    sVar.post(sVar.K0);
                }
                return vf.r.f34459a;
            default:
                return this.f32666b.get_viewTreeOwners();
        }
    }
}
