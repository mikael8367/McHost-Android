package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;
import com.google.ads.mediation.AbstractAdViewAdapter;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class ek0 implements vi0 {
    @Override // com.google.android.gms.internal.ads.vi0
    public final ListenableFuture a(nq0 nq0Var, hq0 hq0Var) {
        JSONObject jSONObject = hq0Var.f8768v;
        String strOptString = jSONObject.optString(AbstractAdViewAdapter.AD_UNIT_ID_PARAMETER, "");
        rq0 rq0Var = (rq0) nq0Var.f10970a.f8039b;
        qq0 qq0Var = new qq0();
        qq0Var.f12138o.f12355b = rq0Var.f12501p.f12355b;
        v7.b3 b3Var = rq0Var.f12490d;
        qq0Var.f12125a = b3Var;
        qq0Var.f12126b = rq0Var.f12492f;
        qq0Var.f12147x = rq0Var.f12509x;
        String str = rq0Var.f12493g;
        qq0Var.f12127c = str;
        qq0Var.f12128d = rq0Var.f12487a;
        qq0Var.f12130f = rq0Var.f12494h;
        qq0Var.f12131g = rq0Var.f12495i;
        qq0Var.f12132h = rq0Var.j;
        qq0Var.f12133i = rq0Var.f12496k;
        s7.a aVar = rq0Var.f12498m;
        qq0Var.j = aVar;
        if (aVar != null) {
            qq0Var.f12129e = aVar.f32063a;
        }
        s7.d dVar = rq0Var.f12499n;
        qq0Var.f12134k = dVar;
        if (dVar != null) {
            qq0Var.f12129e = dVar.f32071a;
            qq0Var.f12135l = dVar.f32072b;
        }
        qq0Var.f12139p = rq0Var.f12502q;
        qq0Var.f12140q = rq0Var.f12503r;
        qq0Var.f12141r = rq0Var.f12489c;
        qq0Var.f12142s = rq0Var.f12504s;
        qq0Var.f12143t = rq0Var.f12505t;
        qq0Var.f12144u.set(rq0Var.f12506u.get());
        qq0Var.f12146w = rq0Var.f12508w;
        qq0Var.f12127c = strOptString;
        qq0Var.f12145v = true;
        Bundle bundle = b3Var.I;
        Bundle bundle2 = bundle == null ? new Bundle() : new Bundle(bundle);
        Bundle bundle3 = bundle2.getBundle("com.google.ads.mediation.admob.AdMobAdapter");
        Bundle bundle4 = bundle3 == null ? new Bundle() : new Bundle(bundle3);
        bundle4.putInt("gw", 1);
        String strOptString2 = jSONObject.optString("mad_hac", null);
        if (strOptString2 != null) {
            bundle4.putString("mad_hac", strOptString2);
        }
        String strOptString3 = jSONObject.optString("adJson", null);
        if (strOptString3 != null) {
            bundle4.putString("_ad", strOptString3);
        }
        bundle4.putBoolean("_noRefresh", true);
        JSONObject jSONObject2 = hq0Var.D;
        Iterator<String> itKeys = jSONObject2.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strOptString4 = jSONObject2.optString(next, null);
            if (next != null) {
                bundle4.putString(next, strOptString4);
            }
        }
        bundle2.putBundle("com.google.ads.mediation.admob.AdMobAdapter", bundle4);
        qq0Var.f12125a = new v7.b3(b3Var.f34024a, b3Var.f34025b, bundle4, b3Var.f34027d, b3Var.f34028e, b3Var.f34029f, b3Var.C, b3Var.D, b3Var.E, b3Var.F, b3Var.G, b3Var.H, bundle2, b3Var.J, b3Var.K, b3Var.L, b3Var.M, b3Var.N, b3Var.O, b3Var.P, b3Var.Q, b3Var.R, b3Var.S, b3Var.T, b3Var.U, b3Var.V, b3Var.W, b3Var.X);
        qq0Var.f12146w = hq0Var.K0;
        rq0 rq0VarA = qq0Var.a();
        Bundle bundle5 = new Bundle();
        jq0 jq0Var = (jq0) nq0Var.f10971b.f8822c;
        Bundle bundle6 = new Bundle();
        bundle6.putStringArrayList("nofill_urls", new ArrayList<>(jq0Var.f9466a));
        bundle6.putInt("refresh_interval", jq0Var.f9468c);
        bundle6.putString("gws_query_id", jq0Var.f9467b);
        bundle5.putBundle("parent_common_config", bundle6);
        Bundle bundle7 = new Bundle();
        bundle7.putString("initial_ad_unit_id", str);
        bundle7.putString("allocation_id", hq0Var.f8770w);
        bundle7.putString("ad_source_name", hq0Var.F);
        bundle7.putStringArrayList("click_urls", new ArrayList<>(hq0Var.f8733c));
        bundle7.putStringArrayList("imp_urls", new ArrayList<>(hq0Var.f8735d));
        bundle7.putStringArrayList("manual_tracking_urls", new ArrayList<>(hq0Var.f8756p));
        bundle7.putStringArrayList("fill_urls", new ArrayList<>(hq0Var.f8750m));
        bundle7.putStringArrayList("video_start_urls", new ArrayList<>(hq0Var.f8741g));
        bundle7.putStringArrayList("video_reward_urls", new ArrayList<>(hq0Var.f8742h));
        bundle7.putStringArrayList("video_complete_urls", new ArrayList<>(hq0Var.f8743i));
        bundle7.putString("transaction_id", hq0Var.j);
        bundle7.putString("valid_from_timestamp", hq0Var.f8746k);
        bundle7.putBoolean("is_closable_area_disabled", hq0Var.P);
        bundle7.putString("recursive_server_response_data", hq0Var.f8755o0);
        bundle7.putBoolean("is_analytics_logging_enabled", hq0Var.W);
        ew ewVar = hq0Var.f8748l;
        if (ewVar != null) {
            Bundle bundle8 = new Bundle();
            bundle8.putInt("rb_amount", ewVar.f7750b);
            bundle8.putString("rb_type", ewVar.f7749a);
            bundle7.putParcelableArray("rewards", new Bundle[]{bundle8});
        }
        bundle5.putBundle("parent_ad_config", bundle7);
        return c(rq0VarA, bundle5, hq0Var, nq0Var);
    }

    @Override // com.google.android.gms.internal.ads.vi0
    public final boolean b(nq0 nq0Var, hq0 hq0Var) {
        return !TextUtils.isEmpty(hq0Var.f8768v.optString(AbstractAdViewAdapter.AD_UNIT_ID_PARAMETER, ""));
    }

    public abstract bs0 c(rq0 rq0Var, Bundle bundle, hq0 hq0Var, nq0 nq0Var);
}
