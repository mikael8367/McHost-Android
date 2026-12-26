package zc;

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;
import com.google.android.gms.internal.ads.uj0;
import com.unity3d.ads.core.domain.AndroidGetIsModulesInitEnabled;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Random;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;
import x9.h3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int[] f37188s = {2, 4, 8, 16, 32, 64, 128, 256};

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final Pattern f37189t = Pattern.compile("^[^:]+:([0-9]+):(android|ios|web):([0-9a-f]+)");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashSet f37190a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f37192c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public HttpURLConnection f37195f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public uj0 f37196g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ScheduledExecutorService f37197h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final e f37198i;
    public final ra.e j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final cc.d f37199k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final b f37200l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Context f37201m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String f37202n;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final j f37205q;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f37191b = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Random f37203o = new Random();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final b9.a f37204p = b9.a.f2197a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f37193d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f37194e = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Object f37206r = new Object();

    public h(ra.e eVar, cc.d dVar, e eVar2, b bVar, Context context, String str, LinkedHashSet linkedHashSet, j jVar, ScheduledExecutorService scheduledExecutorService) {
        this.f37190a = linkedHashSet;
        this.f37197h = scheduledExecutorService;
        this.f37192c = Math.max(8 - jVar.c().f37207a, 1);
        this.j = eVar;
        this.f37198i = eVar2;
        this.f37199k = dVar;
        this.f37200l = bVar;
        this.f37201m = context;
        this.f37202n = str;
        this.f37205q = jVar;
    }

    public static boolean d(int i4) {
        return i4 == 408 || i4 == 429 || i4 == 502 || i4 == 503 || i4 == 504;
    }

    public static String f(InputStream inputStream) {
        StringBuilder sb2 = new StringBuilder();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                sb2.append(line);
            }
        } catch (IOException unused) {
            if (sb2.length() == 0) {
                return "Unable to connect to the server, access is forbidden. HTTP status code: 403";
            }
        }
        return sb2.toString();
    }

    public final synchronized boolean a() {
        return (this.f37190a.isEmpty() || this.f37191b || this.f37193d || this.f37194e) ? false : true;
    }

    public final void b(InputStream inputStream, InputStream inputStream2) {
        HttpURLConnection httpURLConnection = this.f37195f;
        if (httpURLConnection != null && !this.f37194e) {
            httpURLConnection.disconnect();
        }
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException e10) {
                Log.d("FirebaseRemoteConfig", "Error closing connection stream.", e10);
            }
        }
        if (inputStream2 != null) {
            try {
                inputStream2.close();
            } catch (IOException e11) {
                Log.d("FirebaseRemoteConfig", "Error closing connection stream.", e11);
            }
        }
    }

    public final String c(String str) {
        ra.e eVar = this.j;
        eVar.a();
        Matcher matcher = f37189t.matcher(eVar.f31528c.f31541b);
        return l.c.j("https://firebaseremoteconfigrealtime.googleapis.com/v1/projects/", matcher.matches() ? matcher.group(1) : null, "/namespaces/", str, ":streamFetchInvalidations");
    }

    public final synchronized void e(long j) {
        try {
            if (a()) {
                int i4 = this.f37192c;
                if (i4 > 0) {
                    this.f37192c = i4 - 1;
                    this.f37197h.schedule(new h3(this, 8), j, TimeUnit.MILLISECONDS);
                } else if (!this.f37194e) {
                    new yc.c("Unable to connect to the server. Check your connection and try again.");
                    g();
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void g() {
        Iterator it = this.f37190a.iterator();
        while (it.hasNext()) {
            ((g) it.next()).a();
        }
    }

    public final synchronized void h() {
        this.f37204p.getClass();
        e(Math.max(0L, this.f37205q.c().f37208b.getTime() - new Date(System.currentTimeMillis()).getTime()));
    }

    public final void i(HttpURLConnection httpURLConnection, String str, String str2) throws IOException {
        String strC;
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("X-Goog-Firebase-Installations-Auth", str2);
        ra.e eVar = this.j;
        eVar.a();
        ra.h hVar = eVar.f31528c;
        httpURLConnection.setRequestProperty("X-Goog-Api-Key", hVar.f31540a);
        Context context = this.f37201m;
        httpURLConnection.setRequestProperty("X-Android-Package", context.getPackageName());
        try {
            byte[] bArrH = b9.b.h(context, context.getPackageName());
            if (bArrH == null) {
                Log.e("FirebaseRemoteConfig", "Could not get fingerprint hash for package: " + context.getPackageName());
                strC = null;
            } else {
                strC = b9.b.c(bArrH);
            }
        } catch (PackageManager.NameNotFoundException unused) {
            Log.i("FirebaseRemoteConfig", "No such package: " + context.getPackageName());
        }
        httpURLConnection.setRequestProperty("X-Android-Cert", strC);
        httpURLConnection.setRequestProperty("X-Google-GFE-Can-Retry", "yes");
        httpURLConnection.setRequestProperty("X-Accept-Response-Streaming", AndroidGetIsModulesInitEnabled.ENABLE_MODULES_INIT_VALUE);
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
        httpURLConnection.setRequestProperty("Accept", "application/json");
        HashMap map = new HashMap();
        eVar.a();
        Matcher matcher = f37189t.matcher(hVar.f31541b);
        map.put("project", matcher.matches() ? matcher.group(1) : null);
        map.put("namespace", this.f37202n);
        map.put("lastKnownVersionNumber", Long.toString(this.f37198i.f37179g.f37211a.getLong("last_template_version", 0L)));
        eVar.a();
        map.put("appId", hVar.f31541b);
        map.put("sdkVersion", "23.1.0");
        map.put("appInstanceId", str);
        byte[] bytes = new JSONObject(map).toString().getBytes("utf-8");
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
        bufferedOutputStream.write(bytes);
        bufferedOutputStream.flush();
        bufferedOutputStream.close();
    }

    public final synchronized uj0 j(HttpURLConnection httpURLConnection) {
        return new uj0(httpURLConnection, this.f37198i, this.f37200l, this.f37190a, new g(this), this.f37197h, this.f37205q);
    }

    public final void k(Date date) {
        j jVar = this.f37205q;
        int i4 = jVar.c().f37207a + 1;
        long millis = TimeUnit.MINUTES.toMillis(f37188s[(i4 < 8 ? i4 : 8) - 1]);
        jVar.e(i4, new Date(date.getTime() + (millis / 2) + ((long) this.f37203o.nextInt((int) millis))));
    }
}
