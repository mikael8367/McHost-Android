package ia;

import com.google.android.gms.internal.p000firebaseauthapi.j7;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a0 extends z {
    public final /* synthetic */ TaskCompletionSource C;
    public final /* synthetic */ z D;
    public final /* synthetic */ c E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(c cVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, z zVar) {
        super(taskCompletionSource);
        this.E = cVar;
        this.C = taskCompletionSource2;
        this.D = zVar;
    }

    @Override // ia.z
    public final void b() {
        synchronized (this.E.f23698f) {
            try {
                c cVar = this.E;
                TaskCompletionSource taskCompletionSource = this.C;
                cVar.f23697e.add(taskCompletionSource);
                taskCompletionSource.getTask().addOnCompleteListener(new j7(10, cVar, taskCompletionSource, false));
                if (this.E.f23703l.getAndIncrement() > 0) {
                    this.E.f23694b.b("Already connected to the service.", new Object[0]);
                }
                c.b(this.E, this.D);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
