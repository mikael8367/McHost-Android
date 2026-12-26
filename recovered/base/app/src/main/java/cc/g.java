package cc;

import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TaskCompletionSource f3144a;

    public g(TaskCompletionSource taskCompletionSource) {
        this.f3144a = taskCompletionSource;
    }

    @Override // cc.i
    public final boolean a(dc.b bVar) {
        int i4 = bVar.f19509b;
        if (i4 != 3 && i4 != 4 && i4 != 5) {
            return false;
        }
        this.f3144a.trySetResult(bVar.f19508a);
        return true;
    }

    @Override // cc.i
    public final boolean b(Exception exc) {
        return false;
    }
}
