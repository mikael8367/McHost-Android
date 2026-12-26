package cc;

import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f3142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TaskCompletionSource f3143b;

    public f(j jVar, TaskCompletionSource taskCompletionSource) {
        this.f3142a = jVar;
        this.f3143b = taskCompletionSource;
    }

    @Override // cc.i
    public final boolean a(dc.b bVar) {
        if (bVar.f19509b != 4 || this.f3142a.a(bVar)) {
            return false;
        }
        String str = bVar.f19510c;
        if (str == null) {
            throw new NullPointerException("Null token");
        }
        long j = bVar.f19512e;
        long j10 = bVar.f19513f;
        byte b10 = (byte) (((byte) 1) | 2);
        if (b10 == 3) {
            this.f3143b.setResult(new a(str, j, j10));
            return true;
        }
        StringBuilder sb2 = new StringBuilder();
        if ((b10 & 1) == 0) {
            sb2.append(" tokenExpirationTimestamp");
        }
        if ((b10 & 2) == 0) {
            sb2.append(" tokenCreationTimestamp");
        }
        throw new IllegalStateException(com.google.android.recaptcha.internal.a.m("Missing required properties:", sb2));
    }

    @Override // cc.i
    public final boolean b(Exception exc) {
        this.f3143b.trySetException(exc);
        return true;
    }
}
