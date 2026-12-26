package x9;

import com.google.android.gms.internal.measurement.ad;
import com.google.android.gms.internal.measurement.d6;
import com.google.android.gms.internal.measurement.m6;
import com.google.android.gms.internal.measurement.o4;
import com.google.android.gms.internal.measurement.q4;
import com.google.android.gms.internal.measurement.xc;
import com.unity3d.services.core.network.model.HttpRequest;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class x implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ x f35806b = new x(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ x f35807c = new x(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ x f35808d = new x(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ x f35809e = new x(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ x f35810f = new x(4);
    public static final /* synthetic */ x C = new x(5);
    public static final /* synthetic */ x D = new x(6);
    public static final /* synthetic */ x E = new x(7);
    public static final /* synthetic */ x F = new x(8);
    public static final /* synthetic */ x G = new x(9);
    public static final /* synthetic */ x H = new x(10);
    public static final /* synthetic */ x I = new x(11);
    public static final /* synthetic */ x J = new x(12);
    public static final /* synthetic */ x K = new x(13);
    public static final /* synthetic */ x L = new x(14);
    public static final /* synthetic */ x M = new x(15);
    public static final /* synthetic */ x N = new x(16);
    public static final /* synthetic */ x O = new x(17);
    public static final /* synthetic */ x P = new x(18);
    public static final /* synthetic */ x Q = new x(19);
    public static final /* synthetic */ x R = new x(20);
    public static final /* synthetic */ x S = new x(21);
    public static final /* synthetic */ x T = new x(22);
    public static final /* synthetic */ x U = new x(23);
    public static final /* synthetic */ x V = new x(24);
    public static final /* synthetic */ x W = new x(25);
    public static final /* synthetic */ x X = new x(26);
    public static final /* synthetic */ x Y = new x(27);
    public static final /* synthetic */ x Z = new x(28);

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final /* synthetic */ x f35805a0 = new x(29);

    public /* synthetic */ x(int i4) {
        this.f35811a = i4;
    }

    @Override // x9.w
    public final Object zza() {
        switch (this.f35811a) {
            case 0:
                List list = e0.f35449a;
                com.google.android.gms.internal.measurement.c3.f17090b.get();
                return Integer.valueOf((int) ((Long) com.google.android.gms.internal.measurement.e3.f17140a.f("measurement.upload.max_realtime_events_per_day", 10L, 74).get()).longValue());
            case 1:
                List list2 = e0.f35449a;
                com.google.android.gms.internal.measurement.c3.f17090b.get();
                return (String) com.google.android.gms.internal.measurement.e3.f17140a.h("measurement.upload.url", 78, "https://app-measurement.com/a").get();
            case 2:
                List list3 = e0.f35449a;
                com.google.android.gms.internal.measurement.c3.f17090b.get();
                return (String) com.google.android.gms.internal.measurement.e3.f17140a.h("measurement.sgtm.service_upload_apps_list", 44, "").get();
            case 3:
                List list4 = e0.f35449a;
                com.google.android.gms.internal.measurement.c3.f17090b.get();
                return (Long) com.google.android.gms.internal.measurement.e3.f17140a.f("measurement.sgtm.upload.retry_interval", 600000L, 51).get();
            case 4:
                List list5 = e0.f35449a;
                com.google.android.gms.internal.measurement.c3.f17090b.get();
                return (Long) com.google.android.gms.internal.measurement.e3.f17140a.f("measurement.sgtm.upload.retry_max_wait", 21600000L, 52).get();
            case 5:
                List list6 = e0.f35449a;
                com.google.android.gms.internal.measurement.c3.f17090b.get();
                return (Long) com.google.android.gms.internal.measurement.e3.f17140a.f("measurement.sgtm.batch.retry_max_wait", 21600000L, 43).get();
            case 6:
                List list7 = e0.f35449a;
                com.google.android.gms.internal.measurement.c3.f17090b.get();
                return Integer.valueOf((int) ((Long) com.google.android.gms.internal.measurement.e3.f17140a.f("measurement.sgtm.upload.max_queued_batches", 5000L, 47).get()).longValue());
            case 7:
                List list8 = e0.f35449a;
                com.google.android.gms.internal.measurement.c3.f17090b.get();
                return (Long) com.google.android.gms.internal.measurement.e3.f17140a.f("measurement.sgtm.upload.min_delay_after_startup", 5000L, 50).get();
            case 8:
                List list9 = e0.f35449a;
                com.google.android.gms.internal.measurement.c3.f17090b.get();
                return (Long) com.google.android.gms.internal.measurement.e3.f17140a.f("measurement.sgtm.upload.min_delay_after_background", 600000L, 48).get();
            case 9:
                List list10 = e0.f35449a;
                com.google.android.gms.internal.measurement.c3.f17090b.get();
                return (Long) com.google.android.gms.internal.measurement.e3.f17140a.f("measurement.config.cache_time", 86400000L, 5).get();
            case 10:
                List list11 = e0.f35449a;
                com.google.android.gms.internal.measurement.c3.f17090b.get();
                return (Long) com.google.android.gms.internal.measurement.e3.f17140a.f("measurement.upload.window_interval", 3600000L, 79).get();
            case 11:
                List list12 = e0.f35449a;
                com.google.android.gms.internal.measurement.c3.f17090b.get();
                return (Long) com.google.android.gms.internal.measurement.e3.f17140a.f("measurement.upload.realtime_upload_interval", 10000L, 33).get();
            case 12:
                List list13 = e0.f35449a;
                com.google.android.gms.internal.measurement.c3.f17090b.get();
                return (Long) com.google.android.gms.internal.measurement.e3.f17140a.f("measurement.upload.minimum_delay", 500L, 28).get();
            case 13:
                List list14 = e0.f35449a;
                com.google.android.gms.internal.measurement.c3.f17090b.get();
                return (Long) com.google.android.gms.internal.measurement.e3.f17140a.f("measurement.upload.stale_data_deletion_interval", 86400000L, 53).get();
            case 14:
                List list15 = e0.f35449a;
                com.google.android.gms.internal.measurement.c3.f17090b.get();
                return (Long) com.google.android.gms.internal.measurement.e3.f17140a.f("measurement.upload.initial_upload_delay_time", 15000L, 64).get();
            case 15:
                List list16 = e0.f35449a;
                com.google.android.gms.internal.measurement.c3.f17090b.get();
                return (Long) com.google.android.gms.internal.measurement.e3.f17140a.f("measurement.upload.retry_time", 1800000L, 77).get();
            case 16:
                List list17 = e0.f35449a;
                com.google.android.gms.internal.measurement.c3.f17090b.get();
                return (Long) com.google.android.gms.internal.measurement.e3.f17140a.f("measurement.upload.max_queue_time", 518400000L, 73).get();
            case 17:
                List list18 = e0.f35449a;
                com.google.android.gms.internal.measurement.c3.f17090b.get();
                return Integer.valueOf((int) ((Long) com.google.android.gms.internal.measurement.e3.f17140a.f("measurement.lifetimevalue.max_currency_tracked", 4L, 17).get()).longValue());
            case 18:
                List list19 = e0.f35449a;
                com.google.android.gms.internal.measurement.c3.f17090b.get();
                return (Long) com.google.android.gms.internal.measurement.e3.f17140a.f("measurement.service_client.idle_disconnect_millis", 5000L, 36).get();
            case 19:
                List list20 = e0.f35449a;
                o4.f17507b.get();
                return (Boolean) q4.f17575a.b("measurement.test.boolean_flag", false, 0).get();
            case 20:
                List list21 = e0.f35449a;
                com.google.android.gms.internal.measurement.c3.f17090b.get();
                return (String) com.google.android.gms.internal.measurement.e3.f17140a.h("measurement.config.url_authority", 7, "app-measurement.com").get();
            case 21:
                List list22 = e0.f35449a;
                o4.f17507b.get();
                return (Long) q4.f17575a.f("measurement.test.cached_long_flag", -1L, 1).get();
            case 22:
                List list23 = e0.f35449a;
                o4.f17507b.get();
                d6 d6Var = q4.f17575a;
                AtomicReferenceArray atomicReferenceArray = (AtomicReferenceArray) d6Var.f17113b;
                ad adVar = (ad) atomicReferenceArray.get(2);
                if (adVar == null) {
                    xc xcVar = new xc("measurement.test.double_flag", (v8.j) ((m6) d6Var.f17114c).f17458b);
                    while (!atomicReferenceArray.compareAndSet(2, null, xcVar)) {
                        if (atomicReferenceArray.get(2) != null) {
                            adVar = (ad) atomicReferenceArray.get(2);
                            adVar.getClass();
                        }
                    }
                    adVar = xcVar;
                }
                return (Double) adVar.get();
            case 23:
                List list24 = e0.f35449a;
                com.google.android.gms.internal.measurement.c3.f17090b.get();
                return Integer.valueOf((int) ((Long) com.google.android.gms.internal.measurement.e3.f17140a.f("measurement.upload.max_item_scoped_custom_parameters", 27L, 23).get()).longValue());
            case 24:
                List list25 = e0.f35449a;
                com.google.android.gms.internal.measurement.c3.f17090b.get();
                return Integer.valueOf((int) ((Long) com.google.android.gms.internal.measurement.e3.f17140a.f("measurement.max_bundles_per_iteration", 100L, 3).get()).longValue());
            case 25:
                List list26 = e0.f35449a;
                com.google.android.gms.internal.measurement.c3.f17090b.get();
                return (Long) com.google.android.gms.internal.measurement.e3.f17140a.f("measurement.redaction.app_instance_id.ttl", 7200000L, 62).get();
            case 26:
                List list27 = e0.f35449a;
                com.google.android.gms.internal.measurement.c3.f17090b.get();
                return Integer.valueOf((int) ((Long) com.google.android.gms.internal.measurement.e3.f17140a.f("measurement.rb.attribution.client.min_ad_services_version", 7L, 26).get()).longValue());
            case 27:
                List list28 = e0.f35449a;
                com.google.android.gms.internal.measurement.c3.f17090b.get();
                return (String) com.google.android.gms.internal.measurement.e3.f17140a.h("measurement.rb.attribution.uri_scheme", 60, HttpRequest.DEFAULT_SCHEME).get();
            case 28:
                List list29 = e0.f35449a;
                com.google.android.gms.internal.measurement.c3.f17090b.get();
                return (String) com.google.android.gms.internal.measurement.e3.f17140a.h("measurement.rb.attribution.uri_path", 58, "privacy-sandbox/register-app-conversion").get();
            default:
                List list30 = e0.f35449a;
                com.google.android.gms.internal.measurement.c3.f17090b.get();
                return (String) com.google.android.gms.internal.measurement.e3.f17140a.h("measurement.rb.attribution.app_allowlist", 32, "").get();
        }
    }
}
