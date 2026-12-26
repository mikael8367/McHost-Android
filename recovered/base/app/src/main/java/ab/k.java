package ab;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import android.util.Log;
import cf.ii;
import cf.j3;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.measurement.m6;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.auth.FirebaseAuth;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import pa.x0;
import pa.y0;
import pa.z0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f355a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f356b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f357c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f358d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f359e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f360f;

    public k(g gVar, Activity activity, TaskCompletionSource taskCompletionSource, FirebaseAuth firebaseAuth, d dVar) {
        this.f360f = gVar;
        this.f356b = new WeakReference(activity);
        this.f357c = taskCompletionSource;
        this.f358d = firebaseAuth;
        this.f359e = dVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        switch (this.f355a) {
            case 0:
                d dVar = (d) this.f359e;
                g gVar = (g) this.f360f;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.f357c;
                if (((Activity) ((WeakReference) this.f356b).get()) == null) {
                    Log.e("FederatedAuthReceiver", "Failed to unregister BroadcastReceiver because the Activity that launched this flow has been garbage collected; please do not finish() your Activity while performing a FederatedAuthProvider operation.");
                    taskCompletionSource.setException(com.google.android.gms.internal.p000firebaseauthapi.t.a(new Status(17499, "Activity that started the web operation is no longer alive; see logcat for details", null, null)));
                    g.l(context);
                } else if (!intent.hasExtra("com.google.firebase.auth.internal.OPERATION")) {
                    HashMap map = t.f374a;
                    if (intent.hasExtra("com.google.firebase.auth.internal.STATUS")) {
                        w8.z.b(intent.hasExtra("com.google.firebase.auth.internal.STATUS"));
                        Parcelable.Creator<Status> creator = Status.CREATOR;
                        byte[] byteArrayExtra = intent.getByteArrayExtra("com.google.firebase.auth.internal.STATUS");
                        taskCompletionSource.setException(com.google.android.gms.internal.p000firebaseauthapi.t.a((Status) (byteArrayExtra != null ? j3.g(byteArrayExtra, creator) : null)));
                        g.l(context);
                    } else if (intent.hasExtra("com.google.firebase.auth.internal.EXTRA_CANCELED")) {
                        taskCompletionSource.setException(com.google.android.gms.internal.p000firebaseauthapi.t.a(ii.g0("WEB_CONTEXT_CANCELED")));
                        g.l(context);
                    }
                } else {
                    String stringExtra = intent.getStringExtra("com.google.firebase.auth.internal.OPERATION");
                    if ("com.google.firebase.auth.internal.NONGMSCORE_SIGN_IN".equals(stringExtra)) {
                        ((FirebaseAuth) this.f358d).c(g.h(intent)).addOnSuccessListener(new i(gVar, taskCompletionSource, context, 0)).addOnFailureListener(new j(gVar, taskCompletionSource, context, 0));
                    } else if ("com.google.firebase.auth.internal.NONGMSCORE_LINK".equals(stringExtra)) {
                        dVar.i(g.h(intent)).addOnSuccessListener(new i(gVar, taskCompletionSource, context, 1)).addOnFailureListener(new j(gVar, taskCompletionSource, context, 1));
                    } else if (!"com.google.firebase.auth.internal.NONGMSCORE_REAUTHENTICATE".equals(stringExtra)) {
                        taskCompletionSource.setException(com.google.android.gms.internal.p000firebaseauthapi.t.a(ii.g0("WEB_CONTEXT_CANCELED:Unknown operation received (" + stringExtra + ")")));
                    } else {
                        za.z zVarH = g.h(intent);
                        dVar.getClass();
                        FirebaseAuth.getInstance(ra.e.e(dVar.f334c)).j(dVar, zVarH).addOnSuccessListener(new i(gVar, taskCompletionSource, context, 2)).addOnFailureListener(new j(gVar, taskCompletionSource, context, 2));
                    }
                }
                break;
            default:
                if (((AtomicBoolean) this.f356b).compareAndSet(false, true)) {
                    try {
                        ((Context) this.f357c).unregisterReceiver(this);
                    } catch (IllegalArgumentException e10) {
                        Log.w("DirectBootUtils", "Failed to unregister receiver", e10);
                    }
                    x0 x0Var = (x0) this.f358d;
                    m6 m6Var = (m6) this.f359e;
                    Executor executor = (Executor) this.f360f;
                    z0 z0Var = new z0();
                    z0Var.E = new y0(z0Var, m6Var);
                    executor.execute(z0Var);
                    x0Var.p(z0Var);
                }
                break;
        }
    }

    public k(AtomicBoolean atomicBoolean, Context context, x0 x0Var, m6 m6Var, Executor executor) {
        this.f356b = atomicBoolean;
        this.f357c = context;
        this.f358d = x0Var;
        this.f359e = m6Var;
        this.f360f = executor;
    }
}
