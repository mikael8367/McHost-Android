package ug;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class w0 implements Runnable, Comparable, r0 {
    private volatile Object _heap;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f33615a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f33616b = -1;

    public w0(long j) {
        this.f33615a = j;
    }

    @Override // ug.r0
    public final void a() {
        synchronized (this) {
            try {
                Object obj = this._heap;
                ea.r rVar = e0.f33532b;
                if (obj == rVar) {
                    return;
                }
                x0 x0Var = obj instanceof x0 ? (x0) obj : null;
                if (x0Var != null) {
                    synchronized (x0Var) {
                        Object obj2 = this._heap;
                        if ((obj2 instanceof zg.w ? (zg.w) obj2 : null) != null) {
                            x0Var.b(this.f33616b);
                        }
                    }
                }
                this._heap = rVar;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final int c(long j, x0 x0Var, y0 y0Var) {
        synchronized (this) {
            if (this._heap == e0.f33532b) {
                return 2;
            }
            synchronized (x0Var) {
                try {
                    w0[] w0VarArr = x0Var.f37559a;
                    w0 w0Var = w0VarArr != null ? w0VarArr[0] : null;
                    if (y0.D.get(y0Var) == 1) {
                        return 1;
                    }
                    if (w0Var == null) {
                        x0Var.f33619c = j;
                    } else {
                        long j10 = w0Var.f33615a;
                        if (j10 - j < 0) {
                            j = j10;
                        }
                        if (j - x0Var.f33619c > 0) {
                            x0Var.f33619c = j;
                        }
                    }
                    long j11 = this.f33615a;
                    long j12 = x0Var.f33619c;
                    if (j11 - j12 < 0) {
                        this.f33615a = j12;
                    }
                    x0Var.a(this);
                    return 0;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j = this.f33615a - ((w0) obj).f33615a;
        if (j > 0) {
            return 1;
        }
        return j < 0 ? -1 : 0;
    }

    public final void d(x0 x0Var) {
        if (this._heap == e0.f33532b) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this._heap = x0Var;
    }

    public String toString() {
        return s.f0.p(new StringBuilder("Delayed[nanos="), this.f33615a, ']');
    }
}
