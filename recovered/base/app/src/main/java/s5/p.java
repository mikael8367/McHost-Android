package s5;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.os.Trace;
import androidx.room.a1;
import androidx.room.v0;
import androidx.work.impl.WorkDatabase;
import cf.j5;
import cf.nj;
import cf.rc;
import cf.sj;
import java.util.List;
import qf.t1;
import r5.g0;
import ug.e0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p extends g0 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static p f32021k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static p f32022l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Object f32023m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f32024a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r5.b f32025b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WorkDatabase f32026c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c6.a f32027d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f32028e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f32029f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final r8.i f32030g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f32031h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public BroadcastReceiver.PendingResult f32032i;
    public final y5.j j;

    static {
        r5.v.g("WorkManagerImpl");
        f32021k = null;
        f32022l = null;
        f32023m = new Object();
    }

    public p(Context context, final r5.b bVar, c6.a aVar, final WorkDatabase workDatabase, final List list, c cVar, y5.j jVar) {
        int i4 = 0;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext.isDeviceProtectedStorage()) {
            throw new IllegalStateException("Cannot initialize WorkManager in direct boot mode");
        }
        r5.v vVar = new r5.v(bVar.f31414h);
        synchronized (r5.v.f31481b) {
            try {
                if (r5.v.f31482c == null) {
                    r5.v.f31482c = vVar;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f32024a = applicationContext;
        this.f32027d = aVar;
        this.f32026c = workDatabase;
        this.f32029f = cVar;
        this.j = jVar;
        this.f32025b = bVar;
        this.f32028e = list;
        c6.c cVar2 = (c6.c) aVar;
        ug.y yVar = cVar2.f2972b;
        kotlin.jvm.internal.m.e(yVar, "taskExecutor.taskCoroutineDispatcher");
        zg.d dVarB = e0.b(yVar);
        this.f32030g = new r8.i(workDatabase);
        final a1 a1Var = cVar2.f2971a;
        String str = g.f32002a;
        cVar.a(new a() { // from class: s5.f
            @Override // s5.a
            public final void d(a6.j jVar2, boolean z2) {
                a1Var.execute(new i7.a(list, jVar2, bVar, workDatabase, 2));
            }
        });
        aVar.a(new b6.c(applicationContext, this));
        String str2 = j.f32007a;
        if (b6.i.a(applicationContext, bVar)) {
            a6.v vVar2 = (a6.v) workDatabase.workSpecDao();
            vVar2.getClass();
            int i10 = 6;
            xg.k.s(new androidx.room.m(i10, xg.k.m(xg.k.g(new androidx.room.m(4, rc.i(vVar2.f250a, new String[]{"workspec"}, new af.i(new a6.u(i4, vVar2, v0.Q(0, "SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1")), 1)), new i(4, null)), -1)), new gf.h(applicationContext, null)), dVarB);
        }
    }

    public static p d(Context context) {
        p pVar;
        Object obj = f32023m;
        synchronized (obj) {
            try {
                synchronized (obj) {
                    try {
                        pVar = f32021k;
                        if (pVar == null) {
                            pVar = f32022l;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return pVar;
            } catch (Throwable th3) {
                throw th3;
            }
        }
        if (pVar != null) {
            return pVar;
        }
        context.getApplicationContext();
        throw new IllegalStateException("WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider.");
    }

    public final r5.w c(String name) {
        kotlin.jvm.internal.m.f(name, "name");
        r5.w wVar = this.f32025b.f31418m;
        String strConcat = "CancelWorkByName_".concat(name);
        a1 a1Var = ((c6.c) this.f32027d).f2971a;
        kotlin.jvm.internal.m.e(a1Var, "workManagerImpl.workTask…ecutor.serialTaskExecutor");
        return sj.k(wVar, strConcat, a1Var, new a0.g(4, name, this));
    }

    public final r2.k e() {
        WorkDatabase workDatabase = this.f32026c;
        kotlin.jvm.internal.m.f(workDatabase, "<this>");
        c6.a executor = this.f32027d;
        kotlin.jvm.internal.m.f(executor, "executor");
        b6.j jVar = new b6.j(1);
        a1 a1Var = ((c6.c) executor).f2971a;
        kotlin.jvm.internal.m.e(a1Var, "executor.serialTaskExecutor");
        return nj.g(a1Var, "loadStatusFuture", new a0.g(5, jVar, workDatabase));
    }

    public final void f() {
        synchronized (f32023m) {
            try {
                this.f32031h = true;
                BroadcastReceiver.PendingResult pendingResult = this.f32032i;
                if (pendingResult != null) {
                    pendingResult.finish();
                    this.f32032i = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void g() {
        r5.w wVar = this.f32025b.f31418m;
        t1 t1Var = new t1(this, 3);
        kotlin.jvm.internal.m.f(wVar, "<this>");
        boolean zW = j5.w();
        if (zW) {
            try {
                Trace.beginSection(j5.D("ReschedulingWork"));
            } finally {
                if (zW) {
                    Trace.endSection();
                }
            }
        }
        t1Var.invoke();
    }
}
