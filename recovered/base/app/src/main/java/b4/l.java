package b4;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import androidx.room.v0;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import bf.x0;
import cf.n5;
import cf.rc;
import cf.t5;
import cf.th;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.perf.session.SessionManager;
import com.unity3d.ads.IUnityAdsInitializationListener;
import com.unity3d.ads.IUnityAdsLoadListener;
import com.unity3d.ads.IUnityAdsShowListener;
import com.unity3d.ads.UnityAds;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
import wc.e0;
import wc.f0;
import wc.r0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1971b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1972c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f1973d;

    public /* synthetic */ l(int i4, Object obj, Object obj2, Object obj3) {
        this.f1970a = i4;
        this.f1971b = obj;
        this.f1972c = obj2;
        this.f1973d = obj3;
    }

    /* JADX WARN: Type inference failed for: r2v15, types: [kg.a, kotlin.jvm.internal.n] */
    @Override // java.lang.Runnable
    public final void run() {
        boolean zBooleanValue;
        JSONObject jSONObjectOptJSONObject;
        switch (this.f1970a) {
            case 0:
                n nVar = (n) this.f1971b;
                t5 t5Var = (t5) this.f1972c;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.f1973d;
                try {
                    v vVarH = n5.h(nVar.f1976a);
                    if (vVarH == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    u uVar = (u) vVarH.f2000a;
                    synchronized (uVar.f1994d) {
                        uVar.f1996f = threadPoolExecutor;
                        break;
                    }
                    vVarH.f2000a.a(new m(t5Var, threadPoolExecutor));
                    return;
                } catch (Throwable th2) {
                    t5Var.n(th2);
                    threadPoolExecutor.shutdown();
                    return;
                }
            case 1:
                WorkDatabase workDatabase = (WorkDatabase) this.f1971b;
                String str = (String) this.f1972c;
                s5.p pVar = (s5.p) this.f1973d;
                a6.v vVar = (a6.v) workDatabase.workSpecDao();
                vVar.getClass();
                v0 v0VarQ = v0.Q(1, "SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)");
                v0VarQ.o(1, str);
                WorkDatabase_Impl workDatabase_Impl = vVar.f250a;
                workDatabase_Impl.assertNotSuspendingTransaction();
                int i4 = 0;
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
                        b6.g.b(pVar, (String) obj);
                    }
                    return;
                } catch (Throwable th3) {
                    cursorK.close();
                    v0VarQ.X();
                    throw th3;
                }
            case 2:
                UnityAds.show$lambda$16$lambda$15$lambda$14((IUnityAdsShowListener) this.f1971b, (String) this.f1972c, (Throwable) this.f1973d);
                return;
            case 3:
                UnityAds.load$lambda$22$lambda$21$lambda$20((IUnityAdsLoadListener) this.f1971b, (String) this.f1972c, (Throwable) this.f1973d);
                return;
            case 4:
                ((IUnityAdsInitializationListener) this.f1971b).onInitializationFailed((UnityAds.UnityAdsInitializationError) this.f1972c, (String) this.f1973d);
                return;
            case 5:
                ic.f fVar = (ic.f) this.f1971b;
                Intent intent = (Intent) this.f1972c;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.f1973d;
                try {
                    fVar.b(intent);
                    return;
                } finally {
                    taskCompletionSource.setResult(null);
                }
            case 6:
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.f1971b;
                r2.h hVar = (r2.h) this.f1972c;
                kg.a aVar = (kg.a) this.f1973d;
                if (atomicBoolean.get()) {
                    return;
                }
                try {
                    hVar.a(aVar.invoke());
                    return;
                } catch (Throwable th4) {
                    hVar.b(th4);
                    return;
                }
            case 7:
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) this.f1971b;
                r2.h hVar2 = (r2.h) this.f1972c;
                kotlin.jvm.internal.n r7 = (kotlin.jvm.internal.n) this.f1973d;
                if (atomicBoolean2.get()) {
                    return;
                }
                try {
                    hVar2.a(r7.invoke());
                    return;
                } catch (Throwable th5) {
                    hVar2.b(th5);
                    return;
                }
            case 8:
                s5.c cVar = (s5.c) this.f1971b;
                r2.k kVar = (r2.k) this.f1972c;
                s5.a0 a0Var = (s5.a0) this.f1973d;
                try {
                    zBooleanValue = ((Boolean) kVar.f31264b.get()).booleanValue();
                    break;
                } catch (InterruptedException | ExecutionException unused) {
                    zBooleanValue = true;
                }
                synchronized (cVar.f31995k) {
                    try {
                        a6.j jVarK = rc.k(a0Var.f31961a);
                        String str2 = jVarK.f195a;
                        if (cVar.c(str2) == a0Var) {
                            cVar.b(str2);
                        }
                        r5.v.e().a(s5.c.f31985l, s5.c.class.getSimpleName() + " " + str2 + " executed; reschedule = " + zBooleanValue);
                        ArrayList arrayList2 = cVar.j;
                        int size2 = arrayList2.size();
                        int i10 = 0;
                        while (i10 < size2) {
                            Object obj2 = arrayList2.get(i10);
                            i10++;
                            ((s5.a) obj2).d(jVarK, zBooleanValue);
                        }
                    } catch (Throwable th6) {
                        throw th6;
                    }
                    break;
                }
                return;
            case 9:
                ((s5.c) ((s1.v) this.f1971b).f31915b).h((s5.h) this.f1972c, (x0) this.f1973d);
                return;
            case 10:
                ((SessionManager) this.f1971b).lambda$setApplicationContext$0((Context) this.f1972c, (sc.a) this.f1973d);
                return;
            case 11:
                uc.f fVar2 = (uc.f) this.f1971b;
                wc.u uVar2 = (wc.u) this.f1972c;
                wc.l lVar = (wc.l) this.f1973d;
                e0 e0VarN = f0.n();
                e0VarN.i(uVar2);
                fVar2.d(e0VarN, lVar);
                return;
            case 12:
                uc.f fVar3 = (uc.f) this.f1971b;
                r0 r0Var = (r0) this.f1972c;
                wc.l lVar2 = (wc.l) this.f1973d;
                e0 e0VarN2 = f0.n();
                e0VarN2.l(r0Var);
                fVar3.d(e0VarN2, lVar2);
                return;
            case 13:
                uc.f fVar4 = (uc.f) this.f1971b;
                wc.c0 c0Var = (wc.c0) this.f1972c;
                wc.l lVar3 = (wc.l) this.f1973d;
                fVar4.getClass();
                e0 e0VarN3 = f0.n();
                e0VarN3.j(c0Var);
                fVar4.d(e0VarN3, lVar3);
                return;
            default:
                yc.h hVar3 = (yc.h) this.f1971b;
                String str3 = (String) this.f1972c;
                zc.c cVar2 = (zc.c) this.f1973d;
                s1.v vVar2 = hVar3.f36568a;
                va.b bVar = (va.b) ((bc.b) vVar2.f31915b).get();
                if (bVar == null) {
                    return;
                }
                JSONObject jSONObject = cVar2.f37166e;
                if (jSONObject.length() < 1) {
                    return;
                }
                JSONObject jSONObject2 = cVar2.f37163b;
                if (jSONObject2.length() >= 1 && (jSONObjectOptJSONObject = jSONObject.optJSONObject(str3)) != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("choiceId");
                    if (strOptString.isEmpty()) {
                        return;
                    }
                    synchronized (((Map) vVar2.f31916c)) {
                        try {
                            if (!strOptString.equals(((Map) vVar2.f31916c).get(str3))) {
                                ((Map) vVar2.f31916c).put(str3, strOptString);
                                Bundle bundle = new Bundle();
                                bundle.putString("arm_key", str3);
                                bundle.putString("arm_value", jSONObject2.optString(str3));
                                bundle.putString("personalization_id", jSONObjectOptJSONObject.optString("personalizationId"));
                                bundle.putInt("arm_index", jSONObjectOptJSONObject.optInt("armIndex", -1));
                                bundle.putString("group", jSONObjectOptJSONObject.optString("group"));
                                va.c cVar3 = (va.c) bVar;
                                cVar3.a("fp", "personalization_assignment", bundle);
                                Bundle bundle2 = new Bundle();
                                bundle2.putString("_fpid", strOptString);
                                cVar3.a("fp", "_fpc", bundle2);
                            }
                        } catch (Throwable th7) {
                            throw th7;
                        }
                    }
                    return;
                }
                return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ l(AtomicBoolean atomicBoolean, r2.h hVar, kg.a aVar) {
        this.f1970a = 7;
        this.f1971b = atomicBoolean;
        this.f1972c = hVar;
        this.f1973d = (kotlin.jvm.internal.n) aVar;
    }
}
