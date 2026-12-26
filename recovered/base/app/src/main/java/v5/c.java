package v5;

import a6.g;
import a6.i;
import a6.j;
import a6.r;
import a6.s;
import af.y2;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import androidx.work.impl.background.systemjob.SystemJobService;
import cf.rc;
import com.google.android.gms.internal.ads.zu;
import h5.f;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.m;
import r5.d;
import r5.e0;
import r5.v;
import r5.w;
import s5.e;
import wf.l;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c implements e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f34009f = v.g("SystemJobScheduler");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f34010a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final JobScheduler f34011b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f34012c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final WorkDatabase f34013d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final r5.b f34014e;

    public c(Context context, WorkDatabase workDatabase, r5.b bVar) {
        JobScheduler jobSchedulerB = a.b(context);
        b bVar2 = new b(context, bVar.f31410d, bVar.f31417l);
        this.f34010a = context;
        this.f34011b = jobSchedulerB;
        this.f34012c = bVar2;
        this.f34013d = workDatabase;
        this.f34014e = bVar;
    }

    public static void d(JobScheduler jobScheduler, int i4) {
        try {
            jobScheduler.cancel(i4);
        } catch (Throwable th2) {
            v.e().d(f34009f, String.format(Locale.getDefault(), "Exception while trying to cancel job (%d)", Integer.valueOf(i4)), th2);
        }
    }

    public static ArrayList e(Context context, JobScheduler jobScheduler) {
        List<JobInfo> listA = a.a(jobScheduler);
        if (listA == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(listA.size());
        ComponentName componentName = new ComponentName(context, (Class<?>) SystemJobService.class);
        for (JobInfo jobInfo : listA) {
            if (componentName.equals(jobInfo.getService())) {
                arrayList.add(jobInfo);
            }
        }
        return arrayList;
    }

    public static j f(JobInfo jobInfo) {
        PersistableBundle extras = jobInfo.getExtras();
        if (extras == null) {
            return null;
        }
        try {
            if (!extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new j(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION", 0));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    @Override // s5.e
    public final void a(r... rVarArr) {
        int iIntValue;
        r5.b bVar = this.f34014e;
        WorkDatabase workDatabase = this.f34013d;
        final q5.j jVar = new q5.j(workDatabase);
        for (r rVar : rVarArr) {
            workDatabase.beginTransaction();
            try {
                s sVarWorkSpecDao = workDatabase.workSpecDao();
                String str = rVar.f222a;
                r rVarJ = ((a6.v) sVarWorkSpecDao).j(str);
                String str2 = f34009f;
                if (rVarJ == null) {
                    v.e().h(str2, "Skipping scheduling " + str + " because it's no longer in the DB");
                    workDatabase.setTransactionSuccessful();
                } else if (rVarJ.f223b != e0.f31434a) {
                    v.e().h(str2, "Skipping scheduling " + str + " because it is no longer enqueued");
                    workDatabase.setTransactionSuccessful();
                } else {
                    j jVarK = rc.k(rVar);
                    g gVarA = workDatabase.systemIdInfoDao().a(jVarK);
                    if (gVarA != null) {
                        iIntValue = gVarA.f193c;
                    } else {
                        bVar.getClass();
                        final int i4 = bVar.f31415i;
                        Object objRunInTransaction = ((WorkDatabase) jVar.f30337b).runInTransaction((Callable<Object>) new Callable() { // from class: b6.e
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                WorkDatabase workDatabase2 = (WorkDatabase) jVar.f30337b;
                                int iA = g.a(workDatabase2, "next_job_scheduler_id");
                                if (iA < 0 || iA > i4) {
                                    ((zu) workDatabase2.preferenceDao()).n(new a6.d("next_job_scheduler_id", Long.valueOf(1)));
                                    iA = 0;
                                }
                                return Integer.valueOf(iA);
                            }
                        });
                        m.e(objRunInTransaction, "workDatabase.runInTransa…d\n            }\n        )");
                        iIntValue = ((Number) objRunInTransaction).intValue();
                    }
                    if (gVarA == null) {
                        ((y2) workDatabase.systemIdInfoDao()).j(new g(jVarK.f195a, jVarK.f196b, iIntValue));
                    }
                    g(rVar, iIntValue);
                    workDatabase.setTransactionSuccessful();
                }
                workDatabase.endTransaction();
            } catch (Throwable th2) {
                workDatabase.endTransaction();
                throw th2;
            }
        }
    }

    @Override // s5.e
    public final boolean b() {
        return true;
    }

    @Override // s5.e
    public final void c(String str) {
        ArrayList arrayList;
        Context context = this.f34010a;
        JobScheduler jobScheduler = this.f34011b;
        ArrayList arrayListE = e(context, jobScheduler);
        int i4 = 0;
        if (arrayListE == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList(2);
            int size = arrayListE.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayListE.get(i10);
                i10++;
                JobInfo jobInfo = (JobInfo) obj;
                j jVarF = f(jobInfo);
                if (jVarF != null && str.equals(jVarF.f195a)) {
                    arrayList2.add(Integer.valueOf(jobInfo.getId()));
                }
            }
            arrayList = arrayList2;
        }
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size2 = arrayList.size();
        while (i4 < size2) {
            Object obj2 = arrayList.get(i4);
            i4++;
            d(jobScheduler, ((Integer) obj2).intValue());
        }
        y2 y2Var = (y2) this.f34013d.systemIdInfoDao();
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) y2Var.f943a;
        workDatabase_Impl.assertNotSuspendingTransaction();
        i iVar = (i) y2Var.f946d;
        f fVarA = iVar.a();
        fVarA.o(1, str);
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

    public final void g(r rVar, int i4) {
        int i10;
        String str;
        b bVar = this.f34012c;
        bVar.getClass();
        r5.e eVar = rVar.j;
        PersistableBundle persistableBundle = new PersistableBundle();
        String str2 = rVar.f222a;
        persistableBundle.putString("EXTRA_WORK_SPEC_ID", str2);
        persistableBundle.putInt("EXTRA_WORK_SPEC_GENERATION", rVar.f240t);
        persistableBundle.putBoolean("EXTRA_IS_PERIODIC", rVar.c());
        JobInfo.Builder requiresCharging = new JobInfo.Builder(i4, bVar.f34006a).setRequiresCharging(eVar.f31427c);
        boolean z2 = eVar.f31428d;
        JobInfo.Builder builder = requiresCharging.setRequiresDeviceIdle(z2).setExtras(persistableBundle);
        NetworkRequest networkRequestA = eVar.a();
        int i11 = Build.VERSION.SDK_INT;
        if (i11 < 28 || networkRequestA == null) {
            int i12 = eVar.f31425a;
            if (i11 < 30 || i12 != 6) {
                int iD = t.f.d(i12);
                if (iD == 0) {
                    i10 = 0;
                } else if (iD == 1) {
                    i10 = 1;
                } else if (iD != 2) {
                    i10 = 3;
                    if (iD != 3) {
                        i10 = 4;
                        if (iD != 4) {
                            v.e().a(b.f34005d, "API version too low. Cannot convert network type value ".concat(l.c.A(i12)));
                            i10 = 1;
                        }
                    }
                } else {
                    i10 = 2;
                }
                builder.setRequiredNetworkType(i10);
            } else {
                builder.setRequiredNetwork(new NetworkRequest.Builder().addCapability(25).build());
            }
        } else {
            m.f(builder, "builder");
            builder.setRequiredNetwork(networkRequestA);
        }
        if (!z2) {
            builder.setBackoffCriteria(rVar.f233m, rVar.f232l == 2 ? 0 : 1);
        }
        long jA = rVar.a();
        ((w) bVar.f34007b).getClass();
        long jMax = Math.max(jA - System.currentTimeMillis(), 0L);
        if (i11 <= 28 || jMax > 0) {
            builder.setMinimumLatency(jMax);
        } else if (!rVar.f237q && bVar.f34008c) {
            builder.setImportantWhileForeground(true);
        }
        if (eVar.b()) {
            for (d dVar : eVar.f31433i) {
                builder.addTriggerContentUri(new JobInfo.TriggerContentUri(dVar.f31421a, dVar.f31422b ? 1 : 0));
            }
            builder.setTriggerContentUpdateDelay(eVar.f31431g);
            builder.setTriggerContentMaxDelay(eVar.f31432h);
        }
        builder.setPersisted(false);
        int i13 = Build.VERSION.SDK_INT;
        builder.setRequiresBatteryNotLow(eVar.f31429e);
        builder.setRequiresStorageNotLow(eVar.f31430f);
        boolean z8 = rVar.f231k > 0;
        boolean z10 = jMax > 0;
        if (i13 >= 31 && rVar.f237q && !z8 && !z10) {
            builder.setExpedited(true);
        }
        if (i13 >= 35 && (str = rVar.f244x) != null) {
            builder.setTraceTag(str);
        }
        JobInfo jobInfoBuild = builder.build();
        String str3 = f34009f;
        v.e().a(str3, "Scheduling work ID " + str2 + "Job ID " + i4);
        try {
            if (this.f34011b.schedule(jobInfoBuild) == 0) {
                v.e().h(str3, "Unable to schedule work ID " + str2);
                if (rVar.f237q && rVar.f238r == 1) {
                    rVar.f237q = false;
                    v.e().a(str3, "Scheduling a non-expedited job (work ID " + str2 + ")");
                    g(rVar, i4);
                }
            }
        } catch (IllegalStateException e10) {
            String str4 = a.f34004a;
            Context context = this.f34010a;
            m.f(context, "context");
            WorkDatabase workDatabase = this.f34013d;
            m.f(workDatabase, "workDatabase");
            r5.b configuration = this.f34014e;
            m.f(configuration, "configuration");
            int i14 = Build.VERSION.SDK_INT;
            int i15 = i14 >= 31 ? 150 : 100;
            int size = ((a6.v) workDatabase.workSpecDao()).h().size();
            String strS0 = "<faulty JobScheduler failed to getPendingJobs>";
            if (i14 >= 34) {
                JobScheduler jobSchedulerB = a.b(context);
                List listA = a.a(jobSchedulerB);
                if (listA != null) {
                    ArrayList arrayListE = e(context, jobSchedulerB);
                    int size2 = arrayListE != null ? listA.size() - arrayListE.size() : 0;
                    String str5 = size2 == 0 ? null : size2 + " of which are not owned by WorkManager";
                    Object systemService = context.getSystemService("jobscheduler");
                    m.d(systemService, "null cannot be cast to non-null type android.app.job.JobScheduler");
                    ArrayList arrayListE2 = e(context, (JobScheduler) systemService);
                    int size3 = arrayListE2 != null ? arrayListE2.size() : 0;
                    strS0 = wf.m.s0(l.H(new String[]{listA.size() + " jobs in \"androidx.work.systemjobscheduler\" namespace", str5, size3 != 0 ? size3 + " from WorkManager in the default namespace" : null}), ",\n", null, null, null, 62);
                }
            } else {
                ArrayList arrayListE3 = e(context, a.b(context));
                if (arrayListE3 != null) {
                    strS0 = arrayListE3.size() + " jobs from WorkManager";
                }
            }
            StringBuilder sb2 = new StringBuilder("JobScheduler ");
            sb2.append(i15);
            sb2.append(" job limit exceeded.\nIn JobScheduler there are ");
            sb2.append(strS0);
            sb2.append(".\nThere are ");
            sb2.append(size);
            sb2.append(" jobs tracked by WorkManager's database;\nthe Configuration limit is ");
            String strN = com.google.android.recaptcha.internal.a.n(sb2, configuration.f31416k, '.');
            v.e().c(str3, strN);
            throw new IllegalStateException(strN, e10);
        } catch (Throwable th2) {
            v.e().d(str3, "Unable to schedule " + rVar, th2);
        }
    }
}
