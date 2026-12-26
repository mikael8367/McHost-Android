package ea;

import android.app.Service;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import x9.f3;
import x9.j1;
import x9.m2;
import x9.t0;
import x9.v0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20765a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f20766b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f20767c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f20768d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f20769e;

    public /* synthetic */ d(int i4, int i10, Object obj, Object obj2, String str) {
        this.f20765a = i10;
        this.f20768d = obj;
        this.f20766b = str;
        this.f20767c = i4;
        this.f20769e = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f20765a) {
            case 0:
                ConcurrentHashMap concurrentHashMap = ((e) this.f20768d).f20771c.f20774c;
                String str = (String) this.f20766b;
                o oVar = (o) concurrentHashMap.remove(str);
                if (oVar != null) {
                    String str2 = (String) this.f20769e;
                    Bundle bundle = new Bundle();
                    bundle.putString("targetPackage", str);
                    bundle.putInt("errorCode", this.f20767c);
                    bundle.putString("errorMessage", str2);
                    oVar.f20803b.r(bundle);
                } else {
                    Log.w("HsdpClientImpl", "No active overlay for target package: " + str + ". Cannot report error.");
                }
                break;
            case 1:
                f fVar = (f) this.f20768d;
                String str3 = (String) this.f20766b;
                Runnable runnable = (Runnable) this.f20769e;
                o oVar2 = (o) fVar.f20774c.get(str3);
                if (oVar2 != null && oVar2.a(this.f20767c) && runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 2:
                ((m2) ((v0) this.f20768d).f35780f).b(this.f20767c, (Exception) this.f20766b, (byte[]) this.f20769e);
                break;
            default:
                n6.d dVar = (n6.d) this.f20768d;
                t0 t0Var = (t0) this.f20766b;
                Intent intent = (Intent) this.f20769e;
                Service service = (Service) dVar.f28400a;
                f3 f3Var = (f3) service;
                int i4 = this.f20767c;
                if (f3Var.zza(i4)) {
                    t0Var.J.f(Integer.valueOf(i4), "Local AppMeasurementService processed last upload request. StartId");
                    t0 t0Var2 = j1.r(service, null, null, null).f35599f;
                    j1.l(t0Var2);
                    t0Var2.J.e("Completed wakeful intent.");
                    f3Var.a(intent);
                }
                break;
        }
    }

    public /* synthetic */ d(n6.d dVar, int i4, t0 t0Var, Intent intent) {
        this.f20765a = 3;
        this.f20768d = dVar;
        this.f20767c = i4;
        this.f20766b = t0Var;
        this.f20769e = intent;
    }

    public /* synthetic */ d(v0 v0Var, int i4, Exception exc, byte[] bArr, Map map) {
        this.f20765a = 2;
        this.f20768d = v0Var;
        this.f20767c = i4;
        this.f20766b = exc;
        this.f20769e = bArr;
    }
}
