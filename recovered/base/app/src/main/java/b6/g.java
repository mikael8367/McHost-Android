package b6;

import a6.v;
import android.database.Cursor;
import android.net.NetworkRequest;
import android.util.Log;
import androidx.room.v0;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import cf.th;
import com.google.android.gms.internal.ads.oa0;
import com.google.android.gms.internal.ads.zu;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import r5.e0;
import r5.i0;
import s5.a0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f2147a = {13, 15, 14};

    public static final int a(WorkDatabase workDatabase, String str) {
        Long l10 = ((zu) workDatabase.preferenceDao()).l(str);
        int iLongValue = l10 != null ? (int) l10.longValue() : 0;
        ((zu) workDatabase.preferenceDao()).n(new a6.d(str, Long.valueOf(iLongValue != Integer.MAX_VALUE ? iLongValue + 1 : 0)));
        return iLongValue;
    }

    public static final void b(s5.p pVar, String str) {
        a0 a0VarB;
        WorkDatabase workDatabase = pVar.f32026c;
        kotlin.jvm.internal.m.e(workDatabase, "workManagerImpl.workDatabase");
        a6.s sVarWorkSpecDao = workDatabase.workSpecDao();
        a6.b bVarDependencyDao = workDatabase.dependencyDao();
        ArrayList arrayListG = th.G(str);
        while (!arrayListG.isEmpty()) {
            String str2 = (String) wf.r.b0(arrayListG);
            v vVar = (v) sVarWorkSpecDao;
            e0 e0VarI = vVar.i(str2);
            if (e0VarI != e0.f31436c && e0VarI != e0.f31437d) {
                WorkDatabase_Impl workDatabase_Impl = vVar.f250a;
                workDatabase_Impl.assertNotSuspendingTransaction();
                a6.i iVar = vVar.f254e;
                h5.f fVarA = iVar.a();
                fVarA.o(1, str2);
                try {
                    workDatabase_Impl.beginTransaction();
                    try {
                        fVarA.q();
                        workDatabase_Impl.setTransactionSuccessful();
                        workDatabase_Impl.endTransaction();
                        iVar.c(fVarA);
                    } catch (Throwable th2) {
                        workDatabase_Impl.endTransaction();
                        throw th2;
                    }
                } catch (Throwable th3) {
                    iVar.c(fVarA);
                    throw th3;
                }
            }
            arrayListG.addAll(((oa0) bVarDependencyDao).p(str2));
        }
        s5.c cVar = pVar.f32029f;
        kotlin.jvm.internal.m.e(cVar, "workManagerImpl.processor");
        synchronized (cVar.f31995k) {
            r5.v.e().a(s5.c.f31985l, "Processor cancelling " + str);
            cVar.f31994i.add(str);
            a0VarB = cVar.b(str);
        }
        s5.c.d(str, a0VarB, 1);
        Iterator it = pVar.f32028e.iterator();
        while (it.hasNext()) {
            ((s5.e) it.next()).c(str);
        }
    }

    public static final void c(WorkDatabase workDatabase, r5.b configuration, s5.k kVar) {
        int i4;
        kotlin.jvm.internal.m.f(workDatabase, "workDatabase");
        kotlin.jvm.internal.m.f(configuration, "configuration");
        ArrayList arrayListG = th.G(kVar);
        int i10 = 0;
        while (!arrayListG.isEmpty()) {
            List list = ((s5.k) wf.r.b0(arrayListG)).j;
            kotlin.jvm.internal.m.e(list, "current.work");
            if (list.isEmpty()) {
                i4 = 0;
            } else {
                Iterator it = list.iterator();
                i4 = 0;
                while (it.hasNext()) {
                    if (((i0) it.next()).f31464b.j.b() && (i4 = i4 + 1) < 0) {
                        th.M();
                        throw null;
                    }
                }
            }
            i10 += i4;
        }
        if (i10 == 0) {
            return;
        }
        v vVar = (v) workDatabase.workSpecDao();
        vVar.getClass();
        v0 v0VarQ = v0.Q(0, "Select COUNT(*) FROM workspec WHERE LENGTH(content_uri_triggers)<>0 AND state NOT IN (2, 3, 5)");
        WorkDatabase_Impl workDatabase_Impl = vVar.f250a;
        workDatabase_Impl.assertNotSuspendingTransaction();
        Cursor cursorK = th.K(workDatabase_Impl, v0VarQ, false);
        try {
            int i11 = cursorK.moveToFirst() ? cursorK.getInt(0) : 0;
            cursorK.close();
            v0VarQ.X();
            int i12 = configuration.j;
            if (i11 + i10 <= i12) {
                return;
            }
            StringBuilder sb2 = new StringBuilder("Too many workers with contentUriTriggers are enqueued:\ncontentUriTrigger workers limit: ");
            sb2.append(i12);
            sb2.append(";\nalready enqueued count: ");
            sb2.append(i11);
            sb2.append(";\ncurrent enqueue operation count: ");
            throw new IllegalArgumentException(l.c.f(i10, ".\nTo address this issue you can: \n1. enqueue less workers or batch some of workers with content uri triggers together;\n2. increase limit via Configuration.Builder.setContentUriTriggerWorkersLimit;\nPlease beware that workers with content uri triggers immediately occupy slots in JobScheduler so no updates to content uris are missed.", sb2));
        } catch (Throwable th2) {
            cursorK.close();
            v0VarQ.X();
            throw th2;
        }
    }

    public static f d(int[] iArr, int[] iArr2) {
        NetworkRequest.Builder builder = new NetworkRequest.Builder();
        for (int i4 : iArr) {
            try {
                builder.addCapability(i4);
            } catch (IllegalArgumentException e10) {
                r5.v vVarE = r5.v.e();
                String str = f.f2145b;
                String str2 = f.f2145b;
                String str3 = "Ignoring adding capability '" + i4 + '\'';
                if (vVarE.f31483a <= 5) {
                    Log.w(str2, str3, e10);
                }
            }
        }
        for (int i10 = 0; i10 < 3; i10++) {
            int i11 = f2147a[i10];
            int length = iArr.length;
            int i12 = 0;
            while (true) {
                if (i12 >= length) {
                    i12 = -1;
                    break;
                }
                if (i11 == iArr[i12]) {
                    break;
                }
                i12++;
            }
            if (!(i12 >= 0)) {
                try {
                    builder.removeCapability(i11);
                } catch (IllegalArgumentException e11) {
                    r5.v vVarE2 = r5.v.e();
                    String str4 = f.f2145b;
                    String str5 = f.f2145b;
                    String str6 = "Ignoring removing default capability '" + i11 + '\'';
                    if (vVarE2.f31483a <= 5) {
                        Log.w(str5, str6, e11);
                    }
                }
            }
        }
        for (int i13 : iArr2) {
            builder.addTransportType(i13);
        }
        NetworkRequest networkRequestBuild = builder.build();
        kotlin.jvm.internal.m.e(networkRequestBuild, "networkRequest.build()");
        return new f(networkRequestBuild);
    }
}
