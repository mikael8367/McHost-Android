package b7;

import a6.o;
import af.v0;
import af.x2;
import af.y2;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import bb.e;
import bf.x0;
import c7.u;
import cf.pf;
import com.android.billingclient.api.InAppMessageResponseListener;
import com.android.billingclient.api.InAppMessageResult;
import com.google.android.gms.internal.ads.c10;
import com.google.android.gms.internal.consent_sdk.z2;
import com.google.android.gms.internal.p000firebaseauthapi.j7;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.crashlytics.CrashlyticsRegistrar;
import com.unity3d.ads.adplayer.AndroidWebViewContainer;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import com.unity3d.services.UnityAdsConstants;
import e3.l;
import e3.z0;
import hb.s;
import hb.z;
import ic.d0;
import ic.v;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import k7.i;
import lf.k6;
import lf.w3;
import n3.g;
import okhttp3.EventListener;
import qf.p2;
import s.f0;
import v7.n;
import we.m;
import xg.h1;
import yc.j;
import ze.f;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements e, l, OnSuccessListener, bc.a, Continuation, OnCompleteListener, l7.b, EventListener.Factory, ja.b, ja.a, InAppMessageResponseListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2179a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2180b;

    public /* synthetic */ b(Object obj, int i4) {
        this.f2179a = i4;
        this.f2180b = obj;
    }

    @Override // l7.b
    public Object a() {
        int i4 = this.f2179a;
        Object obj = this.f2180b;
        switch (i4) {
            case 15:
                i iVar = (i) ((k7.c) obj);
                iVar.getClass();
                int i10 = g7.a.f22096e;
                v vVar = new v(9);
                vVar.f23814c = null;
                vVar.f23815d = new ArrayList();
                vVar.f23816e = null;
                vVar.f23813b = "";
                HashMap map = new HashMap();
                SQLiteDatabase sQLiteDatabaseK = iVar.k();
                sQLiteDatabaseK.beginTransaction();
                try {
                    g7.a aVar = (g7.a) i.o0(sQLiteDatabaseK.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]), new ad.b(6, iVar, map, vVar));
                    sQLiteDatabaseK.setTransactionSuccessful();
                    return aVar;
                } finally {
                    sQLiteDatabaseK.endTransaction();
                }
            case 16:
                i iVar2 = (i) ((k7.d) obj);
                long jB = iVar2.f25491b.b() - iVar2.f25493d.f25478d;
                SQLiteDatabase sQLiteDatabaseK2 = iVar2.k();
                sQLiteDatabaseK2.beginTransaction();
                try {
                    String[] strArr = {String.valueOf(jB)};
                    Cursor cursorRawQuery = sQLiteDatabaseK2.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr);
                    while (cursorRawQuery.moveToNext()) {
                        try {
                            iVar2.l0(cursorRawQuery.getInt(0), g7.c.MESSAGE_TOO_OLD, cursorRawQuery.getString(1));
                        } catch (Throwable th2) {
                            cursorRawQuery.close();
                            throw th2;
                        }
                    }
                    cursorRawQuery.close();
                    int iDelete = sQLiteDatabaseK2.delete("events", "timestamp_ms < ?", strArr);
                    sQLiteDatabaseK2.setTransactionSuccessful();
                    sQLiteDatabaseK2.endTransaction();
                    return Integer.valueOf(iDelete);
                } catch (Throwable th3) {
                    sQLiteDatabaseK2.endTransaction();
                    throw th3;
                }
            case 17:
                i iVar3 = (i) ((k7.c) ((com.google.android.gms.internal.consent_sdk.d) obj).f15915i);
                SQLiteDatabase sQLiteDatabaseK3 = iVar3.k();
                sQLiteDatabaseK3.beginTransaction();
                try {
                    sQLiteDatabaseK3.compileStatement("DELETE FROM log_event_dropped").execute();
                    sQLiteDatabaseK3.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + iVar3.f25491b.b()).execute();
                    sQLiteDatabaseK3.setTransactionSuccessful();
                    return null;
                } finally {
                    sQLiteDatabaseK3.endTransaction();
                }
            default:
                m mVar = (m) obj;
                Iterator it = ((Iterable) ((i) ((k7.d) mVar.f35032b)).Q(new o(25))).iterator();
                while (it.hasNext()) {
                    ((x0) mVar.f35033c).y((d7.i) it.next(), 1, false);
                }
                return null;
        }
    }

    @Override // ja.a
    public void b(ja.c cVar) {
        Activity activity = (Activity) this.f2180b;
        qf.e.f30600e = false;
        Log.w("MChostAds", "consent_update_error code=" + cVar.f24908a);
        qf.e.a(activity);
        h1 h1Var = qf.e.f30602g;
        Boolean bool = Boolean.TRUE;
        h1Var.getClass();
        h1Var.k(null, bool);
    }

    @Override // e3.l
    public z0 c(View view, z0 z0Var) {
        return AndroidWebViewContainer.applySafeAreaInsets$lambda$6((AndroidWebViewContainer) this.f2180b, view, z0Var);
    }

    @Override // ja.b
    public void d() {
        z2 z2Var = (z2) this.f2180b;
        h1 h1Var = qf.e.f30596a;
        qf.e.b(z2Var.d() ? z2Var.f16160a.f15955b.getInt("consent_status", 0) : 0);
    }

    @Override // bc.a
    public void e(bc.b bVar) {
        switch (this.f2179a) {
            case 5:
                eb.b bVar2 = (eb.b) this.f2180b;
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "Crashlytics native component now available.", null);
                }
                bVar2.f20842b.set((eb.b) bVar.get());
                break;
            default:
                eb.c cVar = (eb.c) this.f2180b;
                y2 y2Var = ((j) ((bd.a) bVar.get())).a("firebase").f36566i;
                ((Set) y2Var.f946d).add(cVar);
                Task taskB = ((zc.b) y2Var.f943a).b();
                taskB.addOnSuccessListener((Executor) y2Var.f945c, new ad.b(0, y2Var, taskB, cVar));
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "Registering RemoteConfig Rollouts subscriber", null);
                }
                break;
        }
    }

    public c f(f fVar) throws IOException {
        d dVar = (d) this.f2180b;
        URL url = (URL) fVar.f37296b;
        String strConcat = "TRuntime.".concat("CctTransportBackend");
        if (Log.isLoggable(strConcat, 4)) {
            Log.i(strConcat, String.format("Making request to: %s", url));
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setReadTimeout(dVar.f2191g);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("User-Agent", "datatransport/3.3.0 android/");
        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        String str = (String) fVar.f37298d;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                try {
                    oj.a aVar = dVar.f2185a;
                    c7.m mVar = (c7.m) fVar.f37297c;
                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(gZIPOutputStream));
                    wb.d dVar2 = (wb.d) aVar.f28842b;
                    wb.e eVar = new wb.e(bufferedWriter, dVar2.f34874a, dVar2.f34875b, dVar2.f34876c, dVar2.f34877d);
                    eVar.h(mVar);
                    eVar.j();
                    eVar.f34879b.flush();
                    gZIPOutputStream.close();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    Integer numValueOf = Integer.valueOf(responseCode);
                    String strConcat2 = "TRuntime.".concat("CctTransportBackend");
                    if (Log.isLoggable(strConcat2, 4)) {
                        Log.i(strConcat2, String.format("Status Code: %d", numValueOf));
                    }
                    x2.f(httpURLConnection.getHeaderField("Content-Type"), "CctTransportBackend", "Content-Type: %s");
                    x2.f(httpURLConnection.getHeaderField("Content-Encoding"), "CctTransportBackend", "Content-Encoding: %s");
                    if (responseCode == 302 || responseCode == 301 || responseCode == 307) {
                        return new c(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L);
                    }
                    if (responseCode != 200) {
                        return new c(responseCode, (URL) null, 0L);
                    }
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        InputStream gZIPInputStream = "gzip".equals(httpURLConnection.getHeaderField("Content-Encoding")) ? new GZIPInputStream(inputStream) : inputStream;
                        try {
                            c cVar = new c(responseCode, (URL) null, u.a(new BufferedReader(new InputStreamReader(gZIPInputStream))).f3061a);
                            if (gZIPInputStream != null) {
                                gZIPInputStream.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            return cVar;
                        } catch (Throwable th2) {
                            if (gZIPInputStream == null) {
                                throw th2;
                            }
                            try {
                                gZIPInputStream.close();
                                throw th2;
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                                throw th2;
                            }
                        }
                    } catch (Throwable th4) {
                        if (inputStream == null) {
                            throw th4;
                        }
                        try {
                            inputStream.close();
                            throw th4;
                        } catch (Throwable th5) {
                            th4.addSuppressed(th5);
                            throw th4;
                        }
                    }
                } catch (Throwable th6) {
                    try {
                        gZIPOutputStream.close();
                        throw th6;
                    } catch (Throwable th7) {
                        th6.addSuppressed(th7);
                        throw th6;
                    }
                }
            } catch (Throwable th8) {
                if (outputStream == null) {
                    throw th8;
                }
                try {
                    outputStream.close();
                    throw th8;
                } catch (Throwable th9) {
                    th8.addSuppressed(th9);
                    throw th8;
                }
            }
        } catch (ConnectException e10) {
            e = e10;
            x2.g(e, "CctTransportBackend", "Couldn't open connection, returning with 500");
            return new c(UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE, (URL) null, 0L);
        } catch (UnknownHostException e11) {
            e = e11;
            x2.g(e, "CctTransportBackend", "Couldn't open connection, returning with 500");
            return new c(UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE, (URL) null, 0L);
        } catch (IOException e12) {
            e = e12;
            x2.g(e, "CctTransportBackend", "Couldn't encode request, returning with 400");
            return new c(CommonGatewayClient.CODE_400, (URL) null, 0L);
        } catch (ub.b e13) {
            e = e13;
            x2.g(e, "CctTransportBackend", "Couldn't encode request, returning with 400");
            return new c(CommonGatewayClient.CODE_400, (URL) null, 0L);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0444  */
    /* JADX WARN: Code duplicated, block: B:103:0x044f  */
    /* JADX WARN: Code duplicated, block: B:104:0x0454  */
    /* JADX WARN: Code duplicated, block: B:112:0x056b A[Catch: Exception -> 0x0571, TryCatch #3 {Exception -> 0x0571, blocks: (B:107:0x0463, B:109:0x0539, B:110:0x053e, B:112:0x056b, B:116:0x0575, B:118:0x057d, B:120:0x058b, B:122:0x0591, B:124:0x059a, B:125:0x059e), top: B:157:0x0463 }] */
    /* JADX WARN: Code duplicated, block: B:127:0x05a2  */
    /* JADX WARN: Code duplicated, block: B:129:0x05ab  */
    /* JADX WARN: Code duplicated, block: B:133:0x05c9  */
    /* JADX WARN: Code duplicated, block: B:138:0x061d  */
    /* JADX WARN: Code duplicated, block: B:144:0x0638  */
    /* JADX WARN: Code duplicated, block: B:146:0x0652  */
    /* JADX WARN: Code duplicated, block: B:155:0x03ff A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:162:0x021c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:165:0x0325 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:43:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:45:0x0218  */
    /* JADX WARN: Code duplicated, block: B:50:0x023c A[Catch: NameNotFoundException -> 0x0625, TryCatch #1 {NameNotFoundException -> 0x0625, blocks: (B:48:0x0225, B:50:0x023c, B:53:0x024e, B:56:0x0254, B:52:0x0247), top: B:153:0x0225 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0247 A[Catch: NameNotFoundException -> 0x0625, TryCatch #1 {NameNotFoundException -> 0x0625, blocks: (B:48:0x0225, B:50:0x023c, B:53:0x024e, B:56:0x0254, B:52:0x0247), top: B:153:0x0225 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x0252  */
    /* JADX WARN: Code duplicated, block: B:59:0x027a  */
    /* JADX WARN: Code duplicated, block: B:62:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:64:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:66:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:67:0x0302  */
    /* JADX WARN: Code duplicated, block: B:71:0x0310  */
    /* JADX WARN: Code duplicated, block: B:73:0x0316  */
    /* JADX WARN: Code duplicated, block: B:77:0x033b A[LOOP:3: B:76:0x0339->B:77:0x033b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:80:0x0351  */
    /* JADX WARN: Code duplicated, block: B:81:0x0358  */
    /* JADX WARN: Code duplicated, block: B:84:0x035d  */
    /* JADX WARN: Code duplicated, block: B:85:0x035f  */
    /* JADX WARN: Code duplicated, block: B:91:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:93:0x03e4  */
    /* JADX WARN: Instruction removed from duplicated block: B:144:0x0638, please report this as an issue */
    @Override // bb.e
    public Object h(n nVar) {
        s sVar;
        ib.d dVar;
        int i4;
        Throwable th2;
        String strH;
        int size;
        int i10;
        db.b bVar;
        long jCurrentTimeMillis;
        String str;
        PackageInfo packageInfo;
        String string;
        String str2;
        String str3;
        String str4;
        c10 c10Var;
        String str5;
        String strH2;
        String strD;
        oc.b bVar2;
        n6.a aVar;
        n6.d dVar2;
        String strO;
        b4.s sVar2;
        int iE;
        String string2;
        String[] strArr;
        ArrayList arrayList;
        int i11;
        StringBuilder sb2;
        int size2;
        int i12;
        String string3;
        String strI;
        int i13;
        com.google.android.gms.internal.consent_sdk.d dVar3;
        AtomicReference atomicReference;
        AtomicReference atomicReference2;
        pb.a aVarA;
        hb.v vVar;
        Task taskOnSuccessTask;
        s sVar3;
        boolean zC;
        String str6;
        String str7;
        ib.d dVar4;
        boolean zExists;
        NetworkInfo activeNetworkInfo;
        pb.a aVarA2;
        String str8;
        String string4;
        switch (this.f2179a) {
            case 1:
                return this.f2180b;
            default:
                CrashlyticsRegistrar crashlyticsRegistrar = (CrashlyticsRegistrar) this.f2180b;
                int i14 = CrashlyticsRegistrar.f18349d;
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                ra.e eVar = (ra.e) nVar.a(ra.e.class);
                cc.d dVar5 = (cc.d) nVar.a(cc.d.class);
                bb.s sVarM = nVar.m(eb.b.class);
                bb.s sVarM2 = nVar.m(va.b.class);
                bb.s sVarM3 = nVar.m(bd.a.class);
                ExecutorService executorService = (ExecutorService) nVar.d(crashlyticsRegistrar.f18350a);
                ExecutorService executorService2 = (ExecutorService) nVar.d(crashlyticsRegistrar.f18351b);
                ExecutorService executorService3 = (ExecutorService) nVar.d(crashlyticsRegistrar.f18352c);
                eVar.a();
                Context context = eVar.f31526a;
                String packageName = context.getPackageName();
                Log.i("FirebaseCrashlytics", "Initializing Firebase Crashlytics 20.1.1 for " + packageName, null);
                ib.d dVar6 = new ib.d(executorService, executorService2);
                nb.c cVar = new nb.c(context);
                hb.v vVar2 = new hb.v(eVar);
                z zVar = new z(context, packageName, dVar5, vVar2);
                eb.b bVar3 = new eb.b(sVarM);
                b4.f fVar = new b4.f(sVarM2);
                hb.i iVar = new hb.i(vVar2, cVar);
                ed.c cVar2 = ed.c.f20872a;
                ed.d dVar7 = ed.d.f20874a;
                ed.c cVar3 = ed.c.f20872a;
                ed.a aVarA3 = ed.c.a(dVar7);
                if (aVarA3.f20865b != null) {
                    Log.d("FirebaseSessions", "Subscriber " + dVar7 + " already registered.");
                } else {
                    aVarA3.f20865b = iVar;
                    Log.d("FirebaseSessions", "Subscriber " + dVar7 + " registered.");
                    aVarA3.f20864a.countDown();
                }
                String str9 = "FirebaseCrashlytics";
                s sVar4 = new s(eVar, zVar, bVar3, vVar2, new db.a(fVar), new db.a(fVar), cVar, iVar, new r8.i(sVarM3), dVar6);
                ib.d dVar8 = sVar4.f23332o;
                eVar.a();
                String str10 = eVar.f31528c.f31541b;
                int iE2 = hb.f.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
                if (iE2 == 0) {
                    iE2 = hb.f.e(context, "com.crashlytics.android.build_id", "string");
                }
                String string5 = iE2 != 0 ? context.getResources().getString(iE2) : null;
                ArrayList arrayList2 = new ArrayList();
                int iE3 = hb.f.e(context, "com.google.firebase.crashlytics.build_ids_lib", "array");
                int iE4 = hb.f.e(context, "com.google.firebase.crashlytics.build_ids_arch", "array");
                int iE5 = hb.f.e(context, "com.google.firebase.crashlytics.build_ids_build_id", "array");
                try {
                    if (iE3 == 0 || iE4 == 0 || iE5 == 0) {
                        sVar = sVar4;
                        dVar = dVar8;
                        String str11 = String.format("Could not find resources: %d %d %d", Integer.valueOf(iE3), Integer.valueOf(iE4), Integer.valueOf(iE5));
                        i4 = 3;
                        if (Log.isLoggable(str9, 3)) {
                            th2 = null;
                            Log.d(str9, str11, null);
                        }
                        strH = l.c.h("Mapping file ID is: ", string5);
                        if (Log.isLoggable(str9, i4)) {
                            Log.d(str9, strH, th2);
                        }
                        size = arrayList2.size();
                        i10 = 0;
                        while (i10 < size) {
                            Object obj = arrayList2.get(i10);
                            i10++;
                            hb.c cVar4 = (hb.c) obj;
                            String str12 = cVar4.f23256a;
                            String str13 = cVar4.f23257b;
                            String str14 = cVar4.f23258c;
                            int i15 = size;
                            StringBuilder sbL = a4.a.l("Build id for ", str12, " on ", str13, ": ");
                            sbL.append(str14);
                            string4 = sbL.toString();
                            if (Log.isLoggable(str9, 3)) {
                                Log.d(str9, string4, null);
                            }
                            size = i15;
                        }
                        j7 j7Var = new j7(context, 4);
                        String packageName2 = context.getPackageName();
                        String strD2 = zVar.d();
                        packageInfo = context.getPackageManager().getPackageInfo(packageName2, 0);
                        if (Build.VERSION.SDK_INT >= 28) {
                            string = Long.toString(packageInfo.getLongVersionCode());
                        } else {
                            string = Integer.toString(packageInfo.versionCode);
                        }
                        str2 = string;
                        str3 = packageInfo.versionName;
                        if (str3 == null) {
                            str3 = "0.0";
                        }
                        str4 = str3;
                        c10Var = new c10(str10, string5, arrayList2, strD2, packageName2, str2, str4, j7Var);
                        str5 = str10;
                        strH2 = l.c.h("Installer package name is: ", strD2);
                        int i16 = 2;
                        if (Log.isLoggable(str9, 2)) {
                            Log.v(str9, strH2, null);
                        }
                        new kj.e(6);
                        strD = zVar.d();
                        bVar2 = new oc.b(22);
                        aVar = new n6.a(bVar2, i16);
                        dVar2 = new n6.d();
                        dVar2.f28400a = new File((File) cVar.f28446c, "com.crashlytics.settings.json");
                        Locale locale = Locale.US;
                        strO = f0.o("https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/", str5, "/settings");
                        sVar2 = new b4.s();
                        if (strO != null) {
                            throw new IllegalArgumentException("url must not be null.");
                        }
                        sVar2.f1983a = strO;
                        String str15 = Build.MANUFACTURER;
                        String str16 = z.f23361h;
                        String strI2 = l.c.i(str15.replaceAll(str16, ""), "/", Build.MODEL.replaceAll(str16, ""));
                        String strReplaceAll = Build.VERSION.INCREMENTAL.replaceAll(str16, "");
                        String strReplaceAll2 = Build.VERSION.RELEASE.replaceAll(str16, "");
                        iE = hb.f.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
                        if (iE == 0) {
                            iE = hb.f.e(context, "com.crashlytics.android.build_id", "string");
                        }
                        if (iE != 0) {
                            string2 = context.getResources().getString(iE);
                        } else {
                            string2 = null;
                        }
                        strArr = new String[]{string2, str5, str4, str2};
                        arrayList = new ArrayList();
                        i11 = 0;
                        while (i11 < 4) {
                            str8 = strArr[i11];
                            String str17 = str5;
                            if (str8 != null) {
                                arrayList.add(str8.replace("-", "").toLowerCase(Locale.US));
                            }
                            i11++;
                            str5 = str17;
                        }
                        String str18 = str5;
                        Collections.sort(arrayList);
                        sb2 = new StringBuilder();
                        size2 = arrayList.size();
                        i12 = 0;
                        while (i12 < size2) {
                            Object obj2 = arrayList.get(i12);
                            i12++;
                            sb2.append((String) obj2);
                        }
                        string3 = sb2.toString();
                        if (string3.length() > 0) {
                            strI = hb.f.i(string3);
                        } else {
                            strI = null;
                        }
                        if (strD != null) {
                            i13 = 4;
                        } else {
                            i13 = 1;
                        }
                        pb.c cVar5 = new pb.c(str18, strI2, strReplaceAll, strReplaceAll2, zVar, strI, str4, str2, com.google.android.recaptcha.internal.a.a(i13));
                        dVar3 = new com.google.android.gms.internal.consent_sdk.d();
                        AtomicReference atomicReference3 = new AtomicReference();
                        dVar3.f15914h = atomicReference3;
                        dVar3.f15915i = new AtomicReference(new TaskCompletionSource());
                        dVar3.f15907a = context;
                        dVar3.f15908b = cVar5;
                        dVar3.f15910d = bVar2;
                        dVar3.f15909c = aVar;
                        dVar3.f15911e = dVar2;
                        dVar3.f15912f = sVar2;
                        dVar3.f15913g = vVar2;
                        atomicReference3.set(kj.e.l(bVar2));
                        atomicReference = (AtomicReference) dVar3.f15915i;
                        atomicReference2 = (AtomicReference) dVar3.f15914h;
                        if (((Context) dVar3.f15907a).getSharedPreferences("com.google.firebase.crashlytics", 0).getString("existing_instance_identifier", "").equals(((pb.c) dVar3.f15908b).f29907f) || (aVarA2 = dVar3.a(1)) == null) {
                            aVarA = dVar3.a(3);
                            if (aVarA != null) {
                                atomicReference2.set(aVarA);
                                ((TaskCompletionSource) atomicReference.get()).trySetResult(aVarA);
                            }
                            vVar = (hb.v) dVar3.f15913g;
                            Task task = ((TaskCompletionSource) vVar.f23352h).getTask();
                            synchronized (vVar.f23350f) {
                                Task task2 = ((TaskCompletionSource) vVar.f23351g).getTask();
                                break;
                            }
                            taskOnSuccessTask = ib.a.a(task, task2).onSuccessTask(dVar6.f23721a, new com.google.android.gms.internal.p000firebaseauthapi.f(25, dVar3, dVar6, false));
                        } else {
                            atomicReference2.set(aVarA2);
                            ((TaskCompletionSource) atomicReference.get()).trySetResult(aVarA2);
                            taskOnSuccessTask = Tasks.forResult(null);
                        }
                        taskOnSuccessTask.addOnFailureListener(executorService3, new o(9));
                        sVar3 = sVar;
                        nb.c cVar6 = sVar3.f23327i;
                        Context context2 = sVar3.f23319a;
                        zC = hb.f.c(context2, "com.google.firebase.crashlytics.RequireBuildId", hb.f.c(context2, "com.crashlytics.RequireBuildId", true));
                        str6 = (String) c10Var.f6746b;
                        if (zC) {
                            str9 = str9;
                            if (TextUtils.isEmpty(str6)) {
                                Log.e(str9, ".");
                                Log.e(str9, ".     |  | ");
                                Log.e(str9, ".     |  |");
                                Log.e(str9, ".     |  |");
                                Log.e(str9, ".   \\ |  | /");
                                Log.e(str9, ".    \\    /");
                                Log.e(str9, ".     \\  /");
                                Log.e(str9, ".      \\/");
                                Log.e(str9, ".");
                                Log.e(str9, "The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
                                Log.e(str9, ".");
                                Log.e(str9, ".      /\\");
                                Log.e(str9, ".     /  \\");
                                Log.e(str9, ".    /    \\");
                                Log.e(str9, ".   / |  | \\");
                                Log.e(str9, ".     |  |");
                                Log.e(str9, ".     |  |");
                                Log.e(str9, ".     |  |");
                                Log.e(str9, ".");
                                throw new IllegalStateException("The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
                            }
                        } else {
                            str9 = str9;
                            if (Log.isLoggable(str9, 2)) {
                                Log.v(str9, "Configured not to require a build ID.", null);
                            }
                        }
                        str7 = new hb.d().f23263a;
                        try {
                            int i17 = 15;
                            sVar3.f23324f = new com.google.android.gms.internal.p000firebaseauthapi.f(i17, "crash_marker", cVar6);
                            sVar3.f23323e = new com.google.android.gms.internal.p000firebaseauthapi.f(i17, "initialization_marker", cVar6);
                            dVar4 = dVar;
                            nb.c cVar7 = new nb.c(str7, cVar6, dVar4);
                            jb.f fVar2 = new jb.f(cVar6);
                            com.google.android.gms.internal.p000firebaseauthapi.f fVar3 = new com.google.android.gms.internal.p000firebaseauthapi.f(new qb.a[]{new kj.d(13)});
                            r8.i iVar2 = sVar3.f23331n;
                            iVar2.getClass();
                            ((bb.s) iVar2.f31512a).a(new b(new eb.c(cVar7), 6));
                            sVar3.f23325g = new hb.n(sVar3.f23319a, sVar3.f23326h, sVar3.f23320b, sVar3.f23327i, sVar3.f23324f, c10Var, cVar7, fVar2, nb.c.e(sVar3.f23319a, sVar3.f23326h, sVar3.f23327i, c10Var, fVar2, cVar7, fVar3, dVar3, sVar3.f23321c, sVar3.f23329l, sVar3.f23332o), sVar3.f23330m, sVar3.f23328k, sVar3.f23329l, sVar3.f23332o);
                            com.google.android.gms.internal.p000firebaseauthapi.f fVar4 = sVar3.f23323e;
                            nb.c cVar8 = (nb.c) fVar4.f16407c;
                            String str19 = (String) fVar4.f16406b;
                            cVar8.getClass();
                            zExists = new File((File) cVar8.f28446c, str19).exists();
                            try {
                                Boolean.TRUE.equals((Boolean) dVar4.f23721a.f23717a.submit(new b6.d(sVar3, 1)).get(3L, TimeUnit.SECONDS));
                            } catch (Exception unused) {
                            }
                            hb.n nVar2 = sVar3.f23325g;
                            Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                            nVar2.f23297e.f23721a.a(new androidx.room.z0(12, nVar2, str7));
                            hb.u uVar = new hb.u(new q5.j(nVar2, 19), dVar3, defaultUncaughtExceptionHandler, nVar2.j);
                            nVar2.f23305n = uVar;
                            Thread.setDefaultUncaughtExceptionHandler(uVar);
                            if (Build.VERSION.SDK_INT >= 37) {
                                sVar3.f23325g.d(str7);
                            }
                            if (!zExists && (context2.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") != 0 || ((activeNetworkInfo = ((ConnectivityManager) context2.getSystemService("connectivity")).getActiveNetworkInfo()) != null && activeNetworkInfo.isConnectedOrConnecting()))) {
                                if (Log.isLoggable(str9, 3)) {
                                    Log.d(str9, "Crashlytics did not finish previous background initialization. Initializing synchronously.", null);
                                }
                                sVar3.b(dVar3);
                            } else {
                                if (Log.isLoggable(str9, 3)) {
                                    Log.d(str9, "Successfully configured exception handler.", null);
                                }
                                dVar4.f23721a.a(new hb.o(sVar3, dVar3, 0));
                            }
                            break;
                        } catch (Exception e10) {
                            Log.e(str9, "Crashlytics was not started due to an exception during initialization", e10);
                            sVar3.f23325g = null;
                        }
                        bVar = new db.b(sVar3);
                        jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
                        if (jCurrentTimeMillis > 16) {
                            str = "Initializing Crashlytics blocked main for " + jCurrentTimeMillis + " ms";
                            if (Log.isLoggable(str9, 3)) {
                                Log.d(str9, str, null);
                            }
                        }
                        return bVar;
                    }
                    String[] stringArray = context.getResources().getStringArray(iE3);
                    String[] stringArray2 = context.getResources().getStringArray(iE4);
                    String[] stringArray3 = context.getResources().getStringArray(iE5);
                    if (stringArray.length == stringArray3.length && stringArray2.length == stringArray3.length) {
                        int i18 = 0;
                        while (i18 < stringArray3.length) {
                            int i19 = i18;
                            arrayList2.add(new hb.c(stringArray[i19], stringArray2[i19], stringArray3[i19]));
                            i18 = i19 + 1;
                            dVar8 = dVar8;
                            sVar4 = sVar4;
                        }
                        sVar = sVar4;
                        dVar = dVar8;
                    } else {
                        sVar = sVar4;
                        dVar = dVar8;
                        String str20 = String.format("Lengths did not match: %d %d %d", Integer.valueOf(stringArray.length), Integer.valueOf(stringArray2.length), Integer.valueOf(stringArray3.length));
                        if (Log.isLoggable(str9, 3)) {
                            Log.d(str9, str20, null);
                        }
                    }
                    i4 = 3;
                    String packageName3 = context.getPackageName();
                    String strD3 = zVar.d();
                    packageInfo = context.getPackageManager().getPackageInfo(packageName3, 0);
                    if (Build.VERSION.SDK_INT >= 28) {
                        string = Long.toString(packageInfo.getLongVersionCode());
                    } else {
                        string = Integer.toString(packageInfo.versionCode);
                    }
                    str2 = string;
                    str3 = packageInfo.versionName;
                    if (str3 == null) {
                        str3 = "0.0";
                    }
                    str4 = str3;
                    c10Var = new c10(str10, string5, arrayList2, strD3, packageName3, str2, str4, j7Var);
                    str5 = str10;
                    strH2 = l.c.h("Installer package name is: ", strD3);
                    int i110 = 2;
                    if (Log.isLoggable(str9, 2)) {
                        Log.v(str9, strH2, null);
                    }
                    new kj.e(6);
                    strD = zVar.d();
                    bVar2 = new oc.b(22);
                    aVar = new n6.a(bVar2, i110);
                    dVar2 = new n6.d();
                    dVar2.f28400a = new File((File) cVar.f28446c, "com.crashlytics.settings.json");
                    Locale locale2 = Locale.US;
                    strO = f0.o("https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/", str5, "/settings");
                    sVar2 = new b4.s();
                    if (strO != null) {
                        throw new IllegalArgumentException("url must not be null.");
                    }
                    sVar2.f1983a = strO;
                    String str110 = Build.MANUFACTURER;
                    String str111 = z.f23361h;
                    String strI3 = l.c.i(str110.replaceAll(str111, ""), "/", Build.MODEL.replaceAll(str111, ""));
                    String strReplaceAll3 = Build.VERSION.INCREMENTAL.replaceAll(str111, "");
                    String strReplaceAll4 = Build.VERSION.RELEASE.replaceAll(str111, "");
                    iE = hb.f.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
                    if (iE == 0) {
                        iE = hb.f.e(context, "com.crashlytics.android.build_id", "string");
                    }
                    if (iE != 0) {
                        string2 = context.getResources().getString(iE);
                    } else {
                        string2 = null;
                    }
                    strArr = new String[]{string2, str5, str4, str2};
                    arrayList = new ArrayList();
                    i11 = 0;
                    while (i11 < 4) {
                        str8 = strArr[i11];
                        String str112 = str5;
                        if (str8 != null) {
                            arrayList.add(str8.replace("-", "").toLowerCase(Locale.US));
                        }
                        i11++;
                        str5 = str112;
                    }
                    String str113 = str5;
                    Collections.sort(arrayList);
                    sb2 = new StringBuilder();
                    size2 = arrayList.size();
                    i12 = 0;
                    while (i12 < size2) {
                        Object obj3 = arrayList.get(i12);
                        i12++;
                        sb2.append((String) obj3);
                    }
                    string3 = sb2.toString();
                    if (string3.length() > 0) {
                        strI = hb.f.i(string3);
                    } else {
                        strI = null;
                    }
                    if (strD != null) {
                        i13 = 4;
                    } else {
                        i13 = 1;
                    }
                    pb.c cVar9 = new pb.c(str113, strI3, strReplaceAll3, strReplaceAll4, zVar, strI, str4, str2, com.google.android.recaptcha.internal.a.a(i13));
                    dVar3 = new com.google.android.gms.internal.consent_sdk.d();
                    AtomicReference atomicReference4 = new AtomicReference();
                    dVar3.f15914h = atomicReference4;
                    dVar3.f15915i = new AtomicReference(new TaskCompletionSource());
                    dVar3.f15907a = context;
                    dVar3.f15908b = cVar9;
                    dVar3.f15910d = bVar2;
                    dVar3.f15909c = aVar;
                    dVar3.f15911e = dVar2;
                    dVar3.f15912f = sVar2;
                    dVar3.f15913g = vVar2;
                    atomicReference4.set(kj.e.l(bVar2));
                    atomicReference = (AtomicReference) dVar3.f15915i;
                    atomicReference2 = (AtomicReference) dVar3.f15914h;
                    if (((Context) dVar3.f15907a).getSharedPreferences("com.google.firebase.crashlytics", 0).getString("existing_instance_identifier", "").equals(((pb.c) dVar3.f15908b).f29907f)) {
                        aVarA = dVar3.a(3);
                        if (aVarA != null) {
                            atomicReference2.set(aVarA);
                            ((TaskCompletionSource) atomicReference.get()).trySetResult(aVarA);
                        }
                        vVar = (hb.v) dVar3.f15913g;
                        Task task3 = ((TaskCompletionSource) vVar.f23352h).getTask();
                        synchronized (vVar.f23350f) {
                            Task task4 = ((TaskCompletionSource) vVar.f23351g).getTask();
                            taskOnSuccessTask = ib.a.a(task3, task4).onSuccessTask(dVar6.f23721a, new com.google.android.gms.internal.p000firebaseauthapi.f(25, dVar3, dVar6, false));
                        }
                    } else {
                        aVarA = dVar3.a(3);
                        if (aVarA != null) {
                            atomicReference2.set(aVarA);
                            ((TaskCompletionSource) atomicReference.get()).trySetResult(aVarA);
                        }
                        vVar = (hb.v) dVar3.f15913g;
                        Task task5 = ((TaskCompletionSource) vVar.f23352h).getTask();
                        synchronized (vVar.f23350f) {
                            Task task6 = ((TaskCompletionSource) vVar.f23351g).getTask();
                            taskOnSuccessTask = ib.a.a(task5, task6).onSuccessTask(dVar6.f23721a, new com.google.android.gms.internal.p000firebaseauthapi.f(25, dVar3, dVar6, false));
                        }
                    }
                    taskOnSuccessTask.addOnFailureListener(executorService3, new o(9));
                    sVar3 = sVar;
                    nb.c cVar10 = sVar3.f23327i;
                    Context context3 = sVar3.f23319a;
                    zC = hb.f.c(context3, "com.google.firebase.crashlytics.RequireBuildId", hb.f.c(context3, "com.crashlytics.RequireBuildId", true));
                    str6 = (String) c10Var.f6746b;
                    if (zC) {
                        str9 = str9;
                        if (Log.isLoggable(str9, 2)) {
                            Log.v(str9, "Configured not to require a build ID.", null);
                        }
                    } else {
                        str9 = str9;
                        if (TextUtils.isEmpty(str6)) {
                            Log.e(str9, ".");
                            Log.e(str9, ".     |  | ");
                            Log.e(str9, ".     |  |");
                            Log.e(str9, ".     |  |");
                            Log.e(str9, ".   \\ |  | /");
                            Log.e(str9, ".    \\    /");
                            Log.e(str9, ".     \\  /");
                            Log.e(str9, ".      \\/");
                            Log.e(str9, ".");
                            Log.e(str9, "The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
                            Log.e(str9, ".");
                            Log.e(str9, ".      /\\");
                            Log.e(str9, ".     /  \\");
                            Log.e(str9, ".    /    \\");
                            Log.e(str9, ".   / |  | \\");
                            Log.e(str9, ".     |  |");
                            Log.e(str9, ".     |  |");
                            Log.e(str9, ".     |  |");
                            Log.e(str9, ".");
                            throw new IllegalStateException("The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
                        }
                    }
                    str7 = new hb.d().f23263a;
                    int i111 = 15;
                    sVar3.f23324f = new com.google.android.gms.internal.p000firebaseauthapi.f(i111, "crash_marker", cVar10);
                    sVar3.f23323e = new com.google.android.gms.internal.p000firebaseauthapi.f(i111, "initialization_marker", cVar10);
                    dVar4 = dVar;
                    nb.c cVar11 = new nb.c(str7, cVar10, dVar4);
                    jb.f fVar5 = new jb.f(cVar10);
                    com.google.android.gms.internal.p000firebaseauthapi.f fVar6 = new com.google.android.gms.internal.p000firebaseauthapi.f(new qb.a[]{new kj.d(13)});
                    r8.i iVar3 = sVar3.f23331n;
                    iVar3.getClass();
                    ((bb.s) iVar3.f31512a).a(new b(new eb.c(cVar11), 6));
                    sVar3.f23325g = new hb.n(sVar3.f23319a, sVar3.f23326h, sVar3.f23320b, sVar3.f23327i, sVar3.f23324f, c10Var, cVar11, fVar5, nb.c.e(sVar3.f23319a, sVar3.f23326h, sVar3.f23327i, c10Var, fVar5, cVar11, fVar6, dVar3, sVar3.f23321c, sVar3.f23329l, sVar3.f23332o), sVar3.f23330m, sVar3.f23328k, sVar3.f23329l, sVar3.f23332o);
                    com.google.android.gms.internal.p000firebaseauthapi.f fVar7 = sVar3.f23323e;
                    nb.c cVar12 = (nb.c) fVar7.f16407c;
                    String str114 = (String) fVar7.f16406b;
                    cVar12.getClass();
                    zExists = new File((File) cVar12.f28446c, str114).exists();
                    Boolean.TRUE.equals((Boolean) dVar4.f23721a.f23717a.submit(new b6.d(sVar3, 1)).get(3L, TimeUnit.SECONDS));
                    hb.n nVar3 = sVar3.f23325g;
                    Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler2 = Thread.getDefaultUncaughtExceptionHandler();
                    nVar3.f23297e.f23721a.a(new androidx.room.z0(12, nVar3, str7));
                    hb.u uVar2 = new hb.u(new q5.j(nVar3, 19), dVar3, defaultUncaughtExceptionHandler2, nVar3.j);
                    nVar3.f23305n = uVar2;
                    Thread.setDefaultUncaughtExceptionHandler(uVar2);
                    if (Build.VERSION.SDK_INT >= 37) {
                        sVar3.f23325g.d(str7);
                    }
                    if (!zExists) {
                        if (Log.isLoggable(str9, 3)) {
                            Log.d(str9, "Successfully configured exception handler.", null);
                        }
                        dVar4.f23721a.a(new hb.o(sVar3, dVar3, 0));
                    } else {
                        if (Log.isLoggable(str9, 3)) {
                            Log.d(str9, "Successfully configured exception handler.", null);
                        }
                        dVar4.f23721a.a(new hb.o(sVar3, dVar3, 0));
                    }
                    bVar = new db.b(sVar3);
                    jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
                    if (jCurrentTimeMillis > 16) {
                        str = "Initializing Crashlytics blocked main for " + jCurrentTimeMillis + " ms";
                        if (Log.isLoggable(str9, 3)) {
                            Log.d(str9, str, null);
                        }
                    }
                    return bVar;
                } catch (PackageManager.NameNotFoundException e11) {
                    Log.e(str9, "Error retrieving app package info.", e11);
                    bVar = null;
                }
                th2 = null;
                strH = l.c.h("Mapping file ID is: ", string5);
                if (Log.isLoggable(str9, i4)) {
                    Log.d(str9, strH, th2);
                }
                size = arrayList2.size();
                i10 = 0;
                while (i10 < size) {
                    Object obj4 = arrayList2.get(i10);
                    i10++;
                    hb.c cVar13 = (hb.c) obj4;
                    String str115 = cVar13.f23256a;
                    String str116 = cVar13.f23257b;
                    String str117 = cVar13.f23258c;
                    int i112 = size;
                    StringBuilder sbL2 = a4.a.l("Build id for ", str115, " on ", str116, ": ");
                    sbL2.append(str117);
                    string4 = sbL2.toString();
                    if (Log.isLoggable(str9, 3)) {
                        Log.d(str9, string4, null);
                    }
                    size = i112;
                }
                j7 j7Var2 = new j7(context, 4);
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        switch (this.f2179a) {
            case 12:
                d0.b((Intent) this.f2180b);
                break;
            case 13:
                ((ic.f0) this.f2180b).f23771b.trySetResult(null);
                break;
            default:
                ((ScheduledFuture) this.f2180b).cancel(false);
                break;
        }
    }

    @Override // com.android.billingclient.api.InAppMessageResponseListener
    public void onInAppMessageResponse(InAppMessageResult inAppMessageResult) {
        String purchaseToken;
        p2 p2Var = (p2) this.f2180b;
        if (inAppMessageResult.getResponseCode() != 1 || (purchaseToken = inAppMessageResult.getPurchaseToken()) == null) {
            return;
        }
        p2Var.f30924x.e(purchaseToken);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public void onSuccess(Object obj) {
        switch (this.f2179a) {
            case 3:
                ((af.i) this.f2180b).invoke(obj);
                break;
            case 19:
                ((w3) this.f2180b).invoke(obj);
                break;
            case 20:
                ((v0) this.f2180b).invoke(obj);
                break;
            case 21:
                ((n3.d) this.f2180b).invoke(obj);
                break;
            case 22:
                ((n3.f) this.f2180b).invoke(obj);
                break;
            case 23:
                ((g) this.f2180b).invoke(obj);
                break;
            case 25:
                ((k6) this.f2180b).invoke(obj);
                break;
            default:
                ((pf) this.f2180b).invoke(obj);
                break;
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) throws IOException {
        Exception exception;
        switch (this.f2179a) {
            case 7:
                ((CountDownLatch) this.f2180b).countDown();
                return null;
            case 8:
                return (Task) ((Callable) this.f2180b).call();
            case 9:
                ((Runnable) this.f2180b).run();
                return Tasks.forResult(null);
            case 10:
                we.d dVar = (we.d) this.f2180b;
                dVar.getClass();
                if (task.isSuccessful() || (exception = task.getException()) == null || TextUtils.isEmpty(exception.getMessage()) || !exception.getMessage().contains("FID_ALREADY_USED:")) {
                    return task;
                }
                Log.w("FirebaseMessaging", "FID_ALREADY_USED Detected. Retrying with FID cache clearing!");
                ((cc.c) ((cc.d) dVar.f34992d)).f3133c.C().delete();
                return dVar.p();
            default:
                ((n) this.f2180b).getClass();
                Bundle bundle = (Bundle) task.getResult(IOException.class);
                if (bundle == null) {
                    throw new IOException("SERVICE_NOT_AVAILABLE");
                }
                String string = bundle.getString("registration_id");
                if (string != null || (string = bundle.getString("unregistered")) != null) {
                    return string;
                }
                String string2 = bundle.getString("error");
                if ("RST".equals(string2)) {
                    throw new IOException("INSTANCE_ID_RESET");
                }
                if (string2 != null) {
                    throw new IOException(string2);
                }
                Log.w("FirebaseMessaging", "Unexpected response: " + bundle, new Throwable());
                throw new IOException("SERVICE_NOT_AVAILABLE");
        }
    }
}
