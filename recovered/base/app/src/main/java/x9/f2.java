package x9;

import android.app.Service;
import android.app.job.JobParameters;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.security.NetworkSecurityPolicy;
import android.util.Log;
import android.util.SparseArray;
import com.google.android.gms.internal.ads.ay;
import com.google.android.gms.internal.ads.ra1;
import com.google.android.gms.internal.ads.ul;
import com.google.android.gms.internal.ads.wm;
import com.google.android.gms.internal.ads.yl;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import com.unity3d.ads.core.data.datasource.AndroidTcfDataSource;
import com.unity3d.ads.metadata.MediationMetaData;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35524a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f35525b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f35526c;

    public /* synthetic */ f2(int i4, Object obj, Object obj2) {
        this.f35524a = i4;
        this.f35526c = obj2;
        this.f35525b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x008c  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z2;
        SharedPreferences.Editor editor;
        int i4 = 0;
        objArr = 0;
        Object[] objArr = 0;
        switch (this.f35524a) {
            case 0:
                k2 k2Var = (k2) this.f35525b;
                k2Var.x();
                k2Var.y();
                Bundle bundle = (Bundle) this.f35526c;
                String string = bundle.getString(MediationMetaData.KEY_NAME);
                w8.z.e(string);
                j1 j1Var = (j1) k2Var.f20791a;
                if (!j1Var.a()) {
                    t0 t0Var = j1Var.f35599f;
                    j1.l(t0Var);
                    t0Var.J.e("Conditional property not cleared since app measurement is disabled");
                    return;
                } else {
                    c4 c4Var = new c4(0L, null, string, "");
                    try {
                        e4 e4Var = j1Var.E;
                        j1.j(e4Var);
                        bundle.getString("app_id");
                        j1Var.o().S(new e(bundle.getString("app_id"), "", c4Var, bundle.getLong("creation_timestamp"), bundle.getBoolean("active"), bundle.getString("trigger_event_name"), null, bundle.getLong("trigger_timeout"), null, bundle.getLong("time_to_live"), e4Var.f0(bundle.getString("expired_event_name"), bundle.getBundle("expired_event_params"), "", bundle.getLong("creation_timestamp"), 0L, true)));
                        return;
                    } catch (IllegalArgumentException unused) {
                        return;
                    }
                }
            case 1:
                ((k2) this.f35525b).Q((Boolean) this.f35526c, true);
                return;
            case 2:
                k2 k2Var2 = ((AppMeasurementDynamiteService) this.f35525b).f18181a.I;
                j1.k(k2Var2);
                u0.m mVar = (u0.m) this.f35526c;
                k2Var2.x();
                k2Var2.y();
                u0.m mVar2 = k2Var2.f35611d;
                if (mVar != mVar2) {
                    w8.z.j("EventInterceptor already set.", mVar2 == null);
                }
                k2Var2.f35611d = mVar;
                return;
            case 3:
                k2 k2Var3 = (k2) this.f35525b;
                k2Var3.x();
                if (Build.VERSION.SDK_INT < 30) {
                    return;
                }
                List<o3> list = (List) this.f35526c;
                a1 a1Var = ((j1) k2Var3.f20791a).f35598e;
                j1.j(a1Var);
                SparseArray sparseArrayE = a1Var.E();
                for (o3 o3Var : list) {
                    int i10 = o3Var.f35669c;
                    if (!sparseArrayE.contains(i10) || ((Long) sparseArrayE.get(i10)).longValue() < o3Var.f35668b) {
                        k2Var3.X().add(o3Var);
                    }
                }
                k2Var3.Y();
                return;
            case 4:
                j1 j1Var2 = (j1) ((k2) this.f35525b).f20791a;
                m0 m0VarQ = j1Var2.q();
                String str = (String) this.f35526c;
                String str2 = m0VarQ.N;
                if (str2 != null && !str2.equals(str)) {
                    objArr = 1;
                }
                m0VarQ.N = str;
                if (objArr != 0) {
                    j1Var2.q().D();
                    return;
                }
                return;
            case 5:
                b3 b3Var = (b3) this.f35525b;
                synchronized (b3Var) {
                    try {
                        b3Var.f35393a = false;
                        c3 c3Var = b3Var.f35395c;
                        if (!c3Var.Q()) {
                            t0 t0Var2 = ((j1) c3Var.f20791a).f35599f;
                            j1.l(t0Var2);
                            t0Var2.J.e("Connected to service");
                            h0 h0Var = (h0) this.f35526c;
                            c3Var.x();
                            c3Var.f35411d = h0Var;
                            c3Var.M();
                            c3Var.O();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return;
            case 6:
                c3 c3Var2 = ((b3) this.f35525b).f35395c;
                c3Var2.f35411d = null;
                if (((v8.b) this.f35526c).f34195b != 7777) {
                    c3Var2.O();
                    return;
                }
                if (c3Var2.C == null) {
                    c3Var2.C = Executors.newScheduledThreadPool(1);
                }
                c3Var2.C.schedule(new androidx.lifecycle.a0(this, 29), ((Long) e0.Z.a(null)).longValue(), TimeUnit.MILLISECONDS);
                return;
            case 7:
                n6.d dVar = (n6.d) this.f35526c;
                JobParameters jobParameters = (JobParameters) this.f35525b;
                Log.v("FA", "[sgtm] AppMeasurementJobService processed last Scion upload request.");
                ((f3) ((Service) dVar.f28400a)).b(jobParameters);
                return;
            case 8:
                z7.g gVar = (z7.g) this.f35526c;
                ra1 ra1Var = (ra1) this.f35525b;
                u7.k kVar = u7.k.C;
                z7.j jVar = kVar.f33320o;
                Context context = gVar.f36999a;
                if (jVar.b(context, gVar.f37002d, gVar.f37003e)) {
                    ra1Var.execute(new z7.c(gVar, 4));
                    return;
                } else {
                    kVar.f33320o.c(context, gVar.f37002d, gVar.f37003e);
                    return;
                }
            case 9:
                z7.b0 b0Var = (z7.b0) this.f35526c;
                Context context2 = (Context) this.f35525b;
                SharedPreferences sharedPreferences = context2.getSharedPreferences("admob", 0);
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                try {
                    ul ulVar = yl.u1;
                    v7.r rVar = v7.r.f34166e;
                    if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
                        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context2);
                        int i11 = defaultSharedPreferences.getInt("IABTCF_gdprApplies", -1);
                        int i12 = defaultSharedPreferences.getInt("gad_has_consent_for_cookies", -1);
                        if (i11 != 0 && i11 != -1) {
                            z2 = true;
                        } else if (i12 == 1 || i12 == -1) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                    } else {
                        z2 = true;
                    }
                    synchronized (b0Var.f36945a) {
                        try {
                            b0Var.f36950f = sharedPreferences;
                            b0Var.f36951g = editorEdit;
                            NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted();
                            b0Var.f36952h = b0Var.f36950f.getBoolean("use_https", b0Var.f36952h);
                            b0Var.f36964u = b0Var.f36950f.getBoolean("content_url_opted_out", b0Var.f36964u);
                            b0Var.f36953i = b0Var.f36950f.getString("content_url_hashes", b0Var.f36953i);
                            if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue() && !b0Var.f36950f.getBoolean("gad_has_migrated_idless_default", false) && (editor = b0Var.f36951g) != null) {
                                editor.remove("gad_idless");
                                b0Var.f36951g.putBoolean("gad_has_migrated_idless_default", true);
                                b0Var.f36951g.apply();
                            }
                            b0Var.f36954k = b0Var.f36950f.getBoolean("gad_idless", z2);
                            b0Var.f36965v = b0Var.f36950f.getBoolean("content_vertical_opted_out", b0Var.f36965v);
                            b0Var.j = b0Var.f36950f.getString("content_vertical_hashes", b0Var.j);
                            b0Var.f36961r = b0Var.f36950f.getInt("version_code", b0Var.f36961r);
                            if (((Boolean) wm.f14251g.o()).booleanValue() && rVar.f34169c.j) {
                                b0Var.f36957n = new ay("", 0L);
                            } else {
                                b0Var.f36957n = new ay(b0Var.f36950f.getString("app_settings_json", b0Var.f36957n.f6375e), b0Var.f36950f.getLong("app_settings_last_update_ms", b0Var.f36957n.f6376f));
                            }
                            b0Var.f36958o = b0Var.f36950f.getLong("app_last_background_time_ms", b0Var.f36958o);
                            b0Var.f36960q = b0Var.f36950f.getInt("request_in_session_count", b0Var.f36960q);
                            b0Var.f36959p = b0Var.f36950f.getLong("first_ad_req_time_ms", b0Var.f36959p);
                            b0Var.f36962s = b0Var.f36950f.getStringSet("never_pool_slots", b0Var.f36962s);
                            b0Var.f36966w = b0Var.f36950f.getString("display_cutout", b0Var.f36966w);
                            b0Var.B = b0Var.f36950f.getInt("app_measurement_npa", b0Var.B);
                            b0Var.C = b0Var.f36950f.getInt("sd_app_measure_npa", b0Var.C);
                            b0Var.D = b0Var.f36950f.getLong("sd_app_measure_npa_ts", b0Var.D);
                            b0Var.f36967x = b0Var.f36950f.getString("inspector_info", b0Var.f36967x);
                            b0Var.f36968y = b0Var.f36950f.getBoolean("linked_device", b0Var.f36968y);
                            b0Var.f36969z = b0Var.f36950f.getString("linked_ad_unit", b0Var.f36969z);
                            b0Var.A = b0Var.f36950f.getString("inspector_ui_storage", b0Var.A);
                            b0Var.f36955l = b0Var.f36950f.getString(AndroidTcfDataSource.TCF_TCSTRING_KEY, b0Var.f36955l);
                            b0Var.f36956m = b0Var.f36950f.getInt("gad_has_consent_for_cookies", b0Var.f36956m);
                            b0Var.E = b0Var.f36950f.getBoolean("is_install_referrer_reported", b0Var.E);
                            b0Var.F = b0Var.f36950f.getInt("total_inflight_ad_limit", b0Var.F);
                            b0Var.G = b0Var.f36950f.getInt("default_queue_capacity", b0Var.G);
                            try {
                                b0Var.f36963t = new JSONObject(b0Var.f36950f.getString("native_advanced_settings", "{}"));
                            } catch (JSONException e10) {
                                int i13 = z7.z.f37050b;
                                a8.m.g("Could not convert native advanced settings to json object", e10);
                            }
                            b0Var.j();
                        } catch (Throwable th3) {
                            throw th3;
                        }
                        break;
                    }
                    return;
                } catch (Throwable th4) {
                    u7.k.C.f33314h.d("AdSharedPreferenceManagerImpl.initializeOnBackgroundThread", th4);
                    z7.z.l("AdSharedPreferenceManagerImpl.initializeOnBackgroundThread, errorMessage = ", th4);
                    return;
                }
        }
        while (true) {
            try {
                ((Runnable) this.f35526c).run();
            } catch (Throwable th5) {
                ug.e0.w(ag.i.f965a, th5);
            }
            try {
                Runnable runnableP0 = ((zg.h) this.f35525b).p0();
                if (runnableP0 == null) {
                    return;
                }
                this.f35526c = runnableP0;
                i4++;
                if (i4 >= 16) {
                    zg.h hVar = (zg.h) this.f35525b;
                    if (zg.b.j(hVar.f37530c, hVar)) {
                        zg.h hVar2 = (zg.h) this.f35525b;
                        zg.b.i(hVar2.f37530c, hVar2, this);
                        return;
                    }
                }
            } catch (Throwable th6) {
                zg.h hVar3 = (zg.h) this.f35525b;
                synchronized (hVar3.f37533f) {
                    zg.h.C.decrementAndGet(hVar3);
                    throw th6;
                }
            }
        }
    }

    public /* synthetic */ f2(int i4, Object obj, Object obj2, boolean z2) {
        this.f35524a = i4;
        this.f35526c = obj;
        this.f35525b = obj2;
    }
}
