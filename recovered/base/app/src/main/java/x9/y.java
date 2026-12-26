package x9;

import com.google.android.gms.internal.measurement.o4;
import com.google.android.gms.internal.measurement.q4;
import com.unity3d.services.core.network.model.HttpRequest;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35848a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ y f35843b = new y(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ y f35844c = new y(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ y f35845d = new y(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ y f35846e = new y(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ y f35847f = new y(4);
    public static final /* synthetic */ y C = new y(5);
    public static final /* synthetic */ y D = new y(6);
    public static final /* synthetic */ y E = new y(7);
    public static final /* synthetic */ y F = new y(8);
    public static final /* synthetic */ y G = new y(9);
    public static final /* synthetic */ y H = new y(10);
    public static final /* synthetic */ y I = new y(11);
    public static final /* synthetic */ y J = new y(12);
    public static final /* synthetic */ y K = new y(13);
    public static final /* synthetic */ y L = new y(14);
    public static final /* synthetic */ y M = new y(15);
    public static final /* synthetic */ y N = new y(16);
    public static final /* synthetic */ y O = new y(17);
    public static final /* synthetic */ y P = new y(18);
    public static final /* synthetic */ y Q = new y(19);
    public static final /* synthetic */ y R = new y(20);
    public static final /* synthetic */ y S = new y(21);
    public static final /* synthetic */ y T = new y(22);
    public static final /* synthetic */ y U = new y(23);
    public static final /* synthetic */ y V = new y(24);
    public static final /* synthetic */ y W = new y(25);
    public static final /* synthetic */ y X = new y(26);
    public static final /* synthetic */ y Y = new y(27);
    public static final /* synthetic */ y Z = new y(28);

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final /* synthetic */ y f35842a0 = new y(29);

    public /* synthetic */ y(int i4) {
        this.f35848a = i4;
    }

    @Override // x9.w
    public final Object zza() {
        switch (this.f35848a) {
            case 0:
                List list = e0.f35449a;
                com.google.android.gms.internal.measurement.c3.f17090b.get();
                return Integer.valueOf((int) ((Long) com.google.android.gms.internal.measurement.e3.f17140a.f("measurement.store.max_stored_events_per_app", 100000L, 20).get()).longValue());
            case 1:
                List list2 = e0.f35449a;
                com.google.android.gms.internal.measurement.c3.f17090b.get();
                return (String) com.google.android.gms.internal.measurement.e3.f17140a.h("measurement.sgtm.google_signal.url", 16, "https://app-measurement.com/s/d").get();
            case 2:
                List list3 = e0.f35449a;
                com.google.android.gms.internal.measurement.c3.f17090b.get();
                return (String) com.google.android.gms.internal.measurement.e3.f17140a.h("measurement.sgtm.upload.backoff_http_codes", 45, "404,429,503,504").get();
            case 3:
                List list4 = e0.f35449a;
                com.google.android.gms.internal.measurement.c3.f17090b.get();
                return (Long) com.google.android.gms.internal.measurement.e3.f17140a.f("measurement.monitoring.sample_period_millis", 86400000L, 29).get();
            case 4:
                List list5 = e0.f35449a;
                com.google.android.gms.internal.measurement.c3.f17090b.get();
                return (Long) com.google.android.gms.internal.measurement.e3.f17140a.f("measurement.sgtm.batch.retry_interval", 1800000L, 41).get();
            case 5:
                List list6 = e0.f35449a;
                com.google.android.gms.internal.measurement.c3.f17090b.get();
                return Integer.valueOf((int) ((Long) com.google.android.gms.internal.measurement.e3.f17140a.f("measurement.sgtm.batch.retry_max_count", 10L, 42).get()).longValue());
            case 6:
                List list7 = e0.f35449a;
                com.google.android.gms.internal.measurement.c3.f17090b.get();
                return Integer.valueOf((int) ((Long) com.google.android.gms.internal.measurement.e3.f17140a.f("measurement.sgtm.upload.batches_retrieval_limit", 5L, 46).get()).longValue());
            case 7:
                List list8 = e0.f35449a;
                com.google.android.gms.internal.measurement.c3.f17090b.get();
                return (Long) com.google.android.gms.internal.measurement.e3.f17140a.f("measurement.sgtm.upload.min_delay_after_broadcast", 1000L, 49).get();
            case 8:
                List list9 = e0.f35449a;
                com.google.android.gms.internal.measurement.c3.f17090b.get();
                return (Long) com.google.android.gms.internal.measurement.e3.f17140a.f("measurement.sgtm.batch.long_queuing_threshold", 240000L, 40).get();
            case 9:
                List list10 = e0.f35449a;
                com.google.android.gms.internal.measurement.c3.f17090b.get();
                return (Long) com.google.android.gms.internal.measurement.e3.f17140a.f("measurement.upload.backoff_period", 43200000L, 63).get();
            case 10:
                List list11 = e0.f35449a;
                com.google.android.gms.internal.measurement.c3.f17090b.get();
                return (Long) com.google.android.gms.internal.measurement.e3.f17140a.f("measurement.upload.interval", 3600000L, 65).get();
            case 11:
                List list12 = e0.f35449a;
                com.google.android.gms.internal.measurement.c3.f17090b.get();
                return (Long) com.google.android.gms.internal.measurement.e3.f17140a.f("measurement.upload.debug_upload_interval", 1000L, 9).get();
            case 12:
                List list13 = e0.f35449a;
                com.google.android.gms.internal.measurement.c3.f17090b.get();
                return (Long) com.google.android.gms.internal.measurement.e3.f17140a.f("measurement.alarm_manager.minimum_interval", 60000L, 27).get();
            case 13:
                List list14 = e0.f35449a;
                com.google.android.gms.internal.measurement.c3.f17090b.get();
                return (Long) com.google.android.gms.internal.measurement.e3.f17140a.f("measurement.upload.refresh_blacklisted_config_interval", 604800000L, 34).get();
            case 14:
                List list15 = e0.f35449a;
                com.google.android.gms.internal.measurement.c3.f17090b.get();
                return (String) com.google.android.gms.internal.measurement.e3.f17140a.h("measurement.config.url_scheme", 8, HttpRequest.DEFAULT_SCHEME).get();
            case 15:
                List list16 = e0.f35449a;
                com.google.android.gms.internal.measurement.c3.f17090b.get();
                return Integer.valueOf((int) ((Long) com.google.android.gms.internal.measurement.e3.f17140a.f("measurement.upload.retry_count", 6L, 76).get()).longValue());
            case 16:
                List list17 = e0.f35449a;
                com.google.android.gms.internal.measurement.c3.f17090b.get();
                return (Long) com.google.android.gms.internal.measurement.e3.f17140a.f("measurement.upload.google_signal_max_queue_time", 605000L, 15).get();
            case 17:
                List list18 = e0.f35449a;
                com.google.android.gms.internal.measurement.c3.f17090b.get();
                return Integer.valueOf((int) ((Long) com.google.android.gms.internal.measurement.e3.f17140a.f("measurement.audience.filter_result_max_count", 200L, 22).get()).longValue());
            case 18:
                List list19 = e0.f35449a;
                com.google.android.gms.internal.measurement.c3.f17090b.get();
                return (Long) com.google.android.gms.internal.measurement.e3.f17140a.f("measurement.service_client.reconnect_millis", 1000L, 38).get();
            case 19:
                List list20 = e0.f35449a;
                o4.f17507b.get();
                return (String) q4.f17575a.h("measurement.test.string_flag", 5, "---").get();
            case 20:
                List list21 = e0.f35449a;
                o4.f17507b.get();
                return (Long) q4.f17575a.f("measurement.test.long_flag", -1L, 4).get();
            case 21:
                List list22 = e0.f35449a;
                o4.f17507b.get();
                return Integer.valueOf((int) ((Long) q4.f17575a.f("measurement.test.int_flag", -2L, 3).get()).longValue());
            case 22:
                List list23 = e0.f35449a;
                com.google.android.gms.internal.measurement.c3.f17090b.get();
                return Integer.valueOf((int) ((Long) com.google.android.gms.internal.measurement.e3.f17140a.f("measurement.experiment.max_ids", 50L, 21).get()).longValue());
            case 23:
                List list24 = e0.f35449a;
                com.google.android.gms.internal.measurement.c3.f17090b.get();
                return Integer.valueOf((int) ((Long) com.google.android.gms.internal.measurement.e3.f17140a.f("measurement.upload.max_event_parameter_value_length", 500L, 19).get()).longValue());
            case 24:
                List list25 = e0.f35449a;
                com.google.android.gms.internal.measurement.c3.f17090b.get();
                return (Long) com.google.android.gms.internal.measurement.e3.f17140a.f("measurement.sdk.attribution.cache.ttl", 604800000L, 61).get();
            case 25:
                List list26 = e0.f35449a;
                com.google.android.gms.internal.measurement.c3.f17090b.get();
                return Integer.valueOf((int) ((Long) com.google.android.gms.internal.measurement.e3.f17140a.f("measurement.upload.max_bundles", 100L, 67).get()).longValue());
            case 26:
                List list27 = e0.f35449a;
                com.google.android.gms.internal.measurement.c3.f17090b.get();
                return Integer.valueOf((int) ((Long) com.google.android.gms.internal.measurement.e3.f17140a.f("measurement.dma_consent.max_daily_dcu_realtime_events", 1L, 18).get()).longValue());
            case 27:
                List list28 = e0.f35449a;
                com.google.android.gms.internal.measurement.c3.f17090b.get();
                return (String) com.google.android.gms.internal.measurement.e3.f17140a.h("measurement.rb.attribution.uri_authority", 56, "google-analytics.com").get();
            case 28:
                List list29 = e0.f35449a;
                com.google.android.gms.internal.measurement.c3.f17090b.get();
                return (Long) com.google.android.gms.internal.measurement.e3.f17140a.f("measurement.session.engagement_interval", 3600000L, 12).get();
            default:
                List list30 = e0.f35449a;
                com.google.android.gms.internal.measurement.c3.f17090b.get();
                return (String) com.google.android.gms.internal.measurement.e3.f17140a.h("measurement.rb.attribution.user_properties", 80, "_npa,npa|_fot,fot").get();
        }
    }
}
