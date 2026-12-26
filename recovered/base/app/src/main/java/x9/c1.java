package x9;

import com.google.android.gms.internal.measurement.gc;
import com.google.android.gms.internal.measurement.ua;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.util.HashMap;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c1 implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35401a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d1 f35402b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f35403c;

    public /* synthetic */ c1(d1 d1Var, String str, int i4) {
        this.f35401a = i4;
        this.f35402b = d1Var;
        this.f35403c = str;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f35401a) {
            case 0:
                return new ua(new c1(this.f35402b, this.f35403c, 1));
            case 1:
                d1 d1Var = this.f35402b;
                m mVar = d1Var.f35702b.f35878c;
                z3.T(mVar);
                String str = this.f35403c;
                x0 x0VarD0 = mVar.D0(str);
                HashMap map = new HashMap();
                map.put("platform", AndroidStaticDeviceInfoDataSource.PLATFORM_ANDROID);
                map.put("package_name", str);
                ((j1) d1Var.f20791a).f35597d.E();
                map.put("gmp_version", 161000L);
                if (x0VarD0 != null) {
                    String strO = x0VarD0.O();
                    if (strO != null) {
                        map.put("app_version", strO);
                    }
                    map.put("app_version_int", Long.valueOf(x0VarD0.Q()));
                    map.put("dynamite_version", Long.valueOf(x0VarD0.b()));
                }
                return map;
            default:
                s1.v vVar = new s1.v(this.f35402b, this.f35403c);
                gc gcVar = new gc("internal.remoteConfig", 0);
                gcVar.f17405b.put("getValue", new ua(gcVar, vVar));
                return gcVar;
        }
    }
}
