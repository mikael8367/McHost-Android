package pa;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class u extends h0 implements Runnable {
    public static final /* synthetic */ int G = 0;
    public ListenableFuture E;
    public Object F;

    public u(ListenableFuture listenableFuture, Object obj) {
        listenableFuture.getClass();
        this.E = listenableFuture;
        obj.getClass();
        this.F = obj;
    }

    @Override // pa.r
    public final void d() {
        ListenableFuture listenableFuture = this.E;
        if ((listenableFuture != null) & (this.f29878a instanceof d)) {
            listenableFuture.cancel(q());
        }
        this.E = null;
        this.F = null;
    }

    @Override // pa.r
    public final String l() {
        String strH;
        ListenableFuture listenableFuture = this.E;
        Object obj = this.F;
        String strL = super.l();
        if (listenableFuture != null) {
            String strValueOf = String.valueOf(listenableFuture);
            strH = a4.a.h("inputFuture=[", strValueOf, strValueOf.length() + 16, "], ");
        } else {
            strH = "";
        }
        if (obj == null) {
            if (strL == null) {
                return null;
            }
            String strValueOf2 = String.valueOf(strH);
            return strL.length() != 0 ? strValueOf2.concat(strL) : new String(strValueOf2);
        }
        String strValueOf3 = String.valueOf(obj);
        StringBuilder sb2 = new StringBuilder(strValueOf3.length() + s.f0.h(11, strH));
        sb2.append(strH);
        sb2.append("function=[");
        sb2.append(strValueOf3);
        sb2.append("]");
        return sb2.toString();
    }

    public abstract Object r(Object obj, Object obj2);

    @Override // java.lang.Runnable
    public final void run() {
        ListenableFuture listenableFuture = this.E;
        Object obj = this.F;
        if (((this.f29878a instanceof d) | (listenableFuture == null)) || (obj == null)) {
            return;
        }
        this.E = null;
        if (listenableFuture.isCancelled()) {
            p(listenableFuture);
            return;
        }
        try {
            try {
                Object objR = r(obj, m0.b(listenableFuture));
                this.F = null;
                s(objR);
            } catch (Throwable th2) {
                try {
                    o(th2);
                } finally {
                    this.F = null;
                }
            }
        } catch (Error e10) {
            o(e10);
        } catch (CancellationException unused) {
            cancel(false);
        } catch (RuntimeException e11) {
            o(e11);
        } catch (ExecutionException e12) {
            o(e12.getCause());
        }
    }

    public abstract void s(Object obj);
}
