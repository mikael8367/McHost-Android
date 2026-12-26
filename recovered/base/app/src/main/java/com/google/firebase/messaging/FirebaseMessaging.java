package com.google.firebase.messaging;

import android.app.Application;
import android.app.NotificationManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import androidx.room.z0;
import bb.f;
import bb.r;
import bc.b;
import cf.a5;
import cf.j5;
import cf.n5;
import com.google.android.gms.common.api.internal.z;
import com.google.android.gms.internal.ads.vf0;
import com.google.android.gms.internal.ads.wz;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.FirebaseMessaging;
import ic.a0;
import ic.h;
import ic.j;
import ic.l;
import ic.w;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import r8.i;
import ra.e;
import u8.m;
import v7.n;
import we.d;
import yb.c;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class FirebaseMessaging {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static i f18356m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static ScheduledThreadPoolExecutor f18358o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f18359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f18360b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n f18361c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f18362d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h f18363e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final z f18364f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ScheduledThreadPoolExecutor f18365g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ThreadPoolExecutor f18366h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final vf0 f18367i;
    public final cc.d j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f18368k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final long f18355l = TimeUnit.HOURS.toSeconds(8);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static b f18357n = new f(6);

    public FirebaseMessaging(final e eVar, b bVar, b bVar2, final cc.d dVar, b bVar3, c cVar) {
        eVar.a();
        final vf0 vf0Var = new vf0(eVar.f31526a, 2);
        eVar.a();
        u8.c cVar2 = new u8.c(eVar.f31526a);
        n nVar = new n();
        nVar.f34143a = eVar;
        nVar.f34144b = vf0Var;
        nVar.f34145c = cVar2;
        nVar.f34146d = bVar;
        nVar.f34147e = bVar2;
        nVar.f34148f = dVar;
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new a8.b("Firebase-Messaging-Task", 2));
        final int i4 = 1;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new a8.b("Firebase-Messaging-Init", 2));
        final int i10 = 0;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new a8.b("Firebase-Messaging-File-Io", 2));
        this.f18368k = false;
        f18357n = bVar3;
        this.f18359a = eVar;
        this.f18364f = new z(this, cVar);
        eVar.a();
        final Context context = eVar.f31526a;
        this.f18360b = context;
        ic.i iVar = new ic.i();
        this.f18367i = vf0Var;
        this.f18361c = nVar;
        this.j = dVar;
        d dVar2 = new d(context, eVar, dVar, nVar, vf0Var);
        this.f18362d = dVar2;
        this.f18363e = new h(executorServiceNewSingleThreadExecutor);
        this.f18365g = scheduledThreadPoolExecutor;
        this.f18366h = threadPoolExecutor;
        eVar.a();
        Context context2 = eVar.f31526a;
        if (context2 instanceof Application) {
            ((Application) context2).registerActivityLifecycleCallbacks(iVar);
        } else {
            Log.w("FirebaseMessaging", "Context " + context2 + " was not an application, can't register for lifecycle callbacks. Some notification events may be dropped as a result.");
        }
        if (dVar2.n()) {
            j jVar = new j(this);
            cc.c cVar3 = (cc.c) dVar;
            synchronized (cVar3) {
                cVar3.f3140k.add(jVar);
            }
        }
        scheduledThreadPoolExecutor.execute(new Runnable(this) { // from class: ic.k

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ FirebaseMessaging f23789b;

            {
                this.f23789b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Task taskForException;
                int i11;
                switch (i10) {
                    case 0:
                        FirebaseMessaging firebaseMessaging = this.f23789b;
                        if (firebaseMessaging.f18364f.h() && firebaseMessaging.i(firebaseMessaging.e())) {
                            synchronized (firebaseMessaging) {
                                if (!firebaseMessaging.f18368k) {
                                    firebaseMessaging.h(0L);
                                }
                                break;
                            }
                            return;
                        }
                        return;
                    default:
                        FirebaseMessaging firebaseMessaging2 = this.f23789b;
                        final Context context3 = firebaseMessaging2.f18360b;
                        j5.t(context3);
                        v7.n nVar2 = firebaseMessaging2.f18361c;
                        final boolean zG = firebaseMessaging2.g();
                        if (Build.VERSION.SDK_INT >= 29) {
                            SharedPreferences sharedPreferencesR = n5.r(context3);
                            if (!sharedPreferencesR.contains("proxy_retention") || sharedPreferencesR.getBoolean("proxy_retention", false) != zG) {
                                u8.c cVar4 = (u8.c) nVar2.f34145c;
                                if (cVar4.f33343c.n() >= 241100000) {
                                    Bundle bundle = new Bundle();
                                    bundle.putBoolean("proxy_retention", zG);
                                    u8.m mVarO = u8.m.o(cVar4.f33342b);
                                    synchronized (mVarO) {
                                        i11 = mVarO.f33374b;
                                        mVarO.f33374b = i11 + 1;
                                    }
                                    taskForException = mVarO.s(new u8.l(i11, 4, bundle, 0));
                                } else {
                                    taskForException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
                                }
                                taskForException.addOnSuccessListener(new i3.d(0), new OnSuccessListener() { // from class: ic.t
                                    @Override // com.google.android.gms.tasks.OnSuccessListener
                                    public final void onSuccess(Object obj) {
                                        SharedPreferences.Editor editorEdit = n5.r(context3).edit();
                                        editorEdit.putBoolean("proxy_retention", zG);
                                        editorEdit.apply();
                                    }
                                });
                            }
                        }
                        if (firebaseMessaging2.g()) {
                            firebaseMessaging2.f();
                            return;
                        }
                        return;
                }
            }
        });
        final ScheduledThreadPoolExecutor scheduledThreadPoolExecutor2 = new ScheduledThreadPoolExecutor(1, new a8.b("Firebase-Messaging-Topics-Io", 2));
        int i11 = a0.f23740i;
        Tasks.call(scheduledThreadPoolExecutor2, new Callable() { // from class: ic.z
            @Override // java.util.concurrent.Callable
            public final Object call() {
                y yVar;
                Context context3 = context;
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor3 = scheduledThreadPoolExecutor2;
                vf0 vf0Var2 = vf0Var;
                ra.e eVar2 = eVar;
                FirebaseMessaging firebaseMessaging = this;
                cc.d dVar3 = dVar;
                synchronized (y.class) {
                    try {
                        WeakReference weakReference = y.f23825c;
                        yVar = weakReference != null ? (y) weakReference.get() : null;
                        if (yVar == null) {
                            SharedPreferences sharedPreferences = context3.getSharedPreferences("com.google.android.gms.appid", 0);
                            y yVar2 = new y(sharedPreferences, scheduledThreadPoolExecutor3);
                            synchronized (yVar2) {
                                yVar2.f23826a = we.d.i(sharedPreferences, scheduledThreadPoolExecutor3);
                            }
                            y.f23825c = new WeakReference(yVar2);
                            yVar = yVar2;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return new a0(vf0Var2, yVar, new ze.f(eVar2, firebaseMessaging, dVar3), context3, scheduledThreadPoolExecutor3);
            }
        }).addOnSuccessListener(scheduledThreadPoolExecutor, new l(this, i10));
        scheduledThreadPoolExecutor.execute(new Runnable(this) { // from class: ic.k

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ FirebaseMessaging f23789b;

            {
                this.f23789b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Task taskForException;
                int i12;
                switch (i4) {
                    case 0:
                        FirebaseMessaging firebaseMessaging = this.f23789b;
                        if (firebaseMessaging.f18364f.h() && firebaseMessaging.i(firebaseMessaging.e())) {
                            synchronized (firebaseMessaging) {
                                if (!firebaseMessaging.f18368k) {
                                    firebaseMessaging.h(0L);
                                }
                                break;
                            }
                            return;
                        }
                        return;
                    default:
                        FirebaseMessaging firebaseMessaging2 = this.f23789b;
                        final Context context3 = firebaseMessaging2.f18360b;
                        j5.t(context3);
                        v7.n nVar2 = firebaseMessaging2.f18361c;
                        final boolean zG = firebaseMessaging2.g();
                        if (Build.VERSION.SDK_INT >= 29) {
                            SharedPreferences sharedPreferencesR = n5.r(context3);
                            if (!sharedPreferencesR.contains("proxy_retention") || sharedPreferencesR.getBoolean("proxy_retention", false) != zG) {
                                u8.c cVar4 = (u8.c) nVar2.f34145c;
                                if (cVar4.f33343c.n() >= 241100000) {
                                    Bundle bundle = new Bundle();
                                    bundle.putBoolean("proxy_retention", zG);
                                    u8.m mVarO = u8.m.o(cVar4.f33342b);
                                    synchronized (mVarO) {
                                        i12 = mVarO.f33374b;
                                        mVarO.f33374b = i12 + 1;
                                    }
                                    taskForException = mVarO.s(new u8.l(i12, 4, bundle, 0));
                                } else {
                                    taskForException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
                                }
                                taskForException.addOnSuccessListener(new i3.d(0), new OnSuccessListener() { // from class: ic.t
                                    @Override // com.google.android.gms.tasks.OnSuccessListener
                                    public final void onSuccess(Object obj) {
                                        SharedPreferences.Editor editorEdit = n5.r(context3).edit();
                                        editorEdit.putBoolean("proxy_retention", zG);
                                        editorEdit.apply();
                                    }
                                });
                            }
                        }
                        if (firebaseMessaging2.g()) {
                            firebaseMessaging2.f();
                            return;
                        }
                        return;
                }
            }
        });
    }

    public static void b(Runnable runnable, long j) {
        synchronized (FirebaseMessaging.class) {
            try {
                if (f18358o == null) {
                    f18358o = new ScheduledThreadPoolExecutor(1, new a8.b("TAG", 2));
                }
                f18358o.schedule(runnable, j, TimeUnit.SECONDS);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static synchronized i c(Context context) {
        try {
            if (f18356m == null) {
                f18356m = new i(context, 21);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f18356m;
    }

    @Deprecated
    public static synchronized FirebaseMessaging getInstance(e eVar) {
        FirebaseMessaging firebaseMessaging;
        firebaseMessaging = (FirebaseMessaging) eVar.b(FirebaseMessaging.class);
        w8.z.i(firebaseMessaging, "Firebase Messaging component is not present");
        return firebaseMessaging;
    }

    public final String a() throws IOException {
        Task taskContinueWithTask;
        w wVarE = e();
        if (!i(wVarE)) {
            return wVarE.f23818a;
        }
        String strP = vf0.p(this.f18359a);
        h hVar = this.f18363e;
        synchronized (hVar) {
            taskContinueWithTask = (Task) ((q.e) hVar.f23784b).get(strP);
            if (taskContinueWithTask == null) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Making new request for: " + strP);
                }
                d dVar = this.f18362d;
                taskContinueWithTask = dVar.p().continueWithTask(Executors.newSingleThreadExecutor(new a8.b("Firebase-Messaging-Task", 2)), new b7.b(dVar, 10)).onSuccessTask(this.f18366h, new ad.b(3, this, strP, wVarE)).continueWithTask((Executor) hVar.f23783a, new r(3, hVar, strP));
                ((q.e) hVar.f23784b).put(strP, taskContinueWithTask);
            } else if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Joining ongoing request for: " + strP);
            }
        }
        try {
            return (String) Tasks.await(taskContinueWithTask);
        } catch (InterruptedException | ExecutionException e10) {
            throw new IOException("FCM Registration failed!", e10);
        }
    }

    public final Task d() {
        if (this.f18362d.n()) {
            return Tasks.forException(new IllegalStateException("API disabled. Please use {@link #register()} instead or enable this API by removing {@code <meta-data android:name=\"firebase_messaging_installation_id_enabled\" android:value=\"true\" />} from your app's manifest."));
        }
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f18365g.execute(new z0(15, this, taskCompletionSource));
        return taskCompletionSource.getTask();
    }

    public final w e() {
        w wVarB;
        i iVarC = c(this.f18360b);
        e eVar = this.f18359a;
        eVar.a();
        String strF = "[DEFAULT]".equals(eVar.f31527b) ? "" : eVar.f();
        String strP = vf0.p(this.f18359a);
        synchronized (iVarC) {
            wVarB = w.b(((SharedPreferences) iVarC.f31512a).getString(strF + "|T|" + strP + "|*", null));
        }
        return wVarB;
    }

    public final void f() {
        Task taskForException;
        int i4;
        u8.c cVar = (u8.c) this.f18361c.f34145c;
        if (cVar.f33343c.n() >= 241100000) {
            m mVarO = m.o(cVar.f33342b);
            Bundle bundle = Bundle.EMPTY;
            synchronized (mVarO) {
                i4 = mVarO.f33374b;
                mVarO.f33374b = i4 + 1;
            }
            taskForException = mVarO.s(new u8.l(i4, 5, bundle, 1)).continueWith(u8.d.f33348b, kj.e.f26114b);
        } else {
            taskForException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
        }
        taskForException.addOnSuccessListener(this.f18365g, new l(this, 1));
    }

    public final boolean g() {
        Context context = this.f18360b;
        j5.t(context);
        if (Build.VERSION.SDK_INT >= 29) {
            if (Binder.getCallingUid() != context.getApplicationInfo().uid) {
                Log.e("FirebaseMessaging", "error retrieving notification delegate for package " + context.getPackageName());
                return false;
            }
            if ("com.google.android.gms".equals(((NotificationManager) context.getSystemService(NotificationManager.class)).getNotificationDelegate())) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "GMS core is set for proxying");
                }
                if (this.f18359a.b(va.b.class) != null) {
                    return true;
                }
                if (a5.j() && f18357n != null) {
                    return true;
                }
            }
        } else if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Platform doesn't support proxying.");
        }
        return false;
    }

    public final synchronized void h(long j) {
        b(new wz(this, Math.min(Math.max(30L, 2 * j), f18355l)), j);
        this.f18368k = true;
    }

    public final boolean i(w wVar) {
        String str;
        if (wVar != null) {
            String str2 = wVar.f23818a;
            String strO = this.f18367i.o();
            if (System.currentTimeMillis() <= wVar.f23820c + w.f23817d && strO.equals(wVar.f23819b)) {
                if (!this.f18362d.n()) {
                    return str2.length() <= 22;
                }
                try {
                    str = (String) Tasks.await(((cc.c) this.j).c());
                } catch (InterruptedException | ExecutionException unused) {
                    str = null;
                }
                return !str2.equalsIgnoreCase(str);
            }
        }
        return true;
    }
}
