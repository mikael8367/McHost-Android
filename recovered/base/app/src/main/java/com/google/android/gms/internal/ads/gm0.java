package com.google.android.gms.internal.ads;

import android.location.Location;
import android.os.Bundle;
import android.text.TextUtils;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class gm0 implements go0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final rq0 f8319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f8320b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f8321c;

    public gm0(rq0 rq0Var, long j, long j10) {
        this.f8319a = rq0Var;
        this.f8320b = j;
        this.f8321c = j10;
    }

    @Override // com.google.android.gms.internal.ads.go0
    public final void zza(Object obj) {
        Bundle bundle = (Bundle) obj;
        rq0 rq0Var = this.f8319a;
        v7.b3 b3Var = rq0Var.f12490d;
        int i4 = b3Var.S;
        Bundle bundle2 = b3Var.f34026c;
        bundle.putInt("http_timeout_millis", i4);
        bundle.putString("slotname", rq0Var.f12493g);
        int i10 = rq0Var.f12501p.f12355b;
        if (i10 == 0) {
            throw null;
        }
        int i11 = i10 - 1;
        if (i11 == 1) {
            bundle.putBoolean("is_new_rewarded", true);
        } else if (i11 == 2) {
            bundle.putBoolean("is_rewarded_interstitial", true);
        }
        long j = this.f8320b;
        bundle.putLong("start_signals_timestamp", j);
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.Af)).booleanValue()) {
            bundle.putLong("tsi", j - this.f8321c);
        }
        tt.A(bundle, "is_sdk_preload", true, bundle2.getBoolean("is_sdk_preload", false));
        tt.t(bundle, "prefetch_type", "zenith_v2", bundle2.getBoolean("zenith_v2", false));
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd", Locale.US);
        long j10 = b3Var.f34025b;
        tt.t(bundle, "cust_age", simpleDateFormat.format(new Date(j10)), j10 != -1);
        if (bundle2 != null) {
            bundle.putBundle(HandleInvocationsFromAdViewer.KEY_EXTRAS, bundle2);
        }
        int i12 = b3Var.f34027d;
        tt.v(bundle, "cust_gender", i12, i12 != -1);
        List list = b3Var.f34028e;
        if (list != null) {
            bundle.putStringArrayList("kw", new ArrayList<>(list));
        }
        int i13 = b3Var.C;
        tt.v(bundle, "tag_for_child_directed_treatment", i13, i13 != -1);
        if (b3Var.f34029f) {
            bundle.putBoolean("test_request", true);
        }
        bundle.putInt("ppt_p13n", b3Var.U);
        int i14 = b3Var.f34024a;
        tt.v(bundle, "d_imp_hdr", 1, i14 >= 2 && b3Var.D);
        String str = b3Var.E;
        tt.t(bundle, "ppid", str, i14 >= 2 && !TextUtils.isEmpty(str));
        Location location = b3Var.G;
        if (location != null) {
            float accuracy = location.getAccuracy() * 1000.0f;
            long time = location.getTime() * 1000;
            double latitude = location.getLatitude() * 1.0E7d;
            double longitude = 1.0E7d * location.getLongitude();
            Bundle bundle3 = new Bundle();
            bundle3.putFloat("radius", accuracy);
            bundle3.putLong("lat", (long) latitude);
            bundle3.putLong("long", (long) longitude);
            bundle3.putLong("time", time);
            bundle.putBundle("uule", bundle3);
        }
        tt.D("url", bundle, b3Var.H);
        List list2 = b3Var.R;
        if (list2 != null) {
            bundle.putStringArrayList("neighboring_content_urls", new ArrayList<>(list2));
        }
        Bundle bundle4 = b3Var.J;
        if (bundle4 != null) {
            bundle.putBundle("custom_targeting", bundle4);
        }
        List list3 = b3Var.K;
        if (list3 != null) {
            bundle.putStringArrayList("category_exclusions", new ArrayList<>(list3));
        }
        tt.D("request_agent", bundle, b3Var.L);
        tt.D("request_pkg", bundle, b3Var.M);
        tt.A(bundle, "is_designed_for_families", b3Var.N, i14 >= 7);
        if (i14 >= 8) {
            int i15 = b3Var.P;
            tt.v(bundle, "tag_for_under_age_of_consent", i15, i15 != -1);
            tt.D("max_ad_content_rating", bundle, b3Var.Q);
        }
        int i16 = b3Var.X;
        tt.v(bundle, "tfat", i16, i16 != -1);
        Bundle bundle5 = rq0Var.f12491e;
        bundle.putInt("plcs", bundle5.getInt("plcs"));
        bundle.putInt("plbs", bundle5.getInt("plbs"));
        tt.D("plid", bundle, bundle5.getString("plid"));
        tt.v(bundle, "s2s_rr", 1, rq0Var.f12507v && !(b3Var.O == null && b3Var.T == null));
    }
}
