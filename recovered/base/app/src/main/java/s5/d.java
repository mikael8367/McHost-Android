package s5;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d extends c5.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f31996c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f31997d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context mContext, int i4, int i10) {
        super(i4, i10);
        kotlin.jvm.internal.m.f(mContext, "mContext");
        this.f31997d = mContext;
    }

    @Override // c5.a
    public final void a(h5.a db2) {
        switch (this.f31996c) {
            case 0:
                kotlin.jvm.internal.m.f(db2, "db");
                if (this.f2968b >= 10) {
                    db2.D(new Object[]{"reschedule_needed", 1});
                    return;
                } else {
                    this.f31997d.getSharedPreferences("androidx.work.util.preferences", 0).edit().putBoolean("reschedule_needed", true).apply();
                    return;
                }
            default:
                kotlin.jvm.internal.m.f(db2, "db");
                db2.n("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
                Context context = this.f31997d;
                SharedPreferences sharedPreferences = context.getSharedPreferences("androidx.work.util.preferences", 0);
                if (sharedPreferences.contains("reschedule_needed") || sharedPreferences.contains("last_cancel_all_time_ms")) {
                    long j = sharedPreferences.getLong("last_cancel_all_time_ms", 0L);
                    long j10 = sharedPreferences.getBoolean("reschedule_needed", false) ? 1L : 0L;
                    db2.j();
                    try {
                        db2.D(new Object[]{"last_cancel_all_time_ms", Long.valueOf(j)});
                        db2.D(new Object[]{"reschedule_needed", Long.valueOf(j10)});
                        sharedPreferences.edit().clear().apply();
                        db2.E();
                        db2.P();
                    } catch (Throwable th2) {
                        db2.P();
                        throw th2;
                    }
                }
                SharedPreferences sharedPreferences2 = context.getSharedPreferences("androidx.work.util.id", 0);
                if (sharedPreferences2.contains("next_job_scheduler_id") || sharedPreferences2.contains("next_job_scheduler_id")) {
                    int i4 = sharedPreferences2.getInt("next_job_scheduler_id", 0);
                    int i10 = sharedPreferences2.getInt("next_alarm_manager_id", 0);
                    db2.j();
                    try {
                        db2.D(new Object[]{"next_job_scheduler_id", Integer.valueOf(i4)});
                        db2.D(new Object[]{"next_alarm_manager_id", Integer.valueOf(i10)});
                        sharedPreferences2.edit().clear().apply();
                        db2.E();
                        return;
                    } finally {
                        db2.P();
                    }
                }
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context) {
        super(9, 10);
        kotlin.jvm.internal.m.f(context, "context");
        this.f31997d = context;
    }
}
