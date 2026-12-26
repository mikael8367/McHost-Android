package ug;

import java.util.concurrent.ScheduledFuture;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class j implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f33564b;

    public /* synthetic */ j(Object obj, int i4) {
        this.f33563a = i4;
        this.f33564b = obj;
    }

    @Override // ug.k
    public final void b(Throwable th2) {
        switch (this.f33563a) {
            case 0:
                ((ScheduledFuture) this.f33564b).cancel(false);
                break;
            case 1:
                ((kg.c) this.f33564b).invoke(th2);
                break;
            default:
                ((r0) this.f33564b).a();
                break;
        }
    }

    public final String toString() {
        switch (this.f33563a) {
            case 0:
                return "CancelFutureOnCancel[" + ((ScheduledFuture) this.f33564b) + ']';
            case 1:
                return "CancelHandler.UserSupplied[" + ((kg.c) this.f33564b).getClass().getSimpleName() + '@' + e0.t(this) + ']';
            default:
                return "DisposeOnCancel[" + ((r0) this.f33564b) + ']';
        }
    }
}
