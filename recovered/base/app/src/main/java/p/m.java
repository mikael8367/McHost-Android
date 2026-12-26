package p;

import android.content.ComponentName;
import android.os.Bundle;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f29540a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b.d f29541b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f29542c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ComponentName f29543d;

    public m(b.d dVar, f fVar, ComponentName componentName) {
        this.f29541b = dVar;
        this.f29542c = fVar;
        this.f29543d = componentName;
    }

    public final void a(String str) {
        Bundle bundle = new Bundle();
        synchronized (this.f29540a) {
            try {
                try {
                    ((b.b) this.f29541b).M(this.f29542c, str, bundle);
                } catch (RemoteException unused) {
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
