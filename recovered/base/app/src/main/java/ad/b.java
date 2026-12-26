package ad;

import a7.d;
import af.x2;
import af.y2;
import android.content.ContentValues;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.CancellationSignal;
import android.util.Base64;
import android.util.Log;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import androidx.lifecycle.h0;
import bb.r;
import com.google.android.gms.internal.ads.mr;
import com.google.android.gms.internal.ads.oa0;
import com.google.android.gms.internal.ads.p20;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.FirebaseMessaging;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.ads.metadata.MediationMetaData;
import d7.h;
import d7.m;
import g7.c;
import g7.e;
import g7.f;
import gf.m1;
import ic.v;
import ic.w;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import k7.g;
import kotlin.jvm.internal.x;
import l0.t0;
import p7.o;
import qf.d5;
import r2.i;
import r5.l;
import r5.p;
import ug.d0;
import ug.e0;
import ug.h1;
import ug.i1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements OnSuccessListener, l7.b, Continuation, SuccessContinuation, g, OnFailureListener, o, i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f396a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f397b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f398c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f399d;

    public /* synthetic */ b(int i4, Object obj, Object obj2, Object obj3) {
        this.f396a = i4;
        this.f397b = obj;
        this.f398c = obj2;
        this.f399d = obj3;
    }

    @Override // l7.b
    public Object a() {
        i7.b bVar = (i7.b) this.f397b;
        d7.i iVar = (d7.i) this.f398c;
        h hVar = (h) this.f399d;
        k7.i iVar2 = (k7.i) bVar.f23676d;
        iVar2.getClass();
        d dVar = iVar.f19457c;
        String str = hVar.f19446a;
        String str2 = iVar.f19455a;
        String strConcat = "TRuntime.".concat("SQLiteEventStore");
        if (Log.isLoggable(strConcat, 3)) {
            Log.d(strConcat, "Storing event with priority=" + dVar + ", name=" + str + " for destination " + str2);
        }
        ((Long) iVar2.Q(new b(4, iVar2, hVar, iVar))).getClass();
        bVar.f23673a.y(iVar, 1, false);
        return null;
    }

    @Override // k7.g
    public Object apply(Object obj) throws Throwable {
        long jInsert;
        Cursor cursor;
        c cVar;
        int i4 = this.f396a;
        int i10 = 5;
        int i11 = 4;
        int i12 = 3;
        c cVar2 = c.CACHE_FULL;
        int i13 = 2;
        int i14 = 1;
        Object obj2 = this.f399d;
        Object obj3 = this.f398c;
        int i15 = 0;
        k7.i iVar = (k7.i) this.f397b;
        switch (i4) {
            case 4:
                h hVar = (h) obj3;
                m mVar = hVar.f19448c;
                String str = hVar.f19446a;
                d7.i iVar2 = (d7.i) obj2;
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                long jSimpleQueryForLong = iVar.k().compileStatement("PRAGMA page_size").simpleQueryForLong() * iVar.k().compileStatement("PRAGMA page_count").simpleQueryForLong();
                k7.a aVar = iVar.f25493d;
                if (jSimpleQueryForLong >= aVar.f25475a) {
                    iVar.l0(1L, cVar2, str);
                    return -1L;
                }
                Long lI = k7.i.I(sQLiteDatabase, iVar2);
                if (lI != null) {
                    jInsert = lI.longValue();
                } else {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("backend_name", iVar2.f19455a);
                    contentValues.put(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, Integer.valueOf(n7.a.a(iVar2.f19457c)));
                    contentValues.put("next_request_ms", (Integer) 0);
                    byte[] bArr = iVar2.f19456b;
                    if (bArr != null) {
                        contentValues.put(HandleInvocationsFromAdViewer.KEY_EXTRAS, Base64.encodeToString(bArr, 0));
                    }
                    jInsert = sQLiteDatabase.insert("transport_contexts", null, contentValues);
                }
                int i16 = aVar.f25479e;
                byte[] bArr2 = mVar.f19466b;
                boolean z2 = bArr2.length <= i16;
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("context_id", Long.valueOf(jInsert));
                contentValues2.put("transport_name", str);
                contentValues2.put("timestamp_ms", Long.valueOf(hVar.f19449d));
                contentValues2.put("uptime_ms", Long.valueOf(hVar.f19450e));
                contentValues2.put("payload_encoding", mVar.f19465a.f269a);
                contentValues2.put("code", hVar.f19447b);
                contentValues2.put("num_attempts", (Integer) 0);
                contentValues2.put("inline", Boolean.valueOf(z2));
                contentValues2.put(HandleInvocationsFromAdViewer.KEY_PAYLOAD, z2 ? bArr2 : new byte[0]);
                contentValues2.put("product_id", hVar.f19452g);
                contentValues2.put("pseudonymous_id", hVar.f19453h);
                contentValues2.put("experiment_ids_clear_blob", hVar.f19454i);
                contentValues2.put("experiment_ids_encrypted_blob", hVar.j);
                long jInsert2 = sQLiteDatabase.insert("events", null, contentValues2);
                if (!z2) {
                    int iCeil = (int) Math.ceil(((double) bArr2.length) / ((double) i16));
                    for (int i17 = 1; i17 <= iCeil; i17++) {
                        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr2, (i17 - 1) * i16, Math.min(i17 * i16, bArr2.length));
                        ContentValues contentValues3 = new ContentValues();
                        contentValues3.put("event_id", Long.valueOf(jInsert2));
                        contentValues3.put("sequence_num", Integer.valueOf(i17));
                        contentValues3.put("bytes", bArrCopyOfRange);
                        sQLiteDatabase.insert("event_payloads", null, contentValues3);
                    }
                }
                for (Map.Entry entry : Collections.unmodifiableMap(hVar.f19451f).entrySet()) {
                    ContentValues contentValues4 = new ContentValues();
                    contentValues4.put("event_id", Long.valueOf(jInsert2));
                    contentValues4.put(MediationMetaData.KEY_NAME, (String) entry.getKey());
                    contentValues4.put("value", (String) entry.getValue());
                    sQLiteDatabase.insert("event_metadata", null, contentValues4);
                }
                return Long.valueOf(jInsert2);
            case 5:
                ArrayList arrayList = (ArrayList) obj3;
                d7.i iVar3 = (d7.i) obj2;
                Cursor cursor2 = (Cursor) obj;
                while (cursor2.moveToNext()) {
                    long j = cursor2.getLong(0);
                    int i18 = cursor2.getInt(7) != 0 ? i14 : 0;
                    p20 p20Var = new p20();
                    p20Var.f11499f = new HashMap();
                    String string = cursor2.getString(i14);
                    if (string == null) {
                        throw new NullPointerException("Null transportName");
                    }
                    p20Var.f11494a = string;
                    p20Var.f11497d = Long.valueOf(cursor2.getLong(i13));
                    p20Var.f11498e = Long.valueOf(cursor2.getLong(3));
                    if (i18 != 0) {
                        String string2 = cursor2.getString(4);
                        p20Var.f11496c = new m(string2 == null ? k7.i.f25489f : new a7.c(string2), cursor2.getBlob(5));
                    } else {
                        String string3 = cursor2.getString(4);
                        a7.c cVar3 = string3 == null ? k7.i.f25489f : new a7.c(string3);
                        Cursor cursorQuery = iVar.k().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j)}, null, null, "sequence_num");
                        try {
                            ArrayList arrayList2 = new ArrayList();
                            int length = 0;
                            while (cursorQuery.moveToNext()) {
                                byte[] blob = cursorQuery.getBlob(0);
                                arrayList2.add(blob);
                                length += blob.length;
                            }
                            byte[] bArr3 = new byte[length];
                            int i19 = 0;
                            int length2 = 0;
                            while (i19 < arrayList2.size()) {
                                byte[] bArr4 = (byte[]) arrayList2.get(i19);
                                cursor = cursorQuery;
                                try {
                                    ArrayList arrayList3 = arrayList2;
                                    System.arraycopy(bArr4, 0, bArr3, length2, bArr4.length);
                                    length2 += bArr4.length;
                                    i19++;
                                    cursorQuery = cursor;
                                    arrayList2 = arrayList3;
                                } catch (Throwable th2) {
                                    th = th2;
                                    cursor.close();
                                    throw th;
                                }
                            }
                            cursorQuery.close();
                            p20Var.f11496c = new m(cVar3, bArr3);
                        } catch (Throwable th3) {
                            th = th3;
                            cursor = cursorQuery;
                        }
                    }
                    if (!cursor2.isNull(6)) {
                        p20Var.f11495b = Integer.valueOf(cursor2.getInt(6));
                    }
                    if (!cursor2.isNull(8)) {
                        p20Var.f11500g = Integer.valueOf(cursor2.getInt(8));
                    }
                    if (!cursor2.isNull(9)) {
                        p20Var.f11501h = cursor2.getString(9);
                    }
                    if (!cursor2.isNull(10)) {
                        p20Var.f11502i = cursor2.getBlob(10);
                    }
                    if (!cursor2.isNull(11)) {
                        p20Var.j = cursor2.getBlob(11);
                    }
                    arrayList.add(new k7.b(j, iVar3, p20Var.b()));
                    i13 = 2;
                    i14 = 1;
                }
                return null;
            default:
                HashMap map = (HashMap) obj3;
                v vVar = (v) obj2;
                ArrayList arrayList4 = (ArrayList) vVar.f23815d;
                Cursor cursor3 = (Cursor) obj;
                iVar.getClass();
                while (cursor3.moveToNext()) {
                    String string4 = cursor3.getString(i15);
                    int i20 = cursor3.getInt(1);
                    c cVar4 = c.REASON_UNKNOWN;
                    if (i20 != 0) {
                        if (i20 == 1) {
                            cVar4 = c.MESSAGE_TOO_OLD;
                        } else if (i20 == 2) {
                            cVar = cVar2;
                        } else if (i20 == i12) {
                            cVar4 = c.PAYLOAD_TOO_BIG;
                        } else if (i20 == i11) {
                            cVar4 = c.MAX_RETRIES_REACHED;
                        } else if (i20 == i10) {
                            cVar4 = c.INVALID_PAYLOD;
                        } else if (i20 == 6) {
                            cVar4 = c.SERVER_ERROR;
                        } else {
                            x2.f(Integer.valueOf(i20), "SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN");
                        }
                        cVar = cVar4;
                    } else {
                        cVar = cVar4;
                    }
                    long j10 = cursor3.getLong(2);
                    if (!map.containsKey(string4)) {
                        map.put(string4, new ArrayList());
                    }
                    ((List) map.get(string4)).add(new g7.d(j10, cVar));
                    i15 = 0;
                    i10 = 5;
                    i11 = 4;
                    i12 = 3;
                }
                for (Map.Entry entry2 : map.entrySet()) {
                    int i21 = e.f22110c;
                    new ArrayList();
                    arrayList4.add(new e((String) entry2.getKey(), Collections.unmodifiableList((List) entry2.getValue())));
                }
                long jB = iVar.f25491b.b();
                SQLiteDatabase sQLiteDatabaseK = iVar.k();
                sQLiteDatabaseK.beginTransaction();
                try {
                    Cursor cursorRawQuery = sQLiteDatabaseK.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]);
                    try {
                        cursorRawQuery.moveToNext();
                        g7.g gVar = new g7.g(cursorRawQuery.getLong(0), jB);
                        cursorRawQuery.close();
                        sQLiteDatabaseK.setTransactionSuccessful();
                        sQLiteDatabaseK.endTransaction();
                        vVar.f23814c = gVar;
                        vVar.f23816e = new g7.b(new f(iVar.k().compileStatement("PRAGMA page_size").simpleQueryForLong() * iVar.k().compileStatement("PRAGMA page_count").simpleQueryForLong(), k7.a.f25474f.f25475a));
                        vVar.f23813b = (String) iVar.f25494e.get();
                        return new g7.a((g7.g) vVar.f23814c, Collections.unmodifiableList(arrayList4), (g7.b) vVar.f23816e, (String) vVar.f23813b);
                    } catch (Throwable th4) {
                        cursorRawQuery.close();
                        throw th4;
                    }
                } catch (Throwable th5) {
                    sQLiteDatabaseK.endTransaction();
                    throw th5;
                }
        }
    }

    @Override // p7.o
    public void b(mr mrVar) {
        x xVar = (x) this.f397b;
        String str = (String) this.f398c;
        d5 d5Var = (d5) this.f399d;
        if (xVar.f26132a) {
            return;
        }
        xVar.f26132a = true;
        Log.d("MChostAds", "rewarded_earned id=" + str);
        a8.g gVar = ff.f.f21752a;
        ff.f.a(ff.b.f21739b, ff.d.D, ff.a.f21732a);
        d5Var.f30594c.invoke(d5Var.f30593b);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [cg.i, kg.e] */
    @Override // r2.i
    public Object k(r2.h hVar) {
        switch (this.f396a) {
            case 10:
                ag.h hVar2 = (ag.h) this.f397b;
                d0 d0Var = (d0) this.f398c;
                ?? r7 = (cg.i) this.f399d;
                h0 h0Var = new h0((i1) hVar2.get(h1.f33558a), 16);
                r2.m mVar = hVar.f31261c;
                if (mVar != null) {
                    mVar.a(h0Var, l.f31470a);
                }
                return e0.D(e0.b(hVar2), null, d0Var, new m1((kg.e) r7, hVar, (ag.c) null), 1);
            default:
                Executor executor = (Executor) this.f397b;
                String str = (String) this.f398c;
                kg.a aVar = (kg.a) this.f399d;
                AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                p pVar = new p(atomicBoolean, 0);
                r2.m mVar2 = hVar.f31261c;
                if (mVar2 != null) {
                    mVar2.a(pVar, l.f31470a);
                }
                executor.execute(new b4.l(6, atomicBoolean, hVar, aVar));
                return str;
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception it) {
        switch (this.f396a) {
            case 7:
                String str = (String) this.f397b;
                t0 t0Var = (t0) this.f398c;
                t0 t0Var2 = (t0) this.f399d;
                kotlin.jvm.internal.m.f(it, "it");
                lf.x.r(t0Var, false);
                t0Var2.setValue(str);
                break;
            default:
                CredentialProviderPlayServicesImpl.onClearCredential$lambda$3((CancellationSignal) this.f397b, (Executor) this.f398c, (i3.f) this.f399d, it);
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public void onSuccess(Object obj) {
        y2 y2Var = (y2) this.f397b;
        Task task = (Task) this.f398c;
        eb.c cVar = (eb.c) this.f399d;
        try {
            zc.c cVar2 = (zc.c) task.getResult();
            if (cVar2 != null) {
                ((Executor) y2Var.f945c).execute(new a(cVar, ((oa0) y2Var.f944b).k(cVar2), 1));
            }
        } catch (yc.d e10) {
            Log.w("FirebaseRemoteConfig", "Exception publishing RolloutsState to subscriber. Continuing to listen for changes.", e10);
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        zc.c cVar;
        URL url;
        switch (this.f396a) {
            case 2:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.f397b;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.f398c;
                CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) this.f399d;
                if (task.isSuccessful()) {
                    taskCompletionSource.trySetResult(task.getResult());
                } else if (task.getException() != null) {
                    taskCompletionSource.trySetException(task.getException());
                } else if (atomicBoolean.getAndSet(true)) {
                    cancellationTokenSource.cancel();
                }
                return Tasks.forResult(null);
            case 12:
                yc.b bVar = (yc.b) this.f397b;
                Task task2 = (Task) this.f398c;
                Task task3 = (Task) this.f399d;
                bVar.getClass();
                if (!task2.isSuccessful() || task2.getResult() == null) {
                    return Tasks.forResult(Boolean.FALSE);
                }
                zc.c cVar2 = (zc.c) task2.getResult();
                if (task3.isSuccessful() && (cVar = (zc.c) task3.getResult()) != null && cVar2.f37164c.equals(cVar.f37164c)) {
                    return Tasks.forResult(Boolean.FALSE);
                }
                zc.b bVar2 = bVar.f36561d;
                Executor executor = bVar2.f37158a;
                return Tasks.call(executor, new com.unity3d.ads.core.data.repository.c(3, bVar2, cVar2)).onSuccessTask(executor, new r(11, bVar2, cVar2)).continueWith(bVar.f36559b, new yc.a(bVar));
            default:
                zc.h hVar = (zc.h) this.f397b;
                Task task4 = (Task) this.f398c;
                Task task5 = (Task) this.f399d;
                if (!task4.isSuccessful()) {
                    return Tasks.forException(new yc.c(10, "Firebase Installations failed to get installation auth token for config update listener connection.", task4.getException()));
                }
                try {
                    if (!task5.isSuccessful()) {
                        return Tasks.forException(new yc.c(10, "Firebase Installations failed to get installation ID for config update listener connection.", task5.getException()));
                    }
                    try {
                        url = new URL(hVar.c(hVar.f37202n));
                        break;
                    } catch (MalformedURLException unused) {
                        Log.e("FirebaseRemoteConfig", "URL is malformed");
                        url = null;
                    }
                    HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
                    hVar.i(httpURLConnection, (String) task5.getResult(), ((cc.a) task4.getResult()).f3125a);
                    return Tasks.forResult(httpURLConnection);
                } catch (IOException e10) {
                    return Tasks.forException(new yc.c(10, "Failed to open HTTP stream connection", e10));
                }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ b(ag.h hVar, d0 d0Var, kg.e eVar) {
        this.f396a = 10;
        this.f397b = hVar;
        this.f398c = d0Var;
        this.f399d = (cg.i) eVar;
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public Task then(Object obj) {
        String strF;
        FirebaseMessaging firebaseMessaging = (FirebaseMessaging) this.f397b;
        String str = (String) this.f398c;
        w wVar = (w) this.f399d;
        String str2 = (String) obj;
        r8.i iVarC = FirebaseMessaging.c(firebaseMessaging.f18360b);
        ra.e eVar = firebaseMessaging.f18359a;
        eVar.a();
        if ("[DEFAULT]".equals(eVar.f31527b)) {
            strF = "";
        } else {
            strF = eVar.f();
        }
        String strO = firebaseMessaging.f18367i.o();
        synchronized (iVarC) {
            String strA = w.a(System.currentTimeMillis(), str2, strO);
            if (strA != null) {
                SharedPreferences.Editor editorEdit = ((SharedPreferences) iVarC.f31512a).edit();
                editorEdit.putString(strF + "|T|" + str + "|*", strA);
                editorEdit.commit();
            }
        }
        if (firebaseMessaging.f18362d.n() || wVar == null || !str2.equals(wVar.f23818a)) {
            ra.e eVar2 = firebaseMessaging.f18359a;
            eVar2.a();
            String str3 = eVar2.f31527b;
            if ("[DEFAULT]".equals(str3)) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    StringBuilder sb2 = new StringBuilder("Invoking onNewToken for app: ");
                    eVar2.a();
                    sb2.append(str3);
                    Log.d("FirebaseMessaging", sb2.toString());
                }
                boolean zN = firebaseMessaging.f18362d.n();
                Intent intent = new Intent();
                intent.putExtra("token", str2);
                if (zN) {
                    intent.setAction("com.google.firebase.messaging.FCM_REGISTERED");
                } else {
                    intent.setAction("com.google.firebase.messaging.NEW_TOKEN");
                }
                new ic.h(firebaseMessaging.f18360b).b(intent);
            }
        }
        return Tasks.forResult(str2);
    }
}
