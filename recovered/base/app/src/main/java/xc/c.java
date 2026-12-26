package xc;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import android.util.SparseArray;
import android.view.MenuItem;
import androidx.lifecycle.f0;
import androidx.lifecycle.v;
import b1.p;
import cf.n5;
import com.google.android.gms.common.api.g;
import com.google.android.gms.common.api.internal.k;
import com.google.android.gms.internal.ads.ko;
import com.google.android.gms.internal.ads.r41;
import com.google.android.gms.internal.ads.x91;
import com.google.android.gms.internal.p000firebaseauthapi.j7;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.android.recaptcha.RecaptchaAction;
import com.google.android.recaptcha.RecaptchaTasksClient;
import com.google.common.util.concurrent.ListenableFuture;
import g4.c0;
import h8.i;
import i9.d;
import i9.e;
import i9.f;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.m;
import l.j;
import l.o;
import l.t;
import l9.l;
import m.d1;
import m.z;
import m0.a0;
import n1.q;
import n1.r;
import t1.s;
import v7.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class c implements Continuation, OnCompleteListener, r6.a, f0, g.b, x91, SuccessContinuation, k, g5.b, d1, o, z {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile c f35908c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f35910b;

    public /* synthetic */ c(Object obj, int i4) {
        this.f35909a = i4;
        this.f35910b = obj;
    }

    @Override // l.o
    public void a(j jVar, boolean z2) {
        if (jVar instanceof t) {
            ((t) jVar).f26222w.j().c(false);
        }
        o oVar = ((m.j) this.f35910b).f27905e;
        if (oVar != null) {
            oVar.a(jVar, z2);
        }
    }

    @Override // com.google.android.gms.common.api.internal.k
    public void accept(Object obj, Object obj2) {
        int i4 = this.f35909a;
        Object obj3 = this.f35910b;
        switch (i4) {
            case 18:
                f fVar = new f(0, (TaskCompletionSource) obj2);
                d dVar = (d) ((e) obj).m();
                com.google.android.gms.common.api.f fVar2 = new com.google.android.gms.common.api.f(new g(-1, -1, 0, true), false);
                fVar2.f5946c = false;
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i10 = r9.a.f31513a;
                parcelObtain.writeStrongBinder(fVar);
                r9.a.b(parcelObtain, (h9.b) obj3);
                r9.a.b(parcelObtain, fVar2);
                ((i9.b) dVar).m(parcelObtain, 9);
                break;
            default:
                l9.a aVar = new l9.a(0, (TaskCompletionSource) obj2);
                l lVar = (l) ((l9.d) obj).m();
                Parcel parcelM = lVar.M();
                int i11 = l9.g.f26552a;
                parcelM.writeStrongBinder(aVar);
                l9.g.c(parcelM, (p8.g) obj3);
                lVar.Z(parcelM, 1);
                break;
        }
    }

    @Override // m.d1
    public void b(j jVar, MenuItem menuItem) {
        ((l.g) this.f35910b).f26152f.removeCallbacksAndMessages(jVar);
    }

    @Override // l.o
    public boolean c(j jVar) {
        m.j jVar2 = (m.j) this.f35910b;
        if (jVar == jVar2.f27903c) {
            return false;
        }
        ((t) jVar).f26223x.getClass();
        jVar2.getClass();
        o oVar = jVar2.f27905e;
        if (oVar != null) {
            return oVar.c(jVar);
        }
        return false;
    }

    @Override // g5.b
    public g5.a d(String fileName) {
        m.f(fileName, "fileName");
        h5.c cVar = (h5.c) this.f35910b;
        String databaseName = cVar.getDatabaseName();
        if (databaseName == null) {
            if (!fileName.equals(":memory:")) {
                throw new IllegalArgumentException(s.f0.o("This driver is configured to open an in-memory database but a file-based named '", fileName, "' was requested.").toString());
            }
        } else if (!databaseName.equals(fileName) && !sg.k.M0('/', databaseName, databaseName).equals(sg.k.M0('/', fileName, fileName))) {
            throw new IllegalArgumentException(("This driver is configured to open a database named '" + cVar.getDatabaseName() + "' but '" + fileName + "' was requested.").toString());
        }
        return new j5.a(cVar.M());
    }

    @Override // r6.a
    public void e(Drawable drawable) {
        f6.l lVar = (f6.l) this.f35910b;
        lVar.k(new f6.g(drawable != null ? lVar.j(drawable) : null));
    }

    @Override // m.d1
    public void h(j jVar, l.k kVar) {
        l.g gVar = (l.g) this.f35910b;
        Handler handler = gVar.f26152f;
        handler.removeCallbacksAndMessages(null);
        ArrayList arrayList = gVar.D;
        int size = arrayList.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                i4 = -1;
                break;
            } else if (jVar == ((l.f) arrayList.get(i4)).f26146b) {
                break;
            } else {
                i4++;
            }
        }
        if (i4 == -1) {
            return;
        }
        int i10 = i4 + 1;
        handler.postAtTime(new b8.c(4, this, i10 < arrayList.size() ? (l.f) arrayList.get(i10) : null, kVar, jVar, false), jVar, SystemClock.uptimeMillis() + 200);
    }

    @Override // g5.b
    public boolean i() {
        return true;
    }

    @Override // androidx.lifecycle.f0
    public void k(Object obj) {
        v vVar = (v) obj;
        g4.j jVar = (g4.j) this.f35910b;
        if (vVar == null || !jVar.f21990t0) {
            return;
        }
        jVar.getClass();
        throw new IllegalStateException("Fragment " + jVar + " did not return a View from onCreateView() or this was called before onCreateView().");
    }

    public p l(com.google.android.gms.internal.p000firebaseauthapi.f fVar, s sVar) {
        Object obj;
        long jX;
        long j;
        boolean z2;
        Object obj2 = q.k.f30078a;
        q.j jVar = (q.j) this.f35910b;
        List list = (List) fVar.f16407c;
        q.j jVar2 = new q.j(list.size());
        int size = list.size();
        int i4 = 0;
        while (i4 < size) {
            n1.s sVar2 = (n1.s) list.get(i4);
            long j10 = sVar2.f28332a;
            int iB = r.a.b(jVar.f30075b, jVar.f30077d, j10);
            if (iB < 0 || (obj = jVar.f30076c[iB]) == obj2) {
                obj = null;
            }
            r rVar = (r) obj;
            if (rVar == null) {
                j = sVar2.f28333b;
                jX = sVar2.f28335d;
                z2 = false;
            } else {
                long j11 = rVar.f28329a;
                boolean z8 = rVar.f28331c;
                jX = sVar.x(rVar.f28330b);
                j = j11;
                z2 = z8;
            }
            long j12 = sVar2.f28332a;
            List list2 = list;
            int i10 = size;
            jVar2.c(j12, new q(j12, sVar2.f28333b, sVar2.f28335d, sVar2.f28336e, sVar2.f28337f, j, jX, z2, sVar2.f28338g, sVar2.f28340i, sVar2.j, sVar2.f28341k));
            boolean z10 = sVar2.f28336e;
            if (z10) {
                jVar.c(j10, new r(sVar2.f28333b, sVar2.f28334c, z10));
            } else {
                int iB2 = r.a.b(jVar.f30075b, jVar.f30077d, j10);
                if (iB2 >= 0) {
                    Object[] objArr = jVar.f30076c;
                    if (objArr[iB2] != obj2) {
                        objArr[iB2] = obj2;
                        jVar.f30074a = true;
                    }
                }
            }
            i4++;
            list = list2;
            size = i10;
        }
        p pVar = new p();
        pVar.f1847b = jVar2;
        pVar.f1848c = fVar;
        return pVar;
    }

    public void m() {
        ((wf.k) this.f35910b).clear();
    }

    public void n() {
        ko koVar = ((f8.d) this.f35910b).f21670b;
        if (koVar == null) {
            return;
        }
        try {
            koVar.Q2(null);
        } catch (RemoteException e10) {
            a8.m.d("Unable to call setMediaContent on delegate", e10);
        }
    }

    @Override // g.b
    public void onActivityResult(Object obj) {
        g.a aVar = (g.a) obj;
        c0 c0Var = (c0) this.f35910b;
        g4.z zVar = (g4.z) c0Var.C.pollFirst();
        if (zVar == null) {
            Log.w("FragmentManager", "No Activities were started for result for " + this);
            return;
        }
        String str = zVar.f22056a;
        int i4 = zVar.f22057b;
        g4.m mVarD = c0Var.f21927c.d(str);
        if (mVarD != null) {
            mVarD.o(i4, aVar.f21787a, aVar.f21788b);
            return;
        }
        Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        ug.m mVar = (ug.m) this.f35910b;
        Exception exception = task.getException();
        if (exception != null) {
            mVar.resumeWith(n5.i(exception));
        } else if (task.isCanceled()) {
            mVar.h(null);
        } else {
            mVar.resumeWith(task.getResult());
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        switch (this.f35909a) {
            case 3:
                if (task.isSuccessful()) {
                    return ((RecaptchaTasksClient) task.getResult()).executeTask((RecaptchaAction) this.f35910b);
                }
                Exception exception = task.getException();
                w8.z.h(exception);
                if (!(exception instanceof ab.p)) {
                    return Tasks.forException(exception);
                }
                if (Log.isLoggable("RecaptchaHandler", 4)) {
                    Log.i("RecaptchaHandler", "Ignoring error related to fetching recaptcha config - " + exception.getMessage());
                }
                return Tasks.forResult("");
            default:
                com.google.android.gms.internal.p000firebaseauthapi.f fVar = (com.google.android.gms.internal.p000firebaseauthapi.f) this.f35910b;
                if (task.isSuccessful() || task.isCanceled()) {
                    return task;
                }
                Exception exception2 = task.getException();
                if (!(exception2 instanceof com.google.android.gms.common.api.e)) {
                    return task;
                }
                int statusCode = ((com.google.android.gms.common.api.e) exception2).getStatusCode();
                if (statusCode == 43001 || statusCode == 43002 || statusCode == 43003 || statusCode == 17) {
                    return ((k9.e) fVar.f16407c).a();
                }
                if (statusCode == 43000) {
                    return Tasks.forException(new Exception("Failed to get app set ID due to an internal error. Please try again later."));
                }
                return statusCode != 15 ? task : Tasks.forException(new Exception("The operation to get app set ID timed out. Please try again later."));
        }
    }

    @Override // com.google.android.gms.internal.ads.x91
    public ListenableFuture zza() {
        i iVar = (i) this.f35910b;
        try {
            return (ListenableFuture) iVar.n4(iVar.f23164c, null, "BANNER", null, null, new Bundle()).f6765b.zzb();
        } catch (NullPointerException e10) {
            return r41.z(e10);
        }
    }

    public /* synthetic */ c(l9.c cVar, p8.g gVar) {
        this.f35909a = 24;
        this.f35910b = gVar;
    }

    public c(n nVar, RecaptchaAction recaptchaAction) {
        this.f35909a = 3;
        this.f35910b = recaptchaAction;
        Objects.requireNonNull(nVar);
    }

    public c(int i4) {
        this.f35909a = i4;
        switch (i4) {
            case 6:
                this.f35910b = new d1.d();
                break;
            case 7:
                this.f35910b = new wf.k();
                break;
            case 17:
                this.f35910b = new WeakHashMap();
                break;
            case 27:
                this.f35910b = new a0();
                break;
            case 28:
                this.f35910b = new SparseArray(10);
                break;
            case 29:
                this.f35910b = new q.j((Object) null);
                break;
            default:
                this.f35910b = new HashSet();
                break;
        }
    }

    public c(h5.c openHelper) {
        this.f35909a = 20;
        m.f(openHelper, "openHelper");
        this.f35910b = openHelper;
    }

    public c(boolean z2) {
        this.f35909a = 1;
        this.f35910b = new AtomicBoolean(z2);
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public Task then(Object obj) {
        pb.a aVar = (pb.a) obj;
        j7 j7Var = (j7) this.f35910b;
        if (aVar == null) {
            Log.w("FirebaseCrashlytics", "Received null app settings at app startup. Cannot send cached reports", null);
            return Tasks.forResult(null);
        }
        hb.n nVar = (hb.n) j7Var.f16543c;
        hb.n nVar2 = (hb.n) j7Var.f16543c;
        hb.n.a(nVar);
        nVar2.f23304m.o(null, nVar2.f23297e.f23721a);
        nVar2.f23308q.trySetResult(null);
        return Tasks.forResult(null);
    }

    public void f(int i4) {
    }

    public void g(int i4) {
    }

    public void j(int i4, float f10) {
    }
}
