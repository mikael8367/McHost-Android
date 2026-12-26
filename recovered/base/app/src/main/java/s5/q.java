package s5;

import android.content.Context;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;
import cf.th;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q extends kotlin.jvm.internal.k implements kg.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q f32033a = new q(6, r.class, "createSchedulers", "createSchedulers(Landroid/content/Context;Landroidx/work/Configuration;Landroidx/work/impl/utils/taskexecutor/TaskExecutor;Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/constraints/trackers/Trackers;Landroidx/work/impl/Processor;)Ljava/util/List;", 1);

    @Override // kg.i
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        Context p10 = (Context) obj;
        r5.b p11 = (r5.b) obj2;
        c6.a p12 = (c6.a) obj3;
        WorkDatabase p13 = (WorkDatabase) obj4;
        y5.j p14 = (y5.j) obj5;
        c cVar = (c) obj6;
        kotlin.jvm.internal.m.f(p10, "p0");
        kotlin.jvm.internal.m.f(p11, "p1");
        kotlin.jvm.internal.m.f(p12, "p2");
        kotlin.jvm.internal.m.f(p13, "p3");
        kotlin.jvm.internal.m.f(p14, "p4");
        String str = g.f32002a;
        v5.c cVar2 = new v5.c(p10, p13, p11);
        b6.h.a(p10, SystemJobService.class, true);
        r5.v.e().a(g.f32002a, "Created SystemJobScheduler and enabled SystemJobService");
        return th.F(cVar2, new t5.c(p10, p11, p14, cVar, new s1.v(cVar, p12), p12));
    }
}
