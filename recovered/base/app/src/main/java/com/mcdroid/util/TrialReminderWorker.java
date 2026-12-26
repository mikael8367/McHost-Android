package com.mcdroid.util;

import ab.d;
import ag.c;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import bg.a;
import cf.n5;
import com.fatfrog.mchost.R;
import com.google.firebase.auth.FirebaseAuth;
import dagger.hilt.android.EntryPointAccessors;
import ef.r1;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.m;
import qf.c6;
import qf.d6;
import qf.e6;
import qf.o3;
import qf.p2;
import r5.i;
import r5.r;
import r5.t;
import sg.k;
import t2.n;
import u2.b;
import ue.f;
import wf.l;
import xg.h1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class TrialReminderWorker extends CoroutineWorker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrialReminderWorker(Context context, WorkerParameters params) {
        super(context, params);
        m.f(context, "context");
        m.f(params, "params");
    }

    /* JADX WARN: Code duplicated, block: B:74:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // androidx.work.CoroutineWorker
    public final Object doWork(c cVar) {
        e6 e6Var;
        TrialReminderWorker trialReminderWorker;
        String str;
        Context context;
        long j;
        p2 p2Var;
        String strF;
        String upperCase;
        String string;
        if (cVar instanceof e6) {
            e6Var = (e6) cVar;
            int i4 = e6Var.f30625f;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                e6Var.f30625f = i4 - Integer.MIN_VALUE;
                trialReminderWorker = this;
            } else {
                trialReminderWorker = this;
                e6Var = new e6(trialReminderWorker, (cg.c) cVar);
            }
        } else {
            trialReminderWorker = this;
            e6Var = new e6(trialReminderWorker, (cg.c) cVar);
        }
        Object obj = e6Var.f30623d;
        a aVar = a.f2840a;
        int i10 = e6Var.f30625f;
        if (i10 == 0) {
            n5.y(obj);
            Context applicationContext = trialReminderWorker.getApplicationContext();
            m.e(applicationContext, "getApplicationContext(...)");
            i inputData = trialReminderWorker.getInputData();
            inputData.getClass();
            Object obj2 = inputData.f31462a.get("end");
            long jLongValue = ((Number) (obj2 instanceof Long ? obj2 : 0L)).longValue();
            if (jLongValue - System.currentTimeMillis() <= 3600000) {
                return t.a();
            }
            d dVar = FirebaseAuth.getInstance().f18329f;
            if (dVar == null || (str = dVar.f333b.f387a) == null) {
                return t.a();
            }
            p2 p2Var2 = (p2) ((f) ((d6) EntryPointAccessors.fromApplication(applicationContext, d6.class))).j.get();
            try {
                List list = p2.A;
                String strB = qf.t.b(str);
                e6Var.f30620a = applicationContext;
                e6Var.f30621b = p2Var2;
                e6Var.f30622c = jLongValue;
                e6Var.f30625f = 1;
                if (p2Var2.u(strB, e6Var) == aVar) {
                    return aVar;
                }
                context = applicationContext;
                j = jLongValue;
                p2Var = p2Var2;
            } catch (Throwable th2) {
                th = th2;
                context = applicationContext;
                j = jLongValue;
                p2Var = p2Var2;
                n5.i(th);
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = e6Var.f30622c;
            p2Var = e6Var.f30621b;
            context = e6Var.f30620a;
            try {
                n5.y(obj);
            } catch (Throwable th3) {
                th = th3;
                n5.i(th);
            }
        }
        o3 o3Var = (o3) p2Var.f30923w.f36175a.getValue();
        Boolean bool = o3Var.f30874d;
        Long l10 = o3Var.f30876f;
        if (bool == null) {
            return trialReminderWorker.getRunAttemptCount() < 3 ? new r() : t.a();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Boolean bool2 = o3Var.f30874d;
        Boolean bool3 = Boolean.TRUE;
        if (m.a(bool2, bool3) && m.a(o3Var.f30873c, bool3) && l10 != null && l10.longValue() == j && j - jCurrentTimeMillis > 3600000) {
            h1 h1Var = c6.f30573a;
            String strG = p2Var.g();
            m.f(context, "context");
            long jLongValue2 = l10.longValue();
            if (Build.VERSION.SDK_INT < 33 || b.a(context, "android.permission.POST_NOTIFICATIONS") == 0) {
                ((NotificationManager) context.getSystemService(NotificationManager.class)).createNotificationChannel(new NotificationChannel("premium_reminders", qf.c.f(R.string.c109t_channel, "Premium reminders"), 3));
                Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
                if (launchIntentForPackage != null) {
                    Intent intentAddFlags = launchIntentForPackage.putExtra("mchost_open_shop", true).addFlags(536870912);
                    m.e(intentAddFlags, "addFlags(...)");
                    PendingIntent activity = PendingIntent.getActivity(context, 7109, intentAddFlags, 201326592);
                    LocalDate localDate = Instant.ofEpochMilli(jLongValue2).atZone(ZoneId.systemDefault()).toLocalDate();
                    m.e(localDate, "toLocalDate(...)");
                    String strB2 = qf.c.b(new Object[]{r1.a(localDate)}, R.string.c109t_remind_ends, "Your trial ends on %1$s.");
                    String str2 = o3Var.f30878h;
                    if (str2 == null) {
                        strF = qf.c.f(R.string.c109t_remind_renews, "Then the subscription renews by itself.");
                    } else {
                        if (k.s0(str2)) {
                            str2 = null;
                        }
                        if (str2 != null) {
                            strF = m.a(o3Var.f30877g, "P1Y") ? qf.c.b(new Object[]{str2}, R.string.c109t_remind_price_year, "Then Google Play charges %1$s a year.") : qf.c.b(new Object[]{str2}, R.string.c109t_remind_price_month, "Then Google Play charges %1$s a month.");
                        } else {
                            strF = qf.c.f(R.string.c109t_remind_renews, "Then the subscription renews by itself.");
                        }
                    }
                    String strF2 = qf.c.f(R.string.c109t_remind_upi, "Paying with UPI? Check AutoPay is on.");
                    if (strG == null || (string = k.V0(strG).toString()) == null) {
                        upperCase = null;
                    } else {
                        Locale ROOT = Locale.ROOT;
                        m.e(ROOT, "ROOT");
                        upperCase = string.toUpperCase(ROOT);
                        m.e(upperCase, "toUpperCase(...)");
                    }
                    if (!m.a(upperCase, "INR")) {
                        strF2 = null;
                    }
                    String strS0 = wf.m.s0(l.H(new String[]{strB2, strF, strF2, qf.c.f(R.string.c109t_remind_cancel, "Not for you? Cancel in Google Play.")}), " ", null, null, null, 62);
                    try {
                        t2.t tVar = new t2.t(context);
                        n nVar = new n(context, "premium_reminders");
                        nVar.f32790s.icon = R.drawable.ic_stat_mchost;
                        nVar.f32786o = -8995290;
                        nVar.f32777e = n.b(qf.c.f(R.string.c109t_remind_title, "Your Premium trial ends soon"));
                        nVar.f32778f = n.b(strS0);
                        t2.l lVar = new t2.l();
                        lVar.f32772b = n.b(strS0);
                        nVar.e(lVar);
                        nVar.f32779g = activity;
                        nVar.c(16, true);
                        tVar.a(null, 7109, nVar.a());
                        context.getSharedPreferences("premium_trial_reminder", 0).edit().putLong("shown_end", jLongValue2).apply();
                    } catch (Throwable th4) {
                        n5.i(th4);
                    }
                }
            }
        }
        return t.a();
    }
}
