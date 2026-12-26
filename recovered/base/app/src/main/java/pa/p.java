package pa;

import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p extends cf.v {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Unsafe f29863e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long f29864f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final long f29865g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final long f29866h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final long f29867i;
    public static final long j;

    static {
        Unsafe unsafe;
        try {
            try {
                unsafe = Unsafe.getUnsafe();
            } catch (PrivilegedActionException e10) {
                throw new RuntimeException("Could not initialize intrinsics", e10.getCause());
            }
        } catch (SecurityException unused) {
            unsafe = (Unsafe) AccessController.doPrivileged(new o());
        }
        try {
            f29865g = unsafe.objectFieldOffset(r.class.getDeclaredField("c"));
            f29864f = unsafe.objectFieldOffset(r.class.getDeclaredField("b"));
            f29866h = unsafe.objectFieldOffset(r.class.getDeclaredField("a"));
            f29867i = unsafe.objectFieldOffset(q.class.getDeclaredField("a"));
            j = unsafe.objectFieldOffset(q.class.getDeclaredField("b"));
            f29863e = unsafe;
        } catch (Exception e11) {
            Object obj = ka.n.f25529a;
            if (!(e11 instanceof RuntimeException)) {
                throw new RuntimeException(e11);
            }
            throw ((RuntimeException) e11);
        }
    }

    @Override // cf.v
    public final q A(r rVar) {
        q qVar;
        q qVar2 = q.f29871c;
        do {
            qVar = rVar.f29880c;
            if (qVar2 == qVar) {
                break;
            }
        } while (!h(rVar, qVar, qVar2));
        return qVar;
    }

    @Override // cf.v
    public final void K(q qVar, q qVar2) {
        f29863e.putObject(qVar, j, qVar2);
    }

    @Override // cf.v
    public final void L(q qVar, Thread thread) {
        f29863e.putObject(qVar, f29867i, thread);
    }

    @Override // cf.v
    public final boolean f(r rVar, f fVar, f fVar2) {
        return m.a(f29863e, rVar, f29864f, fVar, fVar2);
    }

    @Override // cf.v
    public final boolean g(r rVar, Object obj, Object obj2) {
        return n.a(f29863e, rVar, f29866h, obj, obj2);
    }

    @Override // cf.v
    public final boolean h(r rVar, q qVar, q qVar2) {
        return l.a(f29863e, rVar, f29865g, qVar, qVar2);
    }

    @Override // cf.v
    public final f z(r rVar) {
        f fVar;
        f fVar2 = f.f29840d;
        do {
            fVar = rVar.f29879b;
            if (fVar2 == fVar) {
                break;
            }
        } while (!f(rVar, fVar, fVar2));
        return fVar;
    }
}
