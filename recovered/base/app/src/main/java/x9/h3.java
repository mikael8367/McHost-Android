package x9;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.os.Looper;
import com.google.android.gms.internal.ads.e6;
import com.google.android.gms.internal.ads.lg;
import com.google.android.gms.internal.ads.oi;
import com.google.android.gms.internal.ads.vm;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35567a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f35568b;

    public /* synthetic */ h3(Object obj, int i4) {
        this.f35567a = i4;
        this.f35568b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:109:0x02fc  */
    @Override // java.lang.Runnable
    public final void run() {
        boolean zA;
        int i4 = 1;
        switch (this.f35567a) {
            case 0:
                i3 i3Var = (i3) this.f35568b;
                k3 k3Var = (k3) i3Var.f35584c.f31916c;
                k3Var.x();
                j1 j1Var = (j1) k3Var.f20791a;
                t0 t0Var = j1Var.f35599f;
                Context context = j1Var.f35593a;
                j1.l(t0Var);
                t0Var.I.e("Application going to the background");
                a1 a1Var = j1Var.f35598e;
                j1.j(a1Var);
                a1Var.O.b(true);
                k3Var.x();
                k3Var.f35615d = true;
                g gVar = j1Var.f35597d;
                if (!gVar.O()) {
                    long j = i3Var.f35583b;
                    e6 e6Var = k3Var.f35617f;
                    e6Var.e(j, false, false);
                    ((j3) e6Var.f7565c).c();
                }
                long j10 = i3Var.f35582a;
                j1.l(t0Var);
                t0Var.H.f(Long.valueOf(j10), "Application backgrounded at: timestamp_millis");
                k2 k2Var = j1Var.I;
                j1.k(k2Var);
                k2Var.x();
                j1 j1Var2 = (j1) k2Var.f20791a;
                k2Var.y();
                c3 c3VarO = j1Var2.o();
                c3VarO.x();
                c3VarO.y();
                if (c3VarO.F()) {
                    e4 e4Var = ((j1) c3VarO.f20791a).E;
                    j1.j(e4Var);
                    if (e4Var.j0() >= 242600) {
                        c3 c3VarO2 = j1Var2.o();
                        c3VarO2.x();
                        c3VarO2.y();
                        c3VarO2.N(new x2(c3VarO2, c3VarO2.P(true), i4));
                    }
                } else {
                    c3 c3VarO3 = j1Var2.o();
                    c3VarO3.x();
                    c3VarO3.y();
                    c3VarO3.N(new x2(c3VarO3, c3VarO3.P(true), i4));
                }
                if (gVar.K(null, e0.N0)) {
                    e4 e4Var2 = j1Var.E;
                    j1.j(e4Var2);
                    long jG = e4Var2.d0(context.getPackageName(), gVar.f35530c) ? 1000L : gVar.G(context.getPackageName(), e0.E);
                    j1.l(t0Var);
                    t0Var.J.f(Long.valueOf(jG), "[sgtm] Scheduling batch upload with minimum latency in millis");
                    j1.g(j1Var.Q);
                    j1Var.Q.B(jG);
                    return;
                }
                return;
            case 1:
                z3 z3Var = (z3) this.f35568b;
                z3Var.h().x();
                z3Var.G = new b1(z3Var);
                m mVar = new m(z3Var);
                mVar.z();
                z3Var.f35878c = mVar;
                d1 d1Var = z3Var.f35874a;
                g gVarE0 = z3Var.e0();
                w8.z.h(d1Var);
                gVarE0.f35531d = d1Var;
                e3 e3Var = new e3(z3Var);
                e3Var.z();
                z3Var.E = e3Var;
                c cVar = new c(z3Var);
                cVar.z();
                z3Var.f35884f = cVar;
                w0 w0Var = new w0(z3Var, i4);
                w0Var.z();
                z3Var.D = w0Var;
                p3 p3Var = new p3(z3Var);
                p3Var.z();
                z3Var.f35882e = p3Var;
                z3Var.f35880d = new u6.b(z3Var);
                if (z3Var.N != z3Var.O) {
                    z3Var.c().f35750f.g("Not all upload components initialized", Integer.valueOf(z3Var.N), Integer.valueOf(z3Var.O));
                }
                z3Var.I.set(true);
                z3Var.c().J.e("UploadController is now fully initialized");
                z3Var.h().x();
                m mVar2 = z3Var.f35878c;
                z3.T(mVar2);
                mVar2.J();
                m mVar3 = z3Var.f35878c;
                z3.T(mVar3);
                mVar3.x();
                mVar3.y();
                if (mVar3.k0()) {
                    d0 d0Var = e0.f35497u0;
                    if (((Long) d0Var.a(null)).longValue() != 0) {
                        SQLiteDatabase sQLiteDatabaseQ0 = mVar3.q0();
                        j1 j1Var3 = (j1) mVar3.f20791a;
                        j1Var3.G.getClass();
                        int iDelete = sQLiteDatabaseQ0.delete("trigger_uris", "abs(timestamp_millis - ?) > cast(? as integer)", new String[]{String.valueOf(System.currentTimeMillis()), String.valueOf(d0Var.a(null))});
                        if (iDelete > 0) {
                            t0 t0Var2 = j1Var3.f35599f;
                            j1.l(t0Var2);
                            t0Var2.J.f(Integer.valueOf(iDelete), "Deleted stale trigger uris. rowsDeleted");
                        }
                    }
                }
                if (z3Var.E.D.a() == 0) {
                    z0 z0Var = z3Var.E.D;
                    z3Var.f().getClass();
                    z0Var.b(System.currentTimeMillis());
                }
                z3Var.N();
                return;
            case 2:
                j1 j1Var4 = (j1) ((lg) this.f35568b).f10216b;
                j1.g(j1Var4.Q);
                j1Var4.Q.B(((Long) e0.D.a(null)).longValue());
                return;
            case 3:
                j1 j1Var5 = (j1) this.f35568b;
                e4 e4Var3 = j1Var5.E;
                k2 k2Var2 = j1Var5.I;
                j1.j(e4Var3);
                e4Var3.x();
                if (e4Var3.V() != 1) {
                    t0 t0Var3 = j1Var5.f35599f;
                    j1.l(t0Var3);
                    t0Var3.E.e("registerTrigger called but app not eligible");
                    return;
                }
                j1.k(k2Var2);
                k2Var2.x();
                z1 z1Var = k2Var2.H;
                if (z1Var != null) {
                    z1Var.c();
                }
                j1.k(k2Var2);
                new Thread(new y1(k2Var2, 3)).start();
                return;
            case 4:
                y7.b bVar = (y7.b) this.f35568b;
                if (bVar.D) {
                    bVar.f36523c.finish();
                    return;
                }
                return;
            case 5:
                ((y7.d) this.f35568b).i4();
                return;
            case 6:
                ea.l lVar = (ea.l) this.f35568b;
                Thread.currentThread();
                lVar.getClass();
                lVar.v();
                return;
            case 7:
                z7.b0 b0Var = (z7.b0) this.f35568b;
                if (b0Var.f36946b) {
                    if (!(b0Var.l() && b0Var.m()) && ((Boolean) vm.f13924b.o()).booleanValue()) {
                        synchronized (b0Var.f36945a) {
                            try {
                                if (Looper.getMainLooper() == null) {
                                    return;
                                }
                                if (b0Var.f36949e == null) {
                                    b0Var.f36949e = new oi();
                                }
                                oi oiVar = b0Var.f36949e;
                                synchronized (oiVar.f11328c) {
                                    try {
                                        if (oiVar.f11326a) {
                                            int i10 = z7.z.f37050b;
                                            a8.m.a("Content hash thread already started, quitting...");
                                        } else {
                                            oiVar.f11326a = true;
                                            oiVar.start();
                                        }
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                                int i11 = z7.z.f37050b;
                                a8.m.e("start fetching content...");
                                return;
                            } catch (Throwable th3) {
                                throw th3;
                            }
                        }
                    }
                    return;
                }
                return;
            default:
                zc.h hVar = (zc.h) this.f35568b;
                synchronized (hVar) {
                    zA = hVar.a();
                    if (zA) {
                        synchronized (hVar) {
                            hVar.f37191b = true;
                        }
                    }
                }
                if (zA) {
                    zc.i iVarC = hVar.f37205q.c();
                    hVar.f37204p.getClass();
                    if (new Date(System.currentTimeMillis()).before(iVarC.f37208b)) {
                        hVar.h();
                        return;
                    }
                    cc.c cVar2 = (cc.c) hVar.f37199k;
                    Task taskD = cVar2.d();
                    Task taskC = cVar2.c();
                    Task<TContinuationResult> taskContinueWithTask = Tasks.whenAllComplete((Task<?>[]) new Task[]{taskD, taskC}).continueWithTask(hVar.f37197h, new ad.b(13, hVar, taskD, taskC));
                    Tasks.whenAllComplete((Task<?>[]) new Task[]{taskContinueWithTask}).continueWith(hVar.f37197h, new bb.r(14, hVar, taskContinueWithTask));
                    return;
                }
                return;
        }
    }

    public h3(z3 z3Var, d7.j jVar) {
        this.f35567a = 1;
        this.f35568b = z3Var;
    }
}
