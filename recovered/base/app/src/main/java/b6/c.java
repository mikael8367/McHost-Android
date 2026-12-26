package b6;

import af.y2;
import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.ApplicationExitInfo;
import android.app.PendingIntent;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteAccessPermException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteConstraintException;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteDiskIOException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.database.sqlite.SQLiteTableLockedException;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import androidx.room.v0;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver;
import b2.u;
import cf.f0;
import cf.j5;
import cf.th;
import com.google.android.gms.internal.ads.zu;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.TimeUnit;
import r5.e0;
import r5.v;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f2135e = v.g("ForceStopRunnable");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long f2136f = TimeUnit.DAYS.toMillis(3650);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f2137a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s5.p f2138b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r8.i f2139c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2140d = 0;

    public c(Context context, s5.p pVar) {
        this.f2137a = context.getApplicationContext();
        this.f2138b = pVar;
        this.f2139c = pVar.f32030g;
    }

    public static void c(Context context) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        int i4 = Build.VERSION.SDK_INT >= 31 ? 167772160 : 134217728;
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, (Class<?>) ForceStopRunnable$BroadcastReceiver.class));
        intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
        PendingIntent broadcast = PendingIntent.getBroadcast(context, -1, intent, i4);
        long jCurrentTimeMillis = System.currentTimeMillis() + f2136f;
        if (alarmManager != null) {
            alarmManager.setExact(0, jCurrentTimeMillis, broadcast);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x022b  */
    /* JADX WARN: Code duplicated, block: B:104:0x0243  */
    /* JADX WARN: Code duplicated, block: B:141:? A[RETURN, SYNTHETIC] */
    public final void a() {
        boolean z2;
        boolean z8;
        r8.i iVar = this.f2139c;
        s5.p pVar = this.f2138b;
        WorkDatabase workDatabase = pVar.f32026c;
        r5.b bVar = pVar.f32025b;
        r8.i iVar2 = pVar.f32030g;
        WorkDatabase workDatabase2 = pVar.f32026c;
        String str = v5.c.f34009f;
        Context context = this.f2137a;
        JobScheduler jobSchedulerB = v5.a.b(context);
        ArrayList arrayListE = v5.c.e(context, jobSchedulerB);
        y2 y2Var = (y2) workDatabase.systemIdInfoDao();
        y2Var.getClass();
        v0 v0VarQ = v0.Q(0, "SELECT DISTINCT work_spec_id FROM SystemIdInfo");
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) y2Var.f943a;
        workDatabase_Impl.assertNotSuspendingTransaction();
        Cursor cursorK = th.K(workDatabase_Impl, v0VarQ, false);
        try {
            ArrayList arrayList = new ArrayList(cursorK.getCount());
            while (cursorK.moveToNext()) {
                arrayList.add(cursorK.getString(0));
            }
            cursorK.close();
            v0VarQ.X();
            HashSet hashSet = new HashSet(arrayListE != null ? arrayListE.size() : 0);
            if (arrayListE != null && !arrayListE.isEmpty()) {
                int size = arrayListE.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj = arrayListE.get(i4);
                    i4++;
                    JobInfo jobInfo = (JobInfo) obj;
                    a6.j jVarF = v5.c.f(jobInfo);
                    if (jVarF != null) {
                        hashSet.add(jVarF.f195a);
                    } else {
                        v5.c.d(jobSchedulerB, jobInfo.getId());
                    }
                }
            }
            int size2 = arrayList.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size2) {
                    z2 = false;
                    break;
                }
                Object obj2 = arrayList.get(i10);
                i10++;
                if (!hashSet.contains((String) obj2)) {
                    v.e().a(v5.c.f34009f, "Reconciling jobs");
                    z2 = true;
                    break;
                }
            }
            if (z2) {
                workDatabase.beginTransaction();
                try {
                    a6.s sVarWorkSpecDao = workDatabase.workSpecDao();
                    int size3 = arrayList.size();
                    int i11 = 0;
                    while (i11 < size3) {
                        Object obj3 = arrayList.get(i11);
                        i11++;
                        ((a6.v) sVarWorkSpecDao).l(-1L, (String) obj3);
                        z2 = z2;
                        sVarWorkSpecDao = sVarWorkSpecDao;
                    }
                    z8 = z2;
                    workDatabase.setTransactionSuccessful();
                    workDatabase.endTransaction();
                } catch (Throwable th2) {
                    workDatabase.endTransaction();
                    throw th2;
                }
            } else {
                z8 = z2;
            }
            a6.s sVarWorkSpecDao2 = workDatabase2.workSpecDao();
            a6.n nVarWorkProgressDao = workDatabase2.workProgressDao();
            workDatabase2.beginTransaction();
            try {
                a6.v vVar = (a6.v) sVarWorkSpecDao2;
                ArrayList arrayListG = vVar.g();
                boolean zIsEmpty = arrayListG.isEmpty();
                if (!zIsEmpty) {
                    int size4 = arrayListG.size();
                    int i12 = 0;
                    while (i12 < size4) {
                        Object obj4 = arrayListG.get(i12);
                        i12++;
                        e0 e0Var = e0.f31434a;
                        String str2 = ((a6.r) obj4).f222a;
                        vVar.p(e0Var, str2);
                        vVar.q(-512, str2);
                        vVar.l(-1L, str2);
                        nVarWorkProgressDao = nVarWorkProgressDao;
                        arrayListG = arrayListG;
                    }
                }
                ic.v vVar2 = (ic.v) nVarWorkProgressDao;
                WorkDatabase_Impl workDatabase_Impl2 = (WorkDatabase_Impl) vVar2.f23813b;
                workDatabase_Impl2.assertNotSuspendingTransaction();
                a6.i iVar3 = (a6.i) vVar2.f23816e;
                h5.f fVarA = iVar3.a();
                try {
                    workDatabase_Impl2.beginTransaction();
                    try {
                        fVarA.q();
                        workDatabase_Impl2.setTransactionSuccessful();
                        workDatabase_Impl2.endTransaction();
                        iVar3.c(fVarA);
                        workDatabase2.setTransactionSuccessful();
                        workDatabase2.endTransaction();
                        boolean z10 = !zIsEmpty || z8;
                        Long l10 = ((zu) ((WorkDatabase) iVar2.f31512a).preferenceDao()).l("reschedule_needed");
                        String str3 = f2135e;
                        if (l10 != null && l10.longValue() == 1) {
                            v.e().a(str3, "Rescheduling Workers.");
                            pVar.g();
                            iVar2.getClass();
                            ((zu) ((WorkDatabase) iVar2.f31512a).preferenceDao()).n(new a6.d("reschedule_needed", 0L));
                            return;
                        }
                        try {
                            int i13 = Build.VERSION.SDK_INT;
                            int i14 = i13 >= 31 ? 570425344 : 536870912;
                            Intent intent = new Intent();
                            intent.setComponent(new ComponentName(context, (Class<?>) ForceStopRunnable$BroadcastReceiver.class));
                            intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
                            PendingIntent broadcast = PendingIntent.getBroadcast(context, -1, intent, i14);
                            if (i13 < 30) {
                                if (broadcast == null) {
                                    c(context);
                                    v.e().a(str3, "Application was force-stopped, rescheduling.");
                                    pVar.g();
                                    bVar.f31410d.getClass();
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    iVar.getClass();
                                    ((zu) ((WorkDatabase) iVar.f31512a).preferenceDao()).n(new a6.d("last_force_stop_ms", Long.valueOf(jCurrentTimeMillis)));
                                    return;
                                }
                                if (z10) {
                                    v.e().a(str3, "Found unfinished work, scheduling it.");
                                    s5.g.b(bVar, workDatabase2, pVar.f32028e);
                                }
                            }
                            if (broadcast != null) {
                                broadcast.cancel();
                            }
                            List historicalProcessExitReasons = ((ActivityManager) context.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
                            if (historicalProcessExitReasons != null && !historicalProcessExitReasons.isEmpty()) {
                                Long l11 = ((zu) ((WorkDatabase) iVar.f31512a).preferenceDao()).l("last_force_stop_ms");
                                long jLongValue = l11 != null ? l11.longValue() : 0L;
                                for (int i15 = 0; i15 < historicalProcessExitReasons.size(); i15++) {
                                    ApplicationExitInfo applicationExitInfoE = u.e(historicalProcessExitReasons.get(i15));
                                    if (applicationExitInfoE.getReason() == 10 && applicationExitInfoE.getTimestamp() >= jLongValue) {
                                        v.e().a(str3, "Application was force-stopped, rescheduling.");
                                        pVar.g();
                                        bVar.f31410d.getClass();
                                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                                        iVar.getClass();
                                        ((zu) ((WorkDatabase) iVar.f31512a).preferenceDao()).n(new a6.d("last_force_stop_ms", Long.valueOf(jCurrentTimeMillis2)));
                                        return;
                                    }
                                }
                            }
                            if (z10) {
                                v.e().a(str3, "Found unfinished work, scheduling it.");
                                s5.g.b(bVar, workDatabase2, pVar.f32028e);
                            }
                        } catch (IllegalArgumentException e10) {
                            e = e10;
                            if (v.e().f31483a <= 5) {
                                Log.w(str3, "Ignoring exception", e);
                            }
                        } catch (SecurityException e11) {
                            e = e11;
                            if (v.e().f31483a <= 5) {
                                Log.w(str3, "Ignoring exception", e);
                            }
                        }
                    } catch (Throwable th3) {
                        workDatabase_Impl2.endTransaction();
                        throw th3;
                    }
                } catch (Throwable th4) {
                    iVar3.c(fVarA);
                    throw th4;
                }
            } catch (Throwable th5) {
                workDatabase2.endTransaction();
                throw th5;
            }
        } catch (Throwable th6) {
            cursorK.close();
            v0VarQ.X();
            throw th6;
        }
    }

    public final boolean b() {
        r5.b bVar = this.f2138b.f32025b;
        bVar.getClass();
        boolean zIsEmpty = TextUtils.isEmpty(null);
        String str = f2135e;
        if (zIsEmpty) {
            v.e().a(str, "The default process name was not specified.");
            return true;
        }
        boolean zA = i.a(this.f2137a, bVar);
        v.e().a(str, "Is default app process = " + zA);
        return zA;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.f2137a;
        String str = f2135e;
        s5.p pVar = this.f2138b;
        try {
            if (!b()) {
                pVar.f();
                return;
            }
            while (true) {
                try {
                    f0.q(context);
                    v.e().a(str, "Performing cleanup operations.");
                    try {
                        a();
                        pVar.f();
                        return;
                    } catch (SQLiteAccessPermException | SQLiteCantOpenDatabaseException | SQLiteConstraintException | SQLiteDatabaseCorruptException | SQLiteDatabaseLockedException | SQLiteDiskIOException | SQLiteFullException | SQLiteTableLockedException e10) {
                        int i4 = this.f2140d + 1;
                        this.f2140d = i4;
                        if (i4 >= 3) {
                            String str2 = j5.x(context) ? "The file system on the device is in a bad state. WorkManager cannot access the app's internal data store." : "WorkManager can't be accessed from direct boot, because credential encrypted storage isn't accessible.\nDon't access or initialise WorkManager from directAware components. See https://developer.android.com/training/articles/direct-boot";
                            v.e().d(str, str2, e10);
                            IllegalStateException illegalStateException = new IllegalStateException(str2, e10);
                            pVar.f32025b.getClass();
                            throw illegalStateException;
                        }
                        v.e().b(str, "Retrying after " + (((long) i4) * 300), e10);
                        try {
                            Thread.sleep(((long) this.f2140d) * 300);
                        } catch (InterruptedException unused) {
                        }
                    }
                } catch (SQLiteException e11) {
                    v.e().c(str, "Unexpected SQLite exception during migrations");
                    IllegalStateException illegalStateException2 = new IllegalStateException("Unexpected SQLite exception during migrations", e11);
                    pVar.f32025b.getClass();
                    throw illegalStateException2;
                }
            }
        } catch (Throwable th2) {
            pVar.f();
            throw th2;
        }
    }
}
