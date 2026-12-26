package s5;

import android.content.Context;
import android.database.Cursor;
import android.os.Build;
import android.os.Trace;
import android.util.Log;
import androidx.room.v0;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import bf.x0;
import cf.j5;
import cf.n5;
import cf.th;
import com.google.android.gms.internal.ads.c10;
import com.google.android.gms.internal.ads.oa0;
import gf.m1;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import ug.e0;
import ug.h1;
import ug.i1;
import ug.k1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a6.r f31961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f31962b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f31963c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final x0 f31964d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c6.c f31965e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final r5.b f31966f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final r5.w f31967g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c f31968h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final WorkDatabase f31969i;
    public final a6.s j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final a6.b f31970k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f31971l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f31972m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final k1 f31973n;

    public a0(c10 c10Var) {
        a6.r rVar = (a6.r) c10Var.C;
        this.f31961a = rVar;
        this.f31962b = (Context) c10Var.f6746b;
        String str = rVar.f222a;
        this.f31963c = str;
        this.f31964d = (x0) c10Var.E;
        this.f31965e = (c6.c) c10Var.f6748d;
        r5.b bVar = (r5.b) c10Var.f6747c;
        this.f31966f = bVar;
        this.f31967g = bVar.f31410d;
        this.f31968h = (c) c10Var.f6749e;
        WorkDatabase workDatabase = (WorkDatabase) c10Var.f6750f;
        this.f31969i = workDatabase;
        this.j = workDatabase.workSpecDao();
        this.f31970k = workDatabase.dependencyDao();
        ArrayList arrayList = (ArrayList) c10Var.D;
        this.f31971l = arrayList;
        this.f31972m = l.c.n(com.google.android.recaptcha.internal.a.o("Work [ id=", str, ", tags={ "), wf.m.s0(arrayList, ",", null, null, null, 62), " } ]");
        this.f31973n = e0.c();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0023  */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    public static final Object a(a0 a0Var, cg.c cVar) {
        z zVar;
        boolean z2;
        bg.a aVar;
        String str;
        r5.n nVar;
        r5.n nVar2;
        r5.i iVarA;
        final a0 a0Var2 = a0Var;
        String str2 = a0Var2.f31963c;
        c6.c cVar2 = a0Var2.f31965e;
        WorkDatabase workDatabase = a0Var2.f31969i;
        r5.b bVar = a0Var2.f31966f;
        r5.w wVar = bVar.f31418m;
        a6.r rVar = a0Var2.f31961a;
        if (cVar instanceof z) {
            zVar = (z) cVar;
            int i4 = zVar.f32055d;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                zVar.f32055d = i4 - Integer.MIN_VALUE;
            } else {
                zVar = new z(a0Var2, cVar);
            }
        } else {
            zVar = new z(a0Var2, cVar);
        }
        Object objP = zVar.f32053b;
        bg.a aVar2 = bg.a.f2840a;
        int i10 = zVar.f32055d;
        try {
            if (i10 == 0) {
                n5.y(objP);
                r5.k kVar = bVar.f31411e;
                wVar.getClass();
                boolean zW = j5.w();
                String str3 = rVar.f244x;
                String str4 = rVar.f224c;
                String className = rVar.f225d;
                if (!zW || str3 == null) {
                    z2 = zW;
                    aVar = aVar2;
                    str = str3;
                } else {
                    int iHashCode = rVar.hashCode();
                    if (Build.VERSION.SDK_INT >= 29) {
                        m5.a.a(iHashCode, j5.D(str3));
                        z2 = zW;
                        aVar = aVar2;
                        str = str3;
                    } else {
                        String strD = j5.D(str3);
                        try {
                            if (j5.f4037h == null) {
                                z2 = zW;
                                try {
                                    str = str3;
                                    aVar = aVar2;
                                    try {
                                        j5.f4037h = Trace.class.getMethod("asyncTraceBegin", Long.TYPE, String.class, Integer.TYPE);
                                    } catch (Exception e10) {
                                        e = e10;
                                        j5.s("asyncTraceBegin", e);
                                    }
                                } catch (Exception e11) {
                                    e = e11;
                                    aVar = aVar2;
                                    str = str3;
                                    j5.s("asyncTraceBegin", e);
                                }
                            } else {
                                z2 = zW;
                                aVar = aVar2;
                                str = str3;
                            }
                            j5.f4037h.invoke(null, Long.valueOf(j5.f4035f), strD, Integer.valueOf(iHashCode));
                        } catch (Exception e12) {
                            e = e12;
                            z2 = zW;
                        }
                    }
                }
                final int i11 = 0;
                Boolean shouldExit = (Boolean) workDatabase.runInTransaction(new Callable(a0Var2) { // from class: s5.t

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ a0 f32045b;

                    {
                        this.f32045b = a0Var2;
                    }

                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        boolean z8;
                        switch (i11) {
                            case 0:
                                a0 a0Var3 = this.f32045b;
                                a6.r rVar2 = a0Var3.f31961a;
                                r5.e0 e0Var = rVar2.f223b;
                                String str5 = rVar2.f224c;
                                r5.e0 e0Var2 = r5.e0.f31434a;
                                if (e0Var != e0Var2) {
                                    String str6 = b0.f31984a;
                                    r5.v.e().a(str6, str5 + " is not in ENQUEUED state. Nothing more to do");
                                    return Boolean.TRUE;
                                }
                                if (rVar2.c() || (rVar2.f223b == e0Var2 && rVar2.f231k > 0)) {
                                    a0Var3.f31967g.getClass();
                                    if (System.currentTimeMillis() < rVar2.a()) {
                                        r5.v.e().a(b0.f31984a, "Delaying execution for " + str5 + " because it is being executed before schedule.");
                                        return Boolean.TRUE;
                                    }
                                }
                                return Boolean.FALSE;
                            default:
                                a0 a0Var4 = this.f32045b;
                                a6.s sVar = a0Var4.j;
                                String str7 = a0Var4.f31963c;
                                a6.v vVar = (a6.v) sVar;
                                if (vVar.i(str7) == r5.e0.f31434a) {
                                    vVar.p(r5.e0.f31435b, str7);
                                    WorkDatabase_Impl workDatabase_Impl = vVar.f250a;
                                    workDatabase_Impl.assertNotSuspendingTransaction();
                                    a6.i iVar = vVar.f258i;
                                    h5.f fVarA = iVar.a();
                                    z8 = true;
                                    fVarA.o(1, str7);
                                    try {
                                        workDatabase_Impl.beginTransaction();
                                        try {
                                            fVarA.q();
                                            workDatabase_Impl.setTransactionSuccessful();
                                            workDatabase_Impl.endTransaction();
                                            iVar.c(fVarA);
                                            vVar.q(-256, str7);
                                        } catch (Throwable th2) {
                                            workDatabase_Impl.endTransaction();
                                            throw th2;
                                        }
                                    } catch (Throwable th3) {
                                        iVar.c(fVarA);
                                        throw th3;
                                    }
                                } else {
                                    z8 = false;
                                }
                                return Boolean.valueOf(z8);
                        }
                    }
                });
                kotlin.jvm.internal.m.e(shouldExit, "shouldExit");
                if (shouldExit.booleanValue()) {
                    return new w();
                }
                if (rVar.c()) {
                    iVarA = rVar.f226e;
                } else {
                    bVar.f31412f.getClass();
                    kotlin.jvm.internal.m.f(className, "className");
                    String str5 = r5.o.f31476a;
                    try {
                        nVar = null;
                        try {
                            Object objNewInstance = Class.forName(className).getDeclaredConstructor(null).newInstance(null);
                            kotlin.jvm.internal.m.d(objNewInstance, "null cannot be cast to non-null type androidx.work.InputMerger");
                            nVar2 = (r5.n) objNewInstance;
                        } catch (Exception e13) {
                            e = e13;
                            r5.v.e().d(r5.o.f31476a, "Trouble instantiating ".concat(className), e);
                            nVar2 = nVar;
                        }
                    } catch (Exception e14) {
                        e = e14;
                        nVar = null;
                    }
                    if (nVar2 == null) {
                        r5.v.e().c(b0.f31984a, "Could not create Input Merger ".concat(className));
                        return new u();
                    }
                    List listE = th.E(rVar.f226e);
                    a6.v vVar = (a6.v) a0Var2.j;
                    vVar.getClass();
                    v0 v0VarQ = v0.Q(1, "SELECT output FROM workspec WHERE id IN\n             (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)");
                    v0VarQ.o(1, str2);
                    WorkDatabase_Impl workDatabase_Impl = vVar.f250a;
                    workDatabase_Impl.assertNotSuspendingTransaction();
                    Cursor cursorK = th.K(workDatabase_Impl, v0VarQ, false);
                    try {
                        ArrayList arrayList = new ArrayList(cursorK.getCount());
                        while (cursorK.moveToNext()) {
                            arrayList.add(r5.i.a(cursorK.getBlob(0)));
                        }
                        cursorK.close();
                        v0VarQ.X();
                        iVarA = nVar2.a(wf.m.A0(arrayList, listE));
                    } catch (Throwable th2) {
                        cursorK.close();
                        v0VarQ.X();
                        throw th2;
                    }
                }
                UUID uuidFromString = UUID.fromString(str2);
                ArrayList arrayList2 = a0Var2.f31971l;
                x0 x0Var = a0Var2.f31964d;
                int i12 = rVar.f231k;
                ExecutorService executorService = bVar.f31407a;
                bh.e eVar = bVar.f31408b;
                b6.p pVar = new b6.p(workDatabase, cVar2);
                z zVar2 = zVar;
                b6.o oVar = new b6.o(workDatabase, a0Var2.f31968h, cVar2);
                WorkerParameters workerParameters = new WorkerParameters();
                workerParameters.f1773a = uuidFromString;
                workerParameters.f1774b = iVarA;
                workerParameters.f1775c = new HashSet(arrayList2);
                workerParameters.f1776d = x0Var;
                workerParameters.f1777e = i12;
                workerParameters.f1778f = executorService;
                workerParameters.f1779g = eVar;
                workerParameters.f1780h = cVar2;
                workerParameters.f1781i = kVar;
                workerParameters.j = pVar;
                workerParameters.f1782k = oVar;
                try {
                    r5.u uVarA = kVar.a(a0Var2.f31962b, str4, workerParameters);
                    uVarA.setUsed();
                    ag.f fVar = zVar2.getContext().get(h1.f33558a);
                    kotlin.jvm.internal.m.c(fVar);
                    i1 i1Var = (i1) fVar;
                    a0Var2 = a0Var;
                    i1Var.invokeOnCompletion(new f0.g(1, uVarA, str, a0Var, z2));
                    final int i13 = 1;
                    Object objRunInTransaction = workDatabase.runInTransaction((Callable<Object>) new Callable(a0Var2) { // from class: s5.t

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public final /* synthetic */ a0 f32045b;

                        {
                            this.f32045b = a0Var2;
                        }

                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            boolean z8;
                            switch (i13) {
                                case 0:
                                    a0 a0Var3 = this.f32045b;
                                    a6.r rVar2 = a0Var3.f31961a;
                                    r5.e0 e0Var = rVar2.f223b;
                                    String str6 = rVar2.f224c;
                                    r5.e0 e0Var2 = r5.e0.f31434a;
                                    if (e0Var != e0Var2) {
                                        String str7 = b0.f31984a;
                                        r5.v.e().a(str7, str6 + " is not in ENQUEUED state. Nothing more to do");
                                        return Boolean.TRUE;
                                    }
                                    if (rVar2.c() || (rVar2.f223b == e0Var2 && rVar2.f231k > 0)) {
                                        a0Var3.f31967g.getClass();
                                        if (System.currentTimeMillis() < rVar2.a()) {
                                            r5.v.e().a(b0.f31984a, "Delaying execution for " + str6 + " because it is being executed before schedule.");
                                            return Boolean.TRUE;
                                        }
                                    }
                                    return Boolean.FALSE;
                                default:
                                    a0 a0Var4 = this.f32045b;
                                    a6.s sVar = a0Var4.j;
                                    String str8 = a0Var4.f31963c;
                                    a6.v vVar2 = (a6.v) sVar;
                                    if (vVar2.i(str8) == r5.e0.f31434a) {
                                        vVar2.p(r5.e0.f31435b, str8);
                                        WorkDatabase_Impl workDatabase_Impl2 = vVar2.f250a;
                                        workDatabase_Impl2.assertNotSuspendingTransaction();
                                        a6.i iVar = vVar2.f258i;
                                        h5.f fVarA = iVar.a();
                                        z8 = true;
                                        fVarA.o(1, str8);
                                        try {
                                            workDatabase_Impl2.beginTransaction();
                                            try {
                                                fVarA.q();
                                                workDatabase_Impl2.setTransactionSuccessful();
                                                workDatabase_Impl2.endTransaction();
                                                iVar.c(fVarA);
                                                vVar2.q(-256, str8);
                                            } catch (Throwable th3) {
                                                workDatabase_Impl2.endTransaction();
                                                throw th3;
                                            }
                                        } catch (Throwable th4) {
                                            iVar.c(fVarA);
                                            throw th4;
                                        }
                                    } else {
                                        z8 = false;
                                    }
                                    return Boolean.valueOf(z8);
                            }
                        }
                    });
                    kotlin.jvm.internal.m.e(objRunInTransaction, "workDatabase.runInTransa…e\n            }\n        )");
                    if (!((Boolean) objRunInTransaction).booleanValue()) {
                        return new w();
                    }
                    if (i1Var.isCancelled()) {
                        return new w();
                    }
                    c6.b bVar2 = cVar2.f2974d;
                    kotlin.jvm.internal.m.e(bVar2, "workTaskExecutor.getMainThreadExecutor()");
                    ug.y yVarR = e0.r(bVar2);
                    m1 m1Var = new m1(a0Var2, uVarA, oVar, null, 27);
                    zVar2.f32052a = a0Var2;
                    zVar2.f32055d = 1;
                    objP = e0.P(yVarR, m1Var, zVar2);
                    bg.a aVar3 = aVar;
                    if (objP == aVar3) {
                        return aVar3;
                    }
                } catch (Throwable unused) {
                    String str6 = b0.f31984a;
                    r5.v.e().c(str6, "Could not create Worker " + str4);
                    return new u();
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                a0Var2 = zVar.f32052a;
                n5.y(objP);
            }
            r5.t result = (r5.t) objP;
            kotlin.jvm.internal.m.e(result, "result");
            return new v(result);
        } catch (CancellationException e15) {
            String str7 = b0.f31984a;
            r5.v vVarE = r5.v.e();
            String strN = l.c.n(new StringBuilder(), a0Var2.f31972m, " was cancelled");
            if (vVarE.f31483a <= 4) {
                Log.i(str7, strN, e15);
            }
            throw e15;
        } catch (Throwable th3) {
            r5.v.e().d(b0.f31984a, l.c.n(new StringBuilder(), a0Var2.f31972m, " failed because it threw an exception/error"), th3);
            return new u();
        }
    }

    public final void b(int i4) {
        a6.v vVar = (a6.v) this.j;
        r5.e0 e0Var = r5.e0.f31434a;
        String str = this.f31963c;
        vVar.p(e0Var, str);
        this.f31967g.getClass();
        vVar.n(System.currentTimeMillis(), str);
        vVar.m(this.f31961a.f242v, str);
        vVar.l(-1L, str);
        vVar.q(i4, str);
    }

    public final void c() {
        this.f31967g.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        a6.v vVar = (a6.v) this.j;
        String str = this.f31963c;
        vVar.n(jCurrentTimeMillis, str);
        vVar.p(r5.e0.f31434a, str);
        WorkDatabase_Impl workDatabase_Impl = vVar.f250a;
        workDatabase_Impl.assertNotSuspendingTransaction();
        a6.i iVar = vVar.j;
        h5.f fVarA = iVar.a();
        fVarA.o(1, str);
        try {
            workDatabase_Impl.beginTransaction();
            try {
                fVarA.q();
                workDatabase_Impl.setTransactionSuccessful();
                workDatabase_Impl.endTransaction();
                iVar.c(fVarA);
                vVar.m(this.f31961a.f242v, str);
                WorkDatabase_Impl workDatabase_Impl2 = vVar.f250a;
                workDatabase_Impl2.assertNotSuspendingTransaction();
                a6.i iVar2 = vVar.f255f;
                h5.f fVarA2 = iVar2.a();
                fVarA2.o(1, str);
                try {
                    workDatabase_Impl2.beginTransaction();
                    try {
                        fVarA2.q();
                        workDatabase_Impl2.setTransactionSuccessful();
                        workDatabase_Impl2.endTransaction();
                        iVar2.c(fVarA2);
                        vVar.l(-1L, str);
                    } catch (Throwable th2) {
                        workDatabase_Impl2.endTransaction();
                        throw th2;
                    }
                } catch (Throwable th3) {
                    iVar2.c(fVarA2);
                    throw th3;
                }
            } catch (Throwable th4) {
                workDatabase_Impl.endTransaction();
                throw th4;
            }
        } catch (Throwable th5) {
            iVar.c(fVarA);
            throw th5;
        }
    }

    public final void d(r5.t result) {
        kotlin.jvm.internal.m.f(result, "result");
        String str = this.f31963c;
        ArrayList arrayListG = th.G(str);
        while (true) {
            boolean zIsEmpty = arrayListG.isEmpty();
            a6.s sVar = this.j;
            if (zIsEmpty) {
                r5.i iVar = ((r5.q) result).f31479a;
                kotlin.jvm.internal.m.e(iVar, "failure.outputData");
                a6.v vVar = (a6.v) sVar;
                vVar.m(this.f31961a.f242v, str);
                vVar.o(str, iVar);
                return;
            }
            String str2 = (String) wf.r.b0(arrayListG);
            a6.v vVar2 = (a6.v) sVar;
            if (vVar2.i(str2) != r5.e0.f31439f) {
                vVar2.p(r5.e0.f31437d, str2);
            }
            arrayListG.addAll(((oa0) this.f31970k).p(str2));
        }
    }
}
