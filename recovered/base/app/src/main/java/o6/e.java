package o6;

import android.graphics.Bitmap;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.m;
import okhttp3.CacheControl;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Request;
import okhttp3.internal.http.DatesKt;
import sg.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Request f28558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f28559b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Date f28560c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f28561d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Date f28562e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f28563f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Date f28564g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f28565h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f28566i;
    public final String j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f28567k;

    public e(Request request, c cVar) {
        int i4;
        this.f28558a = request;
        this.f28559b = cVar;
        this.f28567k = -1;
        if (cVar != null) {
            this.f28565h = cVar.f28554c;
            this.f28566i = cVar.f28555d;
            Headers headers = cVar.f28557f;
            int size = headers.size();
            for (int i10 = 0; i10 < size; i10++) {
                String strD = headers.d(i10);
                if (r.R(strD, "Date")) {
                    String strA = headers.a("Date");
                    this.f28560c = strA != null ? DatesKt.a(strA) : null;
                    this.f28561d = headers.g(i10);
                } else if (r.R(strD, "Expires")) {
                    String strA2 = headers.a("Expires");
                    this.f28564g = strA2 != null ? DatesKt.a(strA2) : null;
                } else if (r.R(strD, "Last-Modified")) {
                    String strA3 = headers.a("Last-Modified");
                    this.f28562e = strA3 != null ? DatesKt.a(strA3) : null;
                    this.f28563f = headers.g(i10);
                } else if (r.R(strD, "ETag")) {
                    this.j = headers.g(i10);
                } else if (r.R(strD, "Age")) {
                    String strG = headers.g(i10);
                    Bitmap.Config[] configArr = t6.e.f32838a;
                    Long lC0 = r.c0(strG);
                    if (lC0 != null) {
                        long jLongValue = lC0.longValue();
                        i4 = jLongValue > 2147483647L ? Integer.MAX_VALUE : jLongValue < 0 ? 0 : (int) jLongValue;
                    } else {
                        i4 = -1;
                    }
                    this.f28567k = i4;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00d5  */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Object, vf.d] */
    public final f a() {
        long time;
        int i4;
        Request request = this.f28558a;
        Headers headers = request.f29017c;
        HttpUrl httpUrl = request.f29015a;
        c cVar = this.f28559b;
        if (cVar == null) {
            return new f(request, null);
        }
        ?? r7 = cVar.f28552a;
        if (httpUrl.j && !cVar.f28556e) {
            return new f(request, null);
        }
        CacheControl cacheControl = (CacheControl) r7.getValue();
        if (request.a().f28863b || ((CacheControl) r7.getValue()).f28863b || m.a(cVar.f28557f.a("Vary"), "*")) {
            return new f(request, null);
        }
        CacheControl cacheControlA = request.a();
        if (!cacheControlA.f28862a) {
            String str = "If-Modified-Since";
            if (headers.a("If-Modified-Since") == null && headers.a("If-None-Match") == null) {
                long time2 = this.f28566i;
                Date date = this.f28560c;
                long jMax = date != null ? Math.max(0L, time2 - date.getTime()) : 0L;
                long millis = 0;
                int i10 = this.f28567k;
                if (i10 != -1) {
                    jMax = Math.max(jMax, TimeUnit.SECONDS.toMillis(i10));
                }
                long time3 = this.f28565h;
                long jLongValue = jMax + (time2 - time3) + (((Number) t6.m.f32861a.invoke()).longValue() - time2);
                int i11 = ((CacheControl) r7.getValue()).f28864c;
                Date date2 = this.f28562e;
                if (i11 != -1) {
                    time = TimeUnit.SECONDS.toMillis(i11);
                } else {
                    Date date3 = this.f28564g;
                    if (date3 != null) {
                        if (date != 0) {
                            time2 = date.getTime();
                        }
                        time = date3.getTime() - time2;
                        if (time <= 0) {
                            time = 0;
                        }
                    } else if (date2 == null || httpUrl.g() != null) {
                        time = 0;
                    } else {
                        if (date != 0) {
                            time3 = date.getTime();
                        }
                        long time4 = time3 - date2.getTime();
                        if (time4 > 0) {
                            time = time4 / ((long) 10);
                        } else {
                            time = 0;
                        }
                    }
                }
                int i12 = cacheControlA.f28864c;
                if (i12 != -1) {
                    time = Math.min(time, TimeUnit.SECONDS.toMillis(i12));
                }
                int i13 = cacheControlA.f28870i;
                long millis2 = i13 != -1 ? TimeUnit.SECONDS.toMillis(i13) : 0L;
                if (!cacheControl.f28868g && (i4 = cacheControlA.f28869h) != -1) {
                    millis = TimeUnit.SECONDS.toMillis(i4);
                }
                if (!cacheControl.f28862a && jLongValue + millis2 < time + millis) {
                    return new f(null, cVar);
                }
                String str2 = this.j;
                if (str2 != null) {
                    str = "If-None-Match";
                } else if (date2 != null) {
                    str2 = this.f28563f;
                    m.c(str2);
                } else {
                    if (date == null) {
                        return new f(request, null);
                    }
                    str2 = this.f28561d;
                    m.c(str2);
                }
                Request.Builder builderB = request.b();
                builderB.f29023c.a(str, str2);
                return new f(builderB.a(), cVar);
            }
        }
        return new f(request, null);
    }
}
