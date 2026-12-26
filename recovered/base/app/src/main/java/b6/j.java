package b6;

import a6.v;
import android.database.Cursor;
import androidx.room.v0;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import cf.jg;
import cf.pc;
import cf.th;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.UUID;
import r5.d0;
import r5.e0;
import r5.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2150a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j(int i4) {
        super(i4);
        this.f2150a = 0;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        long j;
        int i4;
        long jD;
        switch (this.f2150a) {
            case 0:
                WorkDatabase db2 = (WorkDatabase) obj;
                kotlin.jvm.internal.m.f(db2, "db");
                a6.o oVar = a6.r.f221z;
                v vVar = (v) db2.workSpecDao();
                vVar.getClass();
                v0 v0VarQ = v0.Q(1, "SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)");
                v0VarQ.o(1, "purchase_confirm_now");
                WorkDatabase_Impl workDatabase_Impl = vVar.f250a;
                workDatabase_Impl.assertNotSuspendingTransaction();
                workDatabase_Impl.beginTransaction();
                try {
                    Cursor cursorK = th.K(workDatabase_Impl, v0VarQ, true);
                    try {
                        HashMap map = new HashMap();
                        HashMap map2 = new HashMap();
                        while (true) {
                            int i10 = 0;
                            if (!cursorK.moveToNext()) {
                                cursorK.moveToPosition(-1);
                                vVar.b(map);
                                vVar.a(map2);
                                ArrayList arrayList = new ArrayList(cursorK.getCount());
                                while (cursorK.moveToNext()) {
                                    arrayList.add(new a6.q(cursorK.getString(0), jg.s(cursorK.getInt(1)), r5.i.a(cursorK.getBlob(2)), cursorK.getLong(14), cursorK.getLong(15), cursorK.getLong(16), new r5.e(jg.C(cursorK.getBlob(6)), jg.q(cursorK.getInt(5)), cursorK.getInt(7) != 0, cursorK.getInt(8) != 0, cursorK.getInt(9) != 0, cursorK.getInt(10) != 0, cursorK.getLong(11), cursorK.getLong(12), jg.b(cursorK.getBlob(13))), cursorK.getInt(3), jg.p(cursorK.getInt(17)), cursorK.getLong(18), cursorK.getLong(19), cursorK.getInt(20), cursorK.getInt(4), cursorK.getLong(21), cursorK.getInt(22), (ArrayList) map.get(cursorK.getString(0)), (ArrayList) map2.get(cursorK.getString(0))));
                                }
                                workDatabase_Impl.setTransactionSuccessful();
                                cursorK.close();
                                v0VarQ.X();
                                workDatabase_Impl.endTransaction();
                                oVar.getClass();
                                ArrayList arrayList2 = new ArrayList(wf.n.T(arrayList, 10));
                                int size = arrayList.size();
                                int i11 = 0;
                                while (i11 < size) {
                                    Object obj2 = arrayList.get(i11);
                                    i11++;
                                    a6.q qVar = (a6.q) obj2;
                                    List list = qVar.f219q;
                                    e0 e0Var = qVar.f205b;
                                    r5.i iVar = !list.isEmpty() ? (r5.i) list.get(i10) : r5.i.f31461b;
                                    UUID uuidFromString = UUID.fromString(qVar.f204a);
                                    kotlin.jvm.internal.m.e(uuidFromString, "fromString(id)");
                                    HashSet hashSet = new HashSet(qVar.f218p);
                                    r5.i iVar2 = qVar.f206c;
                                    int i12 = qVar.f211h;
                                    int i13 = qVar.f215m;
                                    r5.e eVar = qVar.f210g;
                                    int i14 = size;
                                    long j10 = qVar.f207d;
                                    long j11 = qVar.f208e;
                                    d0 d0Var = j11 != 0 ? new d0(j11, qVar.f209f) : null;
                                    e0 e0Var2 = e0.f31434a;
                                    if (e0Var == e0Var2) {
                                        String str = a6.r.f220y;
                                        jD = pc.d(e0Var == e0Var2 && i12 > 0, i12, qVar.f212i, qVar.j, qVar.f213k, qVar.f214l, j11 != 0, j10, qVar.f209f, j11, qVar.f216n);
                                        i4 = i12;
                                        j = j10;
                                    } else {
                                        j = j10;
                                        i4 = i12;
                                        jD = Long.MAX_VALUE;
                                    }
                                    arrayList2.add(new f0(uuidFromString, e0Var, hashSet, iVar2, iVar, i4, i13, eVar, j, d0Var, jD, qVar.f217o));
                                    size = i14;
                                    arrayList = arrayList;
                                    i10 = 0;
                                }
                                return arrayList2;
                            }
                            String string = cursorK.getString(0);
                            if (!map.containsKey(string)) {
                                map.put(string, new ArrayList());
                            }
                            String string2 = cursorK.getString(0);
                            if (!map2.containsKey(string2)) {
                                map2.put(string2, new ArrayList());
                            }
                        }
                    } catch (Throwable th2) {
                        cursorK.close();
                        v0VarQ.X();
                        throw th2;
                    }
                } catch (Throwable th3) {
                    workDatabase_Impl.endTransaction();
                    throw th3;
                }
                break;
            case 1:
                com.google.android.recaptcha.internal.a.s(obj);
                throw null;
            default:
                ((n1.k) obj).getClass();
                return Boolean.TRUE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j(Object obj, int i4) {
        super(1);
        this.f2150a = i4;
    }
}
