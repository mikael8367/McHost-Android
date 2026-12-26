package pa;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class c extends h0 implements Runnable {
    public static final /* synthetic */ int H = 0;
    public ListenableFuture E;
    public Class F;
    public Object G;

    public c(ListenableFuture listenableFuture, Class cls, Object obj) {
        this.E = listenableFuture;
        this.F = cls;
        this.G = obj;
    }

    @Override // pa.r
    public final void d() {
        ListenableFuture listenableFuture = this.E;
        if ((listenableFuture != null) & (this.f29878a instanceof d)) {
            listenableFuture.cancel(q());
        }
        this.E = null;
        this.F = null;
        this.G = null;
    }

    @Override // pa.r
    public final String l() {
        String strH;
        ListenableFuture listenableFuture = this.E;
        Class cls = this.F;
        Object obj = this.G;
        String strL = super.l();
        if (listenableFuture != null) {
            String strValueOf = String.valueOf(listenableFuture);
            strH = a4.a.h("inputFuture=[", strValueOf, strValueOf.length() + 16, "], ");
        } else {
            strH = "";
        }
        if (cls == null || obj == null) {
            if (strL == null) {
                return null;
            }
            String strValueOf2 = String.valueOf(strH);
            return strL.length() != 0 ? strValueOf2.concat(strL) : new String(strValueOf2);
        }
        String strValueOf3 = String.valueOf(cls);
        String strValueOf4 = String.valueOf(obj);
        StringBuilder sb2 = new StringBuilder(strValueOf4.length() + strValueOf3.length() + s.f0.h(29, strH));
        sb2.append(strH);
        sb2.append("exceptionType=[");
        sb2.append(strValueOf3);
        sb2.append("], fallback=[");
        return l.c.n(sb2, strValueOf4, "]");
    }

    public abstract Object r(Object obj, Throwable th2);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Object objB;
        ListenableFuture listenableFuture = this.E;
        Class cls = this.F;
        Object obj = this.G;
        if (((obj == null) || ((listenableFuture == 0) | (cls == null))) || (this.f29878a instanceof d)) {
            return;
        }
        this.E = null;
        try {
            th = listenableFuture instanceof qa.a ? ((qa.a) listenableFuture).b() : null;
            objB = th == null ? m0.b(listenableFuture) : null;
        } catch (ExecutionException e10) {
            Throwable cause = e10.getCause();
            if (cause == null) {
                String strValueOf = String.valueOf(listenableFuture.getClass());
                String strValueOf2 = String.valueOf(e10.getClass());
                StringBuilder sb2 = new StringBuilder(strValueOf2.length() + strValueOf.length() + 35);
                sb2.append("Future type ");
                sb2.append(strValueOf);
                sb2.append(" threw ");
                sb2.append(strValueOf2);
                sb2.append(" without a cause");
                cause = new NullPointerException(sb2.toString());
            }
            th = cause;
        } catch (Throwable th2) {
            th = th2;
        }
        if (th == null) {
            n(objB);
            return;
        }
        if (!cls.isInstance(th)) {
            p(listenableFuture);
            return;
        }
        try {
            Object objR = r(obj, th);
            this.F = null;
            this.G = null;
            s(objR);
        } catch (Throwable th3) {
            try {
                o(th3);
            } finally {
                this.F = null;
                this.G = null;
            }
        }
    }

    public abstract void s(Object obj);
}
