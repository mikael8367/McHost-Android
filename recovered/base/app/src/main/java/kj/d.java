package kj;

import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.internal.ads.g6;
import com.google.android.gms.internal.ads.r9;
import com.google.android.gms.internal.measurement.c3;
import com.google.android.gms.internal.measurement.d4;
import com.google.android.gms.internal.measurement.e3;
import com.google.android.gms.internal.measurement.l3;
import com.google.android.gms.internal.measurement.o3;
import com.google.android.gms.internal.measurement.r3;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.analytics.connector.internal.AnalyticsConnectorRegistrar;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.m;
import o6.g;
import org.json.JSONException;
import org.json.JSONObject;
import ph.k;
import s.f0;
import v7.n;
import wf.l;
import x9.e0;
import x9.w;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class d implements m7.a, g, pb.b, qb.a, SuccessContinuation, bb.e, w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ d f26108b = new d(17);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ d f26109c = new d(20);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ d f26110d = new d(23);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ d f26111e = new d(24);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ d f26112f = new d(25);
    public static final /* synthetic */ d C = new d(26);
    public static final /* synthetic */ d D = new d(27);
    public static final /* synthetic */ d E = new d(28);
    public static final /* synthetic */ d F = new d(29);

    public /* synthetic */ d(int i4) {
        this.f26113a = i4;
    }

    public static int c(int i4) {
        if (i4 < 8191) {
            return 13;
        }
        if (i4 < 32767) {
            return 15;
        }
        if (i4 < 65535) {
            return 16;
        }
        if (i4 < 262143) {
            return 18;
        }
        throw new IllegalArgumentException(f0.n("Can't represent a size of ", i4, " in Constraints"));
    }

    public static long f(int i4, int i10, int i11, int i12) {
        long j;
        int i13 = i12 == Integer.MAX_VALUE ? i11 : i12;
        int iC = c(i13);
        int i14 = i10 == Integer.MAX_VALUE ? i4 : i10;
        int iC2 = c(i14);
        if (iC + iC2 > 31) {
            throw new IllegalArgumentException(com.google.android.recaptcha.internal.a.i(i14, i13, "Can't represent a width of ", " and height of ", " in Constraints"));
        }
        if (iC2 == 13) {
            j = 3;
        } else if (iC2 == 18) {
            j = 1;
        } else if (iC2 == 15) {
            j = 2;
        } else {
            if (iC2 != 16) {
                throw new IllegalStateException("Should only have the provided constants.");
            }
            j = 0;
        }
        int i15 = i10 == Integer.MAX_VALUE ? 0 : i10 + 1;
        int i16 = i12 != Integer.MAX_VALUE ? i12 + 1 : 0;
        int i17 = m2.a.f28092b[(int) j];
        return (((long) i15) << 33) | j | (((long) i4) << 2) | (((long) i11) << i17) | (((long) i16) << (i17 + 31));
    }

    public static k g(String str) {
        m.f(str, "<this>");
        if (str.length() % 2 != 0) {
            throw new IllegalArgumentException("Unexpected hex string: ".concat(str).toString());
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i4 = 0; i4 < length; i4++) {
            int i10 = i4 * 2;
            bArr[i4] = (byte) (qh.b.a(str.charAt(i10 + 1)) + (qh.b.a(str.charAt(i10)) << 4));
        }
        return new k(bArr);
    }

    public static k i(String str) {
        m.f(str, "<this>");
        byte[] bytes = str.getBytes(sg.a.f32172a);
        m.e(bytes, "getBytes(...)");
        k kVar = new k(bytes);
        kVar.f30011c = str;
        return kVar;
    }

    public static long j(int i4, int i10) {
        if (i4 < 0 || i10 < 0) {
            throw new IllegalArgumentException(com.google.android.recaptcha.internal.a.i(i4, i10, "width(", ") and height(", ") must be >= 0").toString());
        }
        return f(i4, i4, i10, i10);
    }

    public static k k(byte[] bArr) {
        k kVar = k.f30008d;
        int length = bArr.length;
        ph.b.e(bArr.length, 0, length);
        return new k(l.C(bArr, 0, length));
    }

    public static final boolean l() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    public static final CharSequence m(Object obj) {
        Objects.requireNonNull(obj);
        return obj instanceof CharSequence ? (CharSequence) obj : obj.toString();
    }

    @Override // o6.g
    public boolean a() {
        return true;
    }

    @Override // m7.a
    public long b() {
        return System.currentTimeMillis();
    }

    /* JADX WARN: Code duplicated, block: B:20:0x004f  */
    @Override // qb.a
    public StackTraceElement[] d(StackTraceElement[] stackTraceElementArr) {
        int i4;
        HashMap map = new HashMap();
        StackTraceElement[] stackTraceElementArr2 = new StackTraceElement[stackTraceElementArr.length];
        int i10 = 0;
        int i11 = 0;
        int i12 = 1;
        while (i10 < stackTraceElementArr.length) {
            StackTraceElement stackTraceElement = stackTraceElementArr[i10];
            Integer num = (Integer) map.get(stackTraceElement);
            if (num == null) {
                stackTraceElementArr2[i11] = stackTraceElementArr[i10];
                i11++;
                i12 = 1;
                i4 = i10;
                break;
                break;
            }
            int iIntValue = num.intValue();
            int i13 = i10 - iIntValue;
            if (i10 + i13 <= stackTraceElementArr.length) {
                int i14 = 0;
                while (true) {
                    if (i14 >= i13) {
                        int iIntValue2 = i10 - num.intValue();
                        if (i12 < 10) {
                            System.arraycopy(stackTraceElementArr, i10, stackTraceElementArr2, i11, iIntValue2);
                            i11 += iIntValue2;
                            i12++;
                        }
                        i4 = (iIntValue2 - 1) + i10;
                        break;
                    }
                    if (!stackTraceElementArr[iIntValue + i14].equals(stackTraceElementArr[i10 + i14])) {
                        stackTraceElementArr2[i11] = stackTraceElementArr[i10];
                        i11++;
                        i12 = 1;
                        i4 = i10;
                        break;
                        break;
                    }
                    i14++;
                }
            } else {
                stackTraceElementArr2[i11] = stackTraceElementArr[i10];
                i11++;
                i12 = 1;
                i4 = i10;
                break;
            }
            map.put(stackTraceElement, Integer.valueOf(i10));
            i10 = i4 + 1;
        }
        StackTraceElement[] stackTraceElementArr3 = new StackTraceElement[i11];
        System.arraycopy(stackTraceElementArr2, 0, stackTraceElementArr3, 0, i11);
        return i11 < stackTraceElementArr.length ? stackTraceElementArr3 : stackTraceElementArr;
    }

    @Override // pb.b
    public pb.a e(oc.b bVar, JSONObject jSONObject) throws JSONException {
        long jCurrentTimeMillis;
        jSONObject.optInt("settings_version", 0);
        int iOptInt = jSONObject.optInt("cache_duration", 3600);
        double dOptDouble = jSONObject.optDouble("on_demand_upload_rate_per_minute", 10.0d);
        double dOptDouble2 = jSONObject.optDouble("on_demand_backoff_base", 1.2d);
        int iOptInt2 = jSONObject.optInt("on_demand_backoff_step_duration_seconds", 60);
        r9 r9Var = jSONObject.has("session") ? new r9(jSONObject.getJSONObject("session").optInt("max_custom_exception_events", 8), 16) : new r9(new JSONObject().optInt("max_custom_exception_events", 8), 16);
        JSONObject jSONObject2 = jSONObject.getJSONObject("features");
        g6 g6Var = new g6(jSONObject2.optBoolean("collect_reports", true), jSONObject2.optBoolean("collect_anrs", false), jSONObject2.optBoolean("collect_build_ids", false));
        long j = iOptInt;
        if (jSONObject.has("expires_at")) {
            jCurrentTimeMillis = jSONObject.optLong("expires_at");
        } else {
            jCurrentTimeMillis = (j * 1000) + System.currentTimeMillis();
        }
        return new pb.a(jCurrentTimeMillis, r9Var, g6Var, dOptDouble, dOptDouble2, iOptInt2);
    }

    @Override // bb.e
    public /* synthetic */ Object h(n nVar) {
        return AnalyticsConnectorRegistrar.lambda$getComponents$0(nVar);
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public Task then(Object obj) {
        Bundle bundle = (Bundle) obj;
        int i4 = u8.c.f33339h;
        return (bundle == null || !bundle.containsKey("google.messenger")) ? Tasks.forResult(bundle) : Tasks.forResult(null);
    }

    @Override // x9.w
    public Object zza() {
        switch (this.f26113a) {
            case 23:
                return new Boolean(((Boolean) l3.f17402a.get()).booleanValue());
            case 24:
                return new Boolean(((Boolean) o3.f17506a.get()).booleanValue());
            case 25:
                return new Boolean(((Boolean) d4.f17109a.get()).booleanValue());
            case 26:
                List list = e0.f35449a;
                c3.f17090b.get();
                return (String) e3.f17140a.h("measurement.gbraid_campaign.campaign_params_triggering_info_update", 4, "gclid,gbraid,gad_campaignid").get();
            case 27:
                List list2 = e0.f35449a;
                return (String) r3.f17596a.get();
            case 28:
                List list3 = e0.f35449a;
                return (String) r3.f17598c.get();
            default:
                List list4 = e0.f35449a;
                c3.f17090b.get();
                return Integer.valueOf((int) ((Long) e3.f17140a.f("measurement.upload.max_public_events_per_day", 50000L, 72).get()).longValue());
        }
    }

    @Override // o6.g
    public void shutdown() {
    }
}
