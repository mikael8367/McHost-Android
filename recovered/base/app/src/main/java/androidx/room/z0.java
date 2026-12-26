package androidx.room;

import android.app.job.JobParameters;
import android.content.Context;
import android.database.Cursor;
import android.os.Process;
import android.os.StrictMode;
import android.util.Log;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import bf.v1;
import cf.th;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.firebase.messaging.FirebaseMessaging;
import com.unity3d.ads.IUnityAdsInitializationListener;
import com.unity3d.ads.IUnityAdsLoadListener;
import com.unity3d.ads.InitializationListener;
import com.unity3d.services.ads.UnityAdsImplementation;
import com.unity3d.services.core.properties.SdkProperties;
import df.l4;
import df.v3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1769b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1770c;

    public /* synthetic */ z0(int i4, Object obj, Object obj2) {
        this.f1768a = i4;
        this.f1769b = obj;
        this.f1770c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        bc.a aVar;
        int i4 = 0;
        switch (this.f1768a) {
            case 0:
                Runnable runnable = (Runnable) this.f1769b;
                a1 a1Var = (a1) this.f1770c;
                try {
                    runnable.run();
                    return;
                } finally {
                    a1Var.a();
                }
            case 1:
                s5.p pVar = (s5.p) this.f1769b;
                String string = ((UUID) this.f1770c).toString();
                kotlin.jvm.internal.m.e(string, "id.toString()");
                b6.g.b(pVar, string);
                return;
            case 2:
                WorkDatabase workDatabase = (WorkDatabase) this.f1769b;
                s5.p pVar2 = (s5.p) this.f1770c;
                a6.v vVar = (a6.v) workDatabase.workSpecDao();
                vVar.getClass();
                v0 v0VarQ = v0.Q(1, "SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM worktag WHERE tag=?)");
                v0VarQ.o(1, "offline_ping_sender_work");
                WorkDatabase_Impl workDatabase_Impl = vVar.f250a;
                workDatabase_Impl.assertNotSuspendingTransaction();
                Cursor cursorK = th.K(workDatabase_Impl, v0VarQ, false);
                try {
                    ArrayList arrayList = new ArrayList(cursorK.getCount());
                    while (cursorK.moveToNext()) {
                        arrayList.add(cursorK.getString(0));
                    }
                    cursorK.close();
                    v0VarQ.X();
                    int size = arrayList.size();
                    while (i4 < size) {
                        Object obj = arrayList.get(i4);
                        i4++;
                        b6.g.b(pVar2, (String) obj);
                    }
                    return;
                } catch (Throwable th2) {
                    cursorK.close();
                    v0VarQ.X();
                    throw th2;
                }
            case 3:
                bb.s sVar = (bb.s) this.f1769b;
                bc.b bVar = (bc.b) this.f1770c;
                if (sVar.f2276b != bb.s.f2274d) {
                    throw new IllegalStateException("provide() can be called only once.");
                }
                synchronized (sVar) {
                    aVar = sVar.f2275a;
                    sVar.f2275a = null;
                    sVar.f2276b = bVar;
                    break;
                }
                aVar.e(bVar);
                return;
            case 4:
                bb.q qVar = (bb.q) this.f1769b;
                bc.b bVar2 = (bc.b) this.f1770c;
                synchronized (qVar) {
                    try {
                        if (qVar.f2269b == null) {
                            qVar.f2268a.add(bVar2);
                        } else {
                            qVar.f2269b.add(bVar2.get());
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                return;
            case 5:
                cb.a aVar2 = (cb.a) this.f1770c;
                Runnable runnable2 = (Runnable) this.f1769b;
                Process.setThreadPriority(aVar2.f3088c);
                StrictMode.ThreadPolicy threadPolicy = aVar2.f3089d;
                if (threadPolicy != null) {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
                runnable2.run();
                return;
            case 6:
                Callable callable = (Callable) this.f1769b;
                cb.i iVar = (cb.i) ((xc.c) this.f1770c).f35910b;
                try {
                    iVar.k(callable.call());
                    return;
                } catch (Exception e10) {
                    iVar.l(e10);
                    return;
                }
            case 7:
                UnityAdsImplementation.lambda$load$1((IUnityAdsLoadListener) this.f1769b, (String) this.f1770c);
                return;
            case 8:
                SdkProperties.lambda$notifyInitializationFailed$1((InitializationListener) this.f1769b, (String) this.f1770c);
                return;
            case 9:
                SdkProperties.lambda$notifyInitializationFailed$2((IUnityAdsInitializationListener) this.f1769b, (String) this.f1770c);
                return;
            case 10:
                d.o this$0 = (d.o) this.f1769b;
                d.a0 dispatcher = (d.a0) this.f1770c;
                kotlin.jvm.internal.m.f(this$0, "this$0");
                kotlin.jvm.internal.m.f(dispatcher, "$dispatcher");
                this$0.getLifecycle().a(new d.g(0, dispatcher, this$0));
                return;
            case 11:
                ug.e0.I(ag.i.f965a, new v1((v3) this.f1769b, (l4) this.f1770c, (ag.c) null));
                return;
            case 12:
                ((hb.n) this.f1769b).c((String) this.f1770c, Boolean.FALSE);
                return;
            case 13:
                hb.s sVar2 = (hb.s) this.f1769b;
                String str = (String) this.f1770c;
                hb.n nVar = sVar2.f23325g;
                nVar.getClass();
                try {
                    ((com.google.android.gms.common.api.internal.z) nVar.f23296d.f28447d).m("ram_class", str);
                    return;
                } catch (IllegalArgumentException e11) {
                    Context context = nVar.f23293a;
                    if (context != null && (2 & context.getApplicationInfo().flags) != 0) {
                        throw e11;
                    }
                    Log.e("FirebaseCrashlytics", "Attempting to set custom attribute with null key, ignoring.", null);
                    return;
                }
            case 14:
                hb.s sVar3 = (hb.s) this.f1769b;
                IllegalStateException illegalStateException = (IllegalStateException) this.f1770c;
                Map map = Collections.EMPTY_MAP;
                hb.n nVar2 = sVar3.f23325g;
                Thread threadCurrentThread = Thread.currentThread();
                nVar2.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                hb.u uVar = nVar2.f23305n;
                if (uVar == null || !uVar.f23344e.get()) {
                    long j = jCurrentTimeMillis / 1000;
                    String strF = nVar2.f();
                    if (strF == null) {
                        Log.w("FirebaseCrashlytics", "Tried to write a non-fatal exception while no session was open.", null);
                        return;
                    }
                    jb.c cVar = new jb.c(strF, j, map);
                    nb.c cVar2 = nVar2.f23304m;
                    cVar2.getClass();
                    String strConcat = "Persisting non-fatal event for session ".concat(strF);
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", strConcat, null);
                    }
                    cVar2.k(illegalStateException, threadCurrentThread, "error", cVar, false);
                    return;
                }
                return;
            case 15:
                FirebaseMessaging firebaseMessaging = (FirebaseMessaging) this.f1769b;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.f1770c;
                r8.i iVar2 = FirebaseMessaging.f18356m;
                try {
                    taskCompletionSource.setResult(firebaseMessaging.a());
                    return;
                } catch (Exception e12) {
                    taskCompletionSource.setException(e12);
                    return;
                }
            case 16:
                ic.p pVar3 = (ic.p) this.f1769b;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) this.f1770c;
                try {
                    taskCompletionSource2.setResult(pVar3.k());
                    return;
                } catch (Exception e13) {
                    taskCompletionSource2.setException(e13);
                    return;
                }
            case 17:
                JobInfoSchedulerService jobInfoSchedulerService = (JobInfoSchedulerService) this.f1769b;
                JobParameters jobParameters = (JobParameters) this.f1770c;
                int i10 = JobInfoSchedulerService.f5890a;
                jobInfoSchedulerService.jobFinished(jobParameters, false);
                return;
            case 18:
                nb.c cVar3 = (nb.c) this.f1769b;
                ((jb.h) cVar3.f28445b).i((String) cVar3.f28444a, (List) this.f1770c);
                return;
            case 19:
                mc.w wVar = (mc.w) this.f1769b;
                Context context2 = (Context) this.f1770c;
                if (wVar.f28167a != null || context2 == null) {
                    return;
                }
                wVar.f28167a = context2.getSharedPreferences("FirebasePerfSharedPrefs", 0);
                return;
            case 20:
                CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$2$0$0$0((i3.f) this.f1769b, (Exception) this.f1770c);
                return;
            case 21:
                CredentialProviderPlayServicesImpl.onClearCredential$lambda$3$0$0((i3.f) this.f1769b, (kotlin.jvm.internal.c0) this.f1770c);
                return;
            case 22:
                ((i3.f) this.f1769b).a(this.f1770c);
                return;
            case 23:
                ((i3.f) this.f1769b).onResult((i3.o) this.f1770c);
                return;
            case 24:
                ob.c cVar4 = (ob.c) this.f1769b;
                CountDownLatch countDownLatch = (CountDownLatch) this.f1770c;
                try {
                    we.d dVar = cVar4.f28596h;
                    d7.r.a().f19477d.c(((d7.i) dVar.f34990b).b(a7.d.f272c), 1);
                    break;
                } catch (Exception unused) {
                }
                countDownLatch.countDown();
                return;
            case 25:
                ((p3.c) this.f1769b).d().a(((kotlin.jvm.internal.c0) this.f1770c).f26126a);
                return;
            case 26:
                p3.c cVar5 = (p3.c) this.f1769b;
                cVar5.d().a((j3.c) this.f1770c);
                return;
            case 27:
                p3.c cVar6 = (p3.c) this.f1769b;
                cVar6.d().onResult((i3.o) this.f1770c);
                return;
            case 28:
                pa.c0 c0Var = (pa.c0) this.f1769b;
                ListenableFuture listenableFuture = (ListenableFuture) this.f1770c;
                try {
                    if (!listenableFuture.isCancelled()) {
                        try {
                            pa.m0.b(listenableFuture);
                        } catch (ExecutionException e14) {
                            c0Var.s(e14.getCause());
                        } catch (Throwable th4) {
                            c0Var.s(th4);
                        }
                        break;
                    } else {
                        c0Var.H = null;
                        c0Var.cancel(false);
                    }
                    return;
                } finally {
                    c0Var.r(null);
                }
            default:
                ((pa.c0) this.f1769b).r((la.b) this.f1770c);
                return;
        }
    }

    public /* synthetic */ z0(cb.a aVar, Runnable runnable) {
        this.f1768a = 5;
        this.f1770c = aVar;
        this.f1769b = runnable;
    }

    public /* synthetic */ z0(hb.s sVar, IllegalStateException illegalStateException) {
        this.f1768a = 14;
        Map map = Collections.EMPTY_MAP;
        this.f1769b = sVar;
        this.f1770c = illegalStateException;
    }

    public /* synthetic */ z0(pa.c0 c0Var, ListenableFuture listenableFuture, int i4) {
        this.f1768a = 28;
        this.f1769b = c0Var;
        this.f1770c = listenableFuture;
    }
}
