package c6;

import android.os.Looper;
import com.google.android.gms.internal.ads.tx0;
import java.util.concurrent.Executor;
import x9.h1;
import x9.j1;
import x9.k2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2969a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f2970b;

    public /* synthetic */ b(Object obj, int i4) {
        this.f2969a = i4;
        this.f2970b = obj;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f2969a) {
            case 0:
                ((c) this.f2970b).f2973c.post(runnable);
                break;
            case 1:
                ((tx0) this.f2970b).post(runnable);
                break;
            case 2:
                ((Executor) this.f2970b).execute(new c9.a(2, runnable));
                break;
            default:
                h1 h1Var = ((j1) ((k2) this.f2970b).f20791a).C;
                j1.l(h1Var);
                h1Var.H(runnable);
                break;
        }
    }

    public b(Looper looper) {
        this.f2969a = 1;
        this.f2970b = new tx0(looper, 5);
    }
}
