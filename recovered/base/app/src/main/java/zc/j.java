package zc;

import android.content.SharedPreferences;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Date f37209e = new Date(-1);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Date f37210f = new Date(-1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f37211a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f37212b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f37213c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f37214d = new Object();

    public j(SharedPreferences sharedPreferences) {
        this.f37211a = sharedPreferences;
    }

    public final i a() {
        i iVar;
        synchronized (this.f37213c) {
            int i4 = this.f37211a.getInt("num_failed_fetches", 0);
            Date date = new Date(this.f37211a.getLong("backoff_end_time_in_millis", -1L));
            iVar = new i();
            iVar.f37207a = i4;
            iVar.f37208b = date;
        }
        return iVar;
    }

    public final HashMap b() {
        try {
            JSONObject jSONObject = new JSONObject(this.f37211a.getString("customSignals", "{}"));
            HashMap map = new HashMap();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.optString(next));
            }
            return map;
        } catch (JSONException unused) {
            return new HashMap();
        }
    }

    public final i c() {
        i iVar;
        synchronized (this.f37214d) {
            int i4 = this.f37211a.getInt("num_failed_realtime_streams", 0);
            Date date = new Date(this.f37211a.getLong("realtime_backoff_end_time_in_millis", -1L));
            iVar = new i();
            iVar.f37207a = i4;
            iVar.f37208b = date;
        }
        return iVar;
    }

    public final void d(int i4, Date date) {
        synchronized (this.f37213c) {
            this.f37211a.edit().putInt("num_failed_fetches", i4).putLong("backoff_end_time_in_millis", date.getTime()).apply();
        }
    }

    public final void e(int i4, Date date) {
        synchronized (this.f37214d) {
            this.f37211a.edit().putInt("num_failed_realtime_streams", i4).putLong("realtime_backoff_end_time_in_millis", date.getTime()).apply();
        }
    }
}
