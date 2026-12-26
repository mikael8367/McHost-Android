package x9;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.android.gms.internal.ads.nr;
import com.google.android.gms.internal.ads.w00;
import com.google.android.gms.internal.measurement.fa;
import com.google.android.gms.internal.measurement.n9;
import com.google.android.gms.internal.measurement.o9;
import com.google.android.gms.internal.measurement.r4;
import com.google.android.gms.internal.measurement.r9;
import com.google.android.gms.internal.measurement.t9;
import com.google.android.gms.internal.measurement.u9;
import com.google.android.gms.internal.measurement.v9;
import com.google.android.gms.internal.measurement.w9;
import com.google.android.gms.internal.measurement.x7;
import com.google.android.gms.internal.measurement.y7;
import com.unity3d.ads.core.domain.CommonGetHeaderBiddingToken;
import com.unity3d.ads.metadata.MediationMetaData;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m extends u3 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l f35625d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.gms.internal.ads.h3 f35626e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String[] f35624f = {"last_bundled_timestamp", "ALTER TABLE events ADD COLUMN last_bundled_timestamp INTEGER;", "last_bundled_day", "ALTER TABLE events ADD COLUMN last_bundled_day INTEGER;", "last_sampled_complex_event_id", "ALTER TABLE events ADD COLUMN last_sampled_complex_event_id INTEGER;", "last_sampling_rate", "ALTER TABLE events ADD COLUMN last_sampling_rate INTEGER;", "last_exempt_from_sampling", "ALTER TABLE events ADD COLUMN last_exempt_from_sampling INTEGER;", "current_session_count", "ALTER TABLE events ADD COLUMN current_session_count INTEGER;"};
    public static final String[] C = {"associated_row_id", "ALTER TABLE upload_queue ADD COLUMN associated_row_id INTEGER;", "last_upload_timestamp", "ALTER TABLE upload_queue ADD COLUMN last_upload_timestamp INTEGER;"};
    public static final String[] D = {"origin", "ALTER TABLE user_attributes ADD COLUMN origin TEXT;"};
    public static final String[] E = {"app_version", "ALTER TABLE apps ADD COLUMN app_version TEXT;", "app_store", "ALTER TABLE apps ADD COLUMN app_store TEXT;", "gmp_version", "ALTER TABLE apps ADD COLUMN gmp_version INTEGER;", "dev_cert_hash", "ALTER TABLE apps ADD COLUMN dev_cert_hash INTEGER;", "measurement_enabled", "ALTER TABLE apps ADD COLUMN measurement_enabled INTEGER;", "last_bundle_start_timestamp", "ALTER TABLE apps ADD COLUMN last_bundle_start_timestamp INTEGER;", "day", "ALTER TABLE apps ADD COLUMN day INTEGER;", "daily_public_events_count", "ALTER TABLE apps ADD COLUMN daily_public_events_count INTEGER;", "daily_events_count", "ALTER TABLE apps ADD COLUMN daily_events_count INTEGER;", "daily_conversions_count", "ALTER TABLE apps ADD COLUMN daily_conversions_count INTEGER;", "remote_config", "ALTER TABLE apps ADD COLUMN remote_config BLOB;", "config_fetched_time", "ALTER TABLE apps ADD COLUMN config_fetched_time INTEGER;", "failed_config_fetch_time", "ALTER TABLE apps ADD COLUMN failed_config_fetch_time INTEGER;", "app_version_int", "ALTER TABLE apps ADD COLUMN app_version_int INTEGER;", "firebase_instance_id", "ALTER TABLE apps ADD COLUMN firebase_instance_id TEXT;", "daily_error_events_count", "ALTER TABLE apps ADD COLUMN daily_error_events_count INTEGER;", "daily_realtime_events_count", "ALTER TABLE apps ADD COLUMN daily_realtime_events_count INTEGER;", "health_monitor_sample", "ALTER TABLE apps ADD COLUMN health_monitor_sample TEXT;", "android_id", "ALTER TABLE apps ADD COLUMN android_id INTEGER;", "adid_reporting_enabled", "ALTER TABLE apps ADD COLUMN adid_reporting_enabled INTEGER;", "ssaid_reporting_enabled", "ALTER TABLE apps ADD COLUMN ssaid_reporting_enabled INTEGER;", "admob_app_id", "ALTER TABLE apps ADD COLUMN admob_app_id TEXT;", "linked_admob_app_id", "ALTER TABLE apps ADD COLUMN linked_admob_app_id TEXT;", "dynamite_version", "ALTER TABLE apps ADD COLUMN dynamite_version INTEGER;", "safelisted_events", "ALTER TABLE apps ADD COLUMN safelisted_events TEXT;", "ga_app_id", "ALTER TABLE apps ADD COLUMN ga_app_id TEXT;", "config_last_modified_time", "ALTER TABLE apps ADD COLUMN config_last_modified_time TEXT;", "e_tag", "ALTER TABLE apps ADD COLUMN e_tag TEXT;", "session_stitching_token", "ALTER TABLE apps ADD COLUMN session_stitching_token TEXT;", "sgtm_upload_enabled", "ALTER TABLE apps ADD COLUMN sgtm_upload_enabled INTEGER;", "target_os_version", "ALTER TABLE apps ADD COLUMN target_os_version INTEGER;", "session_stitching_token_hash", "ALTER TABLE apps ADD COLUMN session_stitching_token_hash INTEGER;", "ad_services_version", "ALTER TABLE apps ADD COLUMN ad_services_version INTEGER;", "unmatched_first_open_without_ad_id", "ALTER TABLE apps ADD COLUMN unmatched_first_open_without_ad_id INTEGER;", "npa_metadata_value", "ALTER TABLE apps ADD COLUMN npa_metadata_value INTEGER;", "attribution_eligibility_status", "ALTER TABLE apps ADD COLUMN attribution_eligibility_status INTEGER;", "sgtm_preview_key", "ALTER TABLE apps ADD COLUMN sgtm_preview_key TEXT;", "dma_consent_state", "ALTER TABLE apps ADD COLUMN dma_consent_state INTEGER;", "daily_realtime_dcu_count", "ALTER TABLE apps ADD COLUMN daily_realtime_dcu_count INTEGER;", "bundle_delivery_index", "ALTER TABLE apps ADD COLUMN bundle_delivery_index INTEGER;", "serialized_npa_metadata", "ALTER TABLE apps ADD COLUMN serialized_npa_metadata TEXT;", "unmatched_pfo", "ALTER TABLE apps ADD COLUMN unmatched_pfo INTEGER;", "unmatched_uwa", "ALTER TABLE apps ADD COLUMN unmatched_uwa INTEGER;", "ad_campaign_info", "ALTER TABLE apps ADD COLUMN ad_campaign_info BLOB;", "daily_registered_triggers_count", "ALTER TABLE apps ADD COLUMN daily_registered_triggers_count INTEGER;", "client_upload_eligibility", "ALTER TABLE apps ADD COLUMN client_upload_eligibility INTEGER;", "gmp_version_for_remote_config", "ALTER TABLE apps ADD COLUMN gmp_version_for_remote_config INTEGER;", "last_diagnostics_signal_upload_timestamp", "ALTER TABLE apps ADD COLUMN last_diagnostics_signal_upload_timestamp INTEGER;"};
    public static final String[] F = {"realtime", "ALTER TABLE raw_events ADD COLUMN realtime INTEGER;", "elapsed_time", "ALTER TABLE raw_events ADD COLUMN elapsed_time INTEGER;"};
    public static final String[] G = {"has_realtime", "ALTER TABLE queue ADD COLUMN has_realtime INTEGER;", "retry_count", "ALTER TABLE queue ADD COLUMN retry_count INTEGER;"};
    public static final String[] H = {"session_scoped", "ALTER TABLE event_filters ADD COLUMN session_scoped BOOLEAN;"};
    public static final String[] I = {"session_scoped", "ALTER TABLE property_filters ADD COLUMN session_scoped BOOLEAN;"};
    public static final String[] J = {"previous_install_count", "ALTER TABLE app2 ADD COLUMN previous_install_count INTEGER;"};
    public static final String[] K = {"consent_source", "ALTER TABLE consent_settings ADD COLUMN consent_source INTEGER;", "dma_consent_settings", "ALTER TABLE consent_settings ADD COLUMN dma_consent_settings TEXT;", "storage_consent_at_bundling", "ALTER TABLE consent_settings ADD COLUMN storage_consent_at_bundling TEXT;"};
    public static final String[] L = {"idempotent", "CREATE INDEX IF NOT EXISTS trigger_uris_index ON trigger_uris (app_id);"};

    public m(z3 z3Var) {
        super(z3Var);
        this.f35626e = new com.google.android.gms.internal.ads.h3(((j1) this.f20791a).G);
        ((j1) this.f20791a).getClass();
        this.f35625d = new l(this, ((j1) this.f20791a).f35593a);
    }

    public static final String e0(List list) {
        return list.isEmpty() ? "" : s.f0.o(" AND (upload_type IN (", TextUtils.join(", ", list), "))");
    }

    public static final void m0(ContentValues contentValues, Object obj) {
        w8.z.e("value");
        w8.z.h(obj);
        if (obj instanceof String) {
            contentValues.put("value", (String) obj);
        } else if (obj instanceof Long) {
            contentValues.put("value", (Long) obj);
        } else {
            if (!(obj instanceof Double)) {
                throw new IllegalArgumentException("Invalid value type");
            }
            contentValues.put("value", (Double) obj);
        }
    }

    @Override // x9.u3
    public final void A() {
        j1 j1Var = (j1) this.f20791a;
        if (j1Var.f35597d.K(null, e0.f35463e1)) {
            h1 h1Var = j1Var.C;
            j1.l(h1Var);
            h1Var.H(new androidx.lifecycle.a0(this, 26));
        }
    }

    public final void A0(String str, String str2) {
        w8.z.e(str);
        w8.z.e(str2);
        x();
        y();
        try {
            q0().delete("conditional_properties", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e10) {
            j1 j1Var = (j1) this.f20791a;
            t0 t0Var = j1Var.f35599f;
            j1.l(t0Var);
            t0Var.f35750f.h("Error deleting conditional property", t0.G(str), j1Var.F.c(str2), e10);
        }
    }

    public final long B(String str, u9 u9Var, String str2, Map map, q2 q2Var, Long l10) {
        int iDelete;
        j1 j1Var = (j1) this.f20791a;
        x();
        y();
        w8.z.h(u9Var);
        w8.z.e(str);
        x();
        y();
        if (k0()) {
            z3 z3Var = this.f35702b;
            long jA = z3Var.E.f35515f.a();
            b9.a aVar = j1Var.G;
            t0 t0Var = j1Var.f35599f;
            aVar.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (Math.abs(jElapsedRealtime - jA) > ((Long) e0.M.a(null)).longValue()) {
                z3Var.E.f35515f.b(jElapsedRealtime);
                x();
                y();
                if (k0() && (iDelete = q0().delete("upload_queue", d0(), new String[0])) > 0) {
                    j1.l(t0Var);
                    t0Var.J.f(Integer.valueOf(iDelete), "Deleted stale MeasurementBatch rows from upload_queue. rowsDeleted");
                }
                w8.z.e(str);
                x();
                y();
                try {
                    int iH = j1Var.f35597d.H(str, e0.A);
                    if (iH > 0) {
                        q0().delete("upload_queue", "rowid in (SELECT rowid FROM upload_queue WHERE app_id=? ORDER BY rowid DESC LIMIT -1 OFFSET ?)", new String[]{str, String.valueOf(iH)});
                    }
                } catch (SQLiteException e10) {
                    j1.l(t0Var);
                    t0Var.f35750f.g("Error deleting over the limit queued batches. appId", t0.G(str), e10);
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            String str3 = (String) entry.getKey();
            String str4 = (String) entry.getValue();
            StringBuilder sb2 = new StringBuilder(s.f0.h(1, str3) + String.valueOf(str4).length());
            sb2.append(str3);
            sb2.append("=");
            sb2.append(str4);
            arrayList.add(sb2.toString());
        }
        byte[] bArrA = u9Var.a();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("measurement_batch", bArrA);
        contentValues.put("upload_uri", str2);
        contentValues.put("upload_headers", TextUtils.join("\r\n", arrayList));
        contentValues.put("upload_type", Integer.valueOf(q2Var.f35701a));
        b9.a aVar2 = j1Var.G;
        t0 t0Var2 = j1Var.f35599f;
        aVar2.getClass();
        contentValues.put("creation_timestamp", Long.valueOf(System.currentTimeMillis()));
        contentValues.put("retry_count", (Integer) 0);
        if (l10 != null) {
            contentValues.put("associated_row_id", l10);
        }
        try {
            long jInsert = q0().insert("upload_queue", null, contentValues);
            if (jInsert != -1) {
                return jInsert;
            }
            j1.l(t0Var2);
            t0Var2.f35750f.f(str, "Failed to insert MeasurementBatch (got -1) to upload_queue. appId");
            return -1L;
        } catch (SQLiteException e11) {
            j1.l(t0Var2);
            t0Var2.f35750f.g("Error storing MeasurementBatch to upload_queue. appId", str, e11);
            return -1L;
        }
    }

    public final List B0(String str, String str2, String str3) {
        w8.z.e(str);
        x();
        y();
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(str);
        StringBuilder sb2 = new StringBuilder("app_id=?");
        if (!TextUtils.isEmpty(str2)) {
            arrayList.add(str2);
            sb2.append(" and origin=?");
        }
        if (!TextUtils.isEmpty(str3)) {
            arrayList.add(String.valueOf(str3).concat("*"));
            sb2.append(" and name glob ?");
        }
        return C0(sb2.toString(), (String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.List] */
    public final List C0(String str, String[] strArr) {
        j1 j1Var = (j1) this.f20791a;
        x();
        y();
        ?? arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseQ0 = q0();
                String[] strArr2 = {"app_id", "origin", MediationMetaData.KEY_NAME, "value", "active", "trigger_event_name", "trigger_timeout", "timed_out_event", "creation_timestamp", "triggered_event", "triggered_timestamp", "time_to_live", "expired_event"};
                j1Var.getClass();
                cursorQuery = sQLiteDatabaseQ0.query("conditional_properties", strArr2, str, strArr, null, null, "rowid", "1001");
                if (cursorQuery.moveToFirst()) {
                    do {
                        if (arrayList.size() >= 1000) {
                            t0 t0Var = j1Var.f35599f;
                            j1.l(t0Var);
                            t0Var.f35750f.f(1000, "Read more than the max allowed conditional properties, ignoring extra");
                            break;
                        }
                        String string = cursorQuery.getString(0);
                        String string2 = cursorQuery.getString(1);
                        String string3 = cursorQuery.getString(2);
                        Object objM = M(cursorQuery, 3);
                        boolean z2 = cursorQuery.getInt(4) != 0;
                        String string4 = cursorQuery.getString(5);
                        long j = cursorQuery.getLong(6);
                        b4 b4Var = this.f35702b.C;
                        z3.T(b4Var);
                        byte[] blob = cursorQuery.getBlob(7);
                        Parcelable.Creator<u> creator = u.CREATOR;
                        u uVar = (u) b4Var.c0(blob, creator);
                        long j10 = cursorQuery.getLong(8);
                        z3.T(b4Var);
                        u uVar2 = (u) b4Var.c0(cursorQuery.getBlob(9), creator);
                        long j11 = cursorQuery.getLong(10);
                        long j12 = cursorQuery.getLong(11);
                        z3.T(b4Var);
                        arrayList.add(new e(string, string2, new c4(j11, objM, string3, string2), j10, z2, string4, uVar, j, uVar2, j12, (u) b4Var.c0(cursorQuery.getBlob(12), creator)));
                    } while (cursorQuery.moveToNext());
                }
            } catch (SQLiteException e10) {
                t0 t0Var2 = j1Var.f35599f;
                j1.l(t0Var2);
                t0Var2.f35750f.f(e10, "Error querying conditional user property value");
                arrayList = Collections.EMPTY_LIST;
            }
            return arrayList;
        } finally {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00de  */
    public final List D(String str, s3 s3Var, int i4) {
        List list;
        w8.z.e(str);
        x();
        y();
        Cursor cursorQuery = null;
        try {
            SQLiteDatabase sQLiteDatabaseQ0 = q0();
            String[] strArr = {"rowId", "app_id", "measurement_batch", "upload_uri", "upload_headers", "upload_type", "retry_count", "creation_timestamp", "associated_row_id", "last_upload_timestamp"};
            String strE0 = e0(s3Var.f35745a);
            String strD0 = d0();
            StringBuilder sb2 = new StringBuilder(strE0.length() + 17 + strD0.length());
            sb2.append("app_id=?");
            sb2.append(strE0);
            sb2.append(" AND NOT ");
            sb2.append(strD0);
            cursorQuery = sQLiteDatabaseQ0.query("upload_queue", strArr, sb2.toString(), new String[]{str}, null, null, "creation_timestamp ASC", i4 > 0 ? String.valueOf(i4) : null);
            ArrayList arrayList = new ArrayList();
            while (cursorQuery.moveToNext()) {
                a4 a4VarC0 = c0(str, cursorQuery.getLong(0), cursorQuery.getBlob(2), cursorQuery.getString(3), cursorQuery.getString(4), cursorQuery.getInt(5), cursorQuery.getInt(6), cursorQuery.getLong(7), cursorQuery.getLong(8), cursorQuery.getLong(9));
                if (a4VarC0 != null) {
                    arrayList.add(a4VarC0);
                }
            }
            list = arrayList;
        } catch (SQLiteException e10) {
            try {
                t0 t0Var = ((j1) this.f20791a).f35599f;
                j1.l(t0Var);
                t0Var.f35750f.g("Error to querying MeasurementBatch from upload_queue. appId", str, e10);
                list = Collections.EMPTY_LIST;
            } catch (Throwable th2) {
                th = th2;
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return list;
    }

    /* JADX WARN: Code duplicated, block: B:131:0x0408  */
    public final x0 D0(String str) {
        Cursor cursorQuery;
        Boolean boolValueOf;
        String string;
        j1 j1Var = (j1) this.f20791a;
        w8.z.e(str);
        x();
        y();
        Cursor cursor = null;
        try {
            cursorQuery = q0().query("apps", new String[]{"app_instance_id", "gmp_app_id", "resettable_device_id_hash", "last_bundle_index", "last_bundle_start_timestamp", "last_bundle_end_timestamp", "app_version", "app_store", "gmp_version", "dev_cert_hash", "measurement_enabled", "day", "daily_public_events_count", "daily_events_count", "daily_conversions_count", "config_fetched_time", "failed_config_fetch_time", "app_version_int", "firebase_instance_id", "daily_error_events_count", "daily_realtime_events_count", "health_monitor_sample", "android_id", "adid_reporting_enabled", "admob_app_id", "dynamite_version", "safelisted_events", "ga_app_id", "session_stitching_token", "sgtm_upload_enabled", "target_os_version", "session_stitching_token_hash", "ad_services_version", "unmatched_first_open_without_ad_id", "npa_metadata_value", "attribution_eligibility_status", "sgtm_preview_key", "dma_consent_state", "daily_realtime_dcu_count", "bundle_delivery_index", "serialized_npa_metadata", "unmatched_pfo", "unmatched_uwa", "ad_campaign_info", "client_upload_eligibility", "last_diagnostics_signal_upload_timestamp"}, "app_id=?", new String[]{str}, null, null, null);
            try {
                try {
                    if (cursorQuery.moveToFirst()) {
                        z3 z3Var = this.f35702b;
                        x0 x0Var = new x0(z3Var.H, str);
                        j1 j1Var2 = x0Var.f35812a;
                        v1 v1VarA = z3Var.a(str);
                        u1 u1Var = u1.ANALYTICS_STORAGE;
                        if (v1VarA.i(u1Var)) {
                            x0Var.G(cursorQuery.getString(0));
                        }
                        boolean z2 = true;
                        x0Var.I(cursorQuery.getString(1));
                        if (z3Var.a(str).i(u1.AD_STORAGE)) {
                            x0Var.J(cursorQuery.getString(2));
                        }
                        x0Var.e(cursorQuery.getLong(3));
                        x0Var.M(cursorQuery.getLong(4));
                        x0Var.N(cursorQuery.getLong(5));
                        x0Var.P(cursorQuery.getString(6));
                        x0Var.S(cursorQuery.getString(7));
                        x0Var.T(cursorQuery.getLong(8));
                        x0Var.a(cursorQuery.getLong(9));
                        x0Var.d(cursorQuery.isNull(10) || cursorQuery.getInt(10) != 0);
                        x0Var.i(cursorQuery.getLong(11));
                        x0Var.j(cursorQuery.getLong(12));
                        x0Var.k(cursorQuery.getLong(13));
                        x0Var.l(cursorQuery.getLong(14));
                        x0Var.f(cursorQuery.getLong(15));
                        x0Var.g(cursorQuery.getLong(16));
                        x0Var.R(cursorQuery.isNull(17) ? -2147483648L : cursorQuery.getInt(17));
                        x0Var.L(cursorQuery.getString(18));
                        x0Var.n(cursorQuery.getLong(19));
                        x0Var.m(cursorQuery.getLong(20));
                        x0Var.w(cursorQuery.getString(21));
                        boolean z8 = cursorQuery.isNull(23) || cursorQuery.getInt(23) != 0;
                        h1 h1Var = j1Var2.C;
                        j1.l(h1Var);
                        h1Var.x();
                        x0Var.R |= x0Var.f35826p != z8;
                        x0Var.f35826p = z8;
                        x0Var.c(cursorQuery.isNull(25) ? 0L : cursorQuery.getLong(25));
                        if (!cursorQuery.isNull(26)) {
                            x0Var.y(Arrays.asList(cursorQuery.getString(26).split(",", -1)));
                        }
                        if (z3Var.a(str).i(u1Var)) {
                            String string2 = cursorQuery.getString(28);
                            h1 h1Var2 = j1Var2.C;
                            j1.l(h1Var2);
                            h1Var2.x();
                            x0Var.R |= !Objects.equals(x0Var.f35830t, string2);
                            x0Var.f35830t = string2;
                        }
                        boolean z10 = (cursorQuery.isNull(29) || cursorQuery.getInt(29) == 0) ? false : true;
                        h1 h1Var3 = j1Var2.C;
                        j1.l(h1Var3);
                        h1Var3.x();
                        x0Var.R |= x0Var.f35831u != z10;
                        x0Var.f35831u = z10;
                        x0Var.r(cursorQuery.getLong(39));
                        String string3 = cursorQuery.getString(36);
                        h1 h1Var4 = j1Var2.C;
                        j1.l(h1Var4);
                        h1Var4.x();
                        x0Var.R |= x0Var.C != string3;
                        x0Var.C = string3;
                        x0Var.A(cursorQuery.getLong(30));
                        x0Var.B(cursorQuery.getLong(31));
                        r4.a();
                        if (j1Var.f35597d.K(str, e0.O0)) {
                            int i4 = cursorQuery.getInt(32);
                            h1 h1Var5 = j1Var2.C;
                            j1.l(h1Var5);
                            h1Var5.x();
                            x0Var.R |= x0Var.f35834x != i4;
                            x0Var.f35834x = i4;
                            x0Var.C(cursorQuery.getLong(35));
                        }
                        boolean z11 = (cursorQuery.isNull(33) || cursorQuery.getInt(33) == 0) ? false : true;
                        h1 h1Var6 = j1Var2.C;
                        j1.l(h1Var6);
                        h1Var6.x();
                        x0Var.R |= x0Var.f35835y != z11;
                        x0Var.f35835y = z11;
                        if (cursorQuery.isNull(34)) {
                            boolValueOf = null;
                        } else {
                            boolValueOf = Boolean.valueOf(cursorQuery.getInt(34) != 0);
                        }
                        h1 h1Var7 = j1Var2.C;
                        j1.l(h1Var7);
                        h1Var7.x();
                        x0Var.R |= !Objects.equals(x0Var.f35827q, boolValueOf);
                        x0Var.f35827q = boolValueOf;
                        x0Var.p(cursorQuery.getInt(37));
                        x0Var.q(cursorQuery.getInt(38));
                        if (cursorQuery.isNull(40)) {
                            string = "";
                        } else {
                            string = cursorQuery.getString(40);
                            w8.z.h(string);
                        }
                        h1 h1Var8 = j1Var2.C;
                        j1.l(h1Var8);
                        h1Var8.x();
                        x0Var.R |= x0Var.G != string;
                        x0Var.G = string;
                        if (!cursorQuery.isNull(41)) {
                            Long lValueOf = Long.valueOf(cursorQuery.getLong(41));
                            h1 h1Var9 = j1Var2.C;
                            j1.l(h1Var9);
                            h1Var9.x();
                            x0Var.R |= !Objects.equals(x0Var.f35836z, lValueOf);
                            x0Var.f35836z = lValueOf;
                        }
                        if (!cursorQuery.isNull(42)) {
                            Long lValueOf2 = Long.valueOf(cursorQuery.getLong(42));
                            h1 h1Var10 = j1Var2.C;
                            j1.l(h1Var10);
                            h1Var10.x();
                            x0Var.R |= !Objects.equals(x0Var.A, lValueOf2);
                            x0Var.A = lValueOf2;
                        }
                        byte[] blob = cursorQuery.getBlob(43);
                        h1 h1Var11 = j1Var2.C;
                        j1.l(h1Var11);
                        h1Var11.x();
                        x0Var.R |= x0Var.H != blob;
                        x0Var.H = blob;
                        if (!cursorQuery.isNull(44)) {
                            int i10 = cursorQuery.getInt(44);
                            h1 h1Var12 = j1Var2.C;
                            j1.l(h1Var12);
                            h1Var12.x();
                            boolean z12 = x0Var.R;
                            if (x0Var.I == i10) {
                                z2 = false;
                            }
                            x0Var.R = z2 | z12;
                            x0Var.I = i10;
                        }
                        if (j1Var.f35597d.K(str, e0.f35475j1) && !cursorQuery.isNull(45)) {
                            x0Var.u(cursorQuery.getLong(45));
                        }
                        h1 h1Var13 = j1Var2.C;
                        j1.l(h1Var13);
                        h1Var13.x();
                        x0Var.R = false;
                        if (cursorQuery.moveToNext()) {
                            t0 t0Var = j1Var.f35599f;
                            j1.l(t0Var);
                            t0Var.f35750f.f(t0.G(str), "Got multiple records for app, expected one. appId");
                        }
                        cursorQuery.close();
                        return x0Var;
                    }
                } catch (SQLiteException e10) {
                    e = e10;
                    t0 t0Var2 = j1Var.f35599f;
                    j1.l(t0Var2);
                    t0Var2.f35750f.g("Error querying app. appId", t0.G(str), e);
                }
            } catch (Throwable th2) {
                th = th2;
                cursor = cursorQuery;
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
        } catch (SQLiteException e11) {
            e = e11;
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return null;
    }

    public final boolean E(String str) {
        q2[] q2VarArr = {q2.GOOGLE_SIGNAL};
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(Integer.valueOf(q2VarArr[0].f35701a));
        String strE0 = e0(arrayList);
        String strD0 = d0();
        return V(s.f0.q(new StringBuilder((strE0.length() + 61) + strD0.length()), "SELECT COUNT(1) > 0 FROM upload_queue WHERE app_id=?", strE0, " AND NOT ", strD0), new String[]{str}) != 0;
    }

    public final void E0(x0 x0Var, boolean z2) {
        j1 j1Var = (j1) this.f20791a;
        j1 j1Var2 = x0Var.f35812a;
        x();
        y();
        String strE = x0Var.E();
        w8.z.h(strE);
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", strE);
        u1 u1Var = u1.ANALYTICS_STORAGE;
        z3 z3Var = this.f35702b;
        if (z2) {
            contentValues.put("app_instance_id", (String) null);
        } else if (z3Var.a(strE).i(u1Var)) {
            contentValues.put("app_instance_id", x0Var.F());
        }
        contentValues.put("gmp_app_id", x0Var.H());
        if (z3Var.a(strE).i(u1.AD_STORAGE)) {
            h1 h1Var = j1Var2.C;
            j1.l(h1Var);
            h1Var.x();
            contentValues.put("resettable_device_id_hash", x0Var.f35816e);
        }
        h1 h1Var2 = j1Var2.C;
        j1.l(h1Var2);
        h1Var2.x();
        contentValues.put("last_bundle_index", Long.valueOf(x0Var.f35818g));
        h1 h1Var3 = j1Var2.C;
        j1.l(h1Var3);
        h1Var3.x();
        contentValues.put("last_bundle_start_timestamp", Long.valueOf(x0Var.f35819h));
        h1 h1Var4 = j1Var2.C;
        j1.l(h1Var4);
        h1Var4.x();
        contentValues.put("last_bundle_end_timestamp", Long.valueOf(x0Var.f35820i));
        contentValues.put("app_version", x0Var.O());
        h1 h1Var5 = j1Var2.C;
        j1.l(h1Var5);
        h1Var5.x();
        contentValues.put("app_store", x0Var.f35822l);
        h1 h1Var6 = j1Var2.C;
        j1.l(h1Var6);
        h1Var6.x();
        contentValues.put("gmp_version", Long.valueOf(x0Var.f35823m));
        h1 h1Var7 = j1Var2.C;
        j1.l(h1Var7);
        h1Var7.x();
        contentValues.put("dev_cert_hash", Long.valueOf(x0Var.f35824n));
        h1 h1Var8 = j1Var2.C;
        j1.l(h1Var8);
        h1Var8.x();
        contentValues.put("measurement_enabled", Boolean.valueOf(x0Var.f35825o));
        h1 h1Var9 = j1Var2.C;
        h1 h1Var10 = j1Var2.C;
        j1.l(h1Var9);
        h1Var9.x();
        contentValues.put("day", Long.valueOf(x0Var.K));
        j1.l(h1Var10);
        h1Var10.x();
        contentValues.put("daily_public_events_count", Long.valueOf(x0Var.L));
        j1.l(h1Var10);
        h1Var10.x();
        contentValues.put("daily_events_count", Long.valueOf(x0Var.M));
        j1.l(h1Var10);
        h1Var10.x();
        contentValues.put("daily_conversions_count", Long.valueOf(x0Var.N));
        h1 h1Var11 = j1Var2.C;
        j1.l(h1Var11);
        h1Var11.x();
        contentValues.put("config_fetched_time", Long.valueOf(x0Var.S));
        h1 h1Var12 = j1Var2.C;
        j1.l(h1Var12);
        h1Var12.x();
        contentValues.put("failed_config_fetch_time", Long.valueOf(x0Var.T));
        contentValues.put("app_version_int", Long.valueOf(x0Var.Q()));
        contentValues.put("firebase_instance_id", x0Var.K());
        j1.l(h1Var10);
        h1Var10.x();
        contentValues.put("daily_error_events_count", Long.valueOf(x0Var.O));
        j1.l(h1Var10);
        h1Var10.x();
        contentValues.put("daily_realtime_events_count", Long.valueOf(x0Var.P));
        j1.l(h1Var10);
        h1Var10.x();
        contentValues.put("health_monitor_sample", x0Var.Q);
        contentValues.put("android_id", (Long) 0L);
        h1 h1Var13 = j1Var2.C;
        j1.l(h1Var13);
        h1Var13.x();
        contentValues.put("adid_reporting_enabled", Boolean.valueOf(x0Var.f35826p));
        contentValues.put("dynamite_version", Long.valueOf(x0Var.b()));
        if (z3Var.a(strE).i(u1Var)) {
            h1 h1Var14 = j1Var2.C;
            j1.l(h1Var14);
            h1Var14.x();
            contentValues.put("session_stitching_token", x0Var.f35830t);
        }
        contentValues.put("sgtm_upload_enabled", Boolean.valueOf(x0Var.z()));
        h1 h1Var15 = j1Var2.C;
        j1.l(h1Var15);
        h1Var15.x();
        contentValues.put("target_os_version", Long.valueOf(x0Var.f35832v));
        h1 h1Var16 = j1Var2.C;
        j1.l(h1Var16);
        h1Var16.x();
        contentValues.put("session_stitching_token_hash", Long.valueOf(x0Var.f35833w));
        r4.a();
        g gVar = j1Var.f35597d;
        t0 t0Var = j1Var.f35599f;
        if (gVar.K(strE, e0.O0)) {
            h1 h1Var17 = j1Var2.C;
            j1.l(h1Var17);
            h1Var17.x();
            contentValues.put("ad_services_version", Integer.valueOf(x0Var.f35834x));
            h1 h1Var18 = j1Var2.C;
            j1.l(h1Var18);
            h1Var18.x();
            contentValues.put("attribution_eligibility_status", Long.valueOf(x0Var.B));
        }
        h1 h1Var19 = j1Var2.C;
        j1.l(h1Var19);
        h1Var19.x();
        contentValues.put("unmatched_first_open_without_ad_id", Boolean.valueOf(x0Var.f35835y));
        contentValues.put("npa_metadata_value", x0Var.x());
        h1 h1Var20 = j1Var2.C;
        j1.l(h1Var20);
        h1Var20.x();
        contentValues.put("bundle_delivery_index", Long.valueOf(x0Var.F));
        contentValues.put("sgtm_preview_key", x0Var.D());
        j1.l(h1Var10);
        h1Var10.x();
        contentValues.put("dma_consent_state", Integer.valueOf(x0Var.D));
        j1.l(h1Var10);
        h1Var10.x();
        contentValues.put("daily_realtime_dcu_count", Integer.valueOf(x0Var.E));
        contentValues.put("serialized_npa_metadata", x0Var.s());
        contentValues.put("client_upload_eligibility", Integer.valueOf(x0Var.t()));
        h1 h1Var21 = j1Var2.C;
        j1.l(h1Var21);
        h1Var21.x();
        ArrayList arrayList = x0Var.f35829s;
        if (arrayList != null) {
            if (arrayList.isEmpty()) {
                j1.l(t0Var);
                t0Var.E.f(strE, "Safelisted events should not be an empty list. appId");
            } else {
                contentValues.put("safelisted_events", TextUtils.join(",", arrayList));
            }
        }
        if (gVar.K(null, e0.K0) && !contentValues.containsKey("safelisted_events")) {
            contentValues.put("safelisted_events", (String) null);
        }
        h1 h1Var22 = j1Var2.C;
        j1.l(h1Var22);
        h1Var22.x();
        contentValues.put("unmatched_pfo", x0Var.f35836z);
        h1 h1Var23 = j1Var2.C;
        j1.l(h1Var23);
        h1Var23.x();
        contentValues.put("unmatched_uwa", x0Var.A);
        h1 h1Var24 = j1Var2.C;
        j1.l(h1Var24);
        h1Var24.x();
        contentValues.put("ad_campaign_info", x0Var.H);
        if (gVar.K(strE, e0.f35475j1)) {
            h1 h1Var25 = j1Var2.C;
            j1.l(h1Var25);
            h1Var25.x();
            contentValues.put("last_diagnostics_signal_upload_timestamp", Long.valueOf(x0Var.J));
        }
        try {
            SQLiteDatabase sQLiteDatabaseQ0 = q0();
            if (sQLiteDatabaseQ0.update("apps", contentValues, "app_id = ?", new String[]{strE}) == 0 && sQLiteDatabaseQ0.insertWithOnConflict("apps", null, contentValues, 5) == -1) {
                j1.l(t0Var);
                t0Var.f35750f.f(t0.G(strE), "Failed to insert/update app (got -1). appId");
            }
        } catch (SQLiteException e10) {
            j1.l(t0Var);
            t0Var.f35750f.g("Error storing app. appId", t0.G(strE), e10);
        }
    }

    public final void F(Long l10) {
        j1 j1Var = (j1) this.f20791a;
        x();
        y();
        try {
            if (q0().delete("upload_queue", "rowid=?", new String[]{l10.toString()}) != 1) {
                t0 t0Var = j1Var.f35599f;
                j1.l(t0Var);
                t0Var.E.e("Deleted fewer rows from upload_queue than expected");
            }
        } catch (SQLiteException e10) {
            t0 t0Var2 = j1Var.f35599f;
            j1.l(t0Var2);
            t0Var2.f35750f.f(e10, "Failed to delete a MeasurementBatch in a upload_queue table");
            throw e10;
        }
    }

    public final j F0(long j, String str, boolean z2, boolean z8, boolean z10, boolean z11) {
        return G0(j, str, 1L, false, false, z2, false, z8, z10, z11);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v3 */
    public final String G() throws Throwable {
        SQLiteException e10;
        Cursor cursorRawQuery;
        SQLiteDatabase sQLiteDatabaseQ0 = q0();
        ?? r7 = 0;
        try {
            try {
                cursorRawQuery = sQLiteDatabaseQ0.rawQuery("select app_id from queue order by has_realtime desc, rowid asc limit 1;", null);
                try {
                    if (cursorRawQuery.moveToFirst()) {
                        String string = cursorRawQuery.getString(0);
                        cursorRawQuery.close();
                        return string;
                    }
                } catch (SQLiteException e11) {
                    e10 = e11;
                    t0 t0Var = ((j1) this.f20791a).f35599f;
                    j1.l(t0Var);
                    t0Var.f35750f.f(e10, "Database error getting next bundle app id");
                }
            } catch (Throwable th2) {
                r7 = sQLiteDatabaseQ0;
                th = th2;
                if (r7 != 0) {
                    r7.close();
                }
                throw th;
            }
        } catch (SQLiteException e12) {
            e10 = e12;
            cursorRawQuery = null;
        } catch (Throwable th3) {
            th = th3;
            if (r7 != 0) {
                r7.close();
            }
            throw th;
        }
        if (cursorRawQuery != null) {
            cursorRawQuery.close();
        }
        return null;
    }

    public final j G0(long j, String str, long j10, boolean z2, boolean z8, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        j1 j1Var = (j1) this.f20791a;
        w8.z.e(str);
        x();
        y();
        String[] strArr = {str};
        j jVar = new j();
        Cursor cursorQuery = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseQ0 = q0();
                cursorQuery = sQLiteDatabaseQ0.query("apps", new String[]{"day", "daily_events_count", "daily_public_events_count", "daily_conversions_count", "daily_error_events_count", "daily_realtime_events_count", "daily_realtime_dcu_count", "daily_registered_triggers_count"}, "app_id=?", new String[]{str}, null, null, null);
                if (cursorQuery.moveToFirst()) {
                    if (cursorQuery.getLong(0) == j) {
                        jVar.f35586b = cursorQuery.getLong(1);
                        jVar.f35585a = cursorQuery.getLong(2);
                        jVar.f35587c = cursorQuery.getLong(3);
                        jVar.f35588d = cursorQuery.getLong(4);
                        jVar.f35589e = cursorQuery.getLong(5);
                        jVar.f35590f = cursorQuery.getLong(6);
                        jVar.f35591g = cursorQuery.getLong(7);
                    }
                    if (z2) {
                        jVar.f35586b += j10;
                    }
                    if (z8) {
                        jVar.f35585a += j10;
                    }
                    if (z10) {
                        jVar.f35587c += j10;
                    }
                    if (z11) {
                        jVar.f35588d += j10;
                    }
                    if (z12) {
                        jVar.f35589e += j10;
                    }
                    if (z13) {
                        jVar.f35590f += j10;
                    }
                    if (z14) {
                        jVar.f35591g += j10;
                    }
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("day", Long.valueOf(j));
                    contentValues.put("daily_public_events_count", Long.valueOf(jVar.f35585a));
                    contentValues.put("daily_events_count", Long.valueOf(jVar.f35586b));
                    contentValues.put("daily_conversions_count", Long.valueOf(jVar.f35587c));
                    contentValues.put("daily_error_events_count", Long.valueOf(jVar.f35588d));
                    contentValues.put("daily_realtime_events_count", Long.valueOf(jVar.f35589e));
                    contentValues.put("daily_realtime_dcu_count", Long.valueOf(jVar.f35590f));
                    contentValues.put("daily_registered_triggers_count", Long.valueOf(jVar.f35591g));
                    sQLiteDatabaseQ0.update("apps", contentValues, "app_id=?", strArr);
                } else {
                    t0 t0Var = j1Var.f35599f;
                    j1.l(t0Var);
                    t0Var.E.f(t0.G(str), "Not updating daily counts, app is not known. appId");
                }
            } catch (SQLiteException e10) {
                t0 t0Var2 = j1Var.f35599f;
                j1.l(t0Var2);
                t0Var2.f35750f.g("Error updating daily counts. appId", t0.G(str), e10);
            }
            return jVar;
        } finally {
            if (0 != 0) {
                cursorQuery.close();
            }
        }
    }

    public final void H(long j) {
        x();
        y();
        try {
            if (q0().delete("queue", "rowid=?", new String[]{String.valueOf(j)}) == 1) {
            } else {
                throw new SQLiteException("Deleted fewer rows from queue than expected");
            }
        } catch (SQLiteException e10) {
            t0 t0Var = ((j1) this.f20791a).f35599f;
            j1.l(t0Var);
            t0Var.f35750f.f(e10, "Failed to delete a bundle in a queue table");
            throw e10;
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x008b  */
    /* JADX WARN: Code duplicated, block: B:35:? A[SYNTHETIC] */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x006c: MOVE (r2 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]) (LINE:109), block:B:19:0x006c */
    public final k9.e H0(String str) {
        Throwable th2;
        Cursor cursorQuery;
        Cursor cursor;
        j1 j1Var = (j1) this.f20791a;
        w8.z.e(str);
        x();
        y();
        Cursor cursor2 = null;
        try {
            try {
                cursorQuery = q0().query("apps", new String[]{"remote_config", "config_last_modified_time", "e_tag"}, "app_id=?", new String[]{str}, null, null, null);
                try {
                    if (cursorQuery.moveToFirst()) {
                        byte[] blob = cursorQuery.getBlob(0);
                        String string = cursorQuery.getString(1);
                        String string2 = cursorQuery.getString(2);
                        if (cursorQuery.moveToNext()) {
                            t0 t0Var = j1Var.f35599f;
                            j1.l(t0Var);
                            t0Var.f35750f.f(t0.G(str), "Got multiple records for app config, expected one. appId");
                        }
                        if (blob != null) {
                            k9.e eVar = new k9.e(16, blob, string, string2);
                            cursorQuery.close();
                            return eVar;
                        }
                    }
                } catch (SQLiteException e10) {
                    e = e10;
                    t0 t0Var2 = j1Var.f35599f;
                    j1.l(t0Var2);
                    t0Var2.f35750f.g("Error querying remote config. appId", t0.G(str), e);
                }
            } catch (Throwable th3) {
                th2 = th3;
                cursor2 = cursor;
                if (cursor2 != null) {
                    throw th2;
                }
                cursor2.close();
                throw th2;
            }
        } catch (SQLiteException e11) {
            e = e11;
            cursorQuery = null;
        } catch (Throwable th4) {
            th2 = th4;
            if (cursor2 != null) {
                throw th2;
            }
            cursor2.close();
            throw th2;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return null;
    }

    public final void I0(w9 w9Var, boolean z2) {
        x();
        y();
        w8.z.e(w9Var.t());
        w8.z.k(w9Var.g2());
        J();
        j1 j1Var = (j1) this.f20791a;
        b9.a aVar = j1Var.G;
        t0 t0Var = j1Var.f35599f;
        aVar.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jH2 = w9Var.h2();
        d0 d0Var = e0.R;
        if (jH2 < jCurrentTimeMillis - ((Long) d0Var.a(null)).longValue() || w9Var.h2() > ((Long) d0Var.a(null)).longValue() + jCurrentTimeMillis) {
            j1.l(t0Var);
            t0Var.E.h("Storing bundle outside of the max uploading time span. appId, now, timestamp", t0.G(w9Var.t()), Long.valueOf(jCurrentTimeMillis), Long.valueOf(w9Var.h2()));
        }
        byte[] bArrA = w9Var.a();
        try {
            b4 b4Var = this.f35702b.C;
            z3.T(b4Var);
            byte[] bArrJ0 = b4Var.j0(bArrA);
            j1.l(t0Var);
            t0Var.J.f(Integer.valueOf(bArrJ0.length), "Saving bundle, size");
            ContentValues contentValues = new ContentValues();
            contentValues.put("app_id", w9Var.t());
            contentValues.put("bundle_end_timestamp", Long.valueOf(w9Var.h2()));
            contentValues.put("data", bArrJ0);
            contentValues.put("has_realtime", Integer.valueOf(z2 ? 1 : 0));
            if (w9Var.t0()) {
                contentValues.put("retry_count", Integer.valueOf(w9Var.u0()));
            }
            try {
                if (q0().insert("queue", null, contentValues) == -1) {
                    j1.l(t0Var);
                    t0Var.f35750f.f(t0.G(w9Var.t()), "Failed to insert bundle (got -1). appId");
                }
            } catch (SQLiteException e10) {
                j1.l(t0Var);
                t0Var.f35750f.g("Error storing bundle. appId", t0.G(w9Var.t()), e10);
            }
        } catch (IOException e11) {
            j1.l(t0Var);
            t0Var.f35750f.g("Data loss. Failed to serialize bundle. appId", t0.G(w9Var.t()), e11);
        }
    }

    public final void J() {
        x();
        y();
        if (k0()) {
            z3 z3Var = this.f35702b;
            long jA = z3Var.E.f35514e.a();
            j1 j1Var = (j1) this.f20791a;
            j1Var.G.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (Math.abs(jElapsedRealtime - jA) > ((Long) e0.M.a(null)).longValue()) {
                z3Var.E.f35514e.b(jElapsedRealtime);
                x();
                y();
                if (k0()) {
                    SQLiteDatabase sQLiteDatabaseQ0 = q0();
                    j1Var.G.getClass();
                    int iDelete = sQLiteDatabaseQ0.delete("queue", "abs(bundle_end_timestamp - ?) > cast(? as integer)", new String[]{String.valueOf(System.currentTimeMillis()), String.valueOf(((Long) e0.R.a(null)).longValue())});
                    if (iDelete > 0) {
                        t0 t0Var = j1Var.f35599f;
                        j1.l(t0Var);
                        t0Var.J.f(Integer.valueOf(iDelete), "Deleted stale rows. rowsDeleted");
                    }
                }
            }
        }
    }

    public final void K(ArrayList arrayList) {
        j1 j1Var = (j1) this.f20791a;
        x();
        y();
        w8.z.h(arrayList);
        if (arrayList.size() == 0) {
            throw new IllegalArgumentException("Given Integer is zero");
        }
        if (k0()) {
            String strJoin = TextUtils.join(",", arrayList);
            String strJ = a4.a.j(new StringBuilder(String.valueOf(strJoin).length() + 2), "(", strJoin, ")");
            if (V(a4.a.j(new StringBuilder(strJ.length() + 80), "SELECT COUNT(1) FROM queue WHERE rowid IN ", strJ, " AND retry_count =  2147483647 LIMIT 1"), null) > 0) {
                t0 t0Var = j1Var.f35599f;
                j1.l(t0Var);
                t0Var.E.e("The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            try {
                SQLiteDatabase sQLiteDatabaseQ0 = q0();
                StringBuilder sb2 = new StringBuilder(strJ.length() + 127);
                sb2.append("UPDATE queue SET retry_count = IFNULL(retry_count, 0) + 1 WHERE rowid IN ");
                sb2.append(strJ);
                sb2.append(" AND (retry_count IS NULL OR retry_count < 2147483647)");
                sQLiteDatabaseQ0.execSQL(sb2.toString());
            } catch (SQLiteException e10) {
                t0 t0Var2 = j1Var.f35599f;
                j1.l(t0Var2);
                t0Var2.f35750f.f(e10, "Error incrementing retry count. error");
            }
        }
    }

    public final void L(Long l10) {
        j1 j1Var = (j1) this.f20791a;
        x();
        y();
        if (k0()) {
            StringBuilder sb2 = new StringBuilder(l10.toString().length() + 86);
            sb2.append("SELECT COUNT(1) FROM upload_queue WHERE rowid = ");
            sb2.append(l10);
            sb2.append(" AND retry_count =  2147483647 LIMIT 1");
            if (V(sb2.toString(), null) > 0) {
                t0 t0Var = j1Var.f35599f;
                j1.l(t0Var);
                t0Var.E.e("The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            try {
                SQLiteDatabase sQLiteDatabaseQ0 = q0();
                j1Var.G.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                StringBuilder sb3 = new StringBuilder(String.valueOf(jCurrentTimeMillis).length() + 60);
                sb3.append(" SET retry_count = retry_count + 1, last_upload_timestamp = ");
                sb3.append(jCurrentTimeMillis);
                String string = sb3.toString();
                StringBuilder sb4 = new StringBuilder(string.length() + 34 + l10.toString().length() + 29);
                sb4.append("UPDATE upload_queue");
                sb4.append(string);
                sb4.append(" WHERE rowid = ");
                sb4.append(l10);
                sb4.append(" AND retry_count < 2147483647");
                sQLiteDatabaseQ0.execSQL(sb4.toString());
            } catch (SQLiteException e10) {
                t0 t0Var2 = j1Var.f35599f;
                j1.l(t0Var2);
                t0Var2.f35750f.f(e10, "Error incrementing retry count. error");
            }
        }
    }

    public final Object M(Cursor cursor, int i4) {
        j1 j1Var = (j1) this.f20791a;
        int type = cursor.getType(i4);
        if (type == 0) {
            t0 t0Var = j1Var.f35599f;
            j1.l(t0Var);
            t0Var.f35750f.e("Loaded invalid null value from database");
            return null;
        }
        if (type == 1) {
            return Long.valueOf(cursor.getLong(i4));
        }
        if (type == 2) {
            return Double.valueOf(cursor.getDouble(i4));
        }
        if (type == 3) {
            return cursor.getString(i4);
        }
        if (type != 4) {
            t0 t0Var2 = j1Var.f35599f;
            j1.l(t0Var2);
            t0Var2.f35750f.f(Integer.valueOf(type), "Loaded invalid unknown value type, ignoring it");
            return null;
        }
        t0 t0Var3 = j1Var.f35599f;
        j1.l(t0Var3);
        t0Var3.f35750f.e("Loaded invalid blob type value, ignoring it");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0093 A[Catch: all -> 0x006d, SQLiteException -> 0x00a4, TryCatch #0 {SQLiteException -> 0x00a4, blocks: (B:15:0x0072, B:17:0x0093, B:20:0x00a6), top: B:30:0x0072 }] */
    /* JADX WARN: Code duplicated, block: B:20:0x00a6 A[Catch: all -> 0x006d, SQLiteException -> 0x00a4, TRY_LEAVE, TryCatch #0 {SQLiteException -> 0x00a4, blocks: (B:15:0x0072, B:17:0x0093, B:20:0x00a6), top: B:30:0x0072 }] */
    public final long N(String str) {
        long j;
        ContentValues contentValues;
        j1 j1Var = (j1) this.f20791a;
        w8.z.e(str);
        w8.z.e("first_open_count");
        x();
        y();
        SQLiteDatabase sQLiteDatabaseQ0 = q0();
        sQLiteDatabaseQ0.beginTransaction();
        long j10 = 0;
        try {
            try {
                StringBuilder sb2 = new StringBuilder(48);
                sb2.append("select first_open_count from app2 where app_id=?");
                j = -1;
                long jW = W(sb2.toString(), new String[]{str}, -1L);
                if (jW == -1) {
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put("app_id", str);
                    contentValues2.put("first_open_count", (Integer) 0);
                    contentValues2.put("previous_install_count", (Integer) 0);
                    if (sQLiteDatabaseQ0.insertWithOnConflict("app2", null, contentValues2, 5) == -1) {
                        t0 t0Var = j1Var.f35599f;
                        j1.l(t0Var);
                        t0Var.f35750f.g("Failed to insert column (got -1). appId", t0.G(str), "first_open_count");
                    } else {
                        jW = 0;
                        try {
                            contentValues = new ContentValues();
                            contentValues.put("app_id", str);
                            contentValues.put("first_open_count", Long.valueOf(1 + jW));
                            if (sQLiteDatabaseQ0.update("app2", contentValues, "app_id = ?", new String[]{str}) == 0) {
                                t0 t0Var2 = j1Var.f35599f;
                                j1.l(t0Var2);
                                t0Var2.f35750f.g("Failed to update column (got 0). appId", t0.G(str), "first_open_count");
                            } else {
                                sQLiteDatabaseQ0.setTransactionSuccessful();
                                j = jW;
                            }
                        } catch (SQLiteException e10) {
                            e = e10;
                            j10 = jW;
                            t0 t0Var3 = j1Var.f35599f;
                            j1.l(t0Var3);
                            t0Var3.f35750f.h("Error inserting column. appId", t0.G(str), "first_open_count", e);
                            j = j10;
                        }
                    }
                } else {
                    contentValues = new ContentValues();
                    contentValues.put("app_id", str);
                    contentValues.put("first_open_count", Long.valueOf(1 + jW));
                    if (sQLiteDatabaseQ0.update("app2", contentValues, "app_id = ?", new String[]{str}) == 0) {
                        t0 t0Var4 = j1Var.f35599f;
                        j1.l(t0Var4);
                        t0Var4.f35750f.g("Failed to update column (got 0). appId", t0.G(str), "first_open_count");
                    } else {
                        sQLiteDatabaseQ0.setTransactionSuccessful();
                        j = jW;
                    }
                }
            } catch (SQLiteException e11) {
                e = e11;
            }
            return j;
        } finally {
            sQLiteDatabaseQ0.endTransaction();
        }
    }

    public final boolean O(String str, String str2) {
        return V("select count(1) from raw_events where app_id = ? and name = ?", new String[]{str, str2}) > 0;
    }

    public final void P(List list) {
        w8.z.h(list);
        x();
        y();
        StringBuilder sb2 = new StringBuilder("rowid in (");
        for (int i4 = 0; i4 < list.size(); i4++) {
            if (i4 != 0) {
                sb2.append(",");
            }
            sb2.append(((Long) list.get(i4)).longValue());
        }
        sb2.append(")");
        int iDelete = q0().delete("raw_events", sb2.toString(), null);
        if (iDelete != list.size()) {
            t0 t0Var = ((j1) this.f20791a).f35599f;
            j1.l(t0Var);
            t0Var.f35750f.g("Deleted fewer rows from raw events table than expected", Integer.valueOf(iDelete), Integer.valueOf(list.size()));
        }
    }

    public final long Q(String str) {
        w8.z.e(str);
        return W("select count(1) from events where app_id=? and name not like '!_%' escape '!'", new String[]{str}, 0L);
    }

    public final void R(String str, Long l10, long j, o9 o9Var) {
        x();
        y();
        w8.z.h(o9Var);
        w8.z.e(str);
        j1 j1Var = (j1) this.f20791a;
        byte[] bArrA = o9Var.a();
        t0 t0Var = j1Var.f35599f;
        t0 t0Var2 = j1Var.f35599f;
        j1.l(t0Var);
        t0Var.J.g("Saving complex main event, appId, data size", j1Var.F.a(str), Integer.valueOf(bArrA.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("event_id", l10);
        contentValues.put("children_to_process", Long.valueOf(j));
        contentValues.put("main_event", bArrA);
        try {
            if (q0().insertWithOnConflict("main_event_params", null, contentValues, 5) == -1) {
                j1.l(t0Var2);
                t0Var2.f35750f.f(t0.G(str), "Failed to insert complex main event (got -1). appId");
            }
        } catch (SQLiteException e10) {
            j1.l(t0Var2);
            t0Var2.f35750f.g("Error storing complex main event. appId", t0.G(str), e10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:122:0x013b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:123:0x013b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:125:0x0057 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:127:? A[LOOP:2: B:51:0x0121->B:127:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x0119  */
    /* JADX WARN: Code duplicated, block: B:53:0x0127  */
    public final void S(String str, Long l10, String str2, Bundle bundle) {
        w00 w00Var;
        t0 t0Var;
        Bundle bundle2;
        long j;
        String str3;
        ContentValues contentValues;
        t0 t0Var2;
        w9 w9Var;
        Iterator it;
        m mVar = this;
        String str4 = str;
        j1 j1Var = (j1) mVar.f20791a;
        w8.z.h(bundle);
        mVar.x();
        mVar.y();
        if (l10 != null) {
            long jLongValue = l10.longValue();
            w00Var = new w00();
            w00Var.f14026c = mVar;
            w8.z.e(str4);
            w00Var.f14025b = str4;
            w00Var.f14024a = mVar.W("select rowid from raw_events where app_id = ? and timestamp < ? order by rowid desc limit 1", new String[]{str4, String.valueOf(jLongValue)}, -1L);
        } else {
            w00Var = new w00();
            w00Var.f14026c = mVar;
            w8.z.e(str4);
            w00Var.f14025b = str4;
            w00Var.f14024a = -1L;
        }
        w00 w00Var2 = w00Var;
        List<k> listA = w00Var2.a();
        while (!listA.isEmpty()) {
            for (k kVar : listA) {
                try {
                    if (!TextUtils.isEmpty(str2)) {
                        Cursor cursor = null;
                        w9 w9Var2 = null;
                        Cursor cursor2 = null;
                        try {
                            try {
                                Cursor cursorQuery = mVar.q0().query("raw_events_metadata", new String[]{"metadata"}, "app_id = ? and metadata_fingerprint = ?", new String[]{str4, Long.toString(kVar.f35604b)}, null, null, "rowid", CommonGetHeaderBiddingToken.HB_TOKEN_VERSION);
                                try {
                                    try {
                                        if (cursorQuery.moveToFirst()) {
                                            try {
                                                w9Var = (w9) ((v9) b4.k0(w9.Y(), cursorQuery.getBlob(0))).f();
                                                try {
                                                    if (cursorQuery.moveToNext()) {
                                                        t0 t0Var3 = j1Var.f35599f;
                                                        j1.l(t0Var3);
                                                        t0Var3.E.f(t0.G(str4), "Get multiple raw event metadata records, expected one. appId");
                                                    }
                                                    cursorQuery.close();
                                                    cursorQuery.close();
                                                } catch (SQLiteException e10) {
                                                    e = e10;
                                                    cursor2 = cursorQuery;
                                                    t0 t0Var4 = j1Var.f35599f;
                                                    j1.l(t0Var4);
                                                    t0Var4.f35750f.g("Data loss. Error selecting raw event. appId", t0.G(str4), e);
                                                    if (cursor2 != null) {
                                                        cursor2.close();
                                                    }
                                                }
                                                w9Var2 = w9Var;
                                            } catch (IOException e11) {
                                                t0 t0Var5 = j1Var.f35599f;
                                                j1.l(t0Var5);
                                                t0Var5.f35750f.g("Data loss. Failed to merge raw event metadata. appId", t0.G(str4), e11);
                                                cursorQuery.close();
                                            }
                                            if (w9Var2 != null) {
                                                it = w9Var2.Z1().iterator();
                                                while (true) {
                                                    if (it.hasNext()) {
                                                        if (((fa) it.next()).v().equals(str2)) {
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            t0 t0Var6 = j1Var.f35599f;
                                            j1.l(t0Var6);
                                            t0Var6.f35750f.f(t0.G(str4), "Raw event metadata record is missing. appId");
                                        }
                                        cursorQuery.close();
                                    } catch (Throwable th2) {
                                        th = th2;
                                        cursor = cursorQuery;
                                        if (cursor != null) {
                                            cursor.close();
                                        }
                                        throw th;
                                    }
                                } catch (SQLiteException e12) {
                                    e = e12;
                                    w9Var = null;
                                }
                            } catch (SQLiteException e13) {
                                e = e13;
                                w9Var = null;
                            }
                            if (w9Var2 != null) {
                                it = w9Var2.Z1().iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (((fa) it.next()).v().equals(str2)) {
                                        }
                                    }
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    }
                    long jUpdate = q0().update("raw_events", contentValues, "rowid = ?", new String[]{String.valueOf(j)});
                    if (jUpdate != 1) {
                        j1.l(t0Var);
                        t0Var2 = t0Var;
                        try {
                            t0Var2.f35750f.g("Failed to update raw event. appId, updatedRows", t0.G(str3), Long.valueOf(jUpdate));
                        } catch (SQLiteException e14) {
                            e = e14;
                            j1.l(t0Var2);
                            t0Var2.f35750f.g("Error updating raw event. appId", t0.G(str3), e);
                        }
                    }
                } catch (SQLiteException e15) {
                    e = e15;
                    t0Var2 = t0Var;
                }
                z3 z3Var = mVar.f35702b;
                b4 b4Var = z3Var.C;
                z3.T(b4Var);
                o9 o9Var = kVar.f35606d;
                Bundle bundle3 = new Bundle();
                for (r9 r9Var : o9Var.v()) {
                    if (r9Var.B()) {
                        bundle3.putDouble(r9Var.u(), r9Var.C());
                    } else if (r9Var.z()) {
                        bundle3.putFloat(r9Var.u(), r9Var.A());
                    } else if (r9Var.x()) {
                        bundle3.putLong(r9Var.u(), r9Var.y());
                    } else if (r9Var.v()) {
                        bundle3.putString(r9Var.u(), r9Var.w());
                    } else if (r9Var.D().isEmpty()) {
                        t0 t0Var7 = ((j1) b4Var.f20791a).f35599f;
                        j1.l(t0Var7);
                        t0Var7.f35750f.f(r9Var, "Unexpected parameter type for parameter");
                    } else {
                        bundle3.putParcelableArray(r9Var.u(), b4.m0(r9Var.D()));
                    }
                }
                String string = bundle3.getString("_o");
                bundle3.remove("_o");
                String strY = o9Var.y();
                if (string == null) {
                    string = "";
                }
                e4 e4Var = j1Var.E;
                t0Var = j1Var.f35599f;
                j1.j(e4Var);
                if (strY.equals("_cmp")) {
                    bundle2 = new Bundle(bundle);
                    for (String str5 : bundle.keySet()) {
                        k kVar2 = kVar;
                        if (str5.startsWith("gad_")) {
                            bundle2.remove(str5);
                        }
                        kVar = kVar2;
                    }
                } else {
                    bundle2 = bundle;
                }
                k kVar3 = kVar;
                e4Var.M(bundle3, bundle2);
                q qVar = new q((j1) mVar.f20791a, string, str4, o9Var.y(), o9Var.A(), o9Var.I(), o9Var.C(), bundle3);
                j = kVar3.f35603a;
                long j10 = kVar3.f35604b;
                boolean z2 = kVar3.f35605c;
                x();
                y();
                str3 = qVar.f35688a;
                w8.z.e(str3);
                b4 b4Var2 = z3Var.C;
                z3.T(b4Var2);
                byte[] bArrA = b4Var2.Z(qVar).a();
                contentValues = new ContentValues();
                contentValues.put("app_id", str3);
                contentValues.put(MediationMetaData.KEY_NAME, qVar.f35689b);
                contentValues.put("timestamp", Long.valueOf(qVar.f35691d));
                contentValues.put("metadata_fingerprint", Long.valueOf(j10));
                contentValues.put("data", bArrA);
                contentValues.put("realtime", Integer.valueOf(z2 ? 1 : 0));
                contentValues.put("elapsed_time", Long.valueOf(qVar.f35692e));
                mVar = this;
                str4 = str;
            }
            listA = w00Var2.a();
            mVar = this;
            str4 = str;
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005e  */
    /* JADX WARN: Code duplicated, block: B:26:0x0061 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x0064  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r3v1, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v8, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r5v9, types: [android.database.Cursor] */
    public final v1 T(String str) {
        Throwable th2;
        SQLiteException e10;
        j1 j1Var = (j1) this.f20791a;
        w8.z.h(str);
        x();
        y();
        ?? RawQuery = {str};
        ?? r7 = 0;
        v1VarC = null;
        v1VarC = null;
        v1 v1VarC = null;
        try {
            try {
                RawQuery = q0().rawQuery("select consent_state, consent_source from consent_settings where app_id=? limit 1;", RawQuery);
                try {
                    if (RawQuery.moveToFirst()) {
                        v1VarC = v1.c(RawQuery.getInt(1), RawQuery.getString(0));
                    } else {
                        t0 t0Var = j1Var.f35599f;
                        j1.l(t0Var);
                        t0Var.J.e("No data found");
                    }
                } catch (SQLiteException e11) {
                    e10 = e11;
                    t0 t0Var2 = j1Var.f35599f;
                    j1.l(t0Var2);
                    t0Var2.f35750f.f(e10, "Error querying database.");
                    if (RawQuery != 0) {
                    }
                    if (v1VarC == null) {
                        return v1.f35781c;
                    }
                    return v1VarC;
                }
            } catch (Throwable th3) {
                th2 = th3;
                r7 = RawQuery;
                if (r7 != 0) {
                    r7.close();
                }
                throw th2;
            }
        } catch (SQLiteException e12) {
            e10 = e12;
            RawQuery = 0;
        } catch (Throwable th4) {
            th2 = th4;
            if (r7 != 0) {
                r7.close();
            }
            throw th2;
        }
        RawQuery.close();
        if (v1VarC == null) {
            return v1.f35781c;
        }
        return v1VarC;
    }

    public final void U(String str, o3 o3Var) {
        x();
        y();
        w8.z.e(str);
        j1 j1Var = (j1) this.f20791a;
        b9.a aVar = j1Var.G;
        t0 t0Var = j1Var.f35599f;
        aVar.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        d0 d0Var = e0.f35497u0;
        long jLongValue = jCurrentTimeMillis - ((Long) d0Var.a(null)).longValue();
        long j = o3Var.f35668b;
        if (j < jLongValue || j > ((Long) d0Var.a(null)).longValue() + jCurrentTimeMillis) {
            j1.l(t0Var);
            t0Var.E.h("Storing trigger URI outside of the max retention time span. appId, now, timestamp", t0.G(str), Long.valueOf(jCurrentTimeMillis), Long.valueOf(j));
        }
        j1.l(t0Var);
        t0Var.J.e("Saving trigger URI");
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("trigger_uri", o3Var.f35667a);
        contentValues.put("source", Integer.valueOf(o3Var.f35669c));
        contentValues.put("timestamp_millis", Long.valueOf(j));
        try {
            if (q0().insert("trigger_uris", null, contentValues) == -1) {
                j1.l(t0Var);
                t0Var.f35750f.f(t0.G(str), "Failed to insert trigger URI (got -1). appId");
            }
        } catch (SQLiteException e10) {
            j1.l(t0Var);
            t0Var.f35750f.g("Error storing trigger URI. appId", t0.G(str), e10);
        }
    }

    public final long V(String str, String[] strArr) {
        Cursor cursor = null;
        try {
            try {
                Cursor cursorRawQuery = q0().rawQuery(str, strArr);
                if (!cursorRawQuery.moveToFirst()) {
                    throw new SQLiteException("Database returned empty set");
                }
                long j = cursorRawQuery.getLong(0);
                cursorRawQuery.close();
                return j;
            } catch (SQLiteException e10) {
                t0 t0Var = ((j1) this.f20791a).f35599f;
                j1.l(t0Var);
                t0Var.f35750f.g("Database error", str, e10);
                throw e10;
            }
        } catch (Throwable th2) {
            if (0 != 0) {
                cursor.close();
            }
            throw th2;
        }
    }

    public final long W(String str, String[] strArr, long j) {
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = q0().rawQuery(str, strArr);
                if (cursorRawQuery.moveToFirst()) {
                    j = cursorRawQuery.getLong(0);
                }
                cursorRawQuery.close();
                return j;
            } catch (SQLiteException e10) {
                t0 t0Var = ((j1) this.f20791a).f35599f;
                j1.l(t0Var);
                t0Var.f35750f.g("Database error", str, e10);
                throw e10;
            }
        } catch (Throwable th2) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0034  */
    public final String X(String str, String[] strArr) {
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = q0().rawQuery(str, strArr);
                if (!cursorRawQuery.moveToFirst()) {
                    cursorRawQuery.close();
                    return "";
                }
                String string = cursorRawQuery.getString(0);
                cursorRawQuery.close();
                return string;
            } catch (SQLiteException e10) {
                t0 t0Var = ((j1) this.f20791a).f35599f;
                j1.l(t0Var);
                t0Var.f35750f.g("Database error", str, e10);
                throw e10;
            }
        } catch (Throwable th2) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th2;
        }
        if (cursorRawQuery != null) {
            cursorRawQuery.close();
        }
        throw th2;
    }

    public final void Y(ContentValues contentValues) {
        j1 j1Var = (j1) this.f20791a;
        try {
            SQLiteDatabase sQLiteDatabaseQ0 = q0();
            String asString = contentValues.getAsString("app_id");
            if (asString == null) {
                t0 t0Var = j1Var.f35599f;
                j1.l(t0Var);
                t0Var.D.f(t0.G("app_id"), "Value of the primary key is not set.");
                return;
            }
            StringBuilder sb2 = new StringBuilder(10);
            sb2.append("app_id = ?");
            if (sQLiteDatabaseQ0.update("consent_settings", contentValues, sb2.toString(), new String[]{asString}) == 0 && sQLiteDatabaseQ0.insertWithOnConflict("consent_settings", null, contentValues, 5) == -1) {
                t0 t0Var2 = j1Var.f35599f;
                j1.l(t0Var2);
                t0Var2.f35750f.g("Failed to insert/update table (got -1). key", t0.G("consent_settings"), t0.G("app_id"));
            }
        } catch (SQLiteException e10) {
            t0 t0Var3 = j1Var.f35599f;
            j1.l(t0Var3);
            t0Var3.f35750f.h("Error storing into table. key", t0.G("consent_settings"), t0.G("app_id"), e10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:54:0x012d  */
    public final r Z(String str, String str2, String str3) {
        Cursor cursorQuery;
        Boolean boolValueOf;
        j1 j1Var = (j1) this.f20791a;
        w8.z.e(str2);
        w8.z.e(str3);
        x();
        y();
        Cursor cursor = null;
        try {
            cursorQuery = q0().query(str, (String[]) new ArrayList(Arrays.asList("lifetime_count", "current_bundle_count", "last_fire_timestamp", "last_bundled_timestamp", "last_bundled_day", "last_sampled_complex_event_id", "last_sampling_rate", "last_exempt_from_sampling", "current_session_count")).toArray(new String[0]), "app_id=? and name=?", new String[]{str2, str3}, null, null, null);
            try {
                try {
                    if (cursorQuery.moveToFirst()) {
                        long j = cursorQuery.getLong(0);
                        long j10 = cursorQuery.getLong(1);
                        long j11 = cursorQuery.getLong(2);
                        long j12 = cursorQuery.isNull(3) ? 0L : cursorQuery.getLong(3);
                        Long lValueOf = cursorQuery.isNull(4) ? null : Long.valueOf(cursorQuery.getLong(4));
                        Long lValueOf2 = cursorQuery.isNull(5) ? null : Long.valueOf(cursorQuery.getLong(5));
                        Long lValueOf3 = cursorQuery.isNull(6) ? null : Long.valueOf(cursorQuery.getLong(6));
                        if (cursorQuery.isNull(7)) {
                            boolValueOf = null;
                        } else {
                            boolValueOf = Boolean.valueOf(cursorQuery.getLong(7) == 1);
                        }
                        r rVar = new r(str2, str3, j, j10, cursorQuery.isNull(8) ? 0L : cursorQuery.getLong(8), j11, j12, lValueOf, lValueOf2, lValueOf3, boolValueOf);
                        if (cursorQuery.moveToNext()) {
                            t0 t0Var = j1Var.f35599f;
                            j1.l(t0Var);
                            t0Var.f35750f.f(t0.G(str2), "Got multiple records for event aggregates, expected one. appId");
                        }
                        cursorQuery.close();
                        return rVar;
                    }
                } catch (SQLiteException e10) {
                    e = e10;
                    t0 t0Var2 = j1Var.f35599f;
                    j1.l(t0Var2);
                    t0Var2.f35750f.h("Error querying events. appId", t0.G(str2), j1Var.F.a(str3), e);
                }
            } catch (Throwable th2) {
                th = th2;
                cursor = cursorQuery;
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
        } catch (SQLiteException e11) {
            e = e11;
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return null;
    }

    public final void a0(String str, r rVar) {
        j1 j1Var = (j1) this.f20791a;
        w8.z.h(rVar);
        x();
        y();
        ContentValues contentValues = new ContentValues();
        String str2 = rVar.f35703a;
        contentValues.put("app_id", str2);
        contentValues.put(MediationMetaData.KEY_NAME, rVar.f35704b);
        contentValues.put("lifetime_count", Long.valueOf(rVar.f35705c));
        contentValues.put("current_bundle_count", Long.valueOf(rVar.f35706d));
        contentValues.put("last_fire_timestamp", Long.valueOf(rVar.f35708f));
        contentValues.put("last_bundled_timestamp", Long.valueOf(rVar.f35709g));
        contentValues.put("last_bundled_day", rVar.f35710h);
        contentValues.put("last_sampled_complex_event_id", rVar.f35711i);
        contentValues.put("last_sampling_rate", rVar.j);
        contentValues.put("current_session_count", Long.valueOf(rVar.f35707e));
        Boolean bool = rVar.f35712k;
        contentValues.put("last_exempt_from_sampling", (bool == null || !bool.booleanValue()) ? null : 1L);
        try {
            if (q0().insertWithOnConflict(str, null, contentValues, 5) == -1) {
                t0 t0Var = j1Var.f35599f;
                j1.l(t0Var);
                t0Var.f35750f.f(t0.G(str2), "Failed to insert/update event aggregates (got -1). appId");
            }
        } catch (SQLiteException e10) {
            t0 t0Var2 = j1Var.f35599f;
            j1.l(t0Var2);
            t0Var2.f35750f.g("Error storing event aggregates. appId", t0.G(str2), e10);
        }
    }

    public final void b0(String str, String str2) {
        w8.z.e(str2);
        x();
        y();
        try {
            q0().delete(str, "app_id=?", new String[]{str2});
        } catch (SQLiteException e10) {
            t0 t0Var = ((j1) this.f20791a).f35599f;
            j1.l(t0Var);
            t0Var.f35750f.g("Error deleting snapshot. appId", t0.G(str2), e10);
        }
    }

    public final a4 c0(String str, long j, byte[] bArr, String str2, String str3, int i4, int i10, long j10, long j11, long j12) {
        q2 q2Var;
        j1 j1Var = (j1) this.f20791a;
        if (TextUtils.isEmpty(str2)) {
            t0 t0Var = j1Var.f35599f;
            j1.l(t0Var);
            t0Var.I.e("Upload uri is null or empty. Destination is unknown. Dropping batch. ");
            return null;
        }
        try {
            t9 t9Var = (t9) b4.k0(u9.A(), bArr);
            q2[] q2VarArrValues = q2.values();
            int length = q2VarArrValues.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    q2Var = q2.UNKNOWN;
                    break;
                }
                q2Var = q2VarArrValues[i11];
                if (q2Var.f35701a == i4) {
                    break;
                }
                i11++;
            }
            if (q2Var != q2.GOOGLE_SIGNAL && q2Var != q2.GOOGLE_SIGNAL_PENDING && i10 > 0) {
                ArrayList arrayList = new ArrayList();
                Iterator it = Collections.unmodifiableList(((u9) t9Var.f17106b).t()).iterator();
                while (it.hasNext()) {
                    v9 v9Var = (v9) ((w9) it.next()).k();
                    v9Var.c();
                    ((w9) v9Var.f17106b).X0(i10);
                    arrayList.add((w9) v9Var.f());
                }
                t9Var.c();
                ((u9) t9Var.f17106b).F();
                t9Var.c();
                ((u9) t9Var.f17106b).E(arrayList);
            }
            HashMap map = new HashMap();
            if (str3 != null) {
                for (String str4 : str3.split("\r\n")) {
                    if (str4.isEmpty()) {
                        break;
                    }
                    String[] strArrSplit = str4.split("=", 2);
                    if (strArrSplit.length != 2) {
                        t0 t0Var2 = j1Var.f35599f;
                        j1.l(t0Var2);
                        t0Var2.f35750f.f(str4, "Invalid upload header: ");
                        break;
                    }
                    map.put(strArrSplit[0], strArrSplit[1]);
                }
            }
            return new a4(j, (u9) t9Var.f(), str2, map, q2Var, j10, j11, j12, i10);
        } catch (IOException e10) {
            t0 t0Var3 = j1Var.f35599f;
            j1.l(t0Var3);
            t0Var3.f35750f.g("Failed to queued MeasurementBatch from upload_queue. appId", str, e10);
            return null;
        }
    }

    public final String d0() {
        ((j1) this.f20791a).G.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Locale locale = Locale.US;
        Long l10 = (Long) e0.S.a(null);
        l10.getClass();
        String str = "(upload_type = 1 AND ABS(creation_timestamp - " + jCurrentTimeMillis + ") > " + l10 + ")";
        long jLongValue = ((Long) e0.R.a(null)).longValue();
        StringBuilder sb2 = new StringBuilder("(upload_type != 1 AND ABS(creation_timestamp - ");
        sb2.append(jCurrentTimeMillis);
        sb2.append(") > ");
        String strG = a4.a.g(jLongValue, ")", sb2);
        StringBuilder sb3 = new StringBuilder(l.c.b(str.length(), 5, strG.length(), 1));
        a4.a.u(sb3, "(", str, " OR ", strG);
        sb3.append(")");
        return sb3.toString();
    }

    public final void f0(String str, v1 v1Var) {
        w8.z.h(str);
        w8.z.h(v1Var);
        x();
        y();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("consent_state", v1Var.g());
        contentValues.put("consent_source", Integer.valueOf(v1Var.f35783b));
        Y(contentValues);
    }

    public final List g0(String str) {
        List list;
        String string;
        j1 j1Var = (j1) this.f20791a;
        x();
        y();
        ArrayList arrayList = new ArrayList();
        try {
            SQLiteDatabase sQLiteDatabaseQ0 = q0();
            sQLiteDatabaseQ0.beginTransaction();
            Cursor cursorQuery = null;
            try {
                try {
                    cursorQuery = sQLiteDatabaseQ0.query("diagnostic_signals", new String[]{"signal_name", "metadata", "count"}, "app_id=?", new String[]{str}, null, null, "rowid", null);
                    if (cursorQuery.moveToFirst()) {
                        boolean zIsEmpty = str.isEmpty();
                        do {
                            String string2 = cursorQuery.getString(0);
                            if (cursorQuery.isNull(1)) {
                                string = "";
                            } else {
                                string = cursorQuery.getString(1);
                                w8.z.h(string);
                            }
                            if (string2 == null) {
                                t0 t0Var = j1Var.f35599f;
                                j1.l(t0Var);
                                t0Var.f35750f.f(t0.G(str), "Read null value from diagnostic signals table, ignoring it. appId");
                            } else {
                                long j = cursorQuery.getLong(2);
                                x7 x7VarT = y7.t();
                                x7VarT.c();
                                ((y7) x7VarT.f17106b).u(string2);
                                x7VarT.c();
                                ((y7) x7VarT.f17106b).x(j);
                                x7VarT.c();
                                ((y7) x7VarT.f17106b).w(string);
                                if (zIsEmpty) {
                                    x7VarT.c();
                                    ((y7) x7VarT.f17106b).v();
                                }
                                arrayList.add((y7) x7VarT.f());
                            }
                        } while (cursorQuery.moveToNext());
                        sQLiteDatabaseQ0.delete("diagnostic_signals", "app_id=?", new String[]{str});
                        sQLiteDatabaseQ0.setTransactionSuccessful();
                        list = arrayList;
                    } else {
                        sQLiteDatabaseQ0.setTransactionSuccessful();
                        list = arrayList;
                    }
                } catch (SQLiteException e10) {
                    t0 t0Var2 = j1Var.f35599f;
                    j1.l(t0Var2);
                    t0Var2.f35750f.g("Error querying or deleting diagnostic signals. appId", t0.G(str), e10);
                    list = Collections.EMPTY_LIST;
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                sQLiteDatabaseQ0.endTransaction();
                return list;
            } catch (Throwable th2) {
                if (0 != 0) {
                    cursorQuery.close();
                }
                sQLiteDatabaseQ0.endTransaction();
                throw th2;
            }
        } catch (SQLiteException e11) {
            t0 t0Var3 = j1Var.f35599f;
            j1.l(t0Var3);
            t0Var3.f35750f.g("Error opening database for diagnostic signals. appId", t0.G(str), e11);
            return Collections.EMPTY_LIST;
        }
    }

    public final void h0(String str, v1 v1Var) {
        w8.z.h(str);
        x();
        y();
        f0(str, T(str));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("storage_consent_at_bundling", v1Var.g());
        Y(contentValues);
    }

    public final v1 i0(String str) {
        w8.z.h(str);
        x();
        y();
        return v1.c(100, X("select storage_consent_at_bundling from consent_settings where app_id=? limit 1;", new String[]{str}));
    }

    public final r j0(String str, o9 o9Var, String str2) {
        r rVarZ = Z("events", str, o9Var.y());
        if (rVarZ != null) {
            long j = rVarZ.f35707e + 1;
            long j10 = rVarZ.f35706d + 1;
            return new r(rVarZ.f35703a, rVarZ.f35704b, rVarZ.f35705c + 1, j10, j, rVarZ.f35708f, rVarZ.f35709g, rVarZ.f35710h, rVarZ.f35711i, rVarZ.j, rVarZ.f35712k);
        }
        j1 j1Var = (j1) this.f20791a;
        t0 t0Var = j1Var.f35599f;
        j1.l(t0Var);
        t0Var.E.g("Event aggregate wasn't created during raw event logging. appId, event", t0.G(str), j1Var.F.a(str2));
        return new r(str, o9Var.y(), 1L, 1L, 1L, o9Var.A(), 0L, null, null, null, null);
    }

    public final boolean k0() {
        return ((j1) this.f20791a).f35593a.getDatabasePath("google_app_measurement.db").exists();
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00f0 A[Catch: all -> 0x007a, SQLiteException -> 0x007d, TryCatch #3 {all -> 0x007a, blocks: (B:3:0x0018, B:8:0x002c, B:14:0x004a, B:15:0x0066, B:18:0x006e, B:19:0x0072, B:40:0x00ca, B:42:0x00f0, B:43:0x0102, B:44:0x0106, B:45:0x0116, B:47:0x011c, B:48:0x012c, B:60:0x015a, B:63:0x0162, B:64:0x016d, B:66:0x018d, B:67:0x019b, B:68:0x01a5, B:73:0x01e3, B:72:0x01d3, B:76:0x01ea, B:53:0x0147, B:78:0x01fc, B:82:0x020f, B:11:0x003e, B:29:0x0089, B:31:0x008f, B:35:0x009e, B:38:0x00c2, B:32:0x0094), top: B:89:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x0102 A[Catch: all -> 0x007a, SQLiteException -> 0x007d, TRY_LEAVE, TryCatch #3 {all -> 0x007a, blocks: (B:3:0x0018, B:8:0x002c, B:14:0x004a, B:15:0x0066, B:18:0x006e, B:19:0x0072, B:40:0x00ca, B:42:0x00f0, B:43:0x0102, B:44:0x0106, B:45:0x0116, B:47:0x011c, B:48:0x012c, B:60:0x015a, B:63:0x0162, B:64:0x016d, B:66:0x018d, B:67:0x019b, B:68:0x01a5, B:73:0x01e3, B:72:0x01d3, B:76:0x01ea, B:53:0x0147, B:78:0x01fc, B:82:0x020f, B:11:0x003e, B:29:0x0089, B:31:0x008f, B:35:0x009e, B:38:0x00c2, B:32:0x0094), top: B:89:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x011c A[Catch: all -> 0x007a, SQLiteException -> 0x007d, TryCatch #3 {all -> 0x007a, blocks: (B:3:0x0018, B:8:0x002c, B:14:0x004a, B:15:0x0066, B:18:0x006e, B:19:0x0072, B:40:0x00ca, B:42:0x00f0, B:43:0x0102, B:44:0x0106, B:45:0x0116, B:47:0x011c, B:48:0x012c, B:60:0x015a, B:63:0x0162, B:64:0x016d, B:66:0x018d, B:67:0x019b, B:68:0x01a5, B:73:0x01e3, B:72:0x01d3, B:76:0x01ea, B:53:0x0147, B:78:0x01fc, B:82:0x020f, B:11:0x003e, B:29:0x0089, B:31:0x008f, B:35:0x009e, B:38:0x00c2, B:32:0x0094), top: B:89:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0141  */
    /* JADX WARN: Code duplicated, block: B:52:0x0145  */
    /* JADX WARN: Code duplicated, block: B:53:0x0147 A[Catch: all -> 0x007a, SQLiteException -> 0x007d, TryCatch #3 {all -> 0x007a, blocks: (B:3:0x0018, B:8:0x002c, B:14:0x004a, B:15:0x0066, B:18:0x006e, B:19:0x0072, B:40:0x00ca, B:42:0x00f0, B:43:0x0102, B:44:0x0106, B:45:0x0116, B:47:0x011c, B:48:0x012c, B:60:0x015a, B:63:0x0162, B:64:0x016d, B:66:0x018d, B:67:0x019b, B:68:0x01a5, B:73:0x01e3, B:72:0x01d3, B:76:0x01ea, B:53:0x0147, B:78:0x01fc, B:82:0x020f, B:11:0x003e, B:29:0x0089, B:31:0x008f, B:35:0x009e, B:38:0x00c2, B:32:0x0094), top: B:89:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x0150  */
    /* JADX WARN: Code duplicated, block: B:61:0x015f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x0161  */
    /* JADX WARN: Code duplicated, block: B:66:0x018d A[Catch: all -> 0x007a, SQLiteException -> 0x007d, LOOP:0: B:66:0x018d->B:101:?, LOOP_START, TRY_LEAVE, TryCatch #3 {all -> 0x007a, blocks: (B:3:0x0018, B:8:0x002c, B:14:0x004a, B:15:0x0066, B:18:0x006e, B:19:0x0072, B:40:0x00ca, B:42:0x00f0, B:43:0x0102, B:44:0x0106, B:45:0x0116, B:47:0x011c, B:48:0x012c, B:60:0x015a, B:63:0x0162, B:64:0x016d, B:66:0x018d, B:67:0x019b, B:68:0x01a5, B:73:0x01e3, B:72:0x01d3, B:76:0x01ea, B:53:0x0147, B:78:0x01fc, B:82:0x020f, B:11:0x003e, B:29:0x0089, B:31:0x008f, B:35:0x009e, B:38:0x00c2, B:32:0x0094), top: B:89:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x01e3 A[Catch: all -> 0x007a, SQLiteException -> 0x007d, TryCatch #3 {all -> 0x007a, blocks: (B:3:0x0018, B:8:0x002c, B:14:0x004a, B:15:0x0066, B:18:0x006e, B:19:0x0072, B:40:0x00ca, B:42:0x00f0, B:43:0x0102, B:44:0x0106, B:45:0x0116, B:47:0x011c, B:48:0x012c, B:60:0x015a, B:63:0x0162, B:64:0x016d, B:66:0x018d, B:67:0x019b, B:68:0x01a5, B:73:0x01e3, B:72:0x01d3, B:76:0x01ea, B:53:0x0147, B:78:0x01fc, B:82:0x020f, B:11:0x003e, B:29:0x0089, B:31:0x008f, B:35:0x009e, B:38:0x00c2, B:32:0x0094), top: B:89:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x01ea A[Catch: all -> 0x007a, SQLiteException -> 0x007d, TryCatch #3 {all -> 0x007a, blocks: (B:3:0x0018, B:8:0x002c, B:14:0x004a, B:15:0x0066, B:18:0x006e, B:19:0x0072, B:40:0x00ca, B:42:0x00f0, B:43:0x0102, B:44:0x0106, B:45:0x0116, B:47:0x011c, B:48:0x012c, B:60:0x015a, B:63:0x0162, B:64:0x016d, B:66:0x018d, B:67:0x019b, B:68:0x01a5, B:73:0x01e3, B:72:0x01d3, B:76:0x01ea, B:53:0x0147, B:78:0x01fc, B:82:0x020f, B:11:0x003e, B:29:0x0089, B:31:0x008f, B:35:0x009e, B:38:0x00c2, B:32:0x0094), top: B:89:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x01d1 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v5 */
    public final void l0(String str, long j, long j10, nr nrVar) {
        ?? IsEmpty;
        ?? string;
        String[] strArr;
        String str2;
        String string2;
        ?? r7;
        long jW;
        long j11;
        String str3;
        String[] strArr2;
        long j12;
        n9 n9Var;
        j1 j1Var = (j1) this.f20791a;
        x();
        y();
        Cursor cursorRawQuery = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseQ0 = q0();
                IsEmpty = TextUtils.isEmpty(str);
                if (IsEmpty != 0) {
                    String[] strArr3 = j10 != -1 ? new String[]{String.valueOf(j10), String.valueOf(j)} : new String[]{String.valueOf(j)};
                    str2 = j10 != -1 ? "rowid <= ? and " : "";
                    StringBuilder sb2 = new StringBuilder(str2.length() + 148);
                    sb2.append("select app_id, metadata_fingerprint from raw_events where ");
                    sb2.append(str2);
                    sb2.append("app_id in (select app_id from apps where config_fetched_time >= ?) order by rowid limit 1;");
                    cursorRawQuery = sQLiteDatabaseQ0.rawQuery(sb2.toString(), strArr3);
                    try {
                        if (cursorRawQuery.moveToFirst()) {
                            string = cursorRawQuery.getString(0);
                            try {
                                string2 = cursorRawQuery.getString(1);
                                cursorRawQuery.close();
                                r7 = string;
                                cursorRawQuery = sQLiteDatabaseQ0.query("raw_events_metadata", new String[]{"metadata"}, "app_id = ? and metadata_fingerprint = ?", new String[]{r7, string2}, null, null, "rowid", CommonGetHeaderBiddingToken.HB_TOKEN_VERSION);
                                if (cursorRawQuery.moveToFirst()) {
                                    try {
                                        w9 w9Var = (w9) ((v9) b4.k0(w9.Y(), cursorRawQuery.getBlob(0))).f();
                                        if (cursorRawQuery.moveToNext()) {
                                            t0 t0Var = j1Var.f35599f;
                                            j1.l(t0Var);
                                            t0Var.E.f(t0.G(r7), "Get multiple raw event metadata records, expected one. appId");
                                        }
                                        cursorRawQuery.close();
                                        nrVar.f10974b = w9Var;
                                        jW = W("select (rowid - 1) as max_rowid from raw_events where app_id = ? and metadata_fingerprint != ? order by rowid limit 1;", new String[]{r7, string2}, -1L);
                                        if (j10 == -1) {
                                            if (jW != -1) {
                                                j11 = -1;
                                            } else {
                                                strArr2 = new String[]{r7, string2};
                                                str3 = "app_id = ? and metadata_fingerprint = ?";
                                            }
                                            cursorRawQuery = sQLiteDatabaseQ0.query("raw_events", new String[]{"rowid", MediationMetaData.KEY_NAME, "timestamp", "data", "elapsed_time"}, str3, strArr2, null, null, "rowid", null);
                                            if (cursorRawQuery.moveToFirst()) {
                                                do {
                                                    j12 = cursorRawQuery.getLong(0);
                                                    byte[] blob = cursorRawQuery.getBlob(3);
                                                    long j13 = cursorRawQuery.getLong(4);
                                                    try {
                                                        n9Var = (n9) b4.k0(o9.J(), blob);
                                                        n9Var.q(cursorRawQuery.getString(1));
                                                        long j14 = cursorRawQuery.getLong(2);
                                                        n9Var.c();
                                                        ((o9) n9Var.f17106b).Q(j14);
                                                        n9Var.c();
                                                        ((o9) n9Var.f17106b).t(j13);
                                                        if (!nrVar.c(j12, (o9) n9Var.f())) {
                                                            break;
                                                        }
                                                    } catch (IOException e10) {
                                                        t0 t0Var2 = j1Var.f35599f;
                                                        j1.l(t0Var2);
                                                        t0Var2.f35750f.g("Data loss. Failed to merge raw event. appId", t0.G(r7), e10);
                                                    }
                                                } while (cursorRawQuery.moveToNext());
                                            } else {
                                                t0 t0Var3 = j1Var.f35599f;
                                                j1.l(t0Var3);
                                                t0Var3.E.f(t0.G(r7), "Raw event data disappeared while in transaction. appId");
                                            }
                                        } else {
                                            j11 = j10;
                                        }
                                        if (j11 == -1 && jW != -1) {
                                            jW = Math.min(j11, jW);
                                        } else if (j11 != -1) {
                                            jW = j11;
                                        }
                                        str3 = "app_id = ? and metadata_fingerprint = ? and rowid <= ?";
                                        strArr2 = new String[]{r7, string2, String.valueOf(jW)};
                                        cursorRawQuery = sQLiteDatabaseQ0.query("raw_events", new String[]{"rowid", MediationMetaData.KEY_NAME, "timestamp", "data", "elapsed_time"}, str3, strArr2, null, null, "rowid", null);
                                        if (cursorRawQuery.moveToFirst()) {
                                            do {
                                                j12 = cursorRawQuery.getLong(0);
                                                byte[] blob2 = cursorRawQuery.getBlob(3);
                                                long j15 = cursorRawQuery.getLong(4);
                                                n9Var = (n9) b4.k0(o9.J(), blob2);
                                                n9Var.q(cursorRawQuery.getString(1));
                                                long j16 = cursorRawQuery.getLong(2);
                                                n9Var.c();
                                                ((o9) n9Var.f17106b).Q(j16);
                                                n9Var.c();
                                                ((o9) n9Var.f17106b).t(j15);
                                                if (!nrVar.c(j12, (o9) n9Var.f())) {
                                                    break;
                                                    break;
                                                }
                                            } while (cursorRawQuery.moveToNext());
                                        } else {
                                            t0 t0Var4 = j1Var.f35599f;
                                            j1.l(t0Var4);
                                            t0Var4.E.f(t0.G(r7), "Raw event data disappeared while in transaction. appId");
                                        }
                                    } catch (IOException e11) {
                                        t0 t0Var5 = j1Var.f35599f;
                                        j1.l(t0Var5);
                                        t0Var5.f35750f.g("Data loss. Failed to merge raw event metadata. appId", t0.G(r7), e11);
                                    }
                                } else {
                                    t0 t0Var6 = j1Var.f35599f;
                                    j1.l(t0Var6);
                                    t0Var6.f35750f.f(t0.G(r7), "Raw event metadata record is missing. appId");
                                }
                            } catch (SQLiteException e12) {
                                e = e12;
                                t0 t0Var7 = j1Var.f35599f;
                                j1.l(t0Var7);
                                t0Var7.f35750f.g("Data loss. Error selecting raw event. appId", t0.G(string), e);
                            }
                        }
                    } catch (SQLiteException e13) {
                        e = e13;
                        string = str;
                    }
                } else {
                    try {
                        if (j10 != -1) {
                            String str4 = str;
                            strArr = new String[]{str4, String.valueOf(j10)};
                            IsEmpty = str4;
                        } else {
                            String str5 = str;
                            strArr = new String[]{str5};
                            IsEmpty = str5;
                        }
                        str2 = j10 != -1 ? " and rowid <= ?" : "";
                        StringBuilder sb3 = new StringBuilder(str2.length() + 84);
                        sb3.append("select metadata_fingerprint from raw_events where app_id = ?");
                        sb3.append(str2);
                        sb3.append(" order by rowid limit 1;");
                        cursorRawQuery = sQLiteDatabaseQ0.rawQuery(sb3.toString(), strArr);
                        if (cursorRawQuery.moveToFirst()) {
                            string2 = cursorRawQuery.getString(0);
                            cursorRawQuery.close();
                            r7 = IsEmpty;
                            cursorRawQuery = sQLiteDatabaseQ0.query("raw_events_metadata", new String[]{"metadata"}, "app_id = ? and metadata_fingerprint = ?", new String[]{r7, string2}, null, null, "rowid", CommonGetHeaderBiddingToken.HB_TOKEN_VERSION);
                            if (cursorRawQuery.moveToFirst()) {
                                t0 t0Var8 = j1Var.f35599f;
                                j1.l(t0Var8);
                                t0Var8.f35750f.f(t0.G(r7), "Raw event metadata record is missing. appId");
                            } else {
                                w9 w9Var2 = (w9) ((v9) b4.k0(w9.Y(), cursorRawQuery.getBlob(0))).f();
                                if (cursorRawQuery.moveToNext()) {
                                    t0 t0Var9 = j1Var.f35599f;
                                    j1.l(t0Var9);
                                    t0Var9.E.f(t0.G(r7), "Get multiple raw event metadata records, expected one. appId");
                                }
                                cursorRawQuery.close();
                                nrVar.f10974b = w9Var2;
                                jW = W("select (rowid - 1) as max_rowid from raw_events where app_id = ? and metadata_fingerprint != ? order by rowid limit 1;", new String[]{r7, string2}, -1L);
                                if (j10 == -1) {
                                    if (jW != -1) {
                                        j11 = -1;
                                    } else {
                                        strArr2 = new String[]{r7, string2};
                                        str3 = "app_id = ? and metadata_fingerprint = ?";
                                    }
                                    cursorRawQuery = sQLiteDatabaseQ0.query("raw_events", new String[]{"rowid", MediationMetaData.KEY_NAME, "timestamp", "data", "elapsed_time"}, str3, strArr2, null, null, "rowid", null);
                                    if (cursorRawQuery.moveToFirst()) {
                                        do {
                                            j12 = cursorRawQuery.getLong(0);
                                            byte[] blob3 = cursorRawQuery.getBlob(3);
                                            long j17 = cursorRawQuery.getLong(4);
                                            n9Var = (n9) b4.k0(o9.J(), blob3);
                                            n9Var.q(cursorRawQuery.getString(1));
                                            long j18 = cursorRawQuery.getLong(2);
                                            n9Var.c();
                                            ((o9) n9Var.f17106b).Q(j18);
                                            n9Var.c();
                                            ((o9) n9Var.f17106b).t(j17);
                                            if (!nrVar.c(j12, (o9) n9Var.f())) {
                                                break;
                                                break;
                                            }
                                        } while (cursorRawQuery.moveToNext());
                                    } else {
                                        t0 t0Var10 = j1Var.f35599f;
                                        j1.l(t0Var10);
                                        t0Var10.E.f(t0.G(r7), "Raw event data disappeared while in transaction. appId");
                                    }
                                } else {
                                    j11 = j10;
                                }
                                if (j11 == -1) {
                                    if (j11 != -1) {
                                        jW = j11;
                                    }
                                } else if (j11 != -1) {
                                    jW = j11;
                                }
                                str3 = "app_id = ? and metadata_fingerprint = ? and rowid <= ?";
                                strArr2 = new String[]{r7, string2, String.valueOf(jW)};
                                cursorRawQuery = sQLiteDatabaseQ0.query("raw_events", new String[]{"rowid", MediationMetaData.KEY_NAME, "timestamp", "data", "elapsed_time"}, str3, strArr2, null, null, "rowid", null);
                                if (cursorRawQuery.moveToFirst()) {
                                    do {
                                        j12 = cursorRawQuery.getLong(0);
                                        byte[] blob4 = cursorRawQuery.getBlob(3);
                                        long j19 = cursorRawQuery.getLong(4);
                                        n9Var = (n9) b4.k0(o9.J(), blob4);
                                        n9Var.q(cursorRawQuery.getString(1));
                                        long j110 = cursorRawQuery.getLong(2);
                                        n9Var.c();
                                        ((o9) n9Var.f17106b).Q(j110);
                                        n9Var.c();
                                        ((o9) n9Var.f17106b).t(j19);
                                        if (!nrVar.c(j12, (o9) n9Var.f())) {
                                            break;
                                            break;
                                        }
                                    } while (cursorRawQuery.moveToNext());
                                } else {
                                    t0 t0Var11 = j1Var.f35599f;
                                    j1.l(t0Var11);
                                    t0Var11.E.f(t0.G(r7), "Raw event data disappeared while in transaction. appId");
                                }
                            }
                        }
                    } catch (SQLiteException e14) {
                        e = e14;
                        string = IsEmpty;
                        t0 t0Var12 = j1Var.f35599f;
                        j1.l(t0Var12);
                        t0Var12.f35750f.g("Data loss. Error selecting raw event. appId", t0.G(string), e);
                    }
                }
            } catch (SQLiteException e15) {
                e = e15;
                IsEmpty = str;
            }
        } finally {
            if (0 != 0) {
                cursorRawQuery.close();
            }
        }
    }

    public final void n0() {
        y();
        q0().beginTransaction();
    }

    public final void o0() {
        y();
        q0().setTransactionSuccessful();
    }

    public final void p0() {
        y();
        q0().endTransaction();
    }

    public final SQLiteDatabase q0() {
        x();
        try {
            return this.f35625d.getWritableDatabase();
        } catch (SQLiteException e10) {
            t0 t0Var = ((j1) this.f20791a).f35599f;
            j1.l(t0Var);
            t0Var.E.f(e10, "Error opening database");
            throw e10;
        }
    }

    public final void r0(String str) {
        r rVarZ;
        b0("events_snapshot", str);
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = q0().query("events", (String[]) Collections.singletonList(MediationMetaData.KEY_NAME).toArray(new String[0]), "app_id=?", new String[]{str}, null, null, null);
                if (cursorQuery.moveToFirst()) {
                    do {
                        String string = cursorQuery.getString(0);
                        if (string != null && (rVarZ = Z("events", str, string)) != null) {
                            a0("events_snapshot", rVarZ);
                        }
                    } while (cursorQuery.moveToNext());
                }
            } catch (SQLiteException e10) {
                t0 t0Var = ((j1) this.f20791a).f35599f;
                j1.l(t0Var);
                t0Var.f35750f.g("Error creating snapshot. appId", t0.G(str), e10);
            }
        } finally {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00d9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:7:0x0054  */
    /* JADX WARN: Code duplicated, block: B:9:0x005b  */
    public final void s0(String str) throws Throwable {
        boolean z2;
        r rVarZ;
        ArrayList arrayList = new ArrayList(Arrays.asList(MediationMetaData.KEY_NAME, "lifetime_count"));
        r rVarZ2 = Z("events", str, "_f");
        r rVarZ3 = Z("events", str, "_v");
        b0("events", str);
        Cursor cursorQuery = null;
        boolean z8 = false;
        try {
            cursorQuery = q0().query("events_snapshot", (String[]) arrayList.toArray(new String[0]), "app_id=?", new String[]{str}, null, null, null);
            if (cursorQuery.moveToFirst()) {
                boolean z10 = false;
                z2 = false;
                do {
                    try {
                        String string = cursorQuery.getString(0);
                        if (cursorQuery.getLong(1) >= 1) {
                            if ("_f".equals(string)) {
                                z10 = true;
                            } else if ("_v".equals(string)) {
                                z2 = true;
                            }
                        }
                        if (string != null && (rVarZ = Z("events_snapshot", str, string)) != null) {
                            a0("events", rVarZ);
                        }
                    } catch (SQLiteException e10) {
                        e = e10;
                        z8 = z10;
                        try {
                            t0 t0Var = ((j1) this.f20791a).f35599f;
                            j1.l(t0Var);
                            t0Var.f35750f.g("Error querying snapshot. appId", t0.G(str), e);
                            z10 = z8;
                        } catch (Throwable th2) {
                            th = th2;
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            if (z8 && rVarZ2 != null) {
                                a0("events", rVarZ2);
                            } else if (!z2 && rVarZ3 != null) {
                                a0("events", rVarZ3);
                            }
                            b0("events_snapshot", str);
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        z8 = z10;
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        if (z8) {
                            if (!z2) {
                                a0("events", rVarZ3);
                            }
                        } else if (!z2) {
                            a0("events", rVarZ3);
                        }
                        b0("events_snapshot", str);
                        throw th;
                    }
                } while (cursorQuery.moveToNext());
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                if (!z10 && rVarZ2 != null) {
                    a0("events", rVarZ2);
                } else if (!z2 && rVarZ3 != null) {
                    a0("events", rVarZ3);
                }
            } else {
                cursorQuery.close();
                if (rVarZ2 != null) {
                    a0("events", rVarZ2);
                } else if (rVarZ3 != null) {
                    a0("events", rVarZ3);
                }
            }
        } catch (SQLiteException e11) {
            e = e11;
            z2 = false;
        } catch (Throwable th4) {
            th = th4;
            z2 = false;
        }
        b0("events_snapshot", str);
    }

    public final void t0(String str, String str2) {
        w8.z.e(str);
        w8.z.e(str2);
        x();
        y();
        try {
            q0().delete("user_attributes", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e10) {
            j1 j1Var = (j1) this.f20791a;
            t0 t0Var = j1Var.f35599f;
            j1.l(t0Var);
            t0Var.f35750f.h("Error deleting user property. appId", t0.G(str), j1Var.F.c(str2), e10);
        }
    }

    public final boolean u0(d4 d4Var) {
        j1 j1Var = (j1) this.f20791a;
        String str = d4Var.f35439b;
        x();
        y();
        String str2 = d4Var.f35438a;
        String str3 = d4Var.f35440c;
        if (v0(str2, str3) == null) {
            if (e4.y0(str3)) {
                if (V("select count(1) from user_attributes where app_id=? and name not like '!_%' escape '!'", new String[]{str2}) >= Math.max(Math.min(j1Var.f35597d.H(str2, e0.V), 100), 25)) {
                    return false;
                }
            } else if (!"_npa".equals(str3)) {
                long jV = V("select count(1) from user_attributes where app_id=? and origin=? AND name like '!_%' escape '!'", new String[]{str2, str});
                j1Var.getClass();
                if (jV >= 25) {
                    return false;
                }
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str2);
        contentValues.put("origin", str);
        contentValues.put(MediationMetaData.KEY_NAME, str3);
        contentValues.put("set_timestamp", Long.valueOf(d4Var.f35441d));
        m0(contentValues, d4Var.f35442e);
        try {
            if (q0().insertWithOnConflict("user_attributes", null, contentValues, 5) != -1) {
                return true;
            }
            t0 t0Var = j1Var.f35599f;
            j1.l(t0Var);
            t0Var.f35750f.f(t0.G(str2), "Failed to insert/update user property (got -1). appId");
            return true;
        } catch (SQLiteException e10) {
            t0 t0Var2 = j1Var.f35599f;
            j1.l(t0Var2);
            t0Var2.f35750f.g("Error storing user property. appId", t0.G(str2), e10);
            return true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x009d  */
    /* JADX WARN: Code duplicated, block: B:43:? A[SYNTHETIC] */
    public final d4 v0(String str, String str2) {
        Throwable th2;
        String str3;
        String str4;
        SQLiteException sQLiteException;
        Cursor cursorQuery;
        j1 j1Var = (j1) this.f20791a;
        w8.z.e(str);
        w8.z.e(str2);
        x();
        y();
        Cursor cursor = null;
        try {
            cursorQuery = q0().query("user_attributes", new String[]{"set_timestamp", "value", "origin"}, "app_id=? and name=?", new String[]{str, str2}, null, null, null);
            try {
                try {
                    if (cursorQuery.moveToFirst()) {
                        long j = cursorQuery.getLong(0);
                        Object objM = M(cursorQuery, 1);
                        if (objM != null) {
                            str3 = str;
                            str4 = str2;
                            try {
                                d4 d4Var = new d4(str3, cursorQuery.getString(2), str4, j, objM);
                                if (cursorQuery.moveToNext()) {
                                    t0 t0Var = j1Var.f35599f;
                                    j1.l(t0Var);
                                    t0Var.f35750f.f(t0.G(str3), "Got multiple records for user property, expected one. appId");
                                }
                                cursorQuery.close();
                                return d4Var;
                            } catch (SQLiteException e10) {
                                e = e10;
                            }
                        }
                        sQLiteException = e;
                        t0 t0Var2 = j1Var.f35599f;
                        j1.l(t0Var2);
                        t0Var2.f35750f.h("Error querying user property. appId", t0.G(str3), j1Var.F.c(str4), sQLiteException);
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    cursor = cursorQuery;
                    if (cursor != null) {
                        throw th2;
                    }
                    cursor.close();
                    throw th2;
                }
            } catch (SQLiteException e11) {
                e = e11;
                str3 = str;
                str4 = str2;
            }
        } catch (SQLiteException e12) {
            str3 = str;
            str4 = str2;
            sQLiteException = e12;
            cursorQuery = null;
        } catch (Throwable th4) {
            th2 = th4;
            if (cursor != null) {
                throw th2;
            }
            cursor.close();
            throw th2;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.List] */
    public final List w0(String str) {
        String str2;
        j1 j1Var = (j1) this.f20791a;
        w8.z.e(str);
        x();
        y();
        ?? arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                j1Var.getClass();
                cursorQuery = q0().query("user_attributes", new String[]{MediationMetaData.KEY_NAME, "origin", "set_timestamp", "value"}, "app_id=?", new String[]{str}, null, null, "rowid", "1000");
                try {
                    if (cursorQuery.moveToFirst()) {
                        while (true) {
                            String string = cursorQuery.getString(0);
                            String string2 = cursorQuery.getString(1);
                            if (string2 == null) {
                                string2 = "";
                            }
                            String str3 = string2;
                            long j = cursorQuery.getLong(2);
                            Object objM = M(cursorQuery, 3);
                            if (objM == null) {
                                t0 t0Var = j1Var.f35599f;
                                j1.l(t0Var);
                                t0Var.f35750f.f(t0.G(str), "Read invalid user property value, ignoring it. appId");
                                str2 = str;
                            } else {
                                str2 = str;
                                arrayList.add(new d4(str2, str3, string, j, objM));
                            }
                            try {
                                if (!cursorQuery.moveToNext()) {
                                    break;
                                }
                                str = str2;
                            } catch (SQLiteException e10) {
                                e = e10;
                                t0 t0Var2 = j1Var.f35599f;
                                j1.l(t0Var2);
                                t0Var2.f35750f.g("Error querying user properties. appId", t0.G(str2), e);
                                arrayList = Collections.EMPTY_LIST;
                            }
                        }
                    }
                } catch (SQLiteException e11) {
                    e = e11;
                    str2 = str;
                }
            } finally {
                if (0 != 0) {
                    cursorQuery.close();
                }
            }
        } catch (SQLiteException e12) {
            e = e12;
            str2 = str;
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x012e  */
    /* JADX WARN: Code duplicated, block: B:53:0x0135  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.List] */
    public final List x0(String str, String str2, String str3) throws Throwable {
        Cursor cursor;
        String str4;
        Cursor cursorQuery;
        String str5;
        j1 j1Var = (j1) this.f20791a;
        w8.z.e(str);
        x();
        y();
        ?? arrayList = new ArrayList();
        try {
            ArrayList arrayList2 = new ArrayList(3);
            String str6 = str;
            arrayList2.add(str6);
            StringBuilder sb2 = new StringBuilder("app_id=?");
            if (!TextUtils.isEmpty(str2)) {
                arrayList2.add(str2);
                sb2.append(" and origin=?");
            }
            if (!TextUtils.isEmpty(str3)) {
                StringBuilder sb3 = new StringBuilder(String.valueOf(str3).length() + 1);
                sb3.append(str3);
                sb3.append("*");
                arrayList2.add(sb3.toString());
                sb2.append(" and name glob ?");
            }
            String[] strArr = (String[]) arrayList2.toArray(new String[arrayList2.size()]);
            SQLiteDatabase sQLiteDatabaseQ0 = q0();
            String[] strArr2 = {MediationMetaData.KEY_NAME, "set_timestamp", "value", "origin"};
            String string = sb2.toString();
            j1Var.getClass();
            t0 t0Var = j1Var.f35599f;
            cursorQuery = sQLiteDatabaseQ0.query("user_attributes", strArr2, string, strArr, null, null, "rowid", "1001");
            try {
                try {
                    if (cursorQuery.moveToFirst()) {
                        str4 = str2;
                        while (true) {
                            try {
                                if (arrayList.size() >= 1000) {
                                    j1.l(t0Var);
                                    t0Var.f35750f.f(1000, "Read more than the max allowed user properties, ignoring excess");
                                    break;
                                }
                                String string2 = cursorQuery.getString(0);
                                long j = cursorQuery.getLong(1);
                                Object objM = M(cursorQuery, 2);
                                String string3 = cursorQuery.getString(3);
                                if (objM == null) {
                                    try {
                                        j1.l(t0Var);
                                        t0Var.f35750f.h("(2)Read invalid user property value, ignoring it", t0.G(str6), string3, str3);
                                        str5 = string3;
                                    } catch (SQLiteException e10) {
                                        e = e10;
                                        str5 = string3;
                                        cursor = cursorQuery;
                                        str4 = str5;
                                        try {
                                            t0 t0Var2 = j1Var.f35599f;
                                            j1.l(t0Var2);
                                            t0Var2.f35750f.h("(2)Error querying user properties", t0.G(str), str4, e);
                                            arrayList = Collections.EMPTY_LIST;
                                            cursorQuery = cursor;
                                            if (cursorQuery != null) {
                                                cursorQuery.close();
                                            }
                                            return arrayList;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            if (cursor != null) {
                                                cursor.close();
                                            }
                                            throw th;
                                        }
                                    }
                                } else {
                                    str5 = string3;
                                    arrayList.add(new d4(str, str5, string2, j, objM));
                                }
                                try {
                                    if (!cursorQuery.moveToNext()) {
                                        break;
                                    }
                                    str6 = str;
                                    str4 = str5;
                                } catch (SQLiteException e11) {
                                    e = e11;
                                    cursor = cursorQuery;
                                    str4 = str5;
                                    t0 t0Var3 = j1Var.f35599f;
                                    j1.l(t0Var3);
                                    t0Var3.f35750f.h("(2)Error querying user properties", t0.G(str), str4, e);
                                    arrayList = Collections.EMPTY_LIST;
                                    cursorQuery = cursor;
                                }
                            } catch (SQLiteException e12) {
                                e = e12;
                                cursor = cursorQuery;
                                t0 t0Var4 = j1Var.f35599f;
                                j1.l(t0Var4);
                                t0Var4.f35750f.h("(2)Error querying user properties", t0.G(str), str4, e);
                                arrayList = Collections.EMPTY_LIST;
                                cursorQuery = cursor;
                                if (cursorQuery != null) {
                                    cursorQuery.close();
                                }
                                return arrayList;
                            }
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    cursor = cursorQuery;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            } catch (SQLiteException e13) {
                e = e13;
                str4 = str2;
            }
        } catch (SQLiteException e14) {
            e = e14;
            str4 = str2;
            cursor = null;
        } catch (Throwable th4) {
            th = th4;
            cursor = null;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return arrayList;
    }

    public final boolean y0(e eVar) {
        j1 j1Var = (j1) this.f20791a;
        x();
        y();
        String str = eVar.f35443a;
        w8.z.h(str);
        if (v0(str, eVar.f35445c.f35415b) == null) {
            long jV = V("SELECT COUNT(1) FROM conditional_properties WHERE app_id=?", new String[]{str});
            j1Var.getClass();
            if (jV >= 1000) {
                return false;
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("origin", eVar.f35444b);
        contentValues.put(MediationMetaData.KEY_NAME, eVar.f35445c.f35415b);
        Object objE = eVar.f35445c.e();
        w8.z.h(objE);
        m0(contentValues, objE);
        contentValues.put("active", Boolean.valueOf(eVar.f35447e));
        contentValues.put("trigger_event_name", eVar.f35448f);
        contentValues.put("trigger_timeout", Long.valueOf(eVar.D));
        u uVar = eVar.C;
        e4 e4Var = j1Var.E;
        t0 t0Var = j1Var.f35599f;
        j1.j(e4Var);
        contentValues.put("timed_out_event", e4.h0(uVar));
        contentValues.put("creation_timestamp", Long.valueOf(eVar.f35446d));
        j1.j(e4Var);
        contentValues.put("triggered_event", e4.h0(eVar.E));
        contentValues.put("triggered_timestamp", Long.valueOf(eVar.f35445c.f35416c));
        contentValues.put("time_to_live", Long.valueOf(eVar.F));
        contentValues.put("expired_event", e4.h0(eVar.G));
        try {
            if (q0().insertWithOnConflict("conditional_properties", null, contentValues, 5) != -1) {
                return true;
            }
            j1.l(t0Var);
            t0Var.f35750f.f(t0.G(str), "Failed to insert/update conditional user property (got -1)");
            return true;
        } catch (SQLiteException e10) {
            j1.l(t0Var);
            t0Var.f35750f.g("Error storing conditional user property", t0.G(str), e10);
            return true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0116  */
    /* JADX WARN: Code duplicated, block: B:39:0x011c  */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x00f6: MOVE (r9 I:??[OBJECT, ARRAY]) = (r10 I:??[OBJECT, ARRAY]) (LINE:247), block:B:29:0x00f6 */
    public final e z0(String str, String str2) throws Throwable {
        String str3;
        Cursor cursorQuery;
        Cursor cursor;
        j1 j1Var = (j1) this.f20791a;
        w8.z.e(str);
        w8.z.e(str2);
        x();
        y();
        Cursor cursor2 = null;
        try {
            try {
                cursorQuery = q0().query("conditional_properties", new String[]{"origin", "value", "active", "trigger_event_name", "trigger_timeout", "timed_out_event", "creation_timestamp", "triggered_event", "triggered_timestamp", "time_to_live", "expired_event"}, "app_id=? and name=?", new String[]{str, str2}, null, null, null);
                try {
                    if (!cursorQuery.moveToFirst()) {
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return null;
                    }
                    String string = cursorQuery.getString(0);
                    if (string == null) {
                        string = "";
                    }
                    String str4 = string;
                    Object objM = M(cursorQuery, 1);
                    boolean z2 = cursorQuery.getInt(2) != 0;
                    String string2 = cursorQuery.getString(3);
                    long j = cursorQuery.getLong(4);
                    b4 b4Var = this.f35702b.C;
                    z3.T(b4Var);
                    byte[] blob = cursorQuery.getBlob(5);
                    Parcelable.Creator<u> creator = u.CREATOR;
                    u uVar = (u) b4Var.c0(blob, creator);
                    long j10 = cursorQuery.getLong(6);
                    z3.T(b4Var);
                    u uVar2 = (u) b4Var.c0(cursorQuery.getBlob(7), creator);
                    long j11 = cursorQuery.getLong(8);
                    long j12 = cursorQuery.getLong(9);
                    z3.T(b4Var);
                    str3 = str2;
                    try {
                        e eVar = new e(str, str4, new c4(j11, objM, str3, str4), j10, z2, string2, uVar, j, uVar2, j12, (u) b4Var.c0(cursorQuery.getBlob(10), creator));
                        if (cursorQuery.moveToNext()) {
                            t0 t0Var = j1Var.f35599f;
                            j1.l(t0Var);
                            t0Var.f35750f.g("Got multiple records for conditional property, expected one", t0.G(str), j1Var.F.c(str3));
                        }
                        cursorQuery.close();
                        return eVar;
                    } catch (SQLiteException e10) {
                        e = e10;
                    }
                } catch (SQLiteException e11) {
                    e = e11;
                    str3 = str2;
                }
            } catch (Throwable th2) {
                th = th2;
                cursor2 = cursor;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        } catch (SQLiteException e12) {
            e = e12;
            str3 = str2;
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
            if (cursor2 != null) {
                cursor2.close();
            }
            throw th;
        }
        t0 t0Var2 = j1Var.f35599f;
        j1.l(t0Var2);
        t0Var2.f35750f.h("Error querying conditional property", t0.G(str), j1Var.F.c(str3), e);
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return null;
    }
}
