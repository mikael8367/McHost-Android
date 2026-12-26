package qf;

import android.content.Context;
import android.content.SharedPreferences;
import com.mcdroid.util.TrialReminderWorker;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class c6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final xg.h1 f30573a = xg.k.c(Boolean.FALSE);

    public static void a(Context context, o3 sub) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        kotlin.jvm.internal.m.f(context, "context");
        kotlin.jvm.internal.m.f(sub, "sub");
        Long l10 = sub.f30876f;
        Boolean bool = sub.f30874d;
        SharedPreferences sharedPreferences = context.getSharedPreferences("premium_trial_reminder", 0);
        Boolean bool2 = sub.f30873c;
        Boolean bool3 = Boolean.FALSE;
        if (kotlin.jvm.internal.m.a(bool2, bool3) || kotlin.jvm.internal.m.a(bool, bool3)) {
            if (sharedPreferences.getLong("planned_end", 0L) != 0) {
                s5.p.d(context).c("premium_trial_reminder");
                sharedPreferences.edit().remove("planned_end").apply();
                return;
            }
            return;
        }
        Long lValueOf = null;
        if (l10 != null) {
            long jLongValue = l10.longValue();
            Boolean bool4 = Boolean.TRUE;
            if (kotlin.jvm.internal.m.a(bool, bool4) && kotlin.jvm.internal.m.a(bool2, bool4) && jLongValue - jCurrentTimeMillis > 3600000) {
                lValueOf = Long.valueOf(Math.max(jLongValue - 172800000, jCurrentTimeMillis));
            }
        }
        if (lValueOf != null) {
            long jLongValue2 = lValueOf.longValue();
            if (l10 != null) {
                long jLongValue3 = l10.longValue();
                if (sharedPreferences.getLong("planned_end", 0L) == jLongValue3 || sharedPreferences.getLong("shown_end", 0L) == jLongValue3) {
                    return;
                }
                s5.p pVarD = s5.p.d(context);
                r5.x xVar = (r5.x) new r5.x(TrialReminderWorker.class).f(jLongValue2 - jCurrentTimeMillis, TimeUnit.MILLISECONDS);
                vf.g[] gVarArr = {new vf.g("end", l10)};
                r.b bVar = new r.b(1);
                vf.g gVar = gVarArr[0];
                bVar.b(gVar.f34446b, (String) gVar.f34445a);
                pVarD.b("premium_trial_reminder", 1, (r5.y) ((r5.x) xVar.g(bVar.a())).a());
                sharedPreferences.edit().putLong("planned_end", jLongValue3).apply();
            }
        }
    }
}
