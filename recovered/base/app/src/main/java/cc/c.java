package cc;

import android.net.TrafficStats;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import bb.p;
import cb.k;
import cf.n5;
import com.google.android.gms.internal.ads.zu;
import com.google.android.gms.internal.p000firebaseauthapi.j7;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;
import w8.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c implements d {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Object f3130m = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ra.e f3131a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ec.c f3132b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j7 f3133c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j f3134d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p f3135e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h f3136f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f3137g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ExecutorService f3138h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final k f3139i;
    public String j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final HashSet f3140k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f3141l;

    static {
        new AtomicInteger(1);
    }

    public c(ra.e eVar, bc.b bVar, ExecutorService executorService, k kVar) {
        eVar.a();
        ec.c cVar = new ec.c(eVar.f31526a, bVar);
        j7 j7Var = new j7(eVar, 2);
        if (zb.d.f37143c == null) {
            zb.d.f37143c = new zb.d(19);
        }
        zb.d dVar = zb.d.f37143c;
        if (j.f3149d == null) {
            j.f3149d = new j(dVar);
        }
        j jVar = j.f3149d;
        p pVar = new p(new bb.d(eVar, 2));
        h hVar = new h();
        this.f3137g = new Object();
        this.f3140k = new HashSet();
        this.f3141l = new ArrayList();
        this.f3131a = eVar;
        this.f3132b = cVar;
        this.f3133c = j7Var;
        this.f3134d = jVar;
        this.f3135e = pVar;
        this.f3136f = hVar;
        this.f3138h = executorService;
        this.f3139i = kVar;
    }

    public final void a() {
        dc.b bVarI;
        synchronized (f3130m) {
            try {
                ra.e eVar = this.f3131a;
                eVar.a();
                zu zuVarK = zu.k(eVar.f31526a);
                try {
                    bVarI = this.f3133c.I();
                    int i4 = bVarI.f19509b;
                    boolean z2 = true;
                    if (i4 != 2 && i4 != 1) {
                        z2 = false;
                    }
                    if (z2) {
                        String strF = f(bVarI);
                        j7 j7Var = this.f3133c;
                        dc.a aVarA = bVarI.a();
                        aVarA.f19499a = strF;
                        aVarA.f19500b = 3;
                        bVarI = aVarA.a();
                        j7Var.D(bVarI);
                    }
                    if (zuVarK != null) {
                        zuVarK.p();
                    }
                } catch (Throwable th2) {
                    if (zuVarK != null) {
                        zuVarK.p();
                    }
                    throw th2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        i(bVarI);
        this.f3139i.execute(new b(this, 2));
    }

    public final dc.b b(dc.b bVar) throws e {
        int i4;
        ec.b bVar2;
        ec.b bVarF;
        ec.c cVar = this.f3132b;
        ra.e eVar = this.f3131a;
        eVar.a();
        String str = eVar.f31528c.f31540a;
        String str2 = bVar.f19508a;
        ra.e eVar2 = this.f3131a;
        eVar2.a();
        String str3 = eVar2.f31528c.f31547h;
        String str4 = bVar.f19511d;
        ec.d dVar = cVar.f20858c;
        if (!dVar.a()) {
            throw new e("Firebase Installations Service is unavailable. Please try again later.");
        }
        URL urlA = ec.c.a("projects/" + str3 + "/installations/" + str2 + "/authTokens:generate");
        int i10 = 0;
        while (true) {
            if (i10 > 1) {
                throw new e("Firebase Installations Service is unavailable. Please try again later.");
            }
            TrafficStats.setThreadStatsTag(32771);
            HttpURLConnection httpURLConnectionC = cVar.c(urlA, str);
            try {
                try {
                    httpURLConnectionC.setRequestMethod("POST");
                    httpURLConnectionC.addRequestProperty("Authorization", "FIS_v2 " + str4);
                    httpURLConnectionC.setDoOutput(true);
                    ec.c.h(httpURLConnectionC);
                    int responseCode = httpURLConnectionC.getResponseCode();
                    dVar.b(responseCode);
                    if (responseCode >= 200 && responseCode < 300) {
                        bVarF = ec.c.f(httpURLConnectionC);
                        httpURLConnectionC.disconnect();
                        TrafficStats.clearThreadStatsTag();
                        break;
                    }
                    ec.c.b(httpURLConnectionC, null, str, str3);
                    i4 = i10;
                    try {
                        if (responseCode == 401 || responseCode == 404) {
                            if (((byte) (0 | 1)) != 1) {
                                throw new IllegalStateException("Missing required properties: tokenExpirationTimestamp");
                            }
                            bVar2 = new ec.b(null, 0L, 3);
                        } else {
                            if (responseCode == 429) {
                                throw new e("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                            }
                            if (responseCode < 500 || responseCode >= 600) {
                                Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                                if (((byte) (0 | 1)) != 1) {
                                    throw new IllegalStateException("Missing required properties: tokenExpirationTimestamp");
                                }
                                bVar2 = new ec.b(null, 0L, 2);
                            }
                            httpURLConnectionC.disconnect();
                            TrafficStats.clearThreadStatsTag();
                            i10 = i4 + 1;
                        }
                        httpURLConnectionC.disconnect();
                        TrafficStats.clearThreadStatsTag();
                        bVarF = bVar2;
                        break;
                    } catch (IOException | AssertionError unused) {
                    }
                } catch (Throwable th2) {
                    httpURLConnectionC.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    throw th2;
                }
            } catch (IOException | AssertionError unused2) {
                i4 = i10;
            }
        }
        int iD = t.f.d(bVarF.f20853c);
        if (iD != 0) {
            if (iD == 1) {
                dc.a aVarA = bVar.a();
                aVarA.f19505g = "BAD CONFIG";
                aVarA.f19500b = 5;
                return aVarA.a();
            }
            if (iD != 2) {
                throw new e("Firebase Installations Service is unavailable. Please try again later.");
            }
            synchronized (this) {
                this.j = null;
            }
            dc.a aVarA2 = bVar.a();
            aVarA2.f19500b = 2;
            return aVarA2.a();
        }
        String str5 = bVarF.f20851a;
        long j = bVarF.f20852b;
        j jVar = this.f3134d;
        jVar.getClass();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        jVar.f3150a.getClass();
        long seconds = timeUnit.toSeconds(System.currentTimeMillis());
        dc.a aVarA3 = bVar.a();
        aVarA3.f19501c = str5;
        aVarA3.f19503e = j;
        byte b10 = (byte) (aVarA3.f19506h | 1);
        aVarA3.f19504f = seconds;
        aVarA3.f19506h = (byte) (b10 | 2);
        return aVarA3.a();
    }

    public final Task c() {
        String str;
        e();
        synchronized (this) {
            str = this.j;
        }
        if (str != null) {
            return Tasks.forResult(str);
        }
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        g gVar = new g(taskCompletionSource);
        synchronized (this.f3137g) {
            this.f3141l.add(gVar);
        }
        Task task = taskCompletionSource.getTask();
        this.f3138h.execute(new b(this, 0));
        return task;
    }

    public final Task d() {
        e();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        f fVar = new f(this.f3134d, taskCompletionSource);
        synchronized (this.f3137g) {
            this.f3141l.add(fVar);
        }
        Task task = taskCompletionSource.getTask();
        this.f3138h.execute(new b(this, 1));
        return task;
    }

    public final void e() {
        ra.e eVar = this.f3131a;
        eVar.a();
        z.f(eVar.f31528c.f31541b, "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        eVar.a();
        z.f(eVar.f31528c.f31547h, "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        eVar.a();
        z.f(eVar.f31528c.f31540a, "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        eVar.a();
        String str = eVar.f31528c.f31541b;
        Pattern pattern = j.f3148c;
        z.a("Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.", str.contains(":"));
        eVar.a();
        z.a("Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.", j.f3148c.matcher(eVar.f31528c.f31540a).matches());
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0036  */
    /* JADX WARN: Code duplicated, block: B:11:0x0038  */
    /* JADX WARN: Code duplicated, block: B:14:0x0045  */
    /* JADX WARN: Code duplicated, block: B:25:0x0075  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:39:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:6:0x001c  */
    /* JADX WARN: Code duplicated, block: B:8:0x0021  */
    public final String f(dc.b bVar) {
        rb.b bVar2;
        String strEncodeToString;
        String str;
        String str2;
        PublicKey publicKeyGeneratePublic;
        ra.e eVar = this.f3131a;
        eVar.a();
        String str3 = eVar.f31527b;
        boolean zEquals = str3.equals("CHIME_ANDROID_SDK");
        h hVar = this.f3136f;
        if (!zEquals) {
            eVar.a();
            if ("[DEFAULT]".equals(str3)) {
                if (bVar.f19509b == 1) {
                    bVar2 = ((dc.c) this.f3135e.get()).f19518a;
                    strEncodeToString = null;
                    str = (String) bVar2.b(dc.c.f19516d, null);
                    if (str != null) {
                        strEncodeToString = str;
                    } else {
                        str2 = (String) bVar2.b(dc.c.f19515c, null);
                        if (str2 != null) {
                            try {
                                publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str2, 8)));
                            } catch (IllegalArgumentException | NoSuchAlgorithmException | InvalidKeySpecException e10) {
                                Log.w("ContentValues", "Invalid key stored " + e10);
                                publicKeyGeneratePublic = null;
                            }
                            if (publicKeyGeneratePublic != null) {
                                try {
                                    byte[] bArrDigest = MessageDigest.getInstance("SHA1").digest(publicKeyGeneratePublic.getEncoded());
                                    bArrDigest[0] = (byte) (((bArrDigest[0] & 15) + 112) & 255);
                                    strEncodeToString = Base64.encodeToString(bArrDigest, 0, 8, 11);
                                } catch (NoSuchAlgorithmException unused) {
                                    Log.w("ContentValues", "Unexpected error, device missing required algorithms");
                                }
                            }
                        }
                    }
                    if (TextUtils.isEmpty(strEncodeToString)) {
                        return strEncodeToString;
                    }
                    hVar.getClass();
                    return h.a();
                }
            }
        } else if (bVar.f19509b == 1) {
            bVar2 = ((dc.c) this.f3135e.get()).f19518a;
            strEncodeToString = null;
            str = (String) bVar2.b(dc.c.f19516d, null);
            if (str != null) {
                strEncodeToString = str;
            } else {
                str2 = (String) bVar2.b(dc.c.f19515c, null);
                if (str2 != null) {
                    publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str2, 8)));
                    if (publicKeyGeneratePublic != null) {
                        byte[] bArrDigest2 = MessageDigest.getInstance("SHA1").digest(publicKeyGeneratePublic.getEncoded());
                        bArrDigest2[0] = (byte) (((bArrDigest2[0] & 15) + 112) & 255);
                        strEncodeToString = Base64.encodeToString(bArrDigest2, 0, 8, 11);
                    }
                }
            }
            if (TextUtils.isEmpty(strEncodeToString)) {
                return strEncodeToString;
            }
            hVar.getClass();
            return h.a();
        }
        hVar.getClass();
        return h.a();
    }

    public final dc.b g(dc.b bVar) throws e {
        ec.a aVarE;
        String str = bVar.f19508a;
        String string = null;
        if (str != null && str.length() == 11) {
            dc.c cVar = (dc.c) this.f3135e.get();
            cVar.getClass();
            for (String str2 : dc.c.f19517e) {
                String str3 = (String) cVar.f19518a.b(n5.w("|T|" + cVar.f19519b + "|" + str2), null);
                if (str3 != null && !str3.isEmpty()) {
                    if (!str3.startsWith("{")) {
                        string = str3;
                        break;
                    }
                    try {
                        string = new JSONObject(str3).getString("token");
                        break;
                    } catch (JSONException unused) {
                        break;
                    }
                }
            }
        }
        ra.e eVar = this.f3131a;
        eVar.a();
        String str4 = eVar.f31528c.f31540a;
        eVar.a();
        String str5 = eVar.f31528c.f31547h;
        eVar.a();
        String str6 = eVar.f31528c.f31541b;
        ec.c cVar2 = this.f3132b;
        ec.d dVar = cVar2.f20858c;
        if (!dVar.a()) {
            throw new e("Firebase Installations Service is unavailable. Please try again later.");
        }
        URL urlA = ec.c.a("projects/" + str5 + "/installations");
        int i4 = 0;
        while (true) {
            if (i4 > 1) {
                throw new e("Firebase Installations Service is unavailable. Please try again later.");
            }
            TrafficStats.setThreadStatsTag(32769);
            HttpURLConnection httpURLConnectionC = cVar2.c(urlA, str4);
            try {
                try {
                    httpURLConnectionC.setRequestMethod("POST");
                    httpURLConnectionC.setDoOutput(true);
                    if (string != null) {
                        httpURLConnectionC.addRequestProperty("x-goog-fis-android-iid-migration-auth", string);
                    }
                    ec.c.g(httpURLConnectionC, str, str6);
                    int responseCode = httpURLConnectionC.getResponseCode();
                    dVar.b(responseCode);
                    if (responseCode >= 200 && responseCode < 300) {
                        aVarE = ec.c.e(httpURLConnectionC);
                        httpURLConnectionC.disconnect();
                        TrafficStats.clearThreadStatsTag();
                        break;
                    }
                    ec.c.b(httpURLConnectionC, str6, str4, str5);
                    if (responseCode == 429) {
                        throw new e("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                    }
                    if (responseCode < 500 || responseCode >= 600) {
                        Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                        ec.a aVar = new ec.a(null, null, null, null, 2);
                        httpURLConnectionC.disconnect();
                        TrafficStats.clearThreadStatsTag();
                        aVarE = aVar;
                        break;
                    }
                    httpURLConnectionC.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    i4++;
                } catch (IOException | AssertionError unused2) {
                }
            } catch (Throwable th2) {
                httpURLConnectionC.disconnect();
                TrafficStats.clearThreadStatsTag();
                throw th2;
            }
        }
        int iD = t.f.d(aVarE.f20850e);
        if (iD != 0) {
            if (iD != 1) {
                throw new e("Firebase Installations Service is unavailable. Please try again later.");
            }
            dc.a aVarA = bVar.a();
            aVarA.f19505g = "BAD CONFIG";
            aVarA.f19500b = 5;
            return aVarA.a();
        }
        String str7 = aVarE.f20847b;
        String str8 = aVarE.f20848c;
        j jVar = this.f3134d;
        jVar.getClass();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        jVar.f3150a.getClass();
        long seconds = timeUnit.toSeconds(System.currentTimeMillis());
        ec.b bVar2 = aVarE.f20849d;
        String str9 = bVar2.f20851a;
        long j = bVar2.f20852b;
        dc.a aVarA2 = bVar.a();
        aVarA2.f19499a = str7;
        aVarA2.f19500b = 4;
        aVarA2.f19501c = str9;
        aVarA2.f19502d = str8;
        aVarA2.f19503e = j;
        byte b10 = (byte) (aVarA2.f19506h | 1);
        aVarA2.f19504f = seconds;
        aVarA2.f19506h = (byte) (b10 | 2);
        return aVarA2.a();
    }

    public final void h(Exception exc) {
        synchronized (this.f3137g) {
            try {
                Iterator it = this.f3141l.iterator();
                while (it.hasNext()) {
                    if (((i) it.next()).b(exc)) {
                        it.remove();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void i(dc.b bVar) {
        synchronized (this.f3137g) {
            try {
                Iterator it = this.f3141l.iterator();
                while (it.hasNext()) {
                    if (((i) it.next()).a(bVar)) {
                        it.remove();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
