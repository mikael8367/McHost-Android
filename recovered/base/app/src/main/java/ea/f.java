package ea;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.SystemClock;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f implements y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f20772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t f20773b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConcurrentHashMap f20774c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public e f20775d;

    public f(Context context, Intent intent) {
        this.f20772a = context;
        if (!s9.b.a(context)) {
            throw new IllegalStateException("HSDP service is not available.");
        }
        this.f20773b = new t(context.getApplicationContext(), "HsdpService", intent, new zb.d(13));
    }

    public static void b(f fVar, String str, int i4, Runnable runnable) {
        ((Handler) fVar.f20773b.f20811a.zza()).post(new d(i4, 1, fVar, runnable, str));
    }

    public final void a(String str, String str2, IBinder iBinder, int i4, int i10, boolean z2, a aVar) {
        o oVar = (o) this.f20774c.putIfAbsent(str, new o(str, aVar));
        if (oVar != null) {
            oVar.f20803b = aVar;
        }
        Bundle bundle = new Bundle();
        bundle.putBinder("windowToken", iBinder);
        bundle.putInt("clientWindowWidthPx", i4);
        bundle.putInt("clientWindowHeightPx", i10);
        bundle.putString("sdkVersion", "2.0.0");
        bundle.putLong("requestTimestampMs", SystemClock.elapsedRealtime());
        bundle.putBoolean("autoTrigger", z2);
        this.f20773b.a(new b8.c(this, str, str2, bundle, 2));
    }
}
