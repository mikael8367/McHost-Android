package x9;

import android.os.Bundle;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35538a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f35539b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k2 f35540c;

    public /* synthetic */ g2(k2 k2Var, AtomicReference atomicReference, int i4, boolean z2) {
        this.f35538a = i4;
        this.f35540c = k2Var;
        this.f35539b = atomicReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f35538a) {
            case 0:
                AtomicReference atomicReference = this.f35539b;
                synchronized (atomicReference) {
                    try {
                        try {
                            j1 j1Var = (j1) this.f35540c.f20791a;
                            atomicReference.set(Long.valueOf(j1Var.f35597d.G(j1Var.q().E(), e0.f35456c0)));
                            this.f35539b.notify();
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        this.f35539b.notify();
                        throw th3;
                    }
                }
                return;
            case 1:
                AtomicReference atomicReference2 = this.f35539b;
                synchronized (atomicReference2) {
                    try {
                        try {
                            j1 j1Var2 = (j1) this.f35540c.f20791a;
                            atomicReference2.set(Double.valueOf(j1Var2.f35597d.J(j1Var2.q().E(), e0.f35462e0)));
                            this.f35539b.notify();
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    } catch (Throwable th5) {
                        this.f35539b.notify();
                        throw th5;
                    }
                }
                return;
            case 2:
                k2 k2Var = this.f35540c;
                a1 a1Var = ((j1) k2Var.f20791a).f35598e;
                j1.j(a1Var);
                Bundle bundleO = a1Var.J.o();
                c3 c3VarO = ((j1) k2Var.f20791a).o();
                AtomicReference atomicReference3 = this.f35539b;
                c3VarO.x();
                c3VarO.y();
                c3VarO.N(new b8.c(c3VarO, atomicReference3, c3VarO.P(false), bundleO, 14));
                return;
            default:
                c3 c3VarO2 = ((j1) this.f35540c.f20791a).o();
                s3 s3VarE = s3.e(q2.SGTM_CLIENT);
                AtomicReference atomicReference4 = this.f35539b;
                c3VarO2.x();
                c3VarO2.y();
                c3VarO2.N(new b8.c(c3VarO2, atomicReference4, c3VarO2.P(false), s3VarE, 15));
                return;
        }
    }

    public g2(k2 k2Var, AtomicReference atomicReference, int i4) {
        this.f35538a = i4;
        switch (i4) {
            case 1:
                this.f35539b = atomicReference;
                Objects.requireNonNull(k2Var);
                this.f35540c = k2Var;
                break;
            default:
                this.f35539b = atomicReference;
                Objects.requireNonNull(k2Var);
                this.f35540c = k2Var;
                break;
        }
    }
}
