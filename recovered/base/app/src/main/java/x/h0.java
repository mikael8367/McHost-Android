package x;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h0 implements Runnable, e3.l, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WindowInsets f35168a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f35169b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i1 f35170c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f35171d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f35172e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public e3.z0 f35173f;

    public h0(i1 i1Var) {
        this.f35169b = !i1Var.f35201s ? 1 : 0;
        this.f35170c = i1Var;
    }

    public final void a(e3.n0 n0Var) {
        this.f35171d = false;
        this.f35172e = false;
        e3.z0 z0Var = this.f35173f;
        if (n0Var.f20579a.a() != 0 && z0Var != null) {
            e3.x0 x0Var = z0Var.f20619a;
            i1 i1Var = this.f35170c;
            i1Var.f35200r.f(v6.a.t(x0Var.f(8)));
            i1Var.f35199q.f(v6.a.t(x0Var.f(8)));
            i1.a(i1Var, z0Var);
        }
        this.f35173f = null;
    }

    @Override // e3.l
    public final e3.z0 c(View view, e3.z0 z0Var) {
        this.f35173f = z0Var;
        i1 i1Var = this.f35170c;
        g1 g1Var = i1Var.f35199q;
        e3.x0 x0Var = z0Var.f20619a;
        g1Var.f(v6.a.t(x0Var.f(8)));
        if (this.f35171d) {
            if (Build.VERSION.SDK_INT == 30) {
                view.post(this);
            }
        } else if (!this.f35172e) {
            i1Var.f35200r.f(v6.a.t(x0Var.f(8)));
            i1.a(i1Var, z0Var);
        }
        return i1Var.f35201s ? e3.z0.f20618b : z0Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        view.requestApplyInsets();
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f35171d) {
            this.f35171d = false;
            this.f35172e = false;
            e3.z0 z0Var = this.f35173f;
            if (z0Var != null) {
                i1 i1Var = this.f35170c;
                i1Var.f35200r.f(v6.a.t(z0Var.f20619a.f(8)));
                i1.a(i1Var, z0Var);
                this.f35173f = null;
            }
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
