package pa;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u0 extends k implements Runnable {
    public final Runnable D;

    public u0(Runnable runnable) {
        runnable.getClass();
        this.D = runnable;
    }

    @Override // pa.r
    public final String l() {
        String strValueOf = String.valueOf(this.D);
        return a4.a.h("task=[", strValueOf, strValueOf.length() + 7, "]");
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.D.run();
        } catch (Throwable th2) {
            o(th2);
            Object obj = ka.n.f25529a;
            if (th2 instanceof RuntimeException) {
                throw ((RuntimeException) th2);
            }
            if (!(th2 instanceof Error)) {
                throw new RuntimeException(th2);
            }
            throw ((Error) th2);
        }
    }
}
