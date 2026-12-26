package com.google.android.gms.internal.consent_sdk;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.text.TextUtils;
import android.util.JsonReader;
import android.util.JsonWriter;
import android.util.Log;
import android.view.View;
import android.webkit.WebSettings;
import bb.r;
import com.google.android.gms.internal.ads.bc1;
import com.google.android.gms.internal.ads.c10;
import com.google.android.gms.internal.ads.cm;
import com.google.android.gms.internal.ads.hx;
import com.google.android.gms.internal.ads.io0;
import com.google.android.gms.internal.ads.jz0;
import com.google.android.gms.internal.ads.nn0;
import com.google.android.gms.internal.ads.nn1;
import com.google.android.gms.internal.ads.og;
import com.google.android.gms.internal.ads.p20;
import com.google.android.gms.internal.ads.pg0;
import com.google.android.gms.internal.ads.pu1;
import com.google.android.gms.internal.ads.qo0;
import com.google.android.gms.internal.ads.tk0;
import com.google.android.gms.internal.ads.un0;
import com.google.android.gms.internal.ads.vo0;
import com.google.android.gms.internal.ads.wu1;
import com.google.android.gms.internal.ads.wx1;
import com.google.android.gms.internal.ads.zd;
import com.google.android.gms.internal.ads.zl;
import com.unity3d.services.UnityAdsConstants;
import d7.i;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.StringReader;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Scanner;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d {
    public static d j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f15907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f15908b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f15909c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f15910d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f15911e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f15912f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f15913g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f15914h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f15915i;

    public d(Application application) {
        this.f15907a = this;
        y5 y5Var = new y5(application, 8);
        this.f15908b = y5Var;
        b7 b7VarA = b7.a(new f(y5Var, 1));
        this.f15909c = b7VarA;
        b7 b7VarA2 = b7.a(b0.f15896b);
        this.f15910d = b7VarA2;
        b7 b7VarA3 = b7.a(new y5(new c(this), 3));
        this.f15911e = b7VarA3;
        h4 h4Var = new h4(y5Var, b7VarA, 1);
        b7 b7VarA4 = b7.a(new m4(24));
        this.f15912f = b7VarA4;
        g gVar = new g(y5Var, b7VarA, b7.a(new h4(y5Var, b7.a(new f(y5Var, 0)), 0)));
        this.f15915i = gVar;
        b7 b7VarA5 = b7.a(new k9.e(3, b7VarA2, y5Var, b7.a(new f(y5Var, 2))));
        this.f15913g = b7VarA5;
        this.f15914h = b7.a(new ic.v(b7VarA, new c10(y5Var, b7VarA2, b7VarA, b7VarA3, h4Var, new ic.v(b7VarA4, gVar, b7VarA, b7VarA5, 4), b7VarA4, b7VarA5, 2), b7VarA3, b7VarA5, 5));
    }

    public static void d(String str, JSONObject jSONObject) {
        String str2 = str + jSONObject.toString();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", str2, null);
        }
    }

    public static d f(Context context) {
        d dVar;
        synchronized (d.class) {
            try {
                if (j == null) {
                    Application application = (Application) context.getApplicationContext();
                    application.getClass();
                    j = new d(application);
                }
                dVar = j;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return dVar;
    }

    public pb.a a(int i4) {
        pb.a aVar = null;
        try {
            if (!t.f.b(2, i4)) {
                JSONObject jSONObjectQ = ((n6.d) this.f15911e).q();
                if (jSONObjectQ != null) {
                    pb.a aVarU = ((n6.a) this.f15909c).u(jSONObjectQ);
                    d("Loaded cached settings: ", jSONObjectQ);
                    ((oc.b) this.f15910d).getClass();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (t.f.b(3, i4) || aVarU.f29898c >= jCurrentTimeMillis) {
                        try {
                            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                                Log.v("FirebaseCrashlytics", "Returning cached settings.", null);
                            }
                            return aVarU;
                        } catch (Exception e10) {
                            e = e10;
                            aVar = aVarU;
                            Log.e("FirebaseCrashlytics", "Failed to get cached settings", e);
                            return aVar;
                        }
                    }
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", "Cached settings have expired.", null);
                        return null;
                    }
                } else if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "No cached settings data found.", null);
                }
            }
            return null;
        } catch (Exception e11) {
            e = e11;
        }
    }

    public pb.a b() {
        return (pb.a) ((AtomicReference) this.f15914h).get();
    }

    public void c(d7.i iVar, int i4) {
        byte[] bArr;
        long j10;
        e7.a aVar;
        String str;
        e7.a aVar2;
        int i10;
        b7.c cVarF;
        String str2;
        Integer numValueOf;
        d dVar;
        final d dVar2 = this;
        final d7.i iVar2 = iVar;
        byte[] bArr2 = iVar2.f19456b;
        l7.c cVar = (l7.c) dVar2.f15912f;
        e7.g gVarA = ((e7.e) dVar2.f15908b).a(iVar2.f19455a);
        long jMax = 0;
        while (true) {
            final int i11 = 0;
            k7.i iVar3 = (k7.i) cVar;
            if (!((Boolean) iVar3.m0(new l7.b(dVar2) { // from class: j7.f

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ com.google.android.gms.internal.consent_sdk.d f24888b;

                {
                    this.f24888b = dVar2;
                }

                @Override // l7.b
                public final Object a() {
                    Boolean bool;
                    switch (i11) {
                        case 0:
                            i iVar4 = iVar2;
                            k7.i iVar5 = (k7.i) ((k7.d) this.f24888b.f15909c);
                            SQLiteDatabase sQLiteDatabaseK = iVar5.k();
                            sQLiteDatabaseK.beginTransaction();
                            try {
                                Long lI = k7.i.I(sQLiteDatabaseK, iVar4);
                                if (lI == null) {
                                    bool = Boolean.FALSE;
                                } else {
                                    Cursor cursorRawQuery = iVar5.k().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{lI.toString()});
                                    try {
                                        Boolean boolValueOf = Boolean.valueOf(cursorRawQuery.moveToNext());
                                        cursorRawQuery.close();
                                        bool = boolValueOf;
                                    } catch (Throwable th2) {
                                        cursorRawQuery.close();
                                        throw th2;
                                    }
                                }
                                sQLiteDatabaseK.setTransactionSuccessful();
                                sQLiteDatabaseK.endTransaction();
                                return bool;
                            } catch (Throwable th3) {
                                sQLiteDatabaseK.endTransaction();
                                throw th3;
                            }
                        default:
                            k7.i iVar6 = (k7.i) ((k7.d) this.f24888b.f15909c);
                            iVar6.getClass();
                            return (Iterable) iVar6.Q(new r(6, iVar6, iVar2));
                    }
                }
            })).booleanValue()) {
                iVar3.m0(new eb.a(dVar2, iVar2, jMax));
                return;
            }
            final int i12 = 1;
            Iterable iterable = (Iterable) iVar3.m0(new l7.b(dVar2) { // from class: j7.f

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ com.google.android.gms.internal.consent_sdk.d f24888b;

                {
                    this.f24888b = dVar2;
                }

                @Override // l7.b
                public final Object a() {
                    Boolean bool;
                    switch (i12) {
                        case 0:
                            i iVar4 = iVar2;
                            k7.i iVar5 = (k7.i) ((k7.d) this.f24888b.f15909c);
                            SQLiteDatabase sQLiteDatabaseK = iVar5.k();
                            sQLiteDatabaseK.beginTransaction();
                            try {
                                Long lI = k7.i.I(sQLiteDatabaseK, iVar4);
                                if (lI == null) {
                                    bool = Boolean.FALSE;
                                } else {
                                    Cursor cursorRawQuery = iVar5.k().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{lI.toString()});
                                    try {
                                        Boolean boolValueOf = Boolean.valueOf(cursorRawQuery.moveToNext());
                                        cursorRawQuery.close();
                                        bool = boolValueOf;
                                    } catch (Throwable th2) {
                                        cursorRawQuery.close();
                                        throw th2;
                                    }
                                }
                                sQLiteDatabaseK.setTransactionSuccessful();
                                sQLiteDatabaseK.endTransaction();
                                return bool;
                            } catch (Throwable th3) {
                                sQLiteDatabaseK.endTransaction();
                                throw th3;
                            }
                        default:
                            k7.i iVar6 = (k7.i) ((k7.d) this.f24888b.f15909c);
                            iVar6.getClass();
                            return (Iterable) iVar6.Q(new r(6, iVar6, iVar2));
                    }
                }
            });
            if (!iterable.iterator().hasNext()) {
                return;
            }
            if (gVarA == null) {
                af.x2.f(iVar2, "Uploader", "Unknown backend for %s, deleting event batch for it...");
                aVar2 = new e7.a(3, -1L);
                bArr = bArr2;
                j10 = jMax;
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(((k7.b) it.next()).f25482c);
                }
                if (bArr2 != null) {
                    k7.c cVar2 = (k7.c) dVar2.f15915i;
                    Objects.requireNonNull(cVar2);
                    g7.a aVar3 = (g7.a) iVar3.m0(new b7.b(cVar2, 15));
                    p20 p20Var = new p20();
                    p20Var.f11499f = new HashMap();
                    p20Var.f11497d = Long.valueOf(((m7.a) dVar2.f15913g).b());
                    p20Var.f11498e = Long.valueOf(((m7.a) dVar2.f15914h).b());
                    p20Var.f11494a = "GDT_CLIENT_METRICS";
                    a7.c cVar3 = new a7.c("proto");
                    aVar3.getClass();
                    bf.x0 x0Var = d7.p.f19469a;
                    x0Var.getClass();
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        x0Var.m(aVar3, byteArrayOutputStream);
                    } catch (IOException unused) {
                    }
                    p20Var.f11496c = new d7.m(cVar3, byteArrayOutputStream.toByteArray());
                    arrayList.add(((b7.d) gVarA).a(p20Var.b()));
                }
                b7.d dVar3 = (b7.d) gVarA;
                HashMap map = new HashMap();
                int size = arrayList.size();
                int i13 = 0;
                while (i13 < size) {
                    Object obj = arrayList.get(i13);
                    i13++;
                    d7.h hVar = (d7.h) obj;
                    String str3 = hVar.f19446a;
                    if (map.containsKey(str3)) {
                        ((List) map.get(str3)).add(hVar);
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(hVar);
                        map.put(str3, arrayList2);
                    }
                    bArr2 = bArr2;
                }
                bArr = bArr2;
                ArrayList arrayList3 = new ArrayList();
                Iterator it2 = map.entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    d7.h hVar2 = (d7.h) ((List) entry.getValue()).get(0);
                    c7.j0 j0Var = c7.j0.f3023a;
                    long jB = dVar3.f2190f.b();
                    long jB2 = dVar3.f2189e.b();
                    c7.n nVar = new c7.n(new c7.l(Integer.valueOf(hVar2.b("sdk-version")), hVar2.a("model"), hVar2.a("hardware"), hVar2.a("device"), hVar2.a("product"), hVar2.a("os-uild"), hVar2.a("manufacturer"), hVar2.a("fingerprint"), hVar2.a("locale"), hVar2.a("country"), hVar2.a("mcc_mnc"), hVar2.a("application_build")));
                    try {
                        numValueOf = Integer.valueOf(Integer.parseInt((String) entry.getKey()));
                        str2 = null;
                    } catch (NumberFormatException unused2) {
                        str2 = (String) entry.getKey();
                        numValueOf = null;
                    }
                    ArrayList arrayList4 = new ArrayList();
                    for (d7.h hVar3 : (List) entry.getValue()) {
                        Iterator it3 = it2;
                        d7.m mVar = hVar3.f19448c;
                        byte[] bArr3 = hVar3.j;
                        a7.c cVar4 = mVar.f19465a;
                        byte[] bArr4 = mVar.f19466b;
                        long j11 = jMax;
                        if (cVar4.equals(new a7.c("proto"))) {
                            dVar = new d();
                            dVar.f15911e = bArr4;
                        } else {
                            if (cVar4.equals(new a7.c("json"))) {
                                String str4 = new String(bArr4, Charset.forName("UTF-8"));
                                d dVar4 = new d();
                                dVar4.f15912f = str4;
                                dVar = dVar4;
                            } else {
                                String strConcat = "TRuntime.".concat("CctTransportBackend");
                                if (Log.isLoggable(strConcat, 5)) {
                                    Log.w(strConcat, "Received event of unsupported encoding " + cVar4 + ". Skipping...");
                                }
                            }
                            it2 = it3;
                            jMax = j11;
                        }
                        dVar.f15907a = Long.valueOf(hVar3.f19449d);
                        dVar.f15910d = Long.valueOf(hVar3.f19450e);
                        String str5 = (String) hVar3.f19451f.get("tz-offset");
                        dVar.f15913g = Long.valueOf(str5 == null ? 0L : Long.valueOf(str5).longValue());
                        dVar.f15914h = new c7.v((c7.h0) c7.h0.f3004a.get(hVar3.b("net-type")), (c7.g0) c7.g0.f3000a.get(hVar3.b("mobile-subtype")));
                        Integer num = hVar3.f19447b;
                        if (num != null) {
                            dVar.f15908b = num;
                        }
                        Integer num2 = hVar3.f19452g;
                        if (num2 != null) {
                            c7.r rVar = new c7.r(new c7.q(num2));
                            c7.z zVar = c7.z.f3066a;
                            dVar.f15909c = new c7.o(rVar);
                        }
                        byte[] bArr5 = hVar3.f19454i;
                        if (bArr5 != null || bArr3 != null) {
                            if (bArr5 == null) {
                                bArr5 = null;
                            }
                            dVar.f15915i = new c7.p(bArr5, bArr3 != null ? bArr3 : null);
                        }
                        String strY = ((Long) dVar.f15907a) == null ? " eventTimeMs" : "";
                        if (((Long) dVar.f15910d) == null) {
                            strY = strY.concat(" eventUptimeMs");
                        }
                        if (((Long) dVar.f15913g) == null) {
                            strY = l.c.y(strY, " timezoneOffsetSeconds");
                        }
                        if (!strY.isEmpty()) {
                            throw new IllegalStateException("Missing required properties:".concat(strY));
                        }
                        arrayList4.add(new c7.s(((Long) dVar.f15907a).longValue(), (Integer) dVar.f15908b, (c7.o) dVar.f15909c, ((Long) dVar.f15910d).longValue(), (byte[]) dVar.f15911e, (String) dVar.f15912f, ((Long) dVar.f15913g).longValue(), (c7.v) dVar.f15914h, (c7.p) dVar.f15915i));
                        it2 = it3;
                        jMax = j11;
                    }
                    arrayList3.add(new c7.t(jB, jB2, nVar, numValueOf, str2, arrayList4));
                    it2 = it2;
                }
                j10 = jMax;
                c7.m mVar2 = new c7.m(arrayList3);
                URL urlB = dVar3.f2188d;
                if (bArr != null) {
                    try {
                        b7.a aVarA = b7.a.a(bArr);
                        str = aVarA.f2178b;
                        if (str == null) {
                            str = null;
                        }
                        String str6 = aVarA.f2177a;
                        if (str6 != null) {
                            urlB = b7.d.b(str6);
                        }
                    } catch (IllegalArgumentException unused3) {
                        aVar = new e7.a(3, -1L);
                    }
                } else {
                    str = null;
                }
                try {
                    ze.f fVar = new ze.f(1, urlB, mVar2, str);
                    b7.b bVar = new b7.b(dVar3, 0);
                    int i14 = 5;
                    do {
                        cVarF = bVar.f(fVar);
                        URL url = (URL) cVarF.f2184d;
                        if (url != null) {
                            af.x2.f(url, "CctTransportBackend", "Following redirect to: %s");
                            fVar = new ze.f(1, url, (c7.m) fVar.f37297c, (String) fVar.f37298d);
                        } else {
                            fVar = null;
                        }
                        if (fVar == null) {
                            break;
                        } else {
                            i14--;
                        }
                    } while (i14 >= 1);
                    int i15 = cVarF.f2183c;
                    if (i15 == 200) {
                        aVar2 = new e7.a(1, cVarF.f2182b);
                    } else {
                        if (i15 >= 500 || i15 == 404) {
                            aVar = new e7.a(2, -1L);
                        } else if (i15 == 400) {
                            try {
                                aVar = new e7.a(4, -1L);
                            } catch (IOException e10) {
                                e = e10;
                                af.x2.g(e, "CctTransportBackend", "Could not make request to the backend");
                                i10 = 2;
                                aVar2 = new e7.a(2, -1L);
                            }
                        } else {
                            aVar = new e7.a(3, -1L);
                        }
                        aVar2 = aVar;
                    }
                } catch (IOException e11) {
                    e = e11;
                }
            }
            i10 = 2;
            int i16 = aVar2.f20747a;
            if (i16 == i10) {
                iVar3.m0(new cb.b(this, iterable, iVar, j10));
                ((bf.x0) this.f15910d).y(iVar, i4 + 1, true);
                return;
            }
            dVar2 = this;
            iVar2 = iVar;
            long j12 = j10;
            iVar3.m0(new bb.r(4, dVar2, iterable));
            if (i16 == 1) {
                jMax = Math.max(j12, aVar2.f20748b);
                if (bArr != null) {
                    iVar3.m0(new b7.b(dVar2, 17));
                }
            } else {
                if (i16 == 4) {
                    HashMap map2 = new HashMap();
                    Iterator it4 = iterable.iterator();
                    while (it4.hasNext()) {
                        String str7 = ((k7.b) it4.next()).f25482c.f19446a;
                        if (map2.containsKey(str7)) {
                            map2.put(str7, Integer.valueOf(((Integer) map2.get(str7)).intValue() + 1));
                        } else {
                            map2.put(str7, 1);
                        }
                    }
                    iVar3.m0(new bb.r(5, dVar2, map2));
                }
                jMax = j12;
            }
            bArr2 = bArr;
        }
    }

    public tk0 e() {
        nn1.d((Context) this.f15909c, Context.class);
        nn1.d((HashMap) this.f15913g, Map.class);
        nn1.d((zd) this.f15914h, zd.class);
        nn1.d((jz0) this.f15915i, jz0.class);
        return new tk0((ai.a) this.f15907a, (hx) this.f15908b, (Context) this.f15909c, (View) this.f15910d, (Activity) this.f15911e, (String) this.f15912f, (HashMap) this.f15913g, (zd) this.f15914h, (jz0) this.f15915i);
    }

    public LinkedHashMap g(LinkedHashMap linkedHashMap, Map map) {
        LinkedHashMap linkedHashMap2;
        synchronized (linkedHashMap) {
            linkedHashMap2 = new LinkedHashMap(linkedHashMap);
        }
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            String str3 = (String) linkedHashMap2.get(str);
            zl zlVar = (zl) ((HashMap) this.f15909c).get(str);
            if (zlVar == null) {
                zlVar = zl.f15698b;
            }
            linkedHashMap2.put(str, zlVar.a(str3, str2));
        }
        return linkedHashMap2;
    }

    public wx1 h(d dVar) throws n1 {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL("https://fundingchoicesmessages.google.com/a/consent").openConnection();
            httpURLConnection.setRequestProperty("User-Agent", WebSettings.getDefaultUserAgent((Application) this.f15907a));
            httpURLConnection.setConnectTimeout(UnityAdsConstants.AdOperations.SHOW_TIMEOUT_MS);
            httpURLConnection.setReadTimeout(30000);
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setRequestProperty("Content-Type", "application/json");
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(httpURLConnection.getOutputStream(), "UTF-8");
            try {
                JsonWriter jsonWriter = new JsonWriter(outputStreamWriter);
                try {
                    jsonWriter.beginObject();
                    String str = (String) dVar.f15907a;
                    if (str != null) {
                        jsonWriter.name("admob_app_id");
                        jsonWriter.value(str);
                    }
                    com.google.android.gms.common.api.internal.j0 j0Var = (com.google.android.gms.common.api.internal.j0) dVar.f15908b;
                    if (j0Var != null) {
                        jsonWriter.name("device_info");
                        jsonWriter.beginObject();
                        int i4 = j0Var.f6013b;
                        if (i4 != 1) {
                            jsonWriter.name("os_type");
                            int i10 = i4 - 1;
                            if (i10 == 0) {
                                jsonWriter.value("UNKNOWN");
                            } else if (i10 == 1) {
                                jsonWriter.value("ANDROID");
                            }
                        }
                        String str2 = (String) j0Var.f6014c;
                        if (str2 != null) {
                            jsonWriter.name("model");
                            jsonWriter.value(str2);
                        }
                        Integer num = (Integer) j0Var.f6015d;
                        if (num != null) {
                            jsonWriter.name("android_api_level");
                            jsonWriter.value(num);
                        }
                        jsonWriter.endObject();
                    }
                    String str3 = (String) dVar.f15909c;
                    if (str3 != null) {
                        jsonWriter.name("language_code");
                        jsonWriter.value(str3);
                    }
                    Boolean bool = (Boolean) dVar.f15910d;
                    if (bool != null) {
                        jsonWriter.name("tag_for_under_age_of_consent");
                        jsonWriter.value(bool.booleanValue());
                    }
                    Map map = (Map) dVar.f15911e;
                    if (!map.isEmpty()) {
                        jsonWriter.name("stored_infos_map");
                        jsonWriter.beginObject();
                        for (Map.Entry entry : map.entrySet()) {
                            jsonWriter.name((String) entry.getKey());
                            jsonWriter.value((String) entry.getValue());
                        }
                        jsonWriter.endObject();
                    }
                    af.y2 y2Var = (af.y2) dVar.f15912f;
                    if (y2Var != null) {
                        jsonWriter.name("screen_info");
                        jsonWriter.beginObject();
                        Integer num2 = (Integer) y2Var.f943a;
                        if (num2 != null) {
                            jsonWriter.name("width");
                            jsonWriter.value(num2);
                        }
                        Integer num3 = (Integer) y2Var.f944b;
                        if (num3 != null) {
                            jsonWriter.name("height");
                            jsonWriter.value(num3);
                        }
                        Double d10 = (Double) y2Var.f945c;
                        if (d10 != null) {
                            jsonWriter.name("density");
                            jsonWriter.value(d10);
                        }
                        List<x> list = (List) y2Var.f946d;
                        if (!list.isEmpty()) {
                            jsonWriter.name("screen_insets");
                            jsonWriter.beginArray();
                            for (x xVar : list) {
                                jsonWriter.beginObject();
                                Integer num4 = xVar.f16139a;
                                if (num4 != null) {
                                    jsonWriter.name("top");
                                    jsonWriter.value(num4);
                                }
                                Integer num5 = xVar.f16140b;
                                if (num5 != null) {
                                    jsonWriter.name("left");
                                    jsonWriter.value(num5);
                                }
                                Integer num6 = xVar.f16141c;
                                if (num6 != null) {
                                    jsonWriter.name("right");
                                    jsonWriter.value(num6);
                                }
                                Integer num7 = xVar.f16142d;
                                if (num7 != null) {
                                    jsonWriter.name("bottom");
                                    jsonWriter.value(num7);
                                }
                                jsonWriter.endObject();
                            }
                            jsonWriter.endArray();
                        }
                        jsonWriter.endObject();
                    }
                    bf.x0 x0Var = (bf.x0) dVar.f15913g;
                    if (x0Var != null) {
                        jsonWriter.name("app_info");
                        jsonWriter.beginObject();
                        String str4 = (String) x0Var.f2795b;
                        if (str4 != null) {
                            jsonWriter.name("package_name");
                            jsonWriter.value(str4);
                        }
                        String str5 = (String) x0Var.f2796c;
                        if (str5 != null) {
                            jsonWriter.name("publisher_display_name");
                            jsonWriter.value(str5);
                        }
                        String str6 = (String) x0Var.f2797d;
                        if (str6 != null) {
                            jsonWriter.name("version");
                            jsonWriter.value(str6);
                        }
                        jsonWriter.endObject();
                    }
                    if (((m4) dVar.f15914h) != null) {
                        jsonWriter.name("sdk_info");
                        jsonWriter.beginObject();
                        jsonWriter.name("version");
                        jsonWriter.value("4.0.0");
                        jsonWriter.endObject();
                    }
                    List list2 = (List) dVar.f15915i;
                    if (!list2.isEmpty()) {
                        jsonWriter.name("debug_params");
                        jsonWriter.beginArray();
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            switch (((w) it.next()).ordinal()) {
                                case 0:
                                    jsonWriter.value("DEBUG_PARAM_UNKNOWN");
                                    break;
                                case 1:
                                    jsonWriter.value("ALWAYS_SHOW");
                                    break;
                                case 2:
                                    jsonWriter.value("GEO_OVERRIDE_EEA");
                                    break;
                                case 3:
                                    jsonWriter.value("GEO_OVERRIDE_REGULATED_US_STATE");
                                    break;
                                case 4:
                                    jsonWriter.value("GEO_OVERRIDE_OTHER");
                                    break;
                                case 5:
                                    jsonWriter.value("GEO_OVERRIDE_NON_EEA");
                                    break;
                                case 6:
                                    jsonWriter.value("PREVIEWING_DEBUG_MESSAGES");
                                    break;
                                case 7:
                                    jsonWriter.value("GEO_OVERRIDE_USFL");
                                    break;
                            }
                        }
                        jsonWriter.endArray();
                    }
                    jsonWriter.endObject();
                    jsonWriter.close();
                    outputStreamWriter.close();
                    int responseCode = httpURLConnection.getResponseCode();
                    if (responseCode != 200) {
                        throw new IOException("Http error code - " + responseCode + ".\n" + new Scanner(httpURLConnection.getErrorStream()).useDelimiter("\\A").next());
                    }
                    String headerField = httpURLConnection.getHeaderField("x-ump-using-header");
                    if (headerField != null) {
                        wx1 wx1VarA = wx1.a(new JsonReader(new StringReader(headerField)));
                        wx1VarA.f14346c = new Scanner(httpURLConnection.getInputStream()).useDelimiter("\\A").next();
                        return wx1VarA;
                    }
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream(), "UTF-8"));
                    try {
                        bufferedReader.readLine();
                        JsonReader jsonReader = new JsonReader(bufferedReader);
                        try {
                            wx1 wx1VarA2 = wx1.a(jsonReader);
                            jsonReader.close();
                            bufferedReader.close();
                            return wx1VarA2;
                        } catch (Throwable th2) {
                            try {
                                jsonReader.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                            throw th2;
                        }
                    } catch (Throwable th4) {
                        try {
                            bufferedReader.close();
                        } catch (Throwable th5) {
                            th4.addSuppressed(th5);
                        }
                        throw th4;
                    }
                } catch (Throwable th6) {
                    try {
                        jsonWriter.close();
                    } catch (Throwable th7) {
                        th6.addSuppressed(th7);
                    }
                    throw th6;
                }
            } catch (Throwable th8) {
                try {
                    outputStreamWriter.close();
                } catch (Throwable th9) {
                    th8.addSuppressed(th9);
                }
                throw th8;
            }
        } catch (SocketTimeoutException e10) {
            throw new n1(4, "The server timed out.", e10);
        } catch (IOException e11) {
            throw new n1(2, "Error making request.", e11);
        }
    }

    public void i(LinkedHashMap linkedHashMap, cm cmVar) throws Throwable {
        Uri.Builder builderBuildUpon = Uri.parse((String) this.f15910d).buildUpon();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            builderBuildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        String string = builderBuildUpon.build().toString();
        if (cmVar != null) {
            String str = cmVar.f6918b;
            String str2 = cmVar.f6917a;
            StringBuilder sb2 = new StringBuilder(string);
            if (!TextUtils.isEmpty(str2)) {
                sb2.append("&it=");
                sb2.append(str2);
            }
            if (!TextUtils.isEmpty(str)) {
                sb2.append("&blat=");
                sb2.append(str);
            }
            string = sb2.toString();
        }
        FileOutputStream fileOutputStream = null;
        if (!((AtomicBoolean) this.f15914h).get()) {
            z7.d0 d0Var = u7.k.C.f33309c;
            new z7.u((Context) this.f15911e, (String) this.f15912f, string, null).w();
            return;
        }
        File file = (File) this.f15915i;
        try {
            if (file == null) {
                int i4 = z7.z.f37050b;
                a8.m.f("CsiReporter: File doesn't exist. Cannot write CSI data to file.");
                return;
            }
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file, true);
                try {
                    fileOutputStream2.write(string.getBytes());
                    fileOutputStream2.write(10);
                    try {
                        fileOutputStream2.close();
                        return;
                    } catch (IOException e10) {
                        int i10 = z7.z.f37050b;
                        a8.m.g("CsiReporter: Cannot close file: sdk_csi_data.txt.", e10);
                        return;
                    }
                } catch (IOException e11) {
                    e = e11;
                    fileOutputStream = fileOutputStream2;
                    int i11 = z7.z.f37050b;
                    a8.m.g("CsiReporter: Cannot write to file: sdk_csi_data.txt.", e);
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                            return;
                        } catch (IOException e12) {
                            a8.m.g("CsiReporter: Cannot close file: sdk_csi_data.txt.", e12);
                            return;
                        }
                    }
                    return;
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream = fileOutputStream2;
                }
            } catch (IOException e13) {
                e = e13;
            }
        } catch (Throwable th3) {
            th = th3;
        }
        if (fileOutputStream != null) {
            try {
                fileOutputStream.close();
            } catch (IOException e14) {
                int i12 = z7.z.f37050b;
                a8.m.g("CsiReporter: Cannot close file: sdk_csi_data.txt.", e14);
            }
        }
        throw th;
    }

    public /* synthetic */ d(Context context, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8) {
        this.f15907a = context;
        this.f15908b = obj;
        this.f15909c = obj2;
        this.f15910d = obj3;
        this.f15911e = obj4;
        this.f15912f = obj5;
        this.f15913g = obj6;
        this.f15914h = obj7;
        this.f15915i = obj8;
    }

    public d() {
        this.f15907a = new ArrayBlockingQueue(100);
        this.f15908b = new LinkedHashMap();
        this.f15909c = new HashMap();
        this.f15913g = new HashSet(Arrays.asList("noop", "activeViewPingSent", "viewabilityChanged", "visibilityChanged"));
    }

    public d(wu1 wu1Var, pu1 pu1Var, bc1 bc1Var, int i4, int i10, int i11, int i12) {
        this.f15907a = wu1Var;
        this.f15909c = pu1Var;
        this.f15910d = new og();
        this.f15911e = bc1Var.r(wu1Var.N, new pg0(this, 1));
        this.f15912f = new un0(this, i4);
        this.f15913g = new io0(this, i10);
        this.f15914h = new qo0(this, i11);
        this.f15915i = new vo0(this, i12);
        nn0 nn0Var = new nn0(this);
        this.f15908b = nn0Var;
        wu1Var.I.a(nn0Var);
    }
}
