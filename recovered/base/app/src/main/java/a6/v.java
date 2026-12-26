package a6;

import android.database.Cursor;
import androidx.room.v0;
import androidx.work.impl.WorkDatabase_Impl;
import cf.hj;
import cf.jg;
import cf.nh;
import cf.th;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import r5.e0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WorkDatabase_Impl f250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f251b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f252c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f253d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i f254e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final i f255f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final i f256g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final i f257h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final i f258i;
    public final i j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final i f259k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final i f260l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final i f261m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final i f262n;

    public v(WorkDatabase_Impl workDatabase_Impl) {
        this.f250a = workDatabase_Impl;
        this.f251b = new c(workDatabase_Impl, 5);
        new i(workDatabase_Impl, 12);
        this.f252c = new i(workDatabase_Impl, 13);
        this.f253d = new i(workDatabase_Impl, 14);
        this.f254e = new i(workDatabase_Impl, 15);
        this.f255f = new i(workDatabase_Impl, 16);
        this.f256g = new i(workDatabase_Impl, 17);
        this.f257h = new i(workDatabase_Impl, 18);
        this.f258i = new i(workDatabase_Impl, 19);
        this.j = new i(workDatabase_Impl, 4);
        new i(workDatabase_Impl, 5);
        this.f259k = new i(workDatabase_Impl, 6);
        this.f260l = new i(workDatabase_Impl, 7);
        this.f261m = new i(workDatabase_Impl, 8);
        new i(workDatabase_Impl, 9);
        new i(workDatabase_Impl, 10);
        this.f262n = new i(workDatabase_Impl, 11);
    }

    public final void a(HashMap map) {
        Set setKeySet = map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (map.size() > 999) {
            hj.n(map, new t(this, 1));
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("SELECT `progress`,`work_spec_id` FROM `WorkProgress` WHERE `work_spec_id` IN (");
        int size = setKeySet.size();
        d9.a.c(size, sb2);
        sb2.append(")");
        v0 v0VarQ = v0.Q(size, sb2.toString());
        Iterator it = setKeySet.iterator();
        int i4 = 1;
        while (it.hasNext()) {
            v0VarQ.o(i4, (String) it.next());
            i4++;
        }
        Cursor cursorK = th.K(this.f250a, v0VarQ, false);
        try {
            int iG = nh.g(cursorK, "work_spec_id");
            if (iG == -1) {
                cursorK.close();
                return;
            }
            while (cursorK.moveToNext()) {
                ArrayList arrayList = (ArrayList) map.get(cursorK.getString(iG));
                if (arrayList != null) {
                    arrayList.add(r5.i.a(cursorK.getBlob(0)));
                }
            }
            cursorK.close();
        } catch (Throwable th2) {
            cursorK.close();
            throw th2;
        }
    }

    public final void b(HashMap map) {
        Set setKeySet = map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (map.size() > 999) {
            hj.n(map, new t(this, 0));
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("SELECT `tag`,`work_spec_id` FROM `WorkTag` WHERE `work_spec_id` IN (");
        int size = setKeySet.size();
        d9.a.c(size, sb2);
        sb2.append(")");
        v0 v0VarQ = v0.Q(size, sb2.toString());
        Iterator it = setKeySet.iterator();
        int i4 = 1;
        while (it.hasNext()) {
            v0VarQ.o(i4, (String) it.next());
            i4++;
        }
        Cursor cursorK = th.K(this.f250a, v0VarQ, false);
        try {
            int iG = nh.g(cursorK, "work_spec_id");
            if (iG == -1) {
                cursorK.close();
                return;
            }
            while (cursorK.moveToNext()) {
                ArrayList arrayList = (ArrayList) map.get(cursorK.getString(iG));
                if (arrayList != null) {
                    arrayList.add(cursorK.getString(0));
                }
            }
            cursorK.close();
        } catch (Throwable th2) {
            cursorK.close();
            throw th2;
        }
    }

    public final void c(String str) {
        WorkDatabase_Impl workDatabase_Impl = this.f250a;
        workDatabase_Impl.assertNotSuspendingTransaction();
        i iVar = this.f252c;
        h5.f fVarA = iVar.a();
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

    public final ArrayList d() throws Throwable {
        v0 v0Var;
        v0 v0VarQ = v0.Q(1, "SELECT * FROM workspec WHERE state=0 ORDER BY last_enqueue_time LIMIT ?");
        v0VarQ.e(1, 200);
        WorkDatabase_Impl workDatabase_Impl = this.f250a;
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
            int iH12 = nh.h(cursorK, "backoff_delay_duration");
            int iH13 = nh.h(cursorK, "last_enqueue_time");
            v0Var = v0VarQ;
            try {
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
                    r5.i iVarA = r5.i.a(cursorK.getBlob(iH5));
                    r5.i iVarA2 = r5.i.a(cursorK.getBlob(iH6));
                    long j = cursorK.getLong(iH7);
                    long j10 = cursorK.getLong(iH8);
                    long j11 = cursorK.getLong(iH9);
                    int i10 = cursorK.getInt(iH10);
                    int iP = jg.p(cursorK.getInt(iH11));
                    long j12 = cursorK.getLong(iH12);
                    long j13 = cursorK.getLong(iH13);
                    int i11 = i4;
                    long j14 = cursorK.getLong(i11);
                    int i12 = iH12;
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
                    b6.f fVarC = jg.C(cursorK.getBlob(i27));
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
                    arrayList.add(new r(string, e0VarS, string2, string3, iVarA, iVarA2, j, j10, j11, new r5.e(fVarC, iQ, z8, z10, z11, z12, j17, j18, jg.b(cursorK.getBlob(i34))), i10, iP, j12, j13, j14, j15, z2, iR, i17, i19, j16, i22, i24, string4));
                    iH12 = i12;
                    i4 = i11;
                }
                cursorK.close();
                v0Var.X();
                return arrayList;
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

    public final ArrayList e(int i4) throws Throwable {
        v0 v0Var;
        v0 v0VarQ = v0.Q(1, "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY last_enqueue_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND LENGTH(content_uri_triggers)=0 AND state NOT IN (2, 3, 5))");
        v0VarQ.e(1, i4);
        WorkDatabase_Impl workDatabase_Impl = this.f250a;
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
            int iH12 = nh.h(cursorK, "backoff_delay_duration");
            int iH13 = nh.h(cursorK, "last_enqueue_time");
            v0Var = v0VarQ;
            try {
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
                int i10 = iH14;
                ArrayList arrayList = new ArrayList(cursorK.getCount());
                while (cursorK.moveToNext()) {
                    String string = cursorK.getString(iH);
                    e0 e0VarS = jg.s(cursorK.getInt(iH2));
                    String string2 = cursorK.getString(iH3);
                    String string3 = cursorK.getString(iH4);
                    r5.i iVarA = r5.i.a(cursorK.getBlob(iH5));
                    r5.i iVarA2 = r5.i.a(cursorK.getBlob(iH6));
                    long j = cursorK.getLong(iH7);
                    long j10 = cursorK.getLong(iH8);
                    long j11 = cursorK.getLong(iH9);
                    int i11 = cursorK.getInt(iH10);
                    int iP = jg.p(cursorK.getInt(iH11));
                    long j12 = cursorK.getLong(iH12);
                    long j13 = cursorK.getLong(iH13);
                    int i12 = i10;
                    long j14 = cursorK.getLong(i12);
                    int i13 = iH12;
                    int i14 = iH15;
                    long j15 = cursorK.getLong(i14);
                    iH15 = i14;
                    int i15 = iH16;
                    boolean z2 = cursorK.getInt(i15) != 0;
                    iH16 = i15;
                    int i16 = iH17;
                    int iR = jg.r(cursorK.getInt(i16));
                    iH17 = i16;
                    int i17 = iH18;
                    int i18 = cursorK.getInt(i17);
                    iH18 = i17;
                    int i19 = iH19;
                    int i20 = cursorK.getInt(i19);
                    iH19 = i19;
                    int i21 = iH20;
                    long j16 = cursorK.getLong(i21);
                    iH20 = i21;
                    int i22 = iH21;
                    int i23 = cursorK.getInt(i22);
                    iH21 = i22;
                    int i24 = iH22;
                    int i25 = cursorK.getInt(i24);
                    iH22 = i24;
                    int i26 = iH23;
                    String string4 = cursorK.isNull(i26) ? null : cursorK.getString(i26);
                    iH23 = i26;
                    int i27 = iH24;
                    int iQ = jg.q(cursorK.getInt(i27));
                    iH24 = i27;
                    int i28 = iH25;
                    b6.f fVarC = jg.C(cursorK.getBlob(i28));
                    iH25 = i28;
                    int i29 = iH26;
                    boolean z8 = cursorK.getInt(i29) != 0;
                    iH26 = i29;
                    int i30 = iH27;
                    boolean z10 = cursorK.getInt(i30) != 0;
                    iH27 = i30;
                    int i31 = iH28;
                    boolean z11 = cursorK.getInt(i31) != 0;
                    iH28 = i31;
                    int i32 = iH29;
                    boolean z12 = cursorK.getInt(i32) != 0;
                    iH29 = i32;
                    int i33 = iH30;
                    long j17 = cursorK.getLong(i33);
                    iH30 = i33;
                    int i34 = iH31;
                    long j18 = cursorK.getLong(i34);
                    iH31 = i34;
                    int i35 = iH32;
                    iH32 = i35;
                    arrayList.add(new r(string, e0VarS, string2, string3, iVarA, iVarA2, j, j10, j11, new r5.e(fVarC, iQ, z8, z10, z11, z12, j17, j18, jg.b(cursorK.getBlob(i35))), i11, iP, j12, j13, j14, j15, z2, iR, i18, i20, j16, i23, i25, string4));
                    iH12 = i13;
                    i10 = i12;
                }
                cursorK.close();
                v0Var.X();
                return arrayList;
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

    public final ArrayList f() throws Throwable {
        v0 v0Var;
        v0 v0VarQ = v0.Q(0, "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 AND LENGTH(content_uri_triggers)<>0 ORDER BY last_enqueue_time");
        WorkDatabase_Impl workDatabase_Impl = this.f250a;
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
            int iH12 = nh.h(cursorK, "backoff_delay_duration");
            int iH13 = nh.h(cursorK, "last_enqueue_time");
            v0Var = v0VarQ;
            try {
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
                    r5.i iVarA = r5.i.a(cursorK.getBlob(iH5));
                    r5.i iVarA2 = r5.i.a(cursorK.getBlob(iH6));
                    long j = cursorK.getLong(iH7);
                    long j10 = cursorK.getLong(iH8);
                    long j11 = cursorK.getLong(iH9);
                    int i10 = cursorK.getInt(iH10);
                    int iP = jg.p(cursorK.getInt(iH11));
                    long j12 = cursorK.getLong(iH12);
                    long j13 = cursorK.getLong(iH13);
                    int i11 = i4;
                    long j14 = cursorK.getLong(i11);
                    int i12 = iH13;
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
                    b6.f fVarC = jg.C(cursorK.getBlob(i27));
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
                    arrayList.add(new r(string, e0VarS, string2, string3, iVarA, iVarA2, j, j10, j11, new r5.e(fVarC, iQ, z8, z10, z11, z12, j17, j18, jg.b(cursorK.getBlob(i34))), i10, iP, j12, j13, j14, j15, z2, iR, i17, i19, j16, i22, i24, string4));
                    iH13 = i12;
                    i4 = i11;
                }
                cursorK.close();
                v0Var.X();
                return arrayList;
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

    public final ArrayList g() throws Throwable {
        v0 v0Var;
        v0 v0VarQ = v0.Q(0, "SELECT * FROM workspec WHERE state=1");
        WorkDatabase_Impl workDatabase_Impl = this.f250a;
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
            int iH12 = nh.h(cursorK, "backoff_delay_duration");
            int iH13 = nh.h(cursorK, "last_enqueue_time");
            v0Var = v0VarQ;
            try {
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
                    r5.i iVarA = r5.i.a(cursorK.getBlob(iH5));
                    r5.i iVarA2 = r5.i.a(cursorK.getBlob(iH6));
                    long j = cursorK.getLong(iH7);
                    long j10 = cursorK.getLong(iH8);
                    long j11 = cursorK.getLong(iH9);
                    int i10 = cursorK.getInt(iH10);
                    int iP = jg.p(cursorK.getInt(iH11));
                    long j12 = cursorK.getLong(iH12);
                    long j13 = cursorK.getLong(iH13);
                    int i11 = i4;
                    long j14 = cursorK.getLong(i11);
                    int i12 = iH13;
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
                    b6.f fVarC = jg.C(cursorK.getBlob(i27));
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
                    arrayList.add(new r(string, e0VarS, string2, string3, iVarA, iVarA2, j, j10, j11, new r5.e(fVarC, iQ, z8, z10, z11, z12, j17, j18, jg.b(cursorK.getBlob(i34))), i10, iP, j12, j13, j14, j15, z2, iR, i17, i19, j16, i22, i24, string4));
                    iH13 = i12;
                    i4 = i11;
                }
                cursorK.close();
                v0Var.X();
                return arrayList;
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

    public final ArrayList h() {
        v0 v0Var;
        v0 v0VarQ = v0.Q(0, "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at<>-1");
        WorkDatabase_Impl workDatabase_Impl = this.f250a;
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
            int iH12 = nh.h(cursorK, "backoff_delay_duration");
            int iH13 = nh.h(cursorK, "last_enqueue_time");
            v0Var = v0VarQ;
            try {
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
                    r5.i iVarA = r5.i.a(cursorK.getBlob(iH5));
                    r5.i iVarA2 = r5.i.a(cursorK.getBlob(iH6));
                    long j = cursorK.getLong(iH7);
                    long j10 = cursorK.getLong(iH8);
                    long j11 = cursorK.getLong(iH9);
                    int i10 = cursorK.getInt(iH10);
                    int iP = jg.p(cursorK.getInt(iH11));
                    long j12 = cursorK.getLong(iH12);
                    long j13 = cursorK.getLong(iH13);
                    int i11 = i4;
                    long j14 = cursorK.getLong(i11);
                    int i12 = iH13;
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
                    b6.f fVarC = jg.C(cursorK.getBlob(i27));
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
                    arrayList.add(new r(string, e0VarS, string2, string3, iVarA, iVarA2, j, j10, j11, new r5.e(fVarC, iQ, z8, z10, z11, z12, j17, j18, jg.b(cursorK.getBlob(i34))), i10, iP, j12, j13, j14, j15, z2, iR, i17, i19, j16, i22, i24, string4));
                    iH13 = i12;
                    i4 = i11;
                }
                cursorK.close();
                v0Var.X();
                return arrayList;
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

    public final e0 i(String str) {
        v0 v0VarQ = v0.Q(1, "SELECT state FROM workspec WHERE id=?");
        v0VarQ.o(1, str);
        WorkDatabase_Impl workDatabase_Impl = this.f250a;
        workDatabase_Impl.assertNotSuspendingTransaction();
        Cursor cursorK = th.K(workDatabase_Impl, v0VarQ, false);
        try {
            e0 e0VarS = null;
            if (cursorK.moveToFirst()) {
                Integer numValueOf = cursorK.isNull(0) ? null : Integer.valueOf(cursorK.getInt(0));
                if (numValueOf != null) {
                    e0VarS = jg.s(numValueOf.intValue());
                }
            }
            return e0VarS;
        } finally {
            cursorK.close();
            v0VarQ.X();
        }
    }

    public final r j(String str) throws Throwable {
        v0 v0Var;
        v0 v0VarQ = v0.Q(1, "SELECT * FROM workspec WHERE id=?");
        v0VarQ.o(1, str);
        WorkDatabase_Impl workDatabase_Impl = this.f250a;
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
            int iH12 = nh.h(cursorK, "backoff_delay_duration");
            int iH13 = nh.h(cursorK, "last_enqueue_time");
            v0Var = v0VarQ;
            try {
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
                r rVar = null;
                if (cursorK.moveToFirst()) {
                    rVar = new r(cursorK.getString(iH), jg.s(cursorK.getInt(iH2)), cursorK.getString(iH3), cursorK.getString(iH4), r5.i.a(cursorK.getBlob(iH5)), r5.i.a(cursorK.getBlob(iH6)), cursorK.getLong(iH7), cursorK.getLong(iH8), cursorK.getLong(iH9), new r5.e(jg.C(cursorK.getBlob(iH25)), jg.q(cursorK.getInt(iH24)), cursorK.getInt(iH26) != 0, cursorK.getInt(iH27) != 0, cursorK.getInt(iH28) != 0, cursorK.getInt(iH29) != 0, cursorK.getLong(iH30), cursorK.getLong(iH31), jg.b(cursorK.getBlob(iH32))), cursorK.getInt(iH10), jg.p(cursorK.getInt(iH11)), cursorK.getLong(iH12), cursorK.getLong(iH13), cursorK.getLong(iH14), cursorK.getLong(iH15), cursorK.getInt(iH16) != 0, jg.r(cursorK.getInt(iH17)), cursorK.getInt(iH18), cursorK.getInt(iH19), cursorK.getLong(iH20), cursorK.getInt(iH21), cursorK.getInt(iH22), cursorK.isNull(iH23) ? null : cursorK.getString(iH23));
                }
                cursorK.close();
                v0Var.X();
                return rVar;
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

    public final ArrayList k(String str) {
        v0 v0VarQ = v0.Q(1, "SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)");
        v0VarQ.o(1, str);
        WorkDatabase_Impl workDatabase_Impl = this.f250a;
        workDatabase_Impl.assertNotSuspendingTransaction();
        Cursor cursorK = th.K(workDatabase_Impl, v0VarQ, false);
        try {
            ArrayList arrayList = new ArrayList(cursorK.getCount());
            while (cursorK.moveToNext()) {
                String id2 = cursorK.getString(0);
                e0 e0VarS = jg.s(cursorK.getInt(1));
                kotlin.jvm.internal.m.f(id2, "id");
                p pVar = new p();
                pVar.f202a = id2;
                pVar.f203b = e0VarS;
                arrayList.add(pVar);
            }
            cursorK.close();
            v0VarQ.X();
            return arrayList;
        } catch (Throwable th2) {
            cursorK.close();
            v0VarQ.X();
            throw th2;
        }
    }

    public final int l(long j, String str) {
        WorkDatabase_Impl workDatabase_Impl = this.f250a;
        workDatabase_Impl.assertNotSuspendingTransaction();
        i iVar = this.f260l;
        h5.f fVarA = iVar.a();
        fVarA.e(1, j);
        fVarA.o(2, str);
        try {
            workDatabase_Impl.beginTransaction();
            try {
                int iQ = fVarA.q();
                workDatabase_Impl.setTransactionSuccessful();
                workDatabase_Impl.endTransaction();
                iVar.c(fVarA);
                return iQ;
            } catch (Throwable th2) {
                workDatabase_Impl.endTransaction();
                throw th2;
            }
        } catch (Throwable th3) {
            iVar.c(fVarA);
            throw th3;
        }
    }

    public final void m(int i4, String str) {
        WorkDatabase_Impl workDatabase_Impl = this.f250a;
        workDatabase_Impl.assertNotSuspendingTransaction();
        i iVar = this.f259k;
        h5.f fVarA = iVar.a();
        fVarA.o(1, str);
        fVarA.e(2, i4);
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

    public final void n(long j, String str) {
        WorkDatabase_Impl workDatabase_Impl = this.f250a;
        workDatabase_Impl.assertNotSuspendingTransaction();
        i iVar = this.f257h;
        h5.f fVarA = iVar.a();
        fVarA.e(1, j);
        fVarA.o(2, str);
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

    public final void o(String str, r5.i iVar) {
        WorkDatabase_Impl workDatabase_Impl = this.f250a;
        workDatabase_Impl.assertNotSuspendingTransaction();
        i iVar2 = this.f256g;
        h5.f fVarA = iVar2.a();
        r5.i iVar3 = r5.i.f31461b;
        fVarA.H(1, hj.u(iVar));
        fVarA.o(2, str);
        try {
            workDatabase_Impl.beginTransaction();
            try {
                fVarA.q();
                workDatabase_Impl.setTransactionSuccessful();
                workDatabase_Impl.endTransaction();
                iVar2.c(fVarA);
            } catch (Throwable th2) {
                workDatabase_Impl.endTransaction();
                throw th2;
            }
        } catch (Throwable th3) {
            iVar2.c(fVarA);
            throw th3;
        }
    }

    public final int p(e0 e0Var, String str) {
        WorkDatabase_Impl workDatabase_Impl = this.f250a;
        workDatabase_Impl.assertNotSuspendingTransaction();
        i iVar = this.f253d;
        h5.f fVarA = iVar.a();
        fVarA.e(1, jg.B(e0Var));
        fVarA.o(2, str);
        try {
            workDatabase_Impl.beginTransaction();
            try {
                int iQ = fVarA.q();
                workDatabase_Impl.setTransactionSuccessful();
                workDatabase_Impl.endTransaction();
                iVar.c(fVarA);
                return iQ;
            } catch (Throwable th2) {
                workDatabase_Impl.endTransaction();
                throw th2;
            }
        } catch (Throwable th3) {
            iVar.c(fVarA);
            throw th3;
        }
    }

    public final void q(int i4, String str) {
        WorkDatabase_Impl workDatabase_Impl = this.f250a;
        workDatabase_Impl.assertNotSuspendingTransaction();
        i iVar = this.f262n;
        h5.f fVarA = iVar.a();
        fVarA.e(1, i4);
        fVarA.o(2, str);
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
}
