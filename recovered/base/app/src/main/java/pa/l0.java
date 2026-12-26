package pa;

import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l0 extends k implements Runnable {
    public ListenableFuture D;

    @Override // pa.r
    public final void d() {
        this.D = null;
    }

    @Override // pa.r
    public final String l() {
        ListenableFuture listenableFuture = this.D;
        if (listenableFuture == null) {
            return null;
        }
        String strValueOf = String.valueOf(listenableFuture);
        return a4.a.h("delegate=[", strValueOf, strValueOf.length() + 11, "]");
    }

    @Override // java.lang.Runnable
    public final void run() {
        ListenableFuture listenableFuture = this.D;
        if (listenableFuture != null) {
            p(listenableFuture);
        }
    }
}
