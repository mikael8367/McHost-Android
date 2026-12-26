package a6;

import af.y2;
import android.database.Cursor;
import androidx.room.v0;
import androidx.work.impl.WorkDatabase_Impl;
import cf.nh;
import cf.th;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public interface h {
    default g a(j id2) {
        kotlin.jvm.internal.m.f(id2, "id");
        String str = id2.f195a;
        int i4 = id2.f196b;
        v0 v0VarQ = v0.Q(2, "SELECT * FROM SystemIdInfo WHERE work_spec_id=? AND generation=?");
        v0VarQ.o(1, str);
        v0VarQ.e(2, i4);
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) ((y2) this).f943a;
        workDatabase_Impl.assertNotSuspendingTransaction();
        Cursor cursorK = th.K(workDatabase_Impl, v0VarQ, false);
        try {
            return cursorK.moveToFirst() ? new g(cursorK.getString(nh.h(cursorK, "work_spec_id")), cursorK.getInt(nh.h(cursorK, "generation")), cursorK.getInt(nh.h(cursorK, "system_id"))) : null;
        } finally {
            cursorK.close();
            v0VarQ.X();
        }
    }
}
