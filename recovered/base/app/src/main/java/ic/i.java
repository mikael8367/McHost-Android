package ic;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import cf.a5;
import com.google.android.gms.internal.ads.u1;
import com.google.android.gms.internal.ads.x00;
import com.google.android.gms.internal.measurement.f7;
import com.google.android.gms.internal.measurement.g7;
import com.google.android.gms.internal.measurement.v7;
import com.unity3d.ads.metadata.MediationMetaData;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayDeque;
import java.util.Objects;
import x9.a2;
import x9.e4;
import x9.g3;
import x9.h1;
import x9.j1;
import x9.k2;
import x9.k3;
import x9.r2;
import x9.t0;
import x9.t2;
import x9.u2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23785a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f23786b;

    public i(k2 k2Var) {
        this.f23785a = 1;
        this.f23786b = k2Var;
    }

    public void i(f7 f7Var, Bundle bundle) {
        u2 u2Var;
        j1 j1Var;
        Uri uri;
        k2 k2Var = (k2) this.f23786b;
        try {
            try {
                j1 j1Var2 = (j1) k2Var.f20791a;
                t0 t0Var = j1Var2.f35599f;
                j1.l(t0Var);
                t0Var.J.e("onActivityCreated");
                Intent intent = f7Var.f17172c;
                if (intent != null) {
                    Uri data = intent.getData();
                    if (data == null || !data.isHierarchical()) {
                        Bundle extras = intent.getExtras();
                        if (extras != null) {
                            String string = extras.getString("com.android.vending.referral_url");
                            if (!TextUtils.isEmpty(string)) {
                                data = Uri.parse(string);
                                uri = data;
                            }
                        }
                        uri = null;
                    } else {
                        uri = data;
                    }
                    if (uri != null && uri.isHierarchical()) {
                        j1.j(j1Var2.E);
                        String str = e4.A0(intent) ? "gs" : "auto";
                        String queryParameter = uri.getQueryParameter("referrer");
                        boolean z2 = bundle == null;
                        h1 h1Var = j1Var2.C;
                        j1.l(h1Var);
                        h1Var.H(new a2(this, z2, uri, str, queryParameter));
                        j1Var = (j1) k2Var.f20791a;
                    }
                    u2Var = j1Var.H;
                }
                j1Var = (j1) k2Var.f20791a;
            } catch (RuntimeException e10) {
                t0 t0Var2 = ((j1) k2Var.f20791a).f35599f;
                j1.l(t0Var2);
                t0Var2.f35750f.f(e10, "Throwable caught in onActivityCreated");
            }
            u2Var = j1Var.H;
        } finally {
            u2Var = ((j1) k2Var.f20791a).H;
            j1.k(u2Var);
            u2Var.F(f7Var, bundle);
        }
    }

    public void j(f7 f7Var) {
        u2 u2Var = ((j1) ((k2) this.f23786b).f20791a).H;
        j1.k(u2Var);
        synchronized (u2Var.H) {
            try {
                if (Objects.equals(u2Var.C, f7Var)) {
                    u2Var.C = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (((j1) u2Var.f20791a).f35597d.O()) {
            u2Var.f35772f.remove(Integer.valueOf(f7Var.f17170a));
        }
    }

    public void k(f7 f7Var) {
        j1 j1Var = (j1) ((k2) this.f23786b).f20791a;
        u2 u2Var = j1Var.H;
        j1.k(u2Var);
        synchronized (u2Var.H) {
            u2Var.G = false;
            u2Var.D = true;
        }
        j1 j1Var2 = (j1) u2Var.f20791a;
        j1Var2.G.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (j1Var2.f35597d.O()) {
            r2 r2VarJ = u2Var.J(f7Var);
            u2Var.f35770d = u2Var.f35769c;
            u2Var.f35769c = null;
            h1 h1Var = j1Var2.C;
            j1.l(h1Var);
            h1Var.H(new u1(u2Var, r2VarJ, jElapsedRealtime));
        } else {
            u2Var.f35769c = null;
            h1 h1Var2 = j1Var2.C;
            j1.l(h1Var2);
            h1Var2.H(new x00(u2Var, jElapsedRealtime));
        }
        k3 k3Var = j1Var.D;
        j1.k(k3Var);
        j1 j1Var3 = (j1) k3Var.f20791a;
        j1Var3.G.getClass();
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        h1 h1Var3 = j1Var3.C;
        j1.l(h1Var3);
        h1Var3.H(new g3(k3Var, jElapsedRealtime2, 1));
    }

    public void l(f7 f7Var) {
        j1 j1Var = (j1) ((k2) this.f23786b).f20791a;
        k3 k3Var = j1Var.D;
        j1.k(k3Var);
        j1 j1Var2 = (j1) k3Var.f20791a;
        j1Var2.G.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        h1 h1Var = j1Var2.C;
        j1.l(h1Var);
        h1Var.H(new g3(k3Var, jElapsedRealtime, 0));
        u2 u2Var = j1Var.H;
        j1.k(u2Var);
        Object obj = u2Var.H;
        synchronized (obj) {
            try {
                u2Var.G = true;
                if (!Objects.equals(f7Var, u2Var.C)) {
                    synchronized (obj) {
                        u2Var.C = f7Var;
                        u2Var.D = false;
                        j1 j1Var3 = (j1) u2Var.f20791a;
                        if (j1Var3.f35597d.O()) {
                            u2Var.E = null;
                            h1 h1Var2 = j1Var3.C;
                            j1.l(h1Var2);
                            h1Var2.H(new t2(u2Var, 1));
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        j1 j1Var4 = (j1) u2Var.f20791a;
        if (!j1Var4.f35597d.O()) {
            u2Var.f35769c = u2Var.E;
            h1 h1Var3 = j1Var4.C;
            j1.l(h1Var3);
            h1Var3.H(new t2(u2Var, 0));
            return;
        }
        u2Var.G(f7Var.f17171b, u2Var.J(f7Var), false);
        x9.z zVar = ((j1) u2Var.f20791a).J;
        j1.g(zVar);
        j1 j1Var5 = (j1) zVar.f20791a;
        j1Var5.G.getClass();
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        h1 h1Var4 = j1Var5.C;
        j1.l(h1Var4);
        h1Var4.H(new x00(zVar, jElapsedRealtime2));
    }

    public void m(f7 f7Var, Bundle bundle) {
        r2 r2Var;
        u2 u2Var = ((j1) ((k2) this.f23786b).f20791a).H;
        j1.k(u2Var);
        if (!((j1) u2Var.f20791a).f35597d.O() || bundle == null || (r2Var = (r2) u2Var.f35772f.get(Integer.valueOf(f7Var.f17170a))) == null) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putLong("id", r2Var.f35721c);
        bundle2.putString(MediationMetaData.KEY_NAME, r2Var.f35719a);
        bundle2.putString("referrer_name", r2Var.f35720b);
        bundle.putBundle("com.google.app_measurement.screen_service", bundle2);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        switch (this.f23785a) {
            case 0:
                Intent intent = activity.getIntent();
                if (intent != null) {
                    ArrayDeque arrayDeque = (ArrayDeque) this.f23786b;
                    Bundle bundle2 = null;
                    try {
                        Bundle extras = intent.getExtras();
                        if (extras != null) {
                            String string = extras.getString("google.message_id");
                            if (string == null) {
                                string = extras.getString("message_id");
                            }
                            if (!TextUtils.isEmpty(string)) {
                                if (!arrayDeque.contains(string)) {
                                    arrayDeque.add(string);
                                }
                            }
                            bundle2 = extras.getBundle("gcm.n.analytics_data");
                        }
                    } catch (RuntimeException e10) {
                        Log.w("FirebaseMessaging", "Failed trying to get analytics data from Intent extras.", e10);
                    }
                    if (bundle2 == null ? false : UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION.equals(bundle2.getString("google.c.a.e"))) {
                        if (bundle2 != null) {
                            if (UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION.equals(bundle2.getString("google.c.a.tc"))) {
                                va.b bVar = (va.b) ra.e.d().b(va.b.class);
                                if (Log.isLoggable("FirebaseMessaging", 3)) {
                                    Log.d("FirebaseMessaging", "Received event with track-conversion=true. Setting user property and reengagement event");
                                }
                                if (bVar != null) {
                                    String string2 = bundle2.getString("google.c.a.c_id");
                                    va.c cVar = (va.c) bVar;
                                    if (wa.a.a("fcm") && wa.a.c("fcm", "_ln")) {
                                        v7 v7Var = cVar.f34265a.f18180a;
                                        v7Var.c(new g7(v7Var, "fcm", "_ln", (Object) string2, true));
                                    }
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putString("source", "Firebase");
                                    bundle3.putString("medium", "notification");
                                    bundle3.putString("campaign", string2);
                                    cVar.a("fcm", "_cmp", bundle3);
                                } else {
                                    Log.w("FirebaseMessaging", "Unable to set user property for conversion tracking:  analytics library is missing");
                                }
                            } else if (Log.isLoggable("FirebaseMessaging", 3)) {
                                Log.d("FirebaseMessaging", "Received event with track-conversion=false. Do not set user property");
                            }
                        }
                        a5.r(bundle2, "_no");
                    }
                    break;
                }
                break;
            default:
                i(f7.e(activity), bundle);
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        switch (this.f23785a) {
            case 0:
                break;
            default:
                j(f7.e(activity));
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        switch (this.f23785a) {
            case 0:
                break;
            default:
                k(f7.e(activity));
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        switch (this.f23785a) {
            case 0:
                break;
            default:
                l(f7.e(activity));
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        switch (this.f23785a) {
            case 0:
                break;
            default:
                m(f7.e(activity), bundle);
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        int i4 = this.f23785a;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        int i4 = this.f23785a;
    }

    public i() {
        this.f23785a = 0;
        this.f23786b = new ArrayDeque(10);
    }

    private final void a(Activity activity) {
    }

    private final void b(Activity activity) {
    }

    private final void c(Activity activity) {
    }

    private final void e(Activity activity) {
    }

    private final void f(Activity activity) {
    }

    private final void g(Activity activity) {
    }

    private final void h(Activity activity) {
    }

    private final void d(Activity activity, Bundle bundle) {
    }
}
