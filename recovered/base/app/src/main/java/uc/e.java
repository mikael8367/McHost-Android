package uc;

import android.content.Context;
import android.content.pm.PackageManager;
import com.google.android.gms.internal.ads.ta;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import mc.g;
import wc.h;
import wc.j;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f33411b;

    public /* synthetic */ e(f fVar, int i4) {
        this.f33410a = i4;
        this.f33411b = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g gVar;
        String str;
        switch (this.f33410a) {
            case 0:
                f fVar = this.f33411b;
                d dVar = fVar.H;
                boolean z2 = fVar.M;
                dVar.f33408d.a(z2);
                dVar.f33409e.a(z2);
                return;
            default:
                f fVar2 = this.f33411b;
                ra.e eVar = fVar2.f33415d;
                eVar.a();
                Context context = eVar.f31526a;
                fVar2.F = context;
                fVar2.K = context.getPackageName();
                fVar2.G = mc.a.e();
                fVar2.H = new d(fVar2.F, new ta(100L, 1L, TimeUnit.MINUTES));
                fVar2.I = lc.c.a();
                bc.b bVar = fVar2.C;
                mc.a aVar = fVar2.G;
                aVar.getClass();
                g gVar2 = g.f28148h;
                synchronized (g.class) {
                    try {
                        if (g.f28148h == null) {
                            g.f28148h = new g();
                        }
                        gVar = g.f28148h;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                gVar.getClass();
                Long l10 = (Long) aVar.f28141a.getRemoteConfigValueOrDefault("fpr_log_source", -1L);
                l10.getClass();
                Map map = g.f28149i;
                if (!map.containsKey(l10) || (str = (String) map.get(l10)) == null) {
                    vc.d dVarD = aVar.d(gVar);
                    str = dVarD.b() ? (String) dVarD.a() : "FIREPERF";
                } else {
                    aVar.f28143c.f("com.google.firebase.perf.LogSourceName", str);
                }
                fVar2.D = new a(bVar, str);
                ConcurrentLinkedQueue concurrentLinkedQueue = fVar2.f33413b;
                lc.c cVar = fVar2.I;
                WeakReference weakReference = new WeakReference(f.O);
                synchronized (cVar.f26610f) {
                    cVar.f26610f.add(weakReference);
                    break;
                }
                h hVarR = j.r();
                fVar2.J = hVarR;
                ra.e eVar2 = fVar2.f33415d;
                eVar2.a();
                hVarR.n(eVar2.f31528c.f31541b);
                wc.b bVarN = wc.c.n();
                bVarN.h(fVar2.K);
                bVarN.i();
                Context context2 = fVar2.F;
                String str2 = "";
                try {
                    String str3 = context2.getPackageManager().getPackageInfo(context2.getPackageName(), 0).versionName;
                    if (str3 != null) {
                        str2 = str3;
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                }
                bVarN.j(str2);
                hVarR.j(bVarN);
                fVar2.f33414c.set(true);
                while (!concurrentLinkedQueue.isEmpty()) {
                    b bVar2 = (b) concurrentLinkedQueue.poll();
                    if (bVar2 != null) {
                        fVar2.E.execute(new pc.b(8, fVar2, bVar2));
                    }
                }
                return;
        }
    }
}
