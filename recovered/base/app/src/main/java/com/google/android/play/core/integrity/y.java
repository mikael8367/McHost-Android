package com.google.android.play.core.integrity;

import android.app.Activity;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
abstract class y {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f18317b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f18318c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f18320e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ia.y f18316a = new ia.y("IntegrityDialogWrapper");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f18319d = new Object();

    public y(String str, long j) {
        this.f18317b = str;
        this.f18318c = j;
    }

    public final Task a(Activity activity, int i4) {
        synchronized (this.f18319d) {
            try {
                if (this.f18320e) {
                    return Tasks.forResult(0);
                }
                this.f18320e = true;
                ia.y yVar = this.f18316a;
                Object[] objArr = {Integer.valueOf(i4)};
                yVar.getClass();
                if (Log.isLoggable("PlayCore", 3)) {
                    Log.d("PlayCore", ia.y.c(yVar.f23714a, "checkAndShowDialog(%s)", objArr));
                }
                Bundle bundle = new Bundle();
                bundle.putInt("dialog.intent.type", i4);
                bundle.putString("package.name", this.f18317b);
                bundle.putInt("playcore.integrity.version.major", 1);
                bundle.putInt("playcore.integrity.version.minor", 3);
                bundle.putInt("playcore.integrity.version.patch", 0);
                bundle.putLong("request.token.sid", this.f18318c);
                return b(activity, bundle);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public abstract Task b(Activity activity, Bundle bundle);
}
