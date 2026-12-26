package androidx.work.impl.workers;

import a6.h;
import a6.l;
import a6.r;
import a6.s;
import a6.v;
import a6.x;
import android.content.Context;
import android.database.Cursor;
import androidx.room.v0;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import b6.f;
import cf.jg;
import cf.nh;
import cf.th;
import d6.j;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.m;
import r5.e;
import r5.e0;
import r5.i;
import r5.t;
import s5.p;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class DiagnosticsWorker extends Worker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiagnosticsWorker(Context context, WorkerParameters parameters) {
        super(context, parameters);
        m.f(context, "context");
        m.f(parameters, "parameters");
    }

    @Override // androidx.work.Worker
    public final t doWork() throws Throwable {
        v0 v0Var;
        h hVar;
        l lVar;
        x xVar;
        p pVarD = p.d(getApplicationContext());
        WorkDatabase workDatabase = pVarD.f32026c;
        m.e(workDatabase, "workManager.workDatabase");
        s sVarWorkSpecDao = workDatabase.workSpecDao();
        l lVarWorkNameDao = workDatabase.workNameDao();
        x xVarWorkTagDao = workDatabase.workTagDao();
        h hVarSystemIdInfoDao = workDatabase.systemIdInfoDao();
        pVarD.f32025b.f31410d.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis() - TimeUnit.DAYS.toMillis(1L);
        v vVar = (v) sVarWorkSpecDao;
        vVar.getClass();
        v0 v0VarQ = v0.Q(1, "SELECT * FROM workspec WHERE last_enqueue_time >= ? AND state IN (2, 3, 5) ORDER BY last_enqueue_time DESC");
        v0VarQ.e(1, jCurrentTimeMillis);
        WorkDatabase_Impl workDatabase_Impl = vVar.f250a;
        workDatabase_Impl.assertNotSuspendingTransaction();
        Cursor cursorK = th.K(workDatabase_Impl, v0VarQ, false);
        try {
            int iH = nh.h(cursorK, "id");
            int iH2 = nh.h(cursorK, "state");
            int iH3 = nh.h(cursorK, "worker_class_name");
            int iH4 = nh.h(cursorK, "input_merger_class_name");
            int iH5 = nh.h(cursorK, "input");
            int iH6 = nh.h(cursorK, "output");
            int iH7 = nh.h(cursorK, "initial_delay");
            int iH8 = nh.h(cursorK, "interval_duration");
            int iH9 = nh.h(cursorK, "flex_duration");
            int iH10 = nh.h(cursorK, "run_attempt_count");
            int iH11 = nh.h(cursorK, "backoff_policy");
            v0Var = v0VarQ;
            try {
                int iH12 = nh.h(cursorK, "backoff_delay_duration");
                int iH13 = nh.h(cursorK, "last_enqueue_time");
                int iH14 = nh.h(cursorK, "minimum_retention_duration");
                int iH15 = nh.h(cursorK, "schedule_requested_at");
                int iH16 = nh.h(cursorK, "run_in_foreground");
                int iH17 = nh.h(cursorK, "out_of_quota_policy");
                int iH18 = nh.h(cursorK, "period_count");
                int iH19 = nh.h(cursorK, "generation");
                int iH20 = nh.h(cursorK, "next_schedule_time_override");
                int iH21 = nh.h(cursorK, "next_schedule_time_override_generation");
                int iH22 = nh.h(cursorK, "stop_reason");
                int iH23 = nh.h(cursorK, "trace_tag");
                int iH24 = nh.h(cursorK, "required_network_type");
                int iH25 = nh.h(cursorK, "required_network_request");
                int iH26 = nh.h(cursorK, "requires_charging");
                int iH27 = nh.h(cursorK, "requires_device_idle");
                int iH28 = nh.h(cursorK, "requires_battery_not_low");
                int iH29 = nh.h(cursorK, "requires_storage_not_low");
                int iH30 = nh.h(cursorK, "trigger_content_update_delay");
                int iH31 = nh.h(cursorK, "trigger_max_content_delay");
                int iH32 = nh.h(cursorK, "content_uri_triggers");
                int i4 = iH14;
                ArrayList arrayList = new ArrayList(cursorK.getCount());
                while (cursorK.moveToNext()) {
                    String string = cursorK.getString(iH);
                    e0 e0VarS = jg.s(cursorK.getInt(iH2));
                    String string2 = cursorK.getString(iH3);
                    String string3 = cursorK.getString(iH4);
                    i iVarA = i.a(cursorK.getBlob(iH5));
                    i iVarA2 = i.a(cursorK.getBlob(iH6));
                    long j = cursorK.getLong(iH7);
                    long j10 = cursorK.getLong(iH8);
                    long j11 = cursorK.getLong(iH9);
                    int i10 = cursorK.getInt(iH10);
                    int iP = jg.p(cursorK.getInt(iH11));
                    long j12 = cursorK.getLong(iH12);
                    long j13 = cursorK.getLong(iH13);
                    int i11 = i4;
                    long j14 = cursorK.getLong(i11);
                    int i12 = iH9;
                    int i13 = iH15;
                    long j15 = cursorK.getLong(i13);
                    iH15 = i13;
                    int i14 = iH16;
                    boolean z2 = cursorK.getInt(i14) != 0;
                    iH16 = i14;
                    int i15 = iH17;
                    int iR = jg.r(cursorK.getInt(i15));
                    iH17 = i15;
                    int i16 = iH18;
                    int i17 = cursorK.getInt(i16);
                    iH18 = i16;
                    int i18 = iH19;
                    int i19 = cursorK.getInt(i18);
                    iH19 = i18;
                    int i20 = iH20;
                    long j16 = cursorK.getLong(i20);
                    iH20 = i20;
                    int i21 = iH21;
                    int i22 = cursorK.getInt(i21);
                    iH21 = i21;
                    int i23 = iH22;
                    int i24 = cursorK.getInt(i23);
                    iH22 = i23;
                    int i25 = iH23;
                    String string4 = cursorK.isNull(i25) ? null : cursorK.getString(i25);
                    iH23 = i25;
                    int i26 = iH24;
                    int iQ = jg.q(cursorK.getInt(i26));
                    iH24 = i26;
                    int i27 = iH25;
                    f fVarC = jg.C(cursorK.getBlob(i27));
                    iH25 = i27;
                    int i28 = iH26;
                    boolean z8 = cursorK.getInt(i28) != 0;
                    iH26 = i28;
                    int i29 = iH27;
                    boolean z10 = cursorK.getInt(i29) != 0;
                    iH27 = i29;
                    int i30 = iH28;
                    boolean z11 = cursorK.getInt(i30) != 0;
                    iH28 = i30;
                    int i31 = iH29;
                    boolean z12 = cursorK.getInt(i31) != 0;
                    iH29 = i31;
                    int i32 = iH30;
                    long j17 = cursorK.getLong(i32);
                    iH30 = i32;
                    int i33 = iH31;
                    long j18 = cursorK.getLong(i33);
                    iH31 = i33;
                    int i34 = iH32;
                    iH32 = i34;
                    arrayList.add(new r(string, e0VarS, string2, string3, iVarA, iVarA2, j, j10, j11, new e(fVarC, iQ, z8, z10, z11, z12, j17, j18, jg.b(cursorK.getBlob(i34))), i10, iP, j12, j13, j14, j15, z2, iR, i17, i19, j16, i22, i24, string4));
                    iH9 = i12;
                    i4 = i11;
                }
                cursorK.close();
                v0Var.X();
                ArrayList arrayListG = vVar.g();
                ArrayList arrayListD = vVar.d();
                if (arrayList.isEmpty()) {
                    hVar = hVarSystemIdInfoDao;
                    lVar = lVarWorkNameDao;
                    xVar = xVarWorkTagDao;
                } else {
                    r5.v vVarE = r5.v.e();
                    String str = j.f19425a;
                    vVarE.f(str, "Recently completed work:\n\n");
                    hVar = hVarSystemIdInfoDao;
                    lVar = lVarWorkNameDao;
                    xVar = xVarWorkTagDao;
                    r5.v.e().f(str, j.a(lVar, xVar, hVar, arrayList));
                }
                if (!arrayListG.isEmpty()) {
                    r5.v vVarE2 = r5.v.e();
                    String str2 = j.f19425a;
                    vVarE2.f(str2, "Running work:\n\n");
                    r5.v.e().f(str2, j.a(lVar, xVar, hVar, arrayListG));
                }
                if (!arrayListD.isEmpty()) {
                    r5.v vVarE3 = r5.v.e();
                    String str3 = j.f19425a;
                    vVarE3.f(str3, "Enqueued work:\n\n");
                    r5.v.e().f(str3, j.a(lVar, xVar, hVar, arrayListD));
                }
                return t.a();
            } catch (Throwable th2) {
                th = th2;
                cursorK.close();
                v0Var.X();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            v0Var = v0VarQ;
        }
    }
}
