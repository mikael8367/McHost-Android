package com.mcdroid.util;

import ag.c;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import com.fatfrog.mchost.R;
import kotlin.jvm.internal.m;
import qf.n3;
import r5.t;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class PremiumStartWorker extends CoroutineWorker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PremiumStartWorker(Context context, WorkerParameters params) {
        super(context, params);
        m.f(context, "context");
        m.f(params, "params");
    }

    @Override // androidx.work.CoroutineWorker
    public final Object doWork(c cVar) {
        Intent intentAddFlags;
        Intent intentPutExtra;
        String strB = getInputData().b("id");
        if (strB == null) {
            return t.a();
        }
        Context applicationContext = getApplicationContext();
        m.e(applicationContext, "getApplicationContext(...)");
        int iHashCode = (strB.hashCode() & 255) + 7200;
        String strF = qf.c.f(R.string.pst_start_title, "Time to play!");
        n3 n3Var = n3.f30844a;
        String string = applicationContext.getSharedPreferences("premium_server_tools", 0).getString(strB.concat(".name"), "");
        String strB2 = qf.c.b(new Object[]{string != null ? string : ""}, R.string.pst_start_text, "Tap to start %1$s.");
        Intent launchIntentForPackage = applicationContext.getPackageManager().getLaunchIntentForPackage(applicationContext.getPackageName());
        qf.t.z(applicationContext, iHashCode, strF, strB2, (launchIntentForPackage == null || (intentAddFlags = launchIntentForPackage.addFlags(335544320)) == null || (intentPutExtra = intentAddFlags.putExtra("mchost_start_server_id", strB)) == null) ? null : PendingIntent.getActivity(applicationContext, strB.hashCode(), intentPutExtra, 201326592));
        n3.c(applicationContext, strB);
        return t.a();
    }
}
