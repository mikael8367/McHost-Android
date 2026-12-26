package ic;

import android.content.Intent;
import android.os.Binder;
import android.os.Process;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e0 extends Binder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final xc.c f23764a;

    public e0(xc.c cVar) {
        this.f23764a = cVar;
    }

    public final void a(f0 f0Var) {
        if (Binder.getCallingUid() != Process.myUid()) {
            throw new SecurityException("Binding only allowed within app");
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "service received new intent via bind strategy");
        }
        Intent intent = f0Var.f23770a;
        f fVar = (f) this.f23764a.f35910b;
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        fVar.f23765a.execute(new b4.l(5, fVar, intent, taskCompletionSource));
        taskCompletionSource.getTask().addOnCompleteListener(new i3.d(0), new b7.b(f0Var, 13));
    }
}
