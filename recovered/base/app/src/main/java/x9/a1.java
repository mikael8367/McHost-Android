package x9;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Pair;
import android.util.SparseArray;
import com.google.android.gms.internal.ads.nr;
import com.google.android.gms.internal.ads.xs;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a1 extends q1 {
    public static final Pair V = new Pair("", 0L);
    public final com.google.android.gms.common.api.internal.z C;
    public String D;
    public boolean E;
    public long F;
    public final z0 G;
    public final y0 H;
    public final com.google.android.gms.common.api.internal.z I;
    public final af.y2 J;
    public final y0 K;
    public final z0 L;
    public final z0 M;
    public boolean N;
    public final y0 O;
    public final y0 P;
    public final z0 Q;
    public final com.google.android.gms.common.api.internal.z R;
    public final com.google.android.gms.common.api.internal.z S;
    public final z0 T;
    public final af.y2 U;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public SharedPreferences f35353c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public SharedPreferences f35354d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public nr f35355e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final z0 f35356f;

    public a1(j1 j1Var) {
        super(j1Var);
        this.G = new z0(this, "session_timeout", 1800000L);
        this.H = new y0(this, "start_new_session", true);
        this.L = new z0(this, "last_pause_time", 0L);
        this.M = new z0(this, "session_id", 0L);
        this.I = new com.google.android.gms.common.api.internal.z(this, "non_personalized_ads");
        this.J = new af.y2(this, "last_received_uri_timestamps_by_source");
        this.K = new y0(this, "allow_remote_dynamite", false);
        this.f35356f = new z0(this, "first_open_time", 0L);
        w8.z.e("app_install_time");
        this.C = new com.google.android.gms.common.api.internal.z(this, "app_instance_id");
        this.O = new y0(this, "app_backgrounded", false);
        this.P = new y0(this, "deep_link_retrieval_complete", false);
        this.Q = new z0(this, "deep_link_retrieval_attempts", 0L);
        this.R = new com.google.android.gms.common.api.internal.z(this, "firebase_feature_rollouts");
        this.S = new com.google.android.gms.common.api.internal.z(this, "deferred_attribution_cache");
        this.T = new z0(this, "deferred_attribution_cache_timestamp", 0L);
        this.U = new af.y2(this, "default_event_parameters");
    }

    public final SharedPreferences B() {
        x();
        z();
        w8.z.h(this.f35353c);
        return this.f35353c;
    }

    public final SharedPreferences D() {
        x();
        z();
        if (this.f35354d == null) {
            j1 j1Var = (j1) this.f20791a;
            String strValueOf = String.valueOf(j1Var.f35593a.getPackageName());
            t0 t0Var = j1Var.f35599f;
            j1.l(t0Var);
            xs xsVar = t0Var.J;
            String strConcat = strValueOf.concat("_preferences");
            xsVar.f(strConcat, "Default prefs file");
            this.f35354d = j1Var.f35593a.getSharedPreferences(strConcat, 0);
        }
        return this.f35354d;
    }

    public final SparseArray E() {
        Bundle bundleO = this.J.o();
        int[] intArray = bundleO.getIntArray("uriSources");
        long[] longArray = bundleO.getLongArray("uriTimestamps");
        if (intArray == null || longArray == null) {
            return new SparseArray();
        }
        if (intArray.length != longArray.length) {
            t0 t0Var = ((j1) this.f20791a).f35599f;
            j1.l(t0Var);
            t0Var.f35750f.e("Trigger URI source and timestamp array lengths do not match");
            return new SparseArray();
        }
        SparseArray sparseArray = new SparseArray();
        for (int i4 = 0; i4 < intArray.length; i4++) {
            sparseArray.put(intArray[i4], Long.valueOf(longArray[i4]));
        }
        return sparseArray;
    }

    public final v1 F() {
        x();
        return v1.c(B().getInt("consent_source", 100), B().getString("consent_settings", "G1"));
    }

    public final void G(boolean z2) {
        x();
        t0 t0Var = ((j1) this.f20791a).f35599f;
        j1.l(t0Var);
        t0Var.J.f(Boolean.valueOf(z2), "App measurement setting deferred collection");
        SharedPreferences.Editor editorEdit = B().edit();
        editorEdit.putBoolean("deferred_analytics_collection", z2);
        editorEdit.apply();
    }

    public final boolean H(long j) {
        return j - this.G.a() > this.L.a();
    }

    @Override // x9.q1
    public final boolean y() {
        return true;
    }
}
