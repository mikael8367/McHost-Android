package s5;

import android.content.Context;
import androidx.room.d0;
import androidx.work.impl.WorkDatabase;
import java.util.concurrent.Executor;
import z7.e0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m {
    public static WorkDatabase a(Context context, Executor queryExecutor, r5.a clock, boolean z2) {
        d0 d0VarE;
        kotlin.jvm.internal.m.f(context, "context");
        kotlin.jvm.internal.m.f(queryExecutor, "queryExecutor");
        kotlin.jvm.internal.m.f(clock, "clock");
        if (z2) {
            d0VarE = new d0(context, WorkDatabase.class, null);
            d0VarE.f1588i = true;
        } else {
            d0VarE = e0.e(context, WorkDatabase.class, "androidx.work.workdb");
            d0VarE.f1587h = new l(context);
        }
        d0VarE.f1585f = queryExecutor;
        d0VarE.f1583d.add(new androidx.room.a0(clock));
        d0VarE.a(b.f31978h);
        d0VarE.a(new d(context, 2, 3));
        d0VarE.a(b.f31979i);
        d0VarE.a(b.j);
        d0VarE.a(new d(context, 5, 6));
        d0VarE.a(b.f31980k);
        d0VarE.a(b.f31981l);
        d0VarE.a(b.f31982m);
        d0VarE.a(new d(context));
        d0VarE.a(new d(context, 10, 11));
        d0VarE.a(b.f31974d);
        d0VarE.a(b.f31975e);
        d0VarE.a(b.f31976f);
        d0VarE.a(b.f31977g);
        d0VarE.a(new d(context, 21, 22));
        d0VarE.f1594p = false;
        d0VarE.f1595q = true;
        return (WorkDatabase) d0VarE.b();
    }
}
