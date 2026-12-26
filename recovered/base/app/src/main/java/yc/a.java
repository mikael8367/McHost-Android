package yc;

import af.y2;
import android.util.Log;
import com.google.android.gms.internal.ads.oa0;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;
import org.json.JSONArray;
import org.json.JSONException;
import zc.k;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements SuccessContinuation, Continuation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f36557a;

    public /* synthetic */ a(b bVar) {
        this.f36557a = bVar;
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public Task then(Object obj) {
        b bVar = this.f36557a;
        Task taskB = bVar.f36560c.b();
        Task taskB2 = bVar.f36561d.b();
        return Tasks.whenAllComplete((Task<?>[]) new Task[]{taskB, taskB2}).continueWithTask(bVar.f36559b, new ad.b(12, bVar, taskB, taskB2));
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        boolean z2;
        b bVar = this.f36557a;
        bVar.getClass();
        if (task.isSuccessful()) {
            zc.b bVar2 = bVar.f36560c;
            synchronized (bVar2) {
                bVar2.f37160c = Tasks.forResult(null);
            }
            k kVar = bVar2.f37159b;
            synchronized (kVar) {
                kVar.f37216a.deleteFile(kVar.f37217b);
            }
            zc.c cVar = (zc.c) task.getResult();
            if (cVar != null) {
                JSONArray jSONArray = cVar.f37165d;
                sa.c cVar2 = bVar.f36558a;
                if (cVar2 != null) {
                    try {
                        cVar2.c(b.d(jSONArray));
                    } catch (JSONException e10) {
                        Log.e("FirebaseRemoteConfig", "Could not parse ABT experiments from the JSON response.", e10);
                    } catch (sa.a e11) {
                        Log.w("FirebaseRemoteConfig", "Could not update ABT experiments.", e11);
                    }
                }
                y2 y2Var = bVar.f36566i;
                try {
                    cd.d dVarK = ((oa0) y2Var.f944b).k(cVar);
                    Iterator it = ((Set) y2Var.f946d).iterator();
                    while (it.hasNext()) {
                        ((Executor) y2Var.f945c).execute(new ad.a((eb.c) it.next(), dVarK, 0));
                    }
                } catch (d e12) {
                    Log.w("FirebaseRemoteConfig", "Exception publishing RolloutsState to subscribers. Continuing to listen for changes.", e12);
                }
            } else {
                Log.e("FirebaseRemoteConfig", "Activated configs written to disk are null.");
            }
            z2 = true;
        } else {
            z2 = false;
        }
        return Boolean.valueOf(z2);
    }
}
