package t1;

import android.os.Handler;
import android.view.Choreographer;
import cf.j5;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q0 extends ug.y {
    public static final vf.k H = j5.z(l0.D);
    public static final com.google.android.gms.common.api.internal.f0 I = new com.google.android.gms.common.api.internal.f0(22);
    public boolean D;
    public boolean E;
    public final l0.c1 G;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Choreographer f32639b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Handler f32640c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f32641d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final wf.k f32642e = new wf.k();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList f32643f = new ArrayList();
    public ArrayList C = new ArrayList();
    public final p0 F = new p0(this);

    public q0(Choreographer choreographer, Handler handler) {
        this.f32639b = choreographer;
        this.f32640c = handler;
        this.G = new l0.c1(choreographer, this);
    }

    public static final void p0(q0 q0Var) {
        Runnable runnable;
        boolean z2;
        do {
            synchronized (q0Var.f32641d) {
                wf.k kVar = q0Var.f32642e;
                runnable = (Runnable) (kVar.isEmpty() ? null : kVar.removeFirst());
            }
            while (runnable != null) {
                runnable.run();
                synchronized (q0Var.f32641d) {
                    wf.k kVar2 = q0Var.f32642e;
                    runnable = (Runnable) (kVar2.isEmpty() ? null : kVar2.removeFirst());
                }
            }
            synchronized (q0Var.f32641d) {
                if (q0Var.f32642e.isEmpty()) {
                    z2 = false;
                    q0Var.D = false;
                } else {
                    z2 = true;
                }
            }
        } while (z2);
    }

    @Override // ug.y
    public final void l0(ag.h hVar, Runnable runnable) {
        synchronized (this.f32641d) {
            this.f32642e.addLast(runnable);
            if (!this.D) {
                this.D = true;
                this.f32640c.post(this.F);
                if (!this.E) {
                    this.E = true;
                    this.f32639b.postFrameCallback(this.F);
                }
            }
        }
    }
}
