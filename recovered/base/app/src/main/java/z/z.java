package z;

import android.os.Trace;
import android.view.Choreographer;
import android.view.Display;
import android.view.View;
import java.util.concurrent.TimeUnit;
import l0.n1;
import q1.w0;
import q1.y0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z implements n1, Runnable, Choreographer.FrameCallback {
    public static long G;
    public long C;
    public boolean D;
    public boolean F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final oj.a f36879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y0 f36880b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r f36881c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View f36882d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f36884f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final n0.f f36883e = new n0.f(new y[16]);
    public final Choreographer E = Choreographer.getInstance();

    /* JADX WARN: Code duplicated, block: B:10:0x003b  */
    public z(oj.a aVar, y0 y0Var, r rVar, View view) {
        float refreshRate;
        this.f36879a = aVar;
        this.f36880b = y0Var;
        this.f36881c = rVar;
        this.f36882d = view;
        if (G == 0) {
            Display display = view.getDisplay();
            if (!view.isInEditMode() && display != null) {
                refreshRate = display.getRefreshRate();
                refreshRate = refreshRate < 30.0f ? 60.0f : refreshRate;
            }
            G = (long) (1000000000 / refreshRate);
        }
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        if (this.F) {
            this.f36882d.post(this);
        }
    }

    @Override // l0.n1
    public final void e() {
        this.F = false;
        this.f36879a.f28842b = null;
        this.f36882d.removeCallbacks(this);
        this.E.removeFrameCallback(this);
    }

    @Override // l0.n1
    public final void g() {
        this.f36879a.f28842b = this;
        this.F = true;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n0.f fVar = this.f36883e;
        if (!fVar.j() && this.D && this.F) {
            View view = this.f36882d;
            if (view.getWindowVisibility() == 0) {
                long nanos = TimeUnit.MILLISECONDS.toNanos(view.getDrawingTime()) + G;
                boolean z2 = System.nanoTime() > nanos;
                boolean z8 = false;
                while (fVar.k() && !z8) {
                    y yVar = (y) fVar.f28281a[0];
                    r rVar = this.f36881c;
                    y.k kVar = (y.k) rVar.f36860b.invoke();
                    boolean z10 = yVar.f36878d;
                    int i4 = yVar.f36875a;
                    if (!z10) {
                        int iC = kVar.c();
                        if (i4 >= 0 && i4 < iC) {
                            if (yVar.f36877c == null) {
                                Trace.beginSection("compose:lazylist:prefetch:compose");
                                try {
                                    long jNanoTime = System.nanoTime();
                                    boolean z11 = z8;
                                    if ((jNanoTime + this.f36884f < nanos) || z2) {
                                        Object objD = kVar.d(i4);
                                        yVar.f36877c = this.f36880b.a().f(objD, rVar.a(i4, objD, kVar.b(i4)));
                                        long jNanoTime2 = System.nanoTime() - jNanoTime;
                                        long j = this.f36884f;
                                        if (j != 0) {
                                            long j10 = 4;
                                            jNanoTime2 = (jNanoTime2 / j10) + ((j / j10) * ((long) 3));
                                        }
                                        this.f36884f = jNanoTime2;
                                        z2 = false;
                                        z8 = z11;
                                    } else {
                                        z8 = true;
                                    }
                                    Trace.endSection();
                                } catch (Throwable th2) {
                                    Trace.endSection();
                                    throw th2;
                                }
                            } else {
                                boolean z12 = z8;
                                Trace.beginSection("compose:lazylist:prefetch:measure");
                                try {
                                    long jNanoTime3 = System.nanoTime();
                                    if ((this.C + jNanoTime3 < nanos) || z2) {
                                        w0 w0Var = yVar.f36877c;
                                        kotlin.jvm.internal.m.c(w0Var);
                                        int iB = w0Var.b();
                                        for (int i10 = 0; i10 < iB; i10++) {
                                            w0Var.c(i10, yVar.f36876b);
                                        }
                                        long jNanoTime4 = System.nanoTime() - jNanoTime3;
                                        long j11 = this.C;
                                        if (j11 != 0) {
                                            long j12 = 4;
                                            jNanoTime4 = (jNanoTime4 / j12) + ((j11 / j12) * ((long) 3));
                                        }
                                        this.C = jNanoTime4;
                                        fVar.m(0);
                                        z2 = false;
                                        z8 = z12;
                                    } else {
                                        z8 = true;
                                    }
                                    Trace.endSection();
                                } catch (Throwable th3) {
                                    Trace.endSection();
                                    throw th3;
                                }
                            }
                        }
                    }
                    fVar.m(0);
                    z8 = z8;
                }
                if (z8) {
                    this.E.postFrameCallback(this);
                    return;
                } else {
                    this.D = false;
                    return;
                }
            }
        }
        this.D = false;
    }

    @Override // l0.n1
    public final void a() {
    }
}
