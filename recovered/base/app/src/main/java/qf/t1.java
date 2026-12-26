package qf;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.Context;
import android.os.Build;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import com.mcdroid.MainActivity;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class t1 implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31017a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f31018b;

    public /* synthetic */ t1(Object obj, int i4) {
        this.f31017a = i4;
        this.f31018b = obj;
    }

    @Override // kg.a
    public final Object invoke() {
        int i4 = this.f31017a;
        int i10 = 0;
        vf.r rVar = vf.r.f34459a;
        Object obj = this.f31018b;
        switch (i4) {
            case 0:
                return new s5(((p2) obj).f30902a);
            case 1:
                return obj;
            case 2:
                s5.k kVar = (s5.k) obj;
                String str = b6.b.f2134a;
                s5.p pVar = kVar.f32010g;
                HashSet hashSet = new HashSet();
                hashSet.addAll(kVar.f32013k);
                HashSet hashSetS = s5.k.s(kVar);
                Iterator it = hashSet.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        hashSet.removeAll(kVar.f32013k);
                    } else if (hashSetS.contains((String) it.next())) {
                        i10 = 1;
                    }
                }
                if (i10 != 0) {
                    throw new IllegalStateException("WorkContinuation has cycles (" + kVar + ")");
                }
                WorkDatabase workDatabase = pVar.f32026c;
                r5.b bVar = pVar.f32025b;
                workDatabase.beginTransaction();
                try {
                    b6.g.c(workDatabase, bVar, kVar);
                    boolean zA = b6.b.a(kVar);
                    workDatabase.setTransactionSuccessful();
                    workDatabase.endTransaction();
                    if (zA) {
                        s5.g.b(bVar, pVar.f32026c, pVar.f32028e);
                    }
                    return rVar;
                } catch (Throwable th2) {
                    workDatabase.endTransaction();
                    throw th2;
                }
            case 3:
                s5.p pVar2 = (s5.p) obj;
                WorkDatabase workDatabase2 = pVar2.f32026c;
                int i11 = Build.VERSION.SDK_INT;
                Context context = pVar2.f32024a;
                String str2 = v5.c.f34009f;
                if (i11 >= 34) {
                    v5.a.b(context).cancelAll();
                }
                JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
                ArrayList arrayListE = v5.c.e(context, jobScheduler);
                if (arrayListE != null && !arrayListE.isEmpty()) {
                    int size = arrayListE.size();
                    while (i10 < size) {
                        Object obj2 = arrayListE.get(i10);
                        i10++;
                        v5.c.d(jobScheduler, ((JobInfo) obj2).getId());
                    }
                }
                a6.v vVar = (a6.v) workDatabase2.workSpecDao();
                WorkDatabase_Impl workDatabase_Impl = vVar.f250a;
                workDatabase_Impl.assertNotSuspendingTransaction();
                a6.i iVar = vVar.f261m;
                h5.f fVarA = iVar.a();
                try {
                    workDatabase_Impl.beginTransaction();
                    try {
                        fVarA.q();
                        workDatabase_Impl.setTransactionSuccessful();
                        workDatabase_Impl.endTransaction();
                        iVar.c(fVarA);
                        s5.g.b(pVar2.f32025b, workDatabase2, pVar2.f32028e);
                        return rVar;
                    } catch (Throwable th3) {
                        workDatabase_Impl.endTransaction();
                        throw th3;
                    }
                } catch (Throwable th4) {
                    iVar.c(fVarA);
                    throw th4;
                }
            default:
                int i12 = MainActivity.F;
                ((MainActivity) obj).j().W("rating_moment_set");
                return rVar;
        }
    }
}
