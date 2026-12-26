package t1;

import android.view.Choreographer;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p0 implements Choreographer.FrameCallback, Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q0 f32635a;

    public p0(q0 q0Var) {
        this.f32635a = q0Var;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        this.f32635a.f32640c.removeCallbacks(this);
        q0.p0(this.f32635a);
        q0 q0Var = this.f32635a;
        synchronized (q0Var.f32641d) {
            if (q0Var.E) {
                q0Var.E = false;
                ArrayList arrayList = q0Var.f32643f;
                q0Var.f32643f = q0Var.C;
                q0Var.C = arrayList;
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    ((Choreographer.FrameCallback) arrayList.get(i4)).doFrame(j);
                }
                arrayList.clear();
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        q0.p0(this.f32635a);
        q0 q0Var = this.f32635a;
        synchronized (q0Var.f32641d) {
            if (q0Var.f32643f.isEmpty()) {
                q0Var.f32639b.removeFrameCallback(this);
                q0Var.E = false;
            }
        }
    }
}
