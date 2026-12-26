package d;

import android.window.OnBackInvokedCallback;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u implements OnBackInvokedCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f18950b;

    public /* synthetic */ u(Object obj, int i4) {
        this.f18949a = i4;
        this.f18950b = obj;
    }

    public final void onBackInvoked() {
        switch (this.f18949a) {
            case 0:
                kg.a onBackInvoked = (kg.a) this.f18950b;
                kotlin.jvm.internal.m.f(onBackInvoked, "$onBackInvoked");
                onBackInvoked.invoke();
                break;
            case 1:
                ((kg.a) this.f18950b).invoke();
                break;
            default:
                ((Runnable) this.f18950b).run();
                break;
        }
    }
}
