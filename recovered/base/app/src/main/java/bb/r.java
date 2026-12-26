package bb;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.CancellationSignal;
import android.os.Trace;
import android.util.Log;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import com.google.android.gms.internal.ads.p20;
import com.google.android.gms.internal.ads.uj0;
import com.google.android.gms.internal.consent_sdk.a0;
import com.google.android.gms.internal.consent_sdk.b7;
import com.google.android.gms.internal.consent_sdk.f0;
import com.google.android.gms.internal.consent_sdk.n1;
import com.google.android.gms.internal.consent_sdk.y5;
import com.google.android.gms.internal.consent_sdk.z2;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.FirebaseCommonRegistrar;
import com.unity3d.ads.metadata.MediationMetaData;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.ListIterator;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import xg.h1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r implements bc.a, e, OnCompleteListener, Continuation, l7.b, k7.g, OnFailureListener, ja.b, r2.i, SuccessContinuation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2270a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2271b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2272c;

    public /* synthetic */ r(int i4, Object obj, Object obj2) {
        this.f2270a = i4;
        this.f2271b = obj;
        this.f2272c = obj2;
    }

    private final Object b(Task task) {
        zc.e eVar = (zc.e) this.f2271b;
        Date date = (Date) this.f2272c;
        eVar.getClass();
        if (task.isSuccessful()) {
            zc.j jVar = eVar.f37179g;
            synchronized (jVar.f37212b) {
                jVar.f37211a.edit().putInt("last_fetch_status", -1).putLong("last_fetch_time_in_millis", date.getTime()).apply();
            }
            return task;
        }
        Exception exception = task.getException();
        if (exception == null) {
            return task;
        }
        if (exception instanceof yc.e) {
            zc.j jVar2 = eVar.f37179g;
            synchronized (jVar2.f37212b) {
                jVar2.f37211a.edit().putInt("last_fetch_status", 2).apply();
            }
            return task;
        }
        zc.j jVar3 = eVar.f37179g;
        synchronized (jVar3.f37212b) {
            jVar3.f37211a.edit().putInt("last_fetch_status", 1).apply();
        }
        return task;
    }

    @Override // l7.b
    public Object a() {
        switch (this.f2270a) {
            case 4:
                com.google.android.gms.internal.consent_sdk.d dVar = (com.google.android.gms.internal.consent_sdk.d) this.f2271b;
                Iterable iterable = (Iterable) this.f2272c;
                k7.i iVar = (k7.i) ((k7.d) dVar.f15909c);
                iVar.getClass();
                if (iterable.iterator().hasNext()) {
                    iVar.k().compileStatement("DELETE FROM events WHERE _id in " + k7.i.n0(iterable)).execute();
                    break;
                }
                break;
            default:
                com.google.android.gms.internal.consent_sdk.d dVar2 = (com.google.android.gms.internal.consent_sdk.d) this.f2271b;
                for (Map.Entry entry : ((HashMap) this.f2272c).entrySet()) {
                    ((k7.i) ((k7.c) dVar2.f15915i)).l0(((Integer) entry.getValue()).intValue(), g7.c.INVALID_PAYLOD, (String) entry.getKey());
                }
                break;
        }
        return null;
    }

    @Override // k7.g
    public Object apply(Object obj) {
        k7.i iVar = (k7.i) this.f2271b;
        d7.i iVar2 = (d7.i) this.f2272c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        k7.a aVar = iVar.f25493d;
        ArrayList arrayListX = iVar.X(sQLiteDatabase, iVar2, aVar.f25476b);
        for (a7.d dVar : a7.d.values()) {
            if (dVar != iVar2.f19457c) {
                int size = aVar.f25476b - arrayListX.size();
                if (size <= 0) {
                    break;
                }
                arrayListX.addAll(iVar.X(sQLiteDatabase, iVar2.b(dVar), size));
            }
        }
        HashMap map = new HashMap();
        StringBuilder sb2 = new StringBuilder("event_id IN (");
        for (int i4 = 0; i4 < arrayListX.size(); i4++) {
            sb2.append(((k7.b) arrayListX.get(i4)).f25480a);
            if (i4 < arrayListX.size() - 1) {
                sb2.append(',');
            }
        }
        sb2.append(')');
        Cursor cursorQuery = sQLiteDatabase.query("event_metadata", new String[]{"event_id", MediationMetaData.KEY_NAME, "value"}, sb2.toString(), null, null, null, null);
        while (cursorQuery.moveToNext()) {
            try {
                long j = cursorQuery.getLong(0);
                Set hashSet = (Set) map.get(Long.valueOf(j));
                if (hashSet == null) {
                    hashSet = new HashSet();
                    map.put(Long.valueOf(j), hashSet);
                }
                hashSet.add(new k7.h(cursorQuery.getString(1), cursorQuery.getString(2)));
            } catch (Throwable th2) {
                cursorQuery.close();
                throw th2;
            }
        }
        cursorQuery.close();
        ListIterator listIterator = arrayListX.listIterator();
        while (listIterator.hasNext()) {
            k7.b bVar = (k7.b) listIterator.next();
            long j10 = bVar.f25480a;
            if (map.containsKey(Long.valueOf(j10))) {
                p20 p20VarC = bVar.f25482c.c();
                for (k7.h hVar : (Set) map.get(Long.valueOf(j10))) {
                    p20VarC.a(hVar.f25487a, hVar.f25488b);
                }
                listIterator.set(new k7.b(j10, bVar.f25481b, p20VarC.b()));
            }
        }
        return arrayListX;
    }

    @Override // ja.b
    public void d() {
        z2 z2Var = (z2) this.f2271b;
        Activity activity = (Activity) this.f2272c;
        h1 h1Var = qf.e.f30596a;
        qf.e.b(!z2Var.d() ? 0 : z2Var.f16160a.f15955b.getInt("consent_status", 0));
        if (activity.isDestroyed() || activity.isFinishing()) {
            qf.e.f30600e = false;
            qf.e.a(activity);
            h1 h1Var2 = qf.e.f30602g;
            Boolean bool = Boolean.TRUE;
            h1Var2.getClass();
            h1Var2.k(null, bool);
            return;
        }
        qf.d dVar = new qf.d(activity, 1);
        com.google.android.gms.internal.consent_sdk.d dVarF = com.google.android.gms.internal.consent_sdk.d.f(activity);
        if (((z2) ((b7) dVarF.f15914h).zzb()).a()) {
            dVar.a(null);
            return;
        }
        ((Queue) ((a0) ((b7) dVarF.f15913g).zzb()).f15890i.get()).add(Long.valueOf(System.currentTimeMillis()));
        com.google.android.gms.internal.consent_sdk.q qVar = (com.google.android.gms.internal.consent_sdk.q) ((b7) dVarF.f15911e).zzb();
        f0.a();
        com.google.android.gms.internal.consent_sdk.p pVar = new com.google.android.gms.internal.consent_sdk.p(activity, dVar);
        y5 y5Var = new y5(dVar, 2);
        qVar.getClass();
        f0.a();
        com.google.android.gms.internal.consent_sdk.r rVar = (com.google.android.gms.internal.consent_sdk.r) qVar.f16067c.get();
        if (rVar == null) {
            y5Var.b(new n1(3, "No available form can be built.").a());
            return;
        }
        com.google.android.gms.internal.consent_sdk.c cVar = (com.google.android.gms.internal.consent_sdk.c) qVar.f16065a.zzb();
        cVar.getClass();
        com.google.android.gms.internal.consent_sdk.d dVar2 = cVar.f15901a;
        b7 b7VarA = b7.a(new y5((y5) dVar2.f15908b, 4));
        y5 y5Var2 = new y5(rVar, 8);
        y5 y5Var3 = new y5(7);
        y5 y5Var4 = (y5) dVar2.f15908b;
        b7 b7Var = (b7) dVar2.f15912f;
        com.google.android.gms.internal.consent_sdk.g gVar = (com.google.android.gms.internal.consent_sdk.g) dVar2.f15915i;
        b7 b7Var2 = (b7) dVar2.f15909c;
        b7 b7VarA2 = b7.a(new nb.c(y5Var4, (b7) dVar2.f15910d, b7VarA, b7Var2, y5Var2, new com.google.android.gms.internal.consent_sdk.p(b7VarA, new v7.n(y5Var4, b7VarA, b7Var, gVar, y5Var3, b7Var2)), (b7) dVar2.f15913g));
        if (((b7) y5Var3.f16148b) != null) {
            throw new IllegalStateException();
        }
        y5Var3.f16148b = b7VarA2;
        com.google.android.gms.internal.consent_sdk.m mVar = (com.google.android.gms.internal.consent_sdk.m) y5Var3.zzb();
        mVar.f16018n = true;
        mVar.b(pVar, y5Var);
    }

    @Override // bc.a
    public void e(bc.b bVar) {
        bc.a aVar = (bc.a) this.f2271b;
        bc.a aVar2 = (bc.a) this.f2272c;
        aVar.e(bVar);
        aVar2.e(bVar);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x002d  */
    @Override // bb.e
    public Object h(v7.n nVar) {
        String strValueOf;
        switch (this.f2270a) {
            case 1:
                String str = (String) this.f2271b;
                b bVar = (b) this.f2272c;
                try {
                    Trace.beginSection(str);
                    return bVar.f2238f.h(nVar);
                } finally {
                    Trace.endSection();
                }
            default:
                String str2 = (String) this.f2271b;
                lb.a aVar = (lb.a) this.f2272c;
                Context context = (Context) nVar.a(Context.class);
                switch (aVar.f26603a) {
                    case 5:
                        ApplicationInfo applicationInfo = context.getApplicationInfo();
                        if (applicationInfo == null) {
                            strValueOf = "";
                        } else {
                            strValueOf = String.valueOf(applicationInfo.targetSdkVersion);
                        }
                        break;
                    case 6:
                        ApplicationInfo applicationInfo2 = context.getApplicationInfo();
                        if (applicationInfo2 == null) {
                            strValueOf = "";
                        } else {
                            strValueOf = String.valueOf(applicationInfo2.minSdkVersion);
                        }
                        break;
                    case 7:
                        if (context.getPackageManager().hasSystemFeature("android.hardware.type.television")) {
                            strValueOf = "tv";
                        } else if (context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
                            strValueOf = "watch";
                        } else if (context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
                            strValueOf = "auto";
                        } else if (!context.getPackageManager().hasSystemFeature("android.hardware.type.embedded")) {
                            strValueOf = "";
                        } else {
                            strValueOf = "embedded";
                        }
                        break;
                    default:
                        String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                        if (installerPackageName == null) {
                            strValueOf = "";
                        } else {
                            strValueOf = FirebaseCommonRegistrar.a(installerPackageName);
                        }
                        break;
                }
                return new xc.a(str2, strValueOf);
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [kg.a, kotlin.jvm.internal.n] */
    @Override // r2.i
    public Object k(r2.h hVar) {
        Executor executor = (Executor) this.f2271b;
        ?? r7 = (kotlin.jvm.internal.n) this.f2272c;
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        r5.p pVar = new r5.p(atomicBoolean, 1);
        r2.m mVar = hVar.f31261c;
        if (mVar != null) {
            mVar.a(pVar, r5.l.f31470a);
        }
        executor.execute(new b4.l(atomicBoolean, hVar, r7));
        return vf.r.f34459a;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        ((ic.f) this.f2271b).a((Intent) this.f2272c);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x007b  */
    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception e10) {
        j3.e cVar;
        p3.c cVar2 = (p3.c) this.f2271b;
        CancellationSignal cancellationSignal = (CancellationSignal) this.f2272c;
        kotlin.jvm.internal.m.f(e10, "e");
        String str = ((e10 instanceof com.google.android.gms.common.api.e) && o3.b.f28528b.contains(Integer.valueOf(((com.google.android.gms.common.api.e) e10).getStatusCode()))) ? "GET_INTERRUPTED" : "GET_NO_CREDENTIALS";
        String str2 = "During begin sign in, failure response from one tap: " + e10.getMessage();
        int iHashCode = str.hashCode();
        if (iHashCode != -1567968963) {
            if (iHashCode != -154594663) {
                if (iHashCode == 1996705159 && str.equals("GET_NO_CREDENTIALS")) {
                    cVar = new j3.f(str2);
                } else {
                    cVar = new j3.c(str2, 3);
                }
            } else if (str.equals("GET_INTERRUPTED")) {
                cVar = new j3.c(str2, 1);
            } else {
                cVar = new j3.c(str2, 3);
            }
        } else if (str.equals("GET_CANCELED_TAG")) {
            cVar = new j3.c(str2, 0);
        } else {
            cVar = new j3.c(str2, 3);
        }
        CredentialProviderPlayServicesImpl.Companion.getClass();
        if (n3.h.a(cancellationSignal)) {
            return;
        }
        cVar2.e().execute(new p3.a(cVar2, cVar, 0));
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public Task then(Object obj) {
        zc.b bVar = (zc.b) this.f2271b;
        zc.c cVar = (zc.c) this.f2272c;
        synchronized (bVar) {
            bVar.f37160c = Tasks.forResult(cVar);
        }
        return Tasks.forResult(cVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ r(Executor executor, kg.a aVar) {
        this.f2270a = 9;
        this.f2271b = executor;
        this.f2272c = (kotlin.jvm.internal.n) aVar;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x015d  */
    /* JADX WARN: Code duplicated, block: B:110:0x0160  */
    /* JADX WARN: Code duplicated, block: B:118:0x019c  */
    /* JADX WARN: Code duplicated, block: B:135:0x0149 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:138:0x00e7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:145:0x00d5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d4 A[Catch: all -> 0x0056, TRY_LEAVE, TryCatch #9 {all -> 0x0056, blocks: (B:11:0x003f, B:13:0x0042, B:14:0x0043, B:22:0x005f, B:62:0x00d0, B:64:0x00d4, B:66:0x00d7, B:70:0x00db, B:71:0x00dc, B:65:0x00d5), top: B:144:0x001b, inners: #10 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x00dc A[Catch: all -> 0x0056, TRY_LEAVE, TryCatch #9 {all -> 0x0056, blocks: (B:11:0x003f, B:13:0x0042, B:14:0x0043, B:22:0x005f, B:62:0x00d0, B:64:0x00d4, B:66:0x00d7, B:70:0x00db, B:71:0x00dc, B:65:0x00d5), top: B:144:0x001b, inners: #10 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:84:0x00fe  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [zc.h] */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.Integer, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.Integer, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9, types: [java.lang.Integer, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v21 */
    /* JADX WARN: Type inference failed for: r15v22, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r15v39, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r15v5, types: [com.google.android.gms.tasks.Task] */
    /* JADX WARN: Type inference failed for: r15v50 */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r8v3 */
    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) throws Throwable {
        InputStream errorStream;
        ?? r11;
        ?? ValueOf;
        switch (this.f2270a) {
            case 3:
                ic.h hVar = (ic.h) this.f2271b;
                String str = (String) this.f2272c;
                synchronized (hVar) {
                    ((q.e) hVar.f23784b).remove(str);
                    break;
                }
                return task;
            case 12:
                b(task);
                return task;
            case 13:
                return ((zc.e) this.f2271b).b(task, 0L, (HashMap) this.f2272c);
            default:
                ?? r7 = (zc.h) this.f2271b;
                ?? inputStream = (Task) this.f2272c;
                b9.a aVar = r7.f37204p;
                boolean z2 = true;
                ?? r10 = 0;
                try {
                    try {
                        if (inputStream.isSuccessful()) {
                            HttpURLConnection httpURLConnection = (HttpURLConnection) inputStream.getResult();
                            r7.f37195f = httpURLConnection;
                            inputStream = httpURLConnection.getInputStream();
                            try {
                                errorStream = r7.f37195f.getErrorStream();
                                try {
                                    int responseCode = r7.f37195f.getResponseCode();
                                    ValueOf = Integer.valueOf(responseCode);
                                    if (responseCode == 200) {
                                        try {
                                            synchronized (r7) {
                                                r7.f37192c = 8;
                                            }
                                            r7.f37205q.e(0, zc.j.f37210f);
                                            uj0 uj0VarJ = r7.j(r7.f37195f);
                                            r7.f37196g = uj0VarJ;
                                            uj0VarJ.c();
                                        } catch (IOException e10) {
                                            e = e10;
                                            if (r7.f37194e) {
                                                synchronized (r7) {
                                                    r7.f37192c = 8;
                                                }
                                            } else {
                                                Log.d("FirebaseRemoteConfig", "Exception connecting to real-time RC backend. Retrying the connection...", e);
                                            }
                                            r7.b(inputStream, errorStream);
                                            synchronized (r7) {
                                                r7.f37191b = false;
                                            }
                                            if (r7.f37194e || (ValueOf != 0 && !zc.h.d(ValueOf.intValue()))) {
                                                z2 = false;
                                            }
                                            if (z2) {
                                                aVar.getClass();
                                                r7.k(new Date(System.currentTimeMillis()));
                                            }
                                            if (!z2 || ValueOf.intValue() == 200) {
                                                r7.h();
                                            } else {
                                                String strF = String.format("Unable to connect to the server. Try again in a few minutes. HTTP status code: %d", ValueOf);
                                                if (ValueOf.intValue() == 403) {
                                                    strF = zc.h.f(r7.f37195f.getErrorStream());
                                                }
                                                new yc.f(ValueOf.intValue(), 0, strF);
                                            }
                                            r7.f37195f = null;
                                            r7.f37196g = null;
                                            return Tasks.forResult(null);
                                        }
                                    }
                                    r7.b(inputStream, errorStream);
                                    synchronized (r7) {
                                        r7.f37191b = false;
                                    }
                                    z2 = !r7.f37194e && zc.h.d(responseCode);
                                    if (z2) {
                                        aVar.getClass();
                                        r7.k(new Date(System.currentTimeMillis()));
                                    }
                                    if (!z2 && responseCode != 200) {
                                        String strF2 = String.format("Unable to connect to the server. Try again in a few minutes. HTTP status code: %d", ValueOf);
                                        if (responseCode == 403) {
                                            strF2 = zc.h.f(r7.f37195f.getErrorStream());
                                        }
                                        new yc.f(responseCode, 0, strF2);
                                        r7.g();
                                    } else {
                                        r7.h();
                                    }
                                } catch (IOException e11) {
                                    e = e11;
                                    ValueOf = 0;
                                } catch (Throwable th2) {
                                    th = th2;
                                    ValueOf = 0;
                                    r10 = inputStream;
                                    r11 = ValueOf;
                                    r7.b(r10, errorStream);
                                    synchronized (r7) {
                                        r7.f37191b = false;
                                        if (r7.f37194e || (r11 != 0 && !zc.h.d(r11.intValue()))) {
                                            z2 = false;
                                        }
                                        if (z2) {
                                            aVar.getClass();
                                            r7.k(new Date(System.currentTimeMillis()));
                                        }
                                        if (z2 && r11.intValue() != 200) {
                                            String strF3 = String.format("Unable to connect to the server. Try again in a few minutes. HTTP status code: %d", r11);
                                            if (r11.intValue() == 403) {
                                                strF3 = zc.h.f(r7.f37195f.getErrorStream());
                                            }
                                            new yc.f(r11.intValue(), 0, strF3);
                                            r7.g();
                                        } else {
                                            r7.h();
                                        }
                                        throw th;
                                    }
                                }
                            } catch (IOException e12) {
                                e = e12;
                                errorStream = null;
                                inputStream = inputStream;
                                ValueOf = errorStream;
                                if (r7.f37194e) {
                                    synchronized (r7) {
                                        r7.f37192c = 8;
                                    }
                                } else {
                                    Log.d("FirebaseRemoteConfig", "Exception connecting to real-time RC backend. Retrying the connection...", e);
                                }
                                r7.b(inputStream, errorStream);
                                synchronized (r7) {
                                    r7.f37191b = false;
                                    if (r7.f37194e) {
                                        z2 = false;
                                    } else {
                                        z2 = false;
                                    }
                                    if (z2) {
                                        aVar.getClass();
                                        r7.k(new Date(System.currentTimeMillis()));
                                    }
                                    if (!z2) {
                                    }
                                    r7.h();
                                    r7.f37195f = null;
                                    r7.f37196g = null;
                                    return Tasks.forResult(null);
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                errorStream = null;
                                ValueOf = 0;
                            }
                            r7.f37195f = null;
                            r7.f37196g = null;
                            return Tasks.forResult(null);
                        }
                        throw new IOException(inputStream.getException());
                    } catch (Throwable th4) {
                        th = th4;
                    }
                } catch (IOException e13) {
                    e = e13;
                    inputStream = 0;
                    errorStream = null;
                } catch (Throwable th5) {
                    th = th5;
                    errorStream = null;
                    r11 = 0;
                    r7.b(r10, errorStream);
                    synchronized (r7) {
                        r7.f37191b = false;
                        if (r7.f37194e) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            aVar.getClass();
                            r7.k(new Date(System.currentTimeMillis()));
                        }
                        if (z2) {
                            r7.h();
                        } else {
                            r7.h();
                        }
                        throw th;
                    }
                }
                break;
        }
    }
}
