package androidx.lifecycle;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class y extends Service implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final bf.x0 f1527a = new bf.x0(this);

    @Override // androidx.lifecycle.v
    public final p getLifecycle() {
        return (x) this.f1527a.f2795b;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        kotlin.jvm.internal.m.f(intent, "intent");
        this.f1527a.u(n.ON_START);
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        this.f1527a.u(n.ON_CREATE);
        super.onCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
        n nVar = n.ON_STOP;
        bf.x0 x0Var = this.f1527a;
        x0Var.u(nVar);
        x0Var.u(n.ON_DESTROY);
        super.onDestroy();
    }

    @Override // android.app.Service
    public final void onStart(Intent intent, int i4) {
        this.f1527a.u(n.ON_START);
        super.onStart(intent, i4);
    }
}
