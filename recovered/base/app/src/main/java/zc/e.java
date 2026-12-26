package zc;

import android.text.format.DateUtils;
import bb.r;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.remoteconfig.internal.ConfigFetchHttpClient;
import java.net.HttpURLConnection;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final long f37172i = TimeUnit.HOURS.toSeconds(12);
    public static final int[] j = {2, 4, 8, 16, 32, 64, 128, 256};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final cc.d f37173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final bc.b f37174b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Executor f37175c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Random f37176d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f37177e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ConfigFetchHttpClient f37178f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final j f37179g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Map f37180h;

    public e(cc.d dVar, bc.b bVar, Executor executor, Random random, b bVar2, ConfigFetchHttpClient configFetchHttpClient, j jVar, HashMap map) {
        this.f37173a = dVar;
        this.f37174b = bVar;
        this.f37175c = executor;
        this.f37176d = random;
        this.f37177e = bVar2;
        this.f37178f = configFetchHttpClient;
        this.f37179g = jVar;
        this.f37180h = map;
    }

    public final d a(String str, String str2, Date date, HashMap map) throws yc.c, yc.e, yc.f {
        String str3;
        try {
            HttpURLConnection httpURLConnectionB = this.f37178f.b();
            ConfigFetchHttpClient configFetchHttpClient = this.f37178f;
            HashMap mapD = d();
            String string = this.f37179g.f37211a.getString("last_fetch_etag", null);
            va.b bVar = (va.b) this.f37174b.get();
            d dVarFetch = configFetchHttpClient.fetch(httpURLConnectionB, str, str2, mapD, string, map, bVar != null ? (Long) ((va.c) bVar).f34265a.f18180a.a(null, null, true).get("_fot") : null, date, this.f37179g.b());
            c cVar = dVarFetch.f37170b;
            if (cVar != null) {
                j jVar = this.f37179g;
                long j10 = cVar.f37167f;
                synchronized (jVar.f37212b) {
                    jVar.f37211a.edit().putLong("last_template_version", j10).apply();
                }
            }
            String str4 = dVarFetch.f37171c;
            if (str4 != null) {
                j jVar2 = this.f37179g;
                synchronized (jVar2.f37212b) {
                    jVar2.f37211a.edit().putString("last_fetch_etag", str4).apply();
                }
            }
            this.f37179g.d(0, j.f37210f);
            return dVarFetch;
        } catch (yc.f e10) {
            int i4 = e10.f36567b;
            j jVar3 = this.f37179g;
            if (i4 == 429 || i4 == 502 || i4 == 503 || i4 == 504) {
                int i10 = jVar3.a().f37207a + 1;
                TimeUnit timeUnit = TimeUnit.MINUTES;
                int[] iArr = j;
                long millis = timeUnit.toMillis(iArr[Math.min(i10, iArr.length) - 1]);
                jVar3.d(i10, new Date(date.getTime() + (millis / 2) + ((long) this.f37176d.nextInt((int) millis))));
            }
            i iVarA = jVar3.a();
            int i11 = e10.f36567b;
            if (iVarA.f37207a > 1 || i11 == 429) {
                iVarA.f37208b.getTime();
                throw new yc.e("Fetch was throttled.");
            }
            if (i11 == 401) {
                str3 = "The request did not have the required credentials. Please make sure your google-services.json is valid.";
            } else if (i11 == 403) {
                str3 = "The user is not authorized to access the project. Please make sure you are using the API key that corresponds to your Firebase project.";
            } else {
                if (i11 == 429) {
                    throw new yc.c("The throttled response from the server was not handled correctly by the FRC SDK.");
                }
                if (i11 != 500) {
                    switch (i11) {
                        case 502:
                        case 503:
                        case 504:
                            str3 = "The server is unavailable. Please try again later.";
                            break;
                        default:
                            str3 = "The server returned an unexpected error.";
                            break;
                    }
                } else {
                    str3 = "There was an internal server error.";
                }
            }
            throw new yc.f(e10.f36567b, "Fetch failed: ".concat(str3), e10);
        }
    }

    public final Task b(Task task, long j10, HashMap map) {
        Task taskContinueWithTask;
        boolean zBefore;
        Date date = new Date(System.currentTimeMillis());
        boolean zIsSuccessful = task.isSuccessful();
        j jVar = this.f37179g;
        if (zIsSuccessful) {
            Date date2 = new Date(jVar.f37211a.getLong("last_fetch_time_in_millis", -1L));
            if (date2.equals(j.f37209e)) {
                zBefore = false;
            } else {
                zBefore = date.before(new Date(TimeUnit.SECONDS.toMillis(j10) + date2.getTime()));
            }
            if (zBefore) {
                return Tasks.forResult(new d(2, null, null));
            }
        }
        Date date3 = jVar.a().f37208b;
        Date date4 = date.before(date3) ? date3 : null;
        Executor executor = this.f37175c;
        if (date4 != null) {
            String str = "Fetch is throttled. Please wait before calling fetch again: " + DateUtils.formatElapsedTime(TimeUnit.MILLISECONDS.toSeconds(date4.getTime() - date.getTime()));
            date4.getTime();
            taskContinueWithTask = Tasks.forException(new yc.e(str));
        } else {
            cc.c cVar = (cc.c) this.f37173a;
            Task taskC = cVar.c();
            Task taskD = cVar.d();
            taskContinueWithTask = Tasks.whenAllComplete((Task<?>[]) new Task[]{taskC, taskD}).continueWithTask(executor, new n3.c(this, taskC, taskD, date, map, 3));
        }
        return taskContinueWithTask.continueWithTask(executor, new r(12, this, date));
    }

    public final Task c(int i4) {
        HashMap map = new HashMap(this.f37180h);
        map.put("X-Firebase-RC-Fetch-Type", "REALTIME/" + i4);
        return this.f37177e.b().continueWithTask(this.f37175c, new r(13, this, map));
    }

    public final HashMap d() {
        HashMap map = new HashMap();
        va.b bVar = (va.b) this.f37174b.get();
        if (bVar != null) {
            for (Map.Entry entry : ((va.c) bVar).f34265a.f18180a.a(null, null, false).entrySet()) {
                map.put((String) entry.getKey(), entry.getValue().toString());
            }
        }
        return map;
    }
}
