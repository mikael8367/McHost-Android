package th;

import java.util.Arrays;
import java.util.HashMap;
import rh.t;
import s1.v;
import sh.d1;
import sh.e;
import sh.q;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f33019a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile c f33020b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f33021c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q f33022d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f33023e;

    public a(q qVar, int i4) {
        this.f33022d = qVar;
        this.f33021c = i4;
        boolean z2 = false;
        if ((qVar instanceof d1) && ((d1) qVar).f32233k) {
            c cVar = new c(new e(true));
            cVar.f33028c = new c[0];
            cVar.f33029d = false;
            cVar.f33032g = false;
            this.f33020b = cVar;
            z2 = true;
        }
        this.f33023e = z2;
    }

    public final void a(int i4, c cVar) {
        if (!this.f33023e) {
            throw new IllegalStateException("Only precedence DFAs may contain a precedence start state.");
        }
        if (i4 < 0) {
            return;
        }
        synchronized (this.f33020b) {
            try {
                if (i4 >= this.f33020b.f33028c.length) {
                    this.f33020b.f33028c = (c[]) Arrays.copyOf(this.f33020b.f33028c, i4 + 1);
                }
                this.f33020b.f33028c[i4] = cVar;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final String toString() {
        return this.f33020b == null ? "" : new v(4, this, t.f31679f).toString();
    }
}
