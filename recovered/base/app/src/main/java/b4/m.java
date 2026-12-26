package b4;

import cf.t5;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m extends t5 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ t5 f1974h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ ThreadPoolExecutor f1975i;

    public m(t5 t5Var, ThreadPoolExecutor threadPoolExecutor) {
        this.f1974h = t5Var;
        this.f1975i = threadPoolExecutor;
    }

    @Override // cf.t5
    public final void n(Throwable th2) {
        ThreadPoolExecutor threadPoolExecutor = this.f1975i;
        try {
            this.f1974h.n(th2);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // cf.t5
    public final void o(ic.v vVar) {
        ThreadPoolExecutor threadPoolExecutor = this.f1975i;
        try {
            this.f1974h.o(vVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
