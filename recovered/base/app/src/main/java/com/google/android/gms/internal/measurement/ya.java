package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.util.Log;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ya implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17822a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f17823b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Serializable f17824c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f17825d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f17826e;

    public /* synthetic */ ya(Object obj, Serializable serializable, Object obj2, Object obj3, int i4) {
        this.f17822a = i4;
        this.f17823b = obj;
        this.f17824c = serializable;
        this.f17825d = obj2;
        this.f17826e = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f17822a) {
            case 0:
                pa.x0 x0Var = (pa.x0) this.f17823b;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.f17824c;
                Context context = (Context) this.f17825d;
                ab.k kVar = (ab.k) this.f17826e;
                if ((x0Var.f29878a instanceof pa.d) && atomicBoolean.compareAndSet(false, true)) {
                    try {
                        context.unregisterReceiver(kVar);
                    } catch (IllegalArgumentException e10) {
                        Log.w("DirectBootUtils", "Failed to unregister receiver", e10);
                        return;
                    }
                    break;
                }
                break;
            default:
                m6 m6Var = nb.f17489a;
                Level level = (Level) this.f17823b;
                u2 u2Var = (u2) m6Var.f17458b;
                boolean zE = u2Var.e(level);
                String str = (String) u2Var.f17679a;
                ((i) d.f17102a).getClass();
                n.f17468b.a(str, level, zE);
                ((sg) ((sg) (!zE ? m6.f17456e : new tg(m6Var, level)).b((Throwable) this.f17824c)).zzn()).a((String) this.f17825d, (Object[]) this.f17826e);
                break;
        }
    }
}
