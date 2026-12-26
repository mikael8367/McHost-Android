package com.google.android.gms.internal.ads;

import android.util.Log;
import com.google.android.gms.internal.ads.p02;
import com.google.android.gms.internal.ads.uj0;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f13029b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f13030c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f13031d;

    public /* synthetic */ t1(Object obj, int i4, long j, int i10) {
        this.f13028a = i10;
        this.f13031d = obj;
        this.f13029b = i4;
        this.f13030c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f13028a) {
            case 0:
                zu zuVar = (zu) this.f13031d;
                int i4 = this.f13029b;
                long j = this.f13030c;
                zuVar.getClass();
                String str = zr0.f15760a;
                jw1 jw1Var = ((pu1) zuVar.f15779b).f11749a.M;
                fw1 fw1VarK = jw1Var.k((vz1) jw1Var.f9520d.f8025e);
                jw1Var.h(fw1VarK, 1018, new r9(fw1VarK, i4, j));
                return;
            default:
                final uj0 uj0Var = (uj0) this.f13031d;
                int i10 = this.f13029b;
                final long j10 = this.f13030c;
                synchronized (uj0Var) {
                    final int i11 = i10 - 1;
                    final Task taskC = ((zc.e) uj0Var.f13599d).c(3 - i11);
                    final Task taskB = ((zc.b) uj0Var.f13600e).b();
                    Tasks.whenAllComplete((Task<?>[]) new Task[]{taskC, taskB}).continueWithTask((ScheduledExecutorService) uj0Var.C, new Continuation() { // from class: zc.a
                        @Override // com.google.android.gms.tasks.Continuation
                        public final Object then(Task task) throws JSONException {
                            Boolean boolValueOf;
                            uj0 uj0Var2 = uj0Var;
                            Task task2 = taskC;
                            Task task3 = taskB;
                            long j11 = j10;
                            int i12 = i11;
                            if (!task2.isSuccessful()) {
                                return Tasks.forException(new yc.c(10, "Failed to auto-fetch config update.", task2.getException()));
                            }
                            if (!task3.isSuccessful()) {
                                return Tasks.forException(new yc.c(10, "Failed to get activated config for auto-fetch", task3.getException()));
                            }
                            d dVar = (d) task2.getResult();
                            c cVar = (c) task3.getResult();
                            c cVar2 = dVar.f37170b;
                            if (cVar2 != null) {
                                boolValueOf = Boolean.valueOf(cVar2.f37167f >= j11);
                            } else {
                                boolValueOf = Boolean.valueOf(dVar.f37169a == 1);
                            }
                            Object obj = null;
                            if (!boolValueOf.booleanValue()) {
                                Log.d("FirebaseRemoteConfig", "Fetched template version is the same as SDK's current version. Retrying fetch.");
                                uj0Var2.a(i12, j11);
                                return Tasks.forResult(null);
                            }
                            if (dVar.f37170b == null) {
                                Log.d("FirebaseRemoteConfig", "The fetch succeeded, but the backend had no updates.");
                                return Tasks.forResult(null);
                            }
                            if (cVar == null) {
                                p02 p02VarD = c.d();
                                cVar = new c((JSONObject) p02VarD.f11468b, (Date) p02VarD.f11469c, (JSONArray) p02VarD.f11470d, (JSONObject) p02VarD.f11471e, p02VarD.f11467a, (JSONArray) p02VarD.f11472f);
                            }
                            c cVar3 = dVar.f37170b;
                            JSONObject jSONObject = cVar.f37166e;
                            JSONObject jSONObject2 = cVar3.f37162a;
                            JSONObject jSONObject3 = cVar3.f37163b;
                            JSONObject jSONObject4 = cVar3.f37166e;
                            JSONObject jSONObject5 = c.a(new JSONObject(jSONObject2.toString())).f37163b;
                            HashMap mapC = cVar.c();
                            HashMap mapC2 = cVar3.c();
                            HashMap mapB = cVar.b();
                            HashMap mapB2 = cVar3.b();
                            HashSet hashSet = new HashSet();
                            JSONObject jSONObject6 = cVar.f37163b;
                            Iterator<String> itKeys = jSONObject6.keys();
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                if (jSONObject3.has(next)) {
                                    Object obj2 = obj;
                                    if (!jSONObject6.get(next).equals(jSONObject3.get(next))) {
                                        hashSet.add(next);
                                    } else if ((jSONObject.has(next) && !jSONObject4.has(next)) || (!jSONObject.has(next) && jSONObject4.has(next))) {
                                        hashSet.add(next);
                                    } else if ((jSONObject.has(next) && jSONObject4.has(next) && !jSONObject.getJSONObject(next).toString().equals(jSONObject4.getJSONObject(next).toString())) || mapC.containsKey(next) != mapC2.containsKey(next)) {
                                        hashSet.add(next);
                                    } else if ((mapC.containsKey(next) && mapC2.containsKey(next) && !((Map) mapC.get(next)).equals(mapC2.get(next))) || mapB.containsKey(next) != mapB2.containsKey(next)) {
                                        hashSet.add(next);
                                    } else if (mapB2.containsKey(next) && mapB.containsKey(next) && !((JSONObject) mapB2.get(next)).toString().equals(((JSONObject) mapB.get(next)).toString())) {
                                        hashSet.add(next);
                                    } else {
                                        jSONObject5.remove(next);
                                    }
                                    obj = obj2;
                                } else {
                                    hashSet.add(next);
                                }
                            }
                            Object obj3 = obj;
                            Iterator<String> itKeys2 = jSONObject5.keys();
                            while (itKeys2.hasNext()) {
                                hashSet.add(itKeys2.next());
                            }
                            if (hashSet.isEmpty()) {
                                Log.d("FirebaseRemoteConfig", "Config was fetched, but no params changed.");
                                return Tasks.forResult(obj3);
                            }
                            synchronized (uj0Var2) {
                                Iterator it = ((LinkedHashSet) uj0Var2.f13597b).iterator();
                                while (it.hasNext()) {
                                    ((g) it.next()).getClass();
                                }
                            }
                            return Tasks.forResult(obj3);
                        }
                    });
                }
                return;
        }
    }
}
