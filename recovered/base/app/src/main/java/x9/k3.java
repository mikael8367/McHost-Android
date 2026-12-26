package x9;

import android.os.Looper;
import android.os.SystemClock;
import com.google.android.gms.internal.ads.e6;
import com.google.android.gms.internal.ads.tx0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k3 extends g0 {
    public final s1.v C;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public tx0 f35614c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f35615d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final oj.a f35616e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e6 f35617f;

    public k3(j1 j1Var) {
        super(j1Var);
        this.f35615d = true;
        this.f35616e = new oj.a(this, 19);
        e6 e6Var = new e6();
        e6Var.f7566d = this;
        j1 j1Var2 = (j1) this.f20791a;
        e6Var.f7565c = new j3(e6Var, j1Var2, 0);
        j1Var2.G.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        e6Var.f7563a = jElapsedRealtime;
        e6Var.f7564b = jElapsedRealtime;
        this.f35617f = e6Var;
        this.C = new s1.v(this);
    }

    @Override // x9.g0
    public final boolean A() {
        return false;
    }

    public final void B() {
        x();
        if (this.f35614c == null) {
            this.f35614c = new tx0(Looper.getMainLooper(), 2);
        }
    }
}
