package ic;

import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f23781c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static g0 f23782d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f23783a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f23784b;

    public h(ExecutorService executorService) {
        this.f23784b = new q.e(0);
        this.f23783a = executorService;
    }

    public static Task a(Context context, Intent intent, boolean z2) {
        g0 g0Var;
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Binding to service");
        }
        synchronized (f23781c) {
            try {
                if (f23782d == null) {
                    f23782d = new g0(context);
                }
                g0Var = f23782d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (!z2) {
            return g0Var.b(intent).continueWith(new i3.d(0), new a6.o(22));
        }
        if (v.b().d(context)) {
            synchronized (d0.f23761b) {
                try {
                    d0.a(context);
                    boolean booleanExtra = intent.getBooleanExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false);
                    intent.putExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", true);
                    if (!booleanExtra) {
                        d0.f23762c.a(d0.f23760a);
                    }
                    g0Var.b(intent).addOnCompleteListener(new b7.b(intent, 12));
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        } else {
            g0Var.b(intent);
        }
        return Tasks.forResult(-1);
    }

    public Task b(final Intent intent) {
        String stringExtra = intent.getStringExtra("gcm.rawData64");
        if (stringExtra != null) {
            intent.putExtra("rawData", Base64.decode(stringExtra, 0));
            intent.removeExtra("gcm.rawData64");
        }
        final Context context = (Context) this.f23783a;
        i3.d dVar = (i3.d) this.f23784b;
        boolean z2 = context.getApplicationInfo().targetSdkVersion >= 26;
        final boolean z8 = (intent.getFlags() & 268435456) != 0;
        return (!z2 || z8) ? Tasks.call(dVar, new com.unity3d.ads.core.data.repository.c(1, context, intent)).continueWithTask(dVar, new Continuation() { // from class: ic.g
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task) {
                return ((Integer) task.getResult()).intValue() != 402 ? task : h.a(context, intent, z8).continueWith(new i3.d(0), new a6.o(21));
            }
        }) : a(context, intent, z8);
    }

    public h(Context context) {
        this.f23783a = context;
        this.f23784b = new i3.d(0);
    }
}
