package com.mcdroid.util;

import a8.g;
import android.content.Context;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.fatfrog.mchost.R;
import ff.f;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.m;
import qf.w4;
import r.b;
import r5.i;
import r5.t;
import r5.x;
import r5.y;
import s5.p;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class ReminderWorker extends Worker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReminderWorker(Context context, WorkerParameters params) {
        super(context, params);
        m.f(context, "context");
        m.f(params, "params");
    }

    @Override // androidx.work.Worker
    public final t doWork() {
        Context applicationContext = getApplicationContext();
        m.e(applicationContext, "getApplicationContext(...)");
        if (m.a(getInputData().b("kind"), "comeback")) {
            w4 w4Var = w4.f31098a;
            if (applicationContext.getSharedPreferences("retention_signals", 0).getBoolean("played_once", false)) {
                String string = applicationContext.getString(R.string.reminder_world_title);
                m.e(string, "getString(...)");
                String string2 = applicationContext.getString(R.string.reminder_world_text);
                m.e(string2, "getString(...)");
                qf.t.z(applicationContext, 7102, string, string2, null);
            } else {
                String string3 = applicationContext.getString(R.string.reminder_first_title);
                m.e(string3, "getString(...)");
                String string4 = applicationContext.getString(R.string.reminder_first_text);
                m.e(string4, "getString(...)");
                qf.t.z(applicationContext, 7102, string3, string4, null);
            }
            g gVar = f.f21752a;
            f.h("reminder_comeback");
            i inputData = getInputData();
            inputData.getClass();
            Object obj = inputData.f31462a.get("stage");
            if (!(obj instanceof Integer)) {
                obj = 1;
            }
            if (((Number) obj).intValue() == 0) {
                p pVarD = p.d(applicationContext);
                x xVar = (x) new x(ReminderWorker.class).f(7L, TimeUnit.DAYS);
                vf.g[] gVarArr = {new vf.g("kind", "comeback"), new vf.g("stage", 1)};
                b bVar = new b(1);
                for (int i4 = 0; i4 < 2; i4++) {
                    vf.g gVar2 = gVarArr[i4];
                    bVar.b(gVar2.f34446b, (String) gVar2.f34445a);
                }
                pVarD.b("reminder_comeback", 1, (y) ((x) xVar.g(bVar.a())).a());
            }
        }
        return t.a();
    }
}
