package b6;

import a6.w;
import a6.x;
import android.database.Cursor;
import android.text.TextUtils;
import androidx.room.v0;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import cf.th;
import com.google.android.gms.internal.ads.oa0;
import com.google.android.gms.internal.ads.zu;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import r5.e0;
import r5.i0;
import r5.v;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f2134a = v.g("EnqueueRunnable");

    /* JADX WARN: Code duplicated, block: B:89:0x01c5  */
    public static boolean a(s5.k kVar) throws Throwable {
        boolean z2;
        boolean z8;
        boolean z10;
        boolean z11;
        WorkDatabase workDatabase;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        s5.k kVar2 = kVar;
        HashSet hashSetS = s5.k.s(kVar2);
        s5.p pVar = kVar2.f32010g;
        List list = kVar2.j;
        int i4 = 0;
        String[] strArr = (String[]) hashSetS.toArray(new String[0]);
        String str = kVar2.f32011h;
        int i10 = kVar2.f32012i;
        pVar.f32025b.f31410d.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        WorkDatabase workDatabase2 = pVar.f32026c;
        boolean z17 = strArr != null && strArr.length > 0;
        e0 e0Var = e0.f31436c;
        e0 e0Var2 = e0.f31439f;
        e0 e0Var3 = e0.f31437d;
        if (z17) {
            int length = strArr.length;
            z8 = false;
            z10 = false;
            z2 = true;
            while (true) {
                if (i4 < length) {
                    String str2 = strArr[i4];
                    List list2 = list;
                    a6.r rVarJ = ((a6.v) workDatabase2.workSpecDao()).j(str2);
                    if (rVarJ == null) {
                        v.e().c(f2134a, "Prerequisite " + str2 + " doesn't exist; not enqueuing");
                    } else {
                        e0 e0Var4 = rVarJ.f223b;
                        z2 &= e0Var4 == e0Var;
                        if (e0Var4 == e0Var3) {
                            z10 = true;
                        } else if (e0Var4 == e0Var2) {
                            z8 = true;
                        }
                        i4++;
                        list = list2;
                    }
                }
                z14 = true;
                z15 = false;
                kVar2.f32015m = z14;
                return z15;
            }
        }
        z2 = true;
        z8 = false;
        z10 = false;
        List list3 = list;
        boolean zIsEmpty = TextUtils.isEmpty(str);
        e0 e0Var5 = e0.f31434a;
        if (zIsEmpty || z17) {
            z11 = zIsEmpty;
            workDatabase = workDatabase2;
            z12 = false;
            z13 = z12;
        } else {
            ArrayList arrayListK = ((a6.v) workDatabase2.workSpecDao()).k(str);
            if (arrayListK.isEmpty()) {
                z11 = zIsEmpty;
                workDatabase = workDatabase2;
                z12 = false;
            } else {
                z11 = zIsEmpty;
                if (i10 == 3 || i10 == 4) {
                    a6.b bVarDependencyDao = workDatabase2.dependencyDao();
                    ArrayList arrayList = new ArrayList();
                    int size = arrayListK.size();
                    workDatabase = workDatabase2;
                    int i11 = 0;
                    while (i11 < size) {
                        Object obj = arrayListK.get(i11);
                        int i12 = i11 + 1;
                        int i13 = size;
                        a6.p pVar2 = (a6.p) obj;
                        String str3 = pVar2.f202a;
                        ArrayList arrayList2 = arrayListK;
                        oa0 oa0Var = (oa0) bVarDependencyDao;
                        oa0Var.getClass();
                        a6.b bVar = bVarDependencyDao;
                        v0 v0VarQ = v0.Q(1, "SELECT COUNT(*)>0 FROM dependency WHERE prerequisite_id=?");
                        v0VarQ.o(1, str3);
                        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) oa0Var.f11258b;
                        workDatabase_Impl.assertNotSuspendingTransaction();
                        Cursor cursorK = th.K(workDatabase_Impl, v0VarQ, false);
                        try {
                            boolean z18 = cursorK.moveToFirst() && cursorK.getInt(0) != 0;
                            cursorK.close();
                            v0VarQ.X();
                            if (!z18) {
                                e0 e0Var6 = pVar2.f203b;
                                boolean z19 = z2 & (e0Var6 == e0Var);
                                if (e0Var6 == e0Var3) {
                                    z10 = true;
                                } else if (e0Var6 == e0Var2) {
                                    z8 = true;
                                }
                                arrayList.add(pVar2.f202a);
                                z2 = z19;
                            }
                            i11 = i12;
                            size = i13;
                            arrayListK = arrayList2;
                            bVarDependencyDao = bVar;
                        } catch (Throwable th2) {
                            cursorK.close();
                            v0VarQ.X();
                            throw th2;
                        }
                    }
                    z12 = false;
                    List list4 = arrayList;
                    list4 = arrayList;
                    if (i10 == 4 && (z8 || z10)) {
                        a6.v vVar = (a6.v) workDatabase.workSpecDao();
                        ArrayList arrayListK2 = vVar.k(str);
                        int size2 = arrayListK2.size();
                        int i14 = 0;
                        while (i14 < size2) {
                            Object obj2 = arrayListK2.get(i14);
                            i14++;
                            vVar.c(((a6.p) obj2).f202a);
                        }
                        z8 = false;
                        z10 = false;
                        list4 = Collections.EMPTY_LIST;
                    }
                    strArr = (String[]) list4.toArray(strArr);
                    z17 = strArr.length > 0;
                } else {
                    if (i10 == 2) {
                        int size3 = arrayListK.size();
                        int i15 = 0;
                        while (true) {
                            if (i15 < size3) {
                                Object obj3 = arrayListK.get(i15);
                                i15++;
                                e0 e0Var7 = ((a6.p) obj3).f203b;
                                if (e0Var7 == e0Var5 || e0Var7 == e0.f31435b) {
                                    z14 = true;
                                    z15 = false;
                                    kVar2.f32015m = z14;
                                    return z15;
                                }
                            }
                        }
                    }
                    kotlin.jvm.internal.m.e(workDatabase2, "workManagerImpl.workDatabase");
                    workDatabase2.runInTransaction(new b4.l(1, workDatabase2, str, pVar));
                    a6.s sVarWorkSpecDao = workDatabase2.workSpecDao();
                    int size4 = arrayListK.size();
                    int i16 = 0;
                    while (i16 < size4) {
                        Object obj4 = arrayListK.get(i16);
                        i16++;
                        a6.s sVar = sVarWorkSpecDao;
                        ((a6.v) sVar).c(((a6.p) obj4).f202a);
                        sVarWorkSpecDao = sVar;
                    }
                    workDatabase = workDatabase2;
                    z13 = true;
                }
            }
            z13 = z12;
        }
        Iterator it = list3.iterator();
        while (it.hasNext()) {
            i0 i0Var = (i0) it.next();
            a6.r workSpec = i0Var.f31464b;
            UUID uuid = i0Var.f31463a;
            if (!z17 || z2) {
                workSpec.f234n = jCurrentTimeMillis;
            } else if (z10) {
                workSpec.f223b = e0Var3;
            } else if (z8) {
                workSpec.f223b = e0Var2;
            } else {
                workSpec.f223b = e0.f31438e;
            }
            if (workSpec.f223b == e0Var5) {
                z13 = true;
            }
            a6.s sVarWorkSpecDao2 = workDatabase.workSpecDao();
            List schedulers = pVar.f32028e;
            boolean z20 = z13;
            kotlin.jvm.internal.m.f(schedulers, "schedulers");
            kotlin.jvm.internal.m.f(workSpec, "workSpec");
            boolean zC = workSpec.f226e.c("androidx.work.multiprocess.RemoteListenableDelegatingWorker.ARGUMENT_REMOTE_LISTENABLE_WORKER_NAME");
            s5.p pVar3 = pVar;
            boolean zC2 = workSpec.f226e.c("androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_PACKAGE_NAME");
            boolean zC3 = workSpec.f226e.c("androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_CLASS_NAME");
            if (!zC && zC2 && zC3) {
                String str4 = workSpec.f224c;
                r.b bVar2 = new r.b(1);
                r5.i data = workSpec.f226e;
                kotlin.jvm.internal.m.f(data, "data");
                bVar2.c(data.f31462a);
                bVar2.f31214a.put("androidx.work.multiprocess.RemoteListenableDelegatingWorker.ARGUMENT_REMOTE_LISTENABLE_WORKER_NAME", str4);
                r5.i input = bVar2.a();
                String id2 = (16777195 & 1) != 0 ? workSpec.f222a : null;
                e0 state = (16777195 & 2) != 0 ? workSpec.f223b : null;
                String workerClassName = (16777195 & 4) != 0 ? workSpec.f224c : "androidx.work.multiprocess.RemoteListenableDelegatingWorker";
                String inputMergerClassName = workSpec.f225d;
                if ((16777195 & 16) != 0) {
                    input = workSpec.f226e;
                }
                r5.i output = workSpec.f227f;
                boolean z21 = z17;
                long j = workSpec.f228g;
                long j10 = workSpec.f229h;
                long j11 = workSpec.f230i;
                z16 = z21;
                r5.e constraints = workSpec.j;
                int i17 = (16777195 & 1024) != 0 ? workSpec.f231k : 0;
                int i18 = workSpec.f232l;
                long j12 = workSpec.f233m;
                long j13 = (16777195 & 8192) != 0 ? workSpec.f234n : 0L;
                long j14 = workSpec.f235o;
                long j15 = workSpec.f236p;
                boolean z22 = workSpec.f237q;
                int i19 = workSpec.f238r;
                int i20 = (16777195 & 262144) != 0 ? workSpec.f239s : 0;
                int i21 = (16777195 & 524288) != 0 ? workSpec.f240t : 0;
                long j16 = (16777195 & 1048576) != 0 ? workSpec.f241u : 0L;
                int i22 = (16777195 & 2097152) != 0 ? workSpec.f242v : 0;
                int i23 = workSpec.f243w;
                String str5 = workSpec.f244x;
                workSpec.getClass();
                kotlin.jvm.internal.m.f(id2, "id");
                kotlin.jvm.internal.m.f(state, "state");
                kotlin.jvm.internal.m.f(workerClassName, "workerClassName");
                kotlin.jvm.internal.m.f(inputMergerClassName, "inputMergerClassName");
                kotlin.jvm.internal.m.f(input, "input");
                kotlin.jvm.internal.m.f(output, "output");
                kotlin.jvm.internal.m.f(constraints, "constraints");
                com.google.android.recaptcha.internal.a.r(i18, "backoffPolicy");
                com.google.android.recaptcha.internal.a.r(i19, "outOfQuotaPolicy");
                workSpec = new a6.r(id2, state, workerClassName, inputMergerClassName, input, output, j, j10, j11, constraints, i17, i18, j12, j13, j14, j15, z22, i19, i20, i21, j16, i22, i23, str5);
            } else {
                z16 = z17;
            }
            a6.v vVar2 = (a6.v) sVarWorkSpecDao2;
            WorkDatabase_Impl workDatabase_Impl2 = vVar2.f250a;
            workDatabase_Impl2.assertNotSuspendingTransaction();
            workDatabase_Impl2.beginTransaction();
            try {
                vVar2.f251b.e(workSpec);
                workDatabase_Impl2.setTransactionSuccessful();
                workDatabase_Impl2.endTransaction();
                if (z16) {
                    for (String str6 : strArr) {
                        String string = uuid.toString();
                        kotlin.jvm.internal.m.e(string, "id.toString()");
                        a6.a aVar = new a6.a(string, str6);
                        oa0 oa0Var2 = (oa0) workDatabase.dependencyDao();
                        WorkDatabase_Impl workDatabase_Impl3 = (WorkDatabase_Impl) oa0Var2.f11258b;
                        workDatabase_Impl3.assertNotSuspendingTransaction();
                        workDatabase_Impl3.beginTransaction();
                        try {
                            ((a6.c) oa0Var2.f11259c).e(aVar);
                            workDatabase_Impl3.setTransactionSuccessful();
                            workDatabase_Impl3.endTransaction();
                        } catch (Throwable th3) {
                            workDatabase_Impl3.endTransaction();
                            throw th3;
                        }
                    }
                }
                x xVarWorkTagDao = workDatabase.workTagDao();
                String id3 = uuid.toString();
                kotlin.jvm.internal.m.e(id3, "id.toString()");
                Set tags = i0Var.f31465c;
                xVarWorkTagDao.getClass();
                kotlin.jvm.internal.m.f(id3, "id");
                kotlin.jvm.internal.m.f(tags, "tags");
                Iterator it2 = tags.iterator();
                while (it2.hasNext()) {
                    w wVar = new w((String) it2.next(), id3);
                    zu zuVar = (zu) xVarWorkTagDao;
                    WorkDatabase_Impl workDatabase_Impl4 = (WorkDatabase_Impl) zuVar.f15778a;
                    workDatabase_Impl4.assertNotSuspendingTransaction();
                    workDatabase_Impl4.beginTransaction();
                    try {
                        ((a6.c) zuVar.f15779b).e(wVar);
                        workDatabase_Impl4.setTransactionSuccessful();
                        workDatabase_Impl4.endTransaction();
                    } catch (Throwable th4) {
                        workDatabase_Impl4.endTransaction();
                        throw th4;
                    }
                }
                if (!z11) {
                    a6.l lVarWorkNameDao = workDatabase.workNameDao();
                    String string2 = uuid.toString();
                    kotlin.jvm.internal.m.e(string2, "id.toString()");
                    a6.k kVar3 = new a6.k(str, string2);
                    oa0 oa0Var3 = (oa0) lVarWorkNameDao;
                    WorkDatabase_Impl workDatabase_Impl5 = (WorkDatabase_Impl) oa0Var3.f11258b;
                    workDatabase_Impl5.assertNotSuspendingTransaction();
                    workDatabase_Impl5.beginTransaction();
                    try {
                        ((a6.c) oa0Var3.f11259c).e(kVar3);
                        workDatabase_Impl5.setTransactionSuccessful();
                        workDatabase_Impl5.endTransaction();
                    } catch (Throwable th5) {
                        workDatabase_Impl5.endTransaction();
                        throw th5;
                    }
                }
                z13 = z20;
                it = it;
                pVar = pVar3;
                e0Var5 = e0Var5;
                jCurrentTimeMillis = jCurrentTimeMillis;
                z17 = z16;
                e0Var2 = e0Var2;
                e0Var3 = e0Var3;
            } catch (Throwable th6) {
                workDatabase_Impl2.endTransaction();
                throw th6;
            }
        }
        z14 = true;
        z15 = z13;
        kVar2 = kVar;
        kVar2.f32015m = z14;
        return z15;
    }
}
