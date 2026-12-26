package androidx.work.impl.diagnostics;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.workers.DiagnosticsWorker;
import kotlin.jvm.internal.m;
import r5.v;
import r5.x;
import r5.y;
import s5.p;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class DiagnosticsReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f1793a = v.g("DiagnosticsRcvr");

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        v vVarE = v.e();
        String str = f1793a;
        vVarE.a(str, "Requesting diagnostics");
        try {
            m.f(context, "context");
            p.d(context).a((y) new x(DiagnosticsWorker.class).a());
        } catch (IllegalStateException e10) {
            v.e().d(str, "WorkManager is not initialized", e10);
        }
    }
}
