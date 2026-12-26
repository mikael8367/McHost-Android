package ra;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d extends BroadcastReceiver {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AtomicReference f31522b = new AtomicReference();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f31523a;

    public d(Context context) {
        this.f31523a = context;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        synchronized (e.f31524k) {
            try {
                Iterator it = ((q.d) e.f31525l.values()).iterator();
                while (it.hasNext()) {
                    ((e) it.next()).g();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f31523a.unregisterReceiver(this);
    }
}
