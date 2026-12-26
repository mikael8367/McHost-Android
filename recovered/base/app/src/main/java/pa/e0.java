package pa;

import android.os.Trace;
import cf.j5;
import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29834a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f29835b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f29836c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f29837d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f29838e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f29839f;

    public /* synthetic */ e0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i4) {
        this.f29834a = i4;
        this.f29835b = obj;
        this.f29836c = obj2;
        this.f29837d = obj3;
        this.f29838e = obj4;
        this.f29839f = obj5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i4 = this.f29834a;
        Object obj = this.f29839f;
        Object obj2 = this.f29838e;
        Object obj3 = this.f29837d;
        Object obj4 = this.f29836c;
        Object obj5 = this.f29835b;
        switch (i4) {
            case 0:
                z0 z0Var = (z0) obj5;
                x0 x0Var = (x0) obj4;
                ListenableFuture listenableFuture = (ListenableFuture) obj3;
                ListenableFuture listenableFuture2 = (ListenableFuture) obj2;
                g0 g0Var = (g0) obj;
                if (z0Var.isDone()) {
                    x0Var.p(listenableFuture);
                    return;
                } else {
                    if (listenableFuture2.isCancelled()) {
                        int i10 = g0.f29853e;
                        if (g0Var.compareAndSet(f0.f29844a, f0.f29845b)) {
                            z0Var.cancel(false);
                            return;
                        }
                        return;
                    }
                    return;
                }
            default:
                String label = (String) obj4;
                kg.a aVar = (kg.a) obj3;
                androidx.lifecycle.e0 e0Var = (androidx.lifecycle.e0) obj2;
                r2.h hVar = (r2.h) obj;
                ((r5.w) obj5).getClass();
                boolean zW = j5.w();
                if (zW) {
                    try {
                        kotlin.jvm.internal.m.f(label, "label");
                        Trace.beginSection(j5.D(label));
                    } catch (Throwable th2) {
                        if (zW) {
                            Trace.endSection();
                        }
                        throw th2;
                    }
                }
                try {
                    aVar.invoke();
                    r5.a0 a0Var = r5.w.f31485b;
                    e0Var.g(a0Var);
                    hVar.a(a0Var);
                    break;
                } catch (Throwable th3) {
                    e0Var.g(new r5.z(th3));
                    hVar.b(th3);
                    break;
                }
                if (zW) {
                    Trace.endSection();
                    return;
                }
                return;
        }
    }
}
