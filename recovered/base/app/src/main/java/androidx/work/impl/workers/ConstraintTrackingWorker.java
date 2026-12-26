package androidx.work.impl.workers;

import a6.r;
import a6.s;
import af.f1;
import af.k2;
import af.t3;
import android.content.Context;
import android.os.Build;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import bg.a;
import cf.n5;
import cg.c;
import d6.b;
import d6.i;
import h1.g;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.m;
import r5.k0;
import r5.q;
import r5.t;
import r5.u;
import r5.v;
import s5.p;
import ug.e0;
import ug.y;
import y5.j;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ConstraintTrackingWorker extends CoroutineWorker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WorkerParameters f1799a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConstraintTrackingWorker(Context appContext, WorkerParameters workerParameters) {
        super(appContext, workerParameters);
        m.f(appContext, "appContext");
        m.f(workerParameters, "workerParameters");
        this.f1799a = workerParameters;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(ConstraintTrackingWorker constraintTrackingWorker, u uVar, g gVar, r rVar, c cVar) {
        b bVar;
        if (cVar instanceof b) {
            bVar = (b) cVar;
            int i4 = bVar.f19407c;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                bVar.f19407c = i4 - Integer.MIN_VALUE;
            } else {
                bVar = new b(constraintTrackingWorker, cVar);
            }
        } else {
            bVar = new b(constraintTrackingWorker, cVar);
        }
        Object objM = bVar.f19405a;
        a aVar = a.f2840a;
        int i10 = bVar.f19407c;
        if (i10 == 0) {
            n5.y(objM);
            f1 f1Var = new f1(uVar, gVar, rVar, (ag.c) null);
            bVar.f19407c = 1;
            objM = e0.m(f1Var, bVar);
            if (objM == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(objM);
        }
        m.e(objM, "delegate: ListenableWork….cancel()\n        }\n    }");
        return objM;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public static final Object b(ConstraintTrackingWorker constraintTrackingWorker, c cVar) {
        d6.c cVar2;
        u uVar;
        ConstraintTrackingWorker constraintTrackingWorker2;
        int stopReason;
        WorkerParameters workerParameters = constraintTrackingWorker.f1799a;
        if (cVar instanceof d6.c) {
            cVar2 = (d6.c) cVar;
            int i4 = cVar2.f19412e;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                cVar2.f19412e = i4 - Integer.MIN_VALUE;
            } else {
                cVar2 = new d6.c(constraintTrackingWorker, cVar);
            }
        } else {
            cVar2 = new d6.c(constraintTrackingWorker, cVar);
        }
        d6.c cVar3 = cVar2;
        Object objP = cVar3.f19410c;
        a aVar = a.f2840a;
        int i10 = cVar3.f19412e;
        if (i10 == 0) {
            n5.y(objP);
            String strB = constraintTrackingWorker.getInputData().b("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME");
            if (strB == null || strB.length() == 0) {
                v.e().c(i.f19424a, "No worker to delegate to.");
                return new q();
            }
            p pVarD = p.d(constraintTrackingWorker.getApplicationContext());
            s sVarWorkSpecDao = pVarD.f32026c.workSpecDao();
            String string = constraintTrackingWorker.getId().toString();
            m.e(string, "id.toString()");
            r rVarJ = ((a6.v) sVarWorkSpecDao).j(string);
            if (rVarJ == null) {
                return new q();
            }
            j jVar = pVarD.j;
            m.e(jVar, "workManagerImpl.trackers");
            g gVar = new g(jVar);
            if (!gVar.b(rVarJ)) {
                String str = i.f19424a;
                v.e().a(str, "Constraints not met for delegate " + strB + ". Requesting retry.");
                return new r5.r();
            }
            v.e().a(i.f19424a, "Constraints met for delegate ".concat(strB));
            try {
                k0 workerFactory = constraintTrackingWorker.getWorkerFactory();
                Context applicationContext = constraintTrackingWorker.getApplicationContext();
                m.e(applicationContext, "applicationContext");
                u uVarA = workerFactory.a(applicationContext, strB, workerParameters);
                c6.b bVar = workerParameters.f1780h.f2974d;
                m.e(bVar, "workerParameters.taskExecutor.mainThreadExecutor");
                try {
                    y yVarR = e0.r(bVar);
                    uVar = uVarA;
                    try {
                        k2 k2Var = new k2(constraintTrackingWorker, uVar, gVar, rVarJ, null, 22);
                        cVar3.f19408a = constraintTrackingWorker;
                        cVar3.f19409b = uVar;
                        cVar3.f19412e = 1;
                        objP = e0.P(yVarR, k2Var, cVar3);
                        if (objP == aVar) {
                            return aVar;
                        }
                        constraintTrackingWorker2 = constraintTrackingWorker;
                        return (t) objP;
                    } catch (CancellationException e10) {
                        e = e10;
                        constraintTrackingWorker2 = constraintTrackingWorker;
                    }
                } catch (CancellationException e11) {
                    e = e11;
                    uVar = uVarA;
                }
            } catch (Throwable unused) {
                v.e().a(i.f19424a, "No worker to delegate to.");
                pVarD.f32025b.getClass();
                return new q();
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            u uVar2 = cVar3.f19409b;
            ConstraintTrackingWorker constraintTrackingWorker3 = cVar3.f19408a;
            try {
                n5.y(objP);
                uVar = uVar2;
                constraintTrackingWorker2 = constraintTrackingWorker3;
                try {
                    return (t) objP;
                } catch (CancellationException e12) {
                    e = e12;
                }
            } catch (CancellationException e13) {
                e = e13;
                uVar = uVar2;
                constraintTrackingWorker2 = constraintTrackingWorker3;
            }
        }
        if (constraintTrackingWorker2.isStopped() || (e instanceof d6.a)) {
            if (Build.VERSION.SDK_INT < 31) {
                stopReason = -512;
            } else if (constraintTrackingWorker2.isStopped()) {
                stopReason = constraintTrackingWorker2.getStopReason();
            } else {
                if (!(e instanceof d6.a)) {
                    throw new IllegalStateException("Unreachable");
                }
                stopReason = ((d6.a) e).f19404a;
            }
            uVar.stop(stopReason);
        }
        if (e instanceof d6.a) {
            return new r5.r();
        }
        throw e;
    }

    @Override // androidx.work.CoroutineWorker
    public final Object doWork(ag.c cVar) {
        Executor backgroundExecutor = getBackgroundExecutor();
        m.e(backgroundExecutor, "backgroundExecutor");
        return e0.P(e0.r(backgroundExecutor), new t3(this, (ag.c) null, 7), cVar);
    }
}
