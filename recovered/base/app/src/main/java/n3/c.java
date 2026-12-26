package n3;

import android.os.CancellationSignal;
import android.util.Log;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import i3.n;
import java.util.Date;
import java.util.HashMap;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.m;
import pa.e0;
import r2.i;
import r5.w;
import s5.l;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements OnFailureListener, i, Continuation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28368a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f28369b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f28370c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f28371d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f28372e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f28373f;

    public /* synthetic */ c(n nVar, r3.a aVar, i3.f fVar, Executor executor, CancellationSignal cancellationSignal) {
        this.f28368a = 1;
        this.f28372e = nVar;
        this.f28373f = aVar;
        this.f28369b = fVar;
        this.f28370c = executor;
        this.f28371d = cancellationSignal;
    }

    @Override // r2.i
    public Object k(r2.h hVar) {
        ((Executor) this.f28370c).execute(new e0((w) this.f28372e, (String) this.f28373f, (kg.a) this.f28371d, (androidx.lifecycle.e0) this.f28369b, hVar, 1));
        return r.f34459a;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception e10) {
        switch (this.f28368a) {
            case 0:
                CredentialProviderPlayServicesImpl.onClearCredential$lambda$6((CredentialProviderPlayServicesImpl) this.f28372e, (i3.a) this.f28373f, (CancellationSignal) this.f28371d, (Executor) this.f28370c, (i3.f) this.f28369b, e10);
                break;
            default:
                n request = (n) this.f28372e;
                r3.a aVar = (r3.a) this.f28373f;
                i3.f fVar = (i3.f) this.f28369b;
                Executor executor = (Executor) this.f28370c;
                CancellationSignal cancellationSignal = (CancellationSignal) this.f28371d;
                m.f(e10, "e");
                CredentialProviderPlayServicesImpl.Companion.getClass();
                m.f(request, "request");
                for (ca.a aVar2 : request.f23627a) {
                }
                Log.w("GetCredentialController", "Pre-u credman get flow failed; retrying with gis flow");
                new p3.c(aVar.f31267e).f(request, cancellationSignal, executor, fVar);
                break;
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        zc.e eVar = (zc.e) this.f28372e;
        Task task2 = (Task) this.f28373f;
        Task task3 = (Task) this.f28371d;
        Date date = (Date) this.f28370c;
        HashMap map = (HashMap) this.f28369b;
        if (!task2.isSuccessful()) {
            return Tasks.forException(new yc.c(10, "Firebase Installations failed to get installation ID for fetch.", task2.getException()));
        }
        if (!task3.isSuccessful()) {
            return Tasks.forException(new yc.c(10, "Firebase Installations failed to get installation auth token for fetch.", task3.getException()));
        }
        try {
            zc.d dVarA = eVar.a((String) task2.getResult(), ((cc.a) task3.getResult()).f3125a, date, map);
            if (dVarA.f37169a != 0) {
                return Tasks.forResult(dVarA);
            }
            zc.b bVar = eVar.f37177e;
            zc.c cVar = dVarA.f37170b;
            Executor executor = bVar.f37158a;
            return Tasks.call(executor, new com.unity3d.ads.core.data.repository.c(3, bVar, cVar)).onSuccessTask(executor, new bb.r(11, bVar, cVar)).onSuccessTask(eVar.f37175c, new l(dVarA));
        } catch (yc.d e10) {
            return Tasks.forException(e10);
        }
    }

    public /* synthetic */ c(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i4) {
        this.f28368a = i4;
        this.f28372e = obj;
        this.f28373f = obj2;
        this.f28371d = obj3;
        this.f28370c = obj4;
        this.f28369b = obj5;
    }

    public /* synthetic */ c(Executor executor, w wVar, String str, kg.a aVar, androidx.lifecycle.e0 e0Var) {
        this.f28368a = 2;
        this.f28370c = executor;
        this.f28372e = wVar;
        this.f28373f = str;
        this.f28371d = aVar;
        this.f28369b = e0Var;
    }
}
