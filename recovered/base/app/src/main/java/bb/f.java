package bb;

import android.os.StrictMode;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.perf.session.gauges.GaugeManager;
import java.util.Collections;
import java.util.Random;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements bc.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2242a;

    public /* synthetic */ f(int i4) {
        this.f2242a = i4;
    }

    @Override // bc.b
    public final Object get() {
        switch (this.f2242a) {
            case 0:
                return Collections.EMPTY_SET;
            case 1:
                return null;
            case 2:
                p pVar = ExecutorsRegistrar.f18345a;
                StrictMode.ThreadPolicy.Builder builderDetectNetwork = new StrictMode.ThreadPolicy.Builder().detectNetwork();
                builderDetectNetwork.detectResourceMismatches();
                builderDetectNetwork.detectUnbufferedIo();
                return new cb.g(Executors.newFixedThreadPool(4, new cb.a("Firebase Background", 10, builderDetectNetwork.penaltyLog().build())), (ScheduledExecutorService) ExecutorsRegistrar.f18348d.get());
            case 3:
                p pVar2 = ExecutorsRegistrar.f18345a;
                return new cb.g(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), new cb.a("Firebase Lite", 0, new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build())), (ScheduledExecutorService) ExecutorsRegistrar.f18348d.get());
            case 4:
                p pVar3 = ExecutorsRegistrar.f18345a;
                return new cb.g(Executors.newCachedThreadPool(new cb.a("Firebase Blocking", 11, null)), (ScheduledExecutorService) ExecutorsRegistrar.f18348d.get());
            case 5:
                p pVar4 = ExecutorsRegistrar.f18345a;
                return Executors.newSingleThreadScheduledExecutor(new cb.a("Firebase Scheduler", 0, null));
            case 6:
                r8.i iVar = FirebaseMessaging.f18356m;
                return null;
            case 7:
                return Executors.newSingleThreadScheduledExecutor();
            case 8:
                return GaugeManager.lambda$new$0();
            case 9:
                return GaugeManager.lambda$new$1();
            default:
                Random random = yc.j.j;
                return null;
        }
    }
}
