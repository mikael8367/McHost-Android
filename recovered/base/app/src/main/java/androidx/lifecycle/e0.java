package androidx.lifecycle;

import android.os.Looper;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class e0 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Object f1442k = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o.f f1444b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1445c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f1446d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile Object f1447e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile Object f1448f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1449g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1450h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f1451i;
    public final a0 j;

    public e0(int i4) {
        r5.a0 a0Var = r5.w.f31486c;
        this.f1443a = new Object();
        this.f1444b = new o.f();
        this.f1445c = 0;
        this.f1448f = f1442k;
        this.j = new a0(this, 0);
        this.f1447e = a0Var;
        this.f1449g = 0;
    }

    public static void a(String str) {
        n.a.w().f28268e.getClass();
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException(s.f0.o("Cannot invoke ", str, " on a background thread"));
        }
    }

    public final void b(d0 d0Var) {
        if (d0Var.f1438b) {
            if (!d0Var.d()) {
                d0Var.a(false);
                return;
            }
            int i4 = d0Var.f1439c;
            int i10 = this.f1449g;
            if (i4 >= i10) {
                return;
            }
            d0Var.f1439c = i10;
            d0Var.f1437a.k(this.f1447e);
        }
    }

    public final void c(d0 d0Var) {
        if (this.f1450h) {
            this.f1451i = true;
            return;
        }
        this.f1450h = true;
        do {
            this.f1451i = false;
            if (d0Var != null) {
                b(d0Var);
                d0Var = null;
            } else {
                o.f fVar = this.f1444b;
                fVar.getClass();
                o.d dVar = new o.d(fVar);
                fVar.f28515c.put(dVar, Boolean.FALSE);
                while (dVar.hasNext()) {
                    b((d0) ((Map.Entry) dVar.next()).getValue());
                    if (this.f1451i) {
                        break;
                    }
                }
            }
        } while (this.f1451i);
        this.f1450h = false;
    }

    public final void d(v vVar, f0 f0Var) {
        Object obj;
        a("observe");
        if (vVar.getLifecycle().b() == o.f1478a) {
            return;
        }
        c0 c0Var = new c0(this, vVar, f0Var);
        o.f fVar = this.f1444b;
        o.c cVarA = fVar.a(f0Var);
        if (cVarA != null) {
            obj = cVarA.f28507b;
        } else {
            o.c cVar = new o.c(f0Var, c0Var);
            fVar.f28516d++;
            o.c cVar2 = fVar.f28514b;
            if (cVar2 == null) {
                fVar.f28513a = cVar;
                fVar.f28514b = cVar;
            } else {
                cVar2.f28508c = cVar;
                cVar.f28509d = cVar2;
                fVar.f28514b = cVar;
            }
            obj = null;
        }
        d0 d0Var = (d0) obj;
        if (d0Var != null && !d0Var.c(vVar)) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (d0Var != null) {
            return;
        }
        vVar.getLifecycle().a(c0Var);
    }

    public final void g(Object obj) {
        boolean z2;
        synchronized (this.f1443a) {
            z2 = this.f1448f == f1442k;
            this.f1448f = obj;
        }
        if (z2) {
            n.a aVarW = n.a.w();
            a0 a0Var = this.j;
            n.b bVar = aVarW.f28268e;
            if (bVar.f28271g == null) {
                synchronized (bVar.f28269e) {
                    try {
                        if (bVar.f28271g == null) {
                            bVar.f28271g = n.b.w(Looper.getMainLooper());
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            bVar.f28271g.post(a0Var);
        }
    }

    public void h(f0 f0Var) {
        a("removeObserver");
        d0 d0Var = (d0) this.f1444b.b(f0Var);
        if (d0Var == null) {
            return;
        }
        d0Var.b();
        d0Var.a(false);
    }

    public void i(Object obj) {
        a("setValue");
        this.f1449g++;
        this.f1447e = obj;
        c(null);
    }

    public e0() {
        this.f1443a = new Object();
        this.f1444b = new o.f();
        this.f1445c = 0;
        Object obj = f1442k;
        this.f1448f = obj;
        this.j = new a0(this, 0);
        this.f1447e = obj;
        this.f1449g = -1;
    }

    public void e() {
    }

    public void f() {
    }
}
