package va;

import android.os.Bundle;
import com.google.android.gms.internal.p000firebaseauthapi.f;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.concurrent.ConcurrentHashMap;
import kj.d;
import u0.m;
import w8.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c implements b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile c f34264c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AppMeasurementSdk f34265a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f34266b;

    public c(AppMeasurementSdk appMeasurementSdk) {
        z.h(appMeasurementSdk);
        this.f34265a = appMeasurementSdk;
        this.f34266b = new ConcurrentHashMap();
    }

    public final void a(String str, String str2, Bundle bundle) {
        if (wa.a.a(str) && wa.a.b(bundle, str2) && wa.a.d(str, bundle, str2)) {
            if ("clx".equals(str) && "_ae".equals(str2)) {
                bundle.putLong("_r", 1L);
            }
            this.f34265a.logEvent(str, str2, bundle);
        }
    }

    public final d b(String str, f fVar) {
        Object mVar;
        if (wa.a.a(str)) {
            boolean zIsEmpty = str.isEmpty();
            ConcurrentHashMap concurrentHashMap = this.f34266b;
            if (zIsEmpty || !concurrentHashMap.containsKey(str) || concurrentHashMap.get(str) == null) {
                boolean zEquals = "fiam".equals(str);
                AppMeasurementSdk appMeasurementSdk = this.f34265a;
                if (zEquals) {
                    mVar = new m(appMeasurementSdk, fVar);
                } else if ("clx".equals(str)) {
                    n6.d dVar = new n6.d();
                    dVar.f28400a = fVar;
                    appMeasurementSdk.a(new wa.b(dVar, 1));
                    mVar = dVar;
                } else {
                    mVar = null;
                }
                if (mVar != null) {
                    concurrentHashMap.put(str, mVar);
                    return new d(18);
                }
            }
        }
        return null;
    }
}
