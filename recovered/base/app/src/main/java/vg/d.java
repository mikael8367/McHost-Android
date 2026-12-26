package vg;

import ag.h;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
import lf.k6;
import ug.g2;
import ug.h1;
import ug.i1;
import ug.j0;
import ug.m;
import ug.p0;
import ug.r0;
import ug.y;
import ug.y1;
import zg.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class d extends y implements j0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f34465b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f34466c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f34467d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f34468e;

    public d(Handler handler, String str, boolean z2) {
        this.f34465b = handler;
        this.f34466c = str;
        this.f34467d = z2;
        this.f34468e = z2 ? this : new d(handler, str, true);
    }

    @Override // ug.j0
    public final void I(long j, m mVar) {
        pc.b bVar = new pc.b(9, mVar, this);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.f34465b.postDelayed(bVar, j)) {
            mVar.u(new k6(6, this, bVar));
        } else {
            p0(mVar.f33575e, bVar);
        }
    }

    @Override // ug.j0
    public final r0 Q(long j, g2 g2Var, h hVar) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.f34465b.postDelayed(g2Var, j)) {
            return new c(0, this, g2Var);
        }
        p0(hVar, g2Var);
        return y1.f33623a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return dVar.f34465b == this.f34465b && dVar.f34467d == this.f34467d;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f34465b) ^ (this.f34467d ? 1231 : 1237);
    }

    @Override // ug.y
    public final void l0(h hVar, Runnable runnable) {
        if (this.f34465b.post(runnable)) {
            return;
        }
        p0(hVar, runnable);
    }

    @Override // ug.y
    public final boolean n0(h hVar) {
        return (this.f34467d && kotlin.jvm.internal.m.a(Looper.myLooper(), this.f34465b.getLooper())) ? false : true;
    }

    @Override // ug.y
    public y o0(int i4) {
        zg.b.a(1);
        return this;
    }

    public final void p0(h hVar, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        i1 i1Var = (i1) hVar.get(h1.f33558a);
        if (i1Var != null) {
            i1Var.cancel(cancellationException);
        }
        bh.e eVar = p0.f33590a;
        bh.d.f2868b.l0(hVar, runnable);
    }

    @Override // ug.y
    public final String toString() {
        d dVar;
        String str;
        bh.e eVar = p0.f33590a;
        d dVar2 = n.f37547a;
        if (this == dVar2) {
            str = "Dispatchers.Main";
        } else {
            try {
                dVar = dVar2.f34468e;
            } catch (UnsupportedOperationException unused) {
                dVar = null;
            }
            str = this == dVar ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String string = this.f34466c;
        if (string == null) {
            string = this.f34465b.toString();
        }
        return this.f34467d ? l.c.y(string, ".immediate") : string;
    }

    public d(Handler handler) {
        this(handler, null, false);
    }
}
