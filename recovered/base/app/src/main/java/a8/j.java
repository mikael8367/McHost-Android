package a8;

import android.util.JsonWriter;
import com.unity3d.ads.metadata.MediationMetaData;
import java.io.IOException;
import java.io.StringWriter;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f299c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f300d = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f302a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f298b = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final HashSet f301e = new HashSet(Arrays.asList(new String[0]));

    public j() {
        this.f302a = !c() ? new ArrayList() : Arrays.asList("network_request_".concat(String.valueOf(UUID.randomUUID().toString())));
    }

    public static boolean c() {
        boolean z2;
        synchronized (f298b) {
            try {
                z2 = false;
                if (f299c && f300d) {
                    z2 = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z2;
    }

    public static void d(JsonWriter jsonWriter, Map map) {
        if (map == null) {
            return;
        }
        jsonWriter.name("headers").beginArray();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            if (!f301e.contains(str)) {
                if (!(entry.getValue() instanceof List)) {
                    if (!(entry.getValue() instanceof String)) {
                        m.c("Connection headers should be either Map<String, String> or Map<String, List<String>>");
                        break;
                    }
                    jsonWriter.beginObject();
                    jsonWriter.name(MediationMetaData.KEY_NAME).value(str);
                    jsonWriter.name("value").value((String) entry.getValue());
                    jsonWriter.endObject();
                } else {
                    for (String str2 : (List) entry.getValue()) {
                        jsonWriter.beginObject();
                        jsonWriter.name(MediationMetaData.KEY_NAME).value(str);
                        jsonWriter.name("value").value(str2);
                        jsonWriter.endObject();
                    }
                }
            }
        }
        jsonWriter.endArray();
    }

    public final void a(HttpURLConnection httpURLConnection, byte[] bArr) {
        if (c()) {
            e("onNetworkRequest", new we.m(new String(httpURLConnection.getURL().toString()), new String(httpURLConnection.getRequestMethod()), httpURLConnection.getRequestProperties() == null ? null : new HashMap(httpURLConnection.getRequestProperties()), bArr));
        }
    }

    public final void b(HttpURLConnection httpURLConnection, int i4) {
        if (c()) {
            String responseMessage = null;
            e("onNetworkResponse", new g(i4, httpURLConnection.getHeaderFields() == null ? null : new HashMap(httpURLConnection.getHeaderFields()), 0));
            if (i4 < 200 || i4 >= 300) {
                try {
                    responseMessage = httpURLConnection.getResponseMessage();
                } catch (IOException e10) {
                    m.f("Can not get error message from error HttpURLConnection\n".concat(String.valueOf(e10.getMessage())));
                }
                e("onNetworkRequestError", new h(responseMessage, 0));
            }
        }
    }

    public final void e(String str, i iVar) {
        StringWriter stringWriter = new StringWriter();
        JsonWriter jsonWriter = new JsonWriter(stringWriter);
        try {
            jsonWriter.beginObject();
            jsonWriter.name("timestamp").value(System.currentTimeMillis());
            jsonWriter.name("event").value(str);
            jsonWriter.name("components").beginArray();
            Iterator it = this.f302a.iterator();
            while (it.hasNext()) {
                jsonWriter.value((String) it.next());
            }
            jsonWriter.endArray();
            iVar.e(jsonWriter);
            jsonWriter.endObject();
            jsonWriter.flush();
            jsonWriter.close();
        } catch (IOException e10) {
            m.d("unable to log", e10);
        }
        String string = stringWriter.toString();
        synchronized (j.class) {
            try {
                m.e("GMA Debug BEGIN");
                int i4 = 0;
                while (i4 < string.length()) {
                    int i10 = i4 + 4000;
                    m.e("GMA Debug CONTENT ".concat(String.valueOf(string.substring(i4, Math.min(i10, string.length())))));
                    i4 = i10;
                }
                m.e("GMA Debug FINISH");
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
