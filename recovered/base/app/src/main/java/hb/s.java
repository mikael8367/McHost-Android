package hb;

import android.content.Context;
import android.util.Log;
import com.google.android.gms.internal.p000firebaseauthapi.j7;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.File;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f23319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v f23320b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j7 f23321c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f23322d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.gms.internal.p000firebaseauthapi.f f23323e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.gms.internal.p000firebaseauthapi.f f23324f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public n f23325g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final z f23326h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final nb.c f23327i;
    public final db.a j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final db.a f23328k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final i f23329l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final eb.b f23330m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final r8.i f23331n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ib.d f23332o;

    public s(ra.e eVar, z zVar, eb.b bVar, v vVar, db.a aVar, db.a aVar2, nb.c cVar, i iVar, r8.i iVar2, ib.d dVar) {
        this.f23320b = vVar;
        eVar.a();
        this.f23319a = eVar.f31526a;
        this.f23326h = zVar;
        this.f23330m = bVar;
        this.j = aVar;
        this.f23328k = aVar2;
        this.f23327i = cVar;
        this.f23329l = iVar;
        this.f23331n = iVar2;
        this.f23332o = dVar;
        this.f23322d = System.currentTimeMillis();
        this.f23321c = new j7(9);
    }

    public final void a(com.google.android.gms.internal.consent_sdk.d dVar) {
        ib.d.a();
        ib.d.a();
        this.f23323e.g();
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "Initialization marker file was created.", null);
        }
        try {
            try {
                this.j.c(new r(this));
                this.f23325g.h();
                if (!dVar.b().f29897b.f8190a) {
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", "Collection of crash reports disabled in Crashlytics settings.", null);
                    }
                    throw new RuntimeException("Collection of crash reports disabled in Crashlytics settings.");
                }
                if (!this.f23325g.e(dVar)) {
                    Log.w("FirebaseCrashlytics", "Previous sessions could not be finalized.", null);
                }
                this.f23325g.i(((TaskCompletionSource) ((AtomicReference) dVar.f15915i).get()).getTask());
                c();
            } catch (Exception e10) {
                Log.e("FirebaseCrashlytics", "Crashlytics encountered a problem during asynchronous initialization.", e10);
                c();
            }
        } catch (Throwable th2) {
            c();
            throw th2;
        }
    }

    public final void b(com.google.android.gms.internal.consent_sdk.d dVar) {
        Future<?> futureSubmit = this.f23332o.f23721a.f23717a.submit(new o(this, dVar, 1));
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Crashlytics detected incomplete initialization on previous app launch. Will initialize synchronously.", null);
        }
        try {
            futureSubmit.get(3L, TimeUnit.SECONDS);
        } catch (InterruptedException e10) {
            Log.e("FirebaseCrashlytics", "Crashlytics was interrupted during initialization.", e10);
            Thread.currentThread().interrupt();
        } catch (ExecutionException e11) {
            Log.e("FirebaseCrashlytics", "Crashlytics encountered a problem during initialization.", e11);
        } catch (TimeoutException e12) {
            Log.e("FirebaseCrashlytics", "Crashlytics timed out during initialization.", e12);
        }
    }

    public final void c() {
        ib.d.a();
        try {
            com.google.android.gms.internal.p000firebaseauthapi.f fVar = this.f23323e;
            nb.c cVar = (nb.c) fVar.f16407c;
            String str = (String) fVar.f16406b;
            cVar.getClass();
            if (new File((File) cVar.f28446c, str).delete()) {
                return;
            }
            Log.w("FirebaseCrashlytics", "Initialization marker file was not properly removed.", null);
        } catch (Exception e10) {
            Log.e("FirebaseCrashlytics", "Problem encountered deleting Crashlytics initialization marker.", e10);
        }
    }
}
