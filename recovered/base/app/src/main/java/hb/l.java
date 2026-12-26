package hb;

import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f23284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Throwable f23285b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Thread f23286c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.internal.consent_sdk.d f23287d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n f23288e;

    public l(n nVar, long j, Throwable th2, Thread thread, com.google.android.gms.internal.consent_sdk.d dVar) {
        this.f23288e = nVar;
        this.f23284a = j;
        this.f23285b = th2;
        this.f23286c = thread;
        this.f23287d = dVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() throws Throwable {
        long j = this.f23284a;
        long j10 = j / 1000;
        n nVar = this.f23288e;
        String strF = nVar.f();
        if (strF == null) {
            Log.e("FirebaseCrashlytics", "Tried to write a fatal exception while no session was open.", null);
            return Tasks.forResult(null);
        }
        nVar.f23295c.g();
        nb.c cVar = nVar.f23304m;
        cVar.getClass();
        String strConcat = "Persisting fatal event for session ".concat(strF);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", strConcat, null);
        }
        cVar.k(this.f23285b, this.f23286c, "crash", new jb.c(strF, j10, wf.u.f35061a), true);
        try {
            nb.c cVar2 = nVar.f23299g;
            String str = ".ae" + j;
            cVar2.getClass();
            if (!new File((File) cVar2.f28446c, str).createNewFile()) {
                throw new IOException("Create new file failed.");
            }
        } catch (IOException e10) {
            Log.w("FirebaseCrashlytics", "Could not create app exception marker file.", e10);
        }
        com.google.android.gms.internal.consent_sdk.d dVar = this.f23287d;
        nVar.b(false, dVar, false);
        nVar.c(new d().f23263a, Boolean.FALSE);
        if (!nVar.f23294b.a()) {
            return Tasks.forResult(null);
        }
        Task task = ((TaskCompletionSource) ((AtomicReference) dVar.f15915i).get()).getTask();
        ib.b bVar = nVar.f23297e.f23721a;
        r8.i iVar = new r8.i();
        iVar.f31512a = this;
        return task.onSuccessTask(bVar, iVar);
    }
}
