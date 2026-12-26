package qf;

import android.content.Context;
import android.content.SharedPreferences;
import cf.u7;
import com.mcdroid.util.PremiumStartWorker;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.RequestBody$Companion$toRequestBody$2;
import okhttp3.Response;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class n3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n3 f30844a = new n3();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final sg.i f30845b = new sg.i("([01]?\\d|2[0-3]):([0-5]\\d)");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f30846c = new Object();

    public static final boolean a(String str, String str2) {
        RequestBody.Companion companion = RequestBody.f29026a;
        String string = new JSONObject().put(HandleInvocationsFromAdViewer.KEY_PRIVACY_UPDATE_CONTENT, str2).put("username", "McHost").toString();
        kotlin.jvm.internal.m.e(string, "toString(...)");
        MediaType.f28972c.getClass();
        MediaType mediaTypeA = MediaType.Companion.a("application/json");
        companion.getClass();
        RequestBody$Companion$toRequestBody$2 requestBody$Companion$toRequestBody$2B = RequestBody.Companion.b(string, mediaTypeA);
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        builder.b(15L, TimeUnit.SECONDS);
        OkHttpClient okHttpClient = new OkHttpClient(builder);
        Request.Builder builder2 = new Request.Builder();
        builder2.g(sg.k.V0(str).toString());
        builder2.f(requestBody$Companion$toRequestBody$2B);
        Response responseA = okHttpClient.b(builder2.a()).a();
        try {
            boolean zI = responseA.I();
            responseA.close();
            return zI;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                v6.a.e(responseA, th2);
                throw th3;
            }
        }
    }

    public static final void b(Context context, String str, r5 r5Var, kg.c cVar) {
        synchronized (f30846c) {
            cVar.invoke(r5Var);
            context.getSharedPreferences("premium_server_tools", 0).edit().putString(str + ".stats", r5Var.f30992a.toString()).apply();
        }
    }

    public static void c(Context c10, String id2) {
        kotlin.jvm.internal.m.f(c10, "c");
        kotlin.jvm.internal.m.f(id2, "id");
        String strConcat = "premium_start_".concat(id2);
        String str = d(c10, id2).f30799a;
        s5.p pVarD = s5.p.d(c10);
        if (sg.k.s0(str) || !f(str)) {
            pVarD.c(strConcat);
            return;
        }
        List listH0 = sg.k.H0(str, new String[]{":"});
        ArrayList arrayList = new ArrayList(wf.n.T(listH0, 10));
        Iterator it = listH0.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(Integer.parseInt((String) it.next())));
        }
        int iIntValue = ((Number) arrayList.get(0)).intValue();
        int iIntValue2 = ((Number) arrayList.get(1)).intValue();
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, iIntValue);
        calendar.set(12, iIntValue2);
        calendar.set(13, 0);
        if (calendar.getTimeInMillis() <= System.currentTimeMillis() + ((long) 30000)) {
            calendar.add(5, 1);
        }
        r5.x xVar = (r5.x) new r5.x(PremiumStartWorker.class).f(calendar.getTimeInMillis() - System.currentTimeMillis(), TimeUnit.MILLISECONDS);
        vf.g[] gVarArr = {new vf.g("id", id2)};
        r.b bVar = new r.b(1);
        vf.g gVar = gVarArr[0];
        bVar.b(gVar.f34446b, (String) gVar.f34445a);
        pVarD.b(strConcat, 1, (r5.y) ((r5.x) xVar.g(bVar.a())).a());
    }

    public static l3 d(Context c10, String id2) {
        kotlin.jvm.internal.m.f(c10, "c");
        kotlin.jvm.internal.m.f(id2, "id");
        SharedPreferences sharedPreferences = c10.getSharedPreferences("premium_server_tools", 0);
        String string = sharedPreferences.getString(id2.concat(".start"), "");
        kotlin.jvm.internal.m.c(string);
        String string2 = sharedPreferences.getString(id2.concat(".stop"), "");
        kotlin.jvm.internal.m.c(string2);
        String string3 = sharedPreferences.getString(id2.concat(".hook"), "");
        kotlin.jvm.internal.m.c(string3);
        return new l3(string, string2, string3);
    }

    public static q5 e(Context c10, String id2, long j) {
        kotlin.jvm.internal.m.f(c10, "c");
        kotlin.jvm.internal.m.f(id2, "id");
        r5 r5VarD = c.d(c10.getSharedPreferences("premium_server_tools", 0).getString(id2.concat(".stats"), "{}"));
        JSONObject jSONObject = r5VarD.f30992a;
        JSONObject jSONObjectD = r5VarD.d();
        Iterator<String> itKeys = jSONObjectD.keys();
        kotlin.jvm.internal.m.e(itKeys, "keys(...)");
        List listK = rg.l.K(new rg.b(rg.l.H(rg.l.B(itKeys), new u7(jSONObjectD, 1)), new w(new w(new v(3), 4), 3), 2));
        LocalDate localDate = Instant.ofEpochMilli(j).atZone(r5VarD.f30993b).toLocalDate();
        pg.e eVar = new pg.e(6, 0, -1);
        ArrayList arrayList = new ArrayList(wf.n.T(eVar, 10));
        pg.f it = eVar.iterator();
        while (it.f29952c) {
            LocalDate localDateMinusDays = localDate.minusDays(it.nextInt());
            kotlin.jvm.internal.m.c(localDateMinusDays);
            JSONArray jSONArrayOptJSONArray = r5VarD.c().optJSONArray(localDateMinusDays.toString());
            arrayList.add(new o5(localDateMinusDays, jSONArrayOptJSONArray != null ? jSONArrayOptJSONArray.length() : 0));
        }
        long jOptLong = jSONObject.optLong("upMs");
        long j10 = jOptLong >= 0 ? jOptLong : 0L;
        int iOptInt = jSONObject.optInt("runs");
        int i4 = iOptInt < 0 ? 0 : iOptInt;
        int iOptInt2 = jSONObject.optInt("peak");
        return new q5(j10, i4, iOptInt2 < 0 ? 0 : iOptInt2, jSONObject.optLong("peakAt"), arrayList, listK);
    }

    public static boolean f(String value) {
        kotlin.jvm.internal.m.f(value, "value");
        return sg.k.s0(value) || f30845b.e(value);
    }

    public static boolean g(String value) {
        kotlin.jvm.internal.m.f(value, "value");
        if (sg.k.s0(value)) {
            return true;
        }
        Pattern patternCompile = Pattern.compile("https://(discord\\.com|discordapp\\.com|ptb\\.discord\\.com|canary\\.discord\\.com)/api/webhooks/\\d+/[A-Za-z0-9_-]+");
        kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
        String input = sg.k.V0(value).toString();
        kotlin.jvm.internal.m.f(input, "input");
        return patternCompile.matcher(input).matches();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object h(Context context, String str, String str2, xg.r0 r0Var, xg.f1 f1Var, df.p2 p2Var, af.i iVar, df.y2 y2Var, cg.c cVar) {
        m3 m3Var;
        if (cVar instanceof m3) {
            m3Var = (m3) cVar;
            int i4 = m3Var.f30828c;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                m3Var.f30828c = i4 - Integer.MIN_VALUE;
            } else {
                m3Var = new m3(this, cVar);
            }
        } else {
            m3Var = new m3(this, cVar);
        }
        Object objM = m3Var.f30826a;
        bg.a aVar = bg.a.f2840a;
        int i10 = m3Var.f30828c;
        if (i10 == 0) {
            cf.n5.y(objM);
            lf.k2 k2Var = new lf.k2(context, str, r0Var, f1Var, p2Var, iVar, str2, y2Var, null);
            m3Var.f30828c = 1;
            objM = ug.e0.m(k2Var, m3Var);
            if (objM == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cf.n5.y(objM);
        }
        return vf.r.f34459a;
    }
}
