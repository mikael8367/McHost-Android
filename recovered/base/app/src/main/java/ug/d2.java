package ug;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class d2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f33528a = new ThreadLocal();

    public static z0 a() {
        ThreadLocal threadLocal = f33528a;
        z0 z0Var = (z0) threadLocal.get();
        if (z0Var != null) {
            return z0Var;
        }
        i iVar = new i(Thread.currentThread());
        threadLocal.set(iVar);
        return iVar;
    }
}
