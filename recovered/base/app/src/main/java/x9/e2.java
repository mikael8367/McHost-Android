package x9;

import android.os.Bundle;
import com.unity3d.ads.metadata.MediationMetaData;
import com.unity3d.services.UnityAdsConstants;
import java.util.TreeSet;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k2 f35511b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Bundle f35512c;

    public /* synthetic */ e2(k2 k2Var, Bundle bundle, int i4) {
        this.f35510a = i4;
        this.f35512c = bundle;
        this.f35511b = k2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f35510a) {
            case 0:
                k2 k2Var = this.f35511b;
                k2Var.x();
                k2Var.y();
                Bundle bundle = this.f35512c;
                String string = bundle.getString(MediationMetaData.KEY_NAME);
                String string2 = bundle.getString("origin");
                w8.z.e(string);
                w8.z.e(string2);
                w8.z.h(bundle.get("value"));
                j1 j1Var = (j1) k2Var.f20791a;
                if (!j1Var.a()) {
                    t0 t0Var = j1Var.f35599f;
                    j1.l(t0Var);
                    t0Var.J.e("Conditional property not set since app measurement is disabled");
                } else {
                    c4 c4Var = new c4(bundle.getLong("triggered_timestamp"), bundle.get("value"), string, string2);
                    try {
                        e4 e4Var = j1Var.E;
                        j1.j(e4Var);
                        bundle.getString("app_id");
                        u uVarF0 = e4Var.f0(bundle.getString("triggered_event_name"), bundle.getBundle("triggered_event_params"), string2, 0L, 0L, true);
                        j1.j(e4Var);
                        bundle.getString("app_id");
                        u uVarF1 = e4Var.f0(bundle.getString("timed_out_event_name"), bundle.getBundle("timed_out_event_params"), string2, 0L, 0L, true);
                        bundle.getString("app_id");
                        j1Var.o().S(new e(bundle.getString("app_id"), string2, c4Var, bundle.getLong("creation_timestamp"), false, bundle.getString("trigger_event_name"), uVarF1, bundle.getLong("trigger_timeout"), uVarF0, bundle.getLong("time_to_live"), e4Var.f0(bundle.getString("expired_event_name"), bundle.getBundle("expired_event_params"), string2, 0L, 0L, true)));
                    } catch (IllegalArgumentException unused) {
                        return;
                    }
                }
                break;
            default:
                k2 k2Var2 = this.f35511b;
                n6.a aVar = k2Var2.R;
                j1 j1Var2 = (j1) k2Var2.f20791a;
                Bundle bundle2 = this.f35512c;
                if (!bundle2.isEmpty()) {
                    a1 a1Var = j1Var2.f35598e;
                    e4 e4Var2 = j1Var2.E;
                    g gVar = j1Var2.f35597d;
                    t0 t0Var2 = j1Var2.f35599f;
                    j1.j(a1Var);
                    Bundle bundle3 = new Bundle(a1Var.U.o());
                    for (String str : bundle2.keySet()) {
                        Object obj = bundle2.get(str);
                        if (obj != null && !(obj instanceof String) && !(obj instanceof Long) && !(obj instanceof Double)) {
                            j1.j(e4Var2);
                            if (e4.K0(obj)) {
                                e4.R(aVar, null, 27, null, null, 0);
                            }
                            j1.l(t0Var2);
                            t0Var2.G.g("Invalid default event parameter type. Name, value", str, obj);
                        } else if (e4.c0(str)) {
                            j1.l(t0Var2);
                            t0Var2.G.f(str, "Invalid default event parameter name. Name");
                        } else if (obj == null) {
                            bundle3.remove(str);
                        } else {
                            j1.j(e4Var2);
                            gVar.getClass();
                            if (e4Var2.B("param", str, UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE, obj)) {
                                e4Var2.Q(bundle3, str, obj);
                            }
                        }
                    }
                    j1.j(e4Var2);
                    e4 e4Var3 = ((j1) gVar.f20791a).E;
                    j1.j(e4Var3);
                    int i4 = e4Var3.i0(201500000) ? 100 : 25;
                    if (bundle3.size() > i4) {
                        int i10 = 0;
                        for (String str2 : new TreeSet(bundle3.keySet())) {
                            i10++;
                            if (i10 > i4) {
                                bundle3.remove(str2);
                            }
                        }
                        j1.j(e4Var2);
                        e4.R(aVar, null, 26, null, null, 0);
                        j1.l(t0Var2);
                        t0Var2.G.e("Too many default event parameters set. Discarding beyond event parameter limit");
                    }
                    bundle2 = bundle3;
                }
                a1 a1Var2 = j1Var2.f35598e;
                j1.j(a1Var2);
                a1Var2.U.s(bundle2);
                j1Var2.o().D(bundle2);
                break;
        }
    }
}
