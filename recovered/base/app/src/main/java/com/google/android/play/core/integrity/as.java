package com.google.android.play.core.integrity;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.core.common.PlayCoreDialogWrapperActivity;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
final class as extends ia.w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final TaskCompletionSource f18227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ia.c f18228b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ia.y f18229c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f18230d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final k f18231e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Activity f18232f;

    public as(Context context, k kVar, Activity activity, TaskCompletionSource taskCompletionSource, ia.c cVar) {
        super("com.google.android.play.core.integrity.protocol.IRequestDialogCallback");
        this.f18229c = new ia.y("RequestDialogCallbackImpl");
        this.f18230d = context.getPackageName();
        this.f18231e = kVar;
        this.f18227a = taskCompletionSource;
        this.f18232f = activity;
        this.f18228b = cVar;
    }

    @Override // ia.x
    public final void b(Bundle bundle) {
        this.f18228b.d(this.f18227a);
        this.f18229c.b("onRequestDialog(%s)", this.f18230d);
        com.google.android.gms.common.api.e eVarA = this.f18231e.a(bundle);
        if (eVarA != null) {
            this.f18227a.trySetException(eVarA);
            return;
        }
        PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable("dialog.intent");
        if (pendingIntent == null) {
            ia.y yVar = this.f18229c;
            Object[] objArr = {this.f18230d};
            yVar.getClass();
            if (Log.isLoggable("PlayCore", 6)) {
                Log.e("PlayCore", ia.y.c(yVar.f23714a, "onRequestDialog(%s): got null dialog intent", objArr));
            }
            this.f18227a.trySetResult(0);
            return;
        }
        Intent intent = new Intent(this.f18232f, (Class<?>) PlayCoreDialogWrapperActivity.class);
        intent.putExtra("confirmation_intent", pendingIntent);
        intent.setFlags(536870912);
        intent.putExtra("result_receiver", new ar(this, this.f18228b.a()));
        ia.y yVar2 = this.f18229c;
        Object[] objArr2 = new Object[0];
        yVar2.getClass();
        if (Log.isLoggable("PlayCore", 3)) {
            Log.d("PlayCore", ia.y.c(yVar2.f23714a, "Starting dialog intent...", objArr2));
        }
        this.f18232f.startActivityForResult(intent, 0);
    }
}
