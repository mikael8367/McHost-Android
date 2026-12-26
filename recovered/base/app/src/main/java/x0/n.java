package x0;

import l0.n0;
import s1.w0;
import s1.y0;
import t1.s;
import ug.c0;
import ug.e0;
import ug.h1;
import ug.i1;
import ug.k1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class n implements s1.m {
    public y0 C;
    public w0 D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public zg.d f35302b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f35303c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public n f35305e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public n f35306f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public n f35301a = this;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f35304d = -1;

    public final c0 o0() {
        zg.d dVar = this.f35302b;
        if (dVar != null) {
            return dVar;
        }
        zg.d dVarB = e0.b(((s) s1.f.C(this)).getCoroutineContext().plus(new k1((i1) ((s) s1.f.C(this)).getCoroutineContext().get(h1.f33558a))));
        this.f35302b = dVarB;
        return dVarB;
    }

    public boolean p0() {
        return !(this instanceof a1.i);
    }

    public void q0() {
        if (this.I) {
            throw new IllegalStateException("node attached multiple times");
        }
        if (this.D == null) {
            throw new IllegalStateException("attach invoked on a node without a coordinator");
        }
        this.I = true;
        this.G = true;
    }

    public void r0() {
        if (!this.I) {
            throw new IllegalStateException("Cannot detach a node that is not attached");
        }
        if (this.G) {
            throw new IllegalStateException("Must run runAttachLifecycle() before markAsDetached()");
        }
        if (this.H) {
            throw new IllegalStateException("Must run runDetachLifecycle() before markAsDetached()");
        }
        this.I = false;
        zg.d dVar = this.f35302b;
        if (dVar != null) {
            e0.j(dVar, new n0("The Modifier.Node was detached", 4));
            this.f35302b = null;
        }
    }

    public void v0() {
        if (!this.I) {
            throw new IllegalStateException("reset() called on an unattached node");
        }
        u0();
    }

    public void w0() {
        if (!this.I) {
            throw new IllegalStateException("Must run markAsAttached() prior to runAttachLifecycle");
        }
        if (!this.G) {
            throw new IllegalStateException("Must run runAttachLifecycle() only once after markAsAttached()");
        }
        this.G = false;
        s0();
        this.H = true;
    }

    public void x0() {
        if (!this.I) {
            throw new IllegalStateException("node detached multiple times");
        }
        if (this.D == null) {
            throw new IllegalStateException("detach invoked on a node without a coordinator");
        }
        if (!this.H) {
            throw new IllegalStateException("Must run runDetachLifecycle() once after runAttachLifecycle() and before markAsDetached()");
        }
        this.H = false;
        t0();
    }

    public void y0(w0 w0Var) {
        this.D = w0Var;
    }

    public void s0() {
    }

    public void t0() {
    }

    public void u0() {
    }
}
