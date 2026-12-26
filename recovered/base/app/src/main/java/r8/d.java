package r8;

import android.os.AsyncTask;
import android.util.Log;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import com.google.android.gms.common.api.l;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public o4.a f31498a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f31499b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f31500c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f31501d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f31502e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Executor f31503f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile p4.a f31504g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile p4.a f31505h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Semaphore f31506i;
    public final Set j;

    public d(SignInHubActivity signInHubActivity, Set set) {
        signInHubActivity.getApplicationContext();
        this.f31506i = new Semaphore(0);
        this.j = set;
    }

    public final void a() {
        if (this.f31504g != null) {
            boolean z2 = this.f31499b;
            if (!z2) {
                if (z2) {
                    c();
                } else {
                    this.f31502e = true;
                }
            }
            if (this.f31505h != null) {
                this.f31504g.getClass();
                this.f31504g = null;
                return;
            }
            this.f31504g.getClass();
            p4.a aVar = this.f31504g;
            aVar.f29630c.set(true);
            if (aVar.f29628a.cancel(false)) {
                this.f31505h = this.f31504g;
            }
            this.f31504g = null;
        }
    }

    public final void b() {
        if (this.f31505h != null || this.f31504g == null) {
            return;
        }
        this.f31504g.getClass();
        if (this.f31503f == null) {
            this.f31503f = AsyncTask.THREAD_POOL_EXECUTOR;
        }
        p4.a aVar = this.f31504g;
        Executor executor = this.f31503f;
        if (aVar.f29629b == 1) {
            aVar.f29629b = 2;
            executor.execute(aVar.f29628a);
            return;
        }
        int iD = t.f.d(aVar.f29629b);
        if (iD == 1) {
            throw new IllegalStateException("Cannot execute task: the task is already running.");
        }
        if (iD == 2) {
            throw new IllegalStateException("Cannot execute task: the task has already been executed (a task can be executed only once)");
        }
        throw new IllegalStateException("We should never reach this state");
    }

    public final void c() {
        a();
        this.f31504g = new p4.a(this);
        b();
    }

    public final void d() {
        Iterator it = this.j.iterator();
        if (it.hasNext()) {
            ((l) it.next()).getClass();
            throw new UnsupportedOperationException();
        }
        try {
            this.f31506i.tryAcquire(0, 5L, TimeUnit.SECONDS);
        } catch (InterruptedException e10) {
            Log.i("GACSignInLoader", "Unexpected InterruptedException", e10);
            Thread.currentThread().interrupt();
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(64);
        Class<?> cls = getClass();
        sb2.append(cls.getSimpleName());
        sb2.append("{");
        sb2.append(Integer.toHexString(System.identityHashCode(cls)));
        sb2.append(" id=0}");
        return sb2.toString();
    }
}
