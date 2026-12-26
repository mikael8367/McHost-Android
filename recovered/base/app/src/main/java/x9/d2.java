package x9;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35432a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f35433b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k2 f35434c;

    public d2(k2 k2Var, AtomicReference atomicReference, int i4) {
        this.f35432a = i4;
        switch (i4) {
            case 1:
                this.f35433b = atomicReference;
                Objects.requireNonNull(k2Var);
                this.f35434c = k2Var;
                break;
            case 2:
                this.f35433b = atomicReference;
                Objects.requireNonNull(k2Var);
                this.f35434c = k2Var;
                break;
            default:
                this.f35433b = atomicReference;
                Objects.requireNonNull(k2Var);
                this.f35434c = k2Var;
                break;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f35432a) {
            case 0:
                AtomicReference atomicReference = this.f35433b;
                synchronized (atomicReference) {
                    try {
                        try {
                            j1 j1Var = (j1) this.f35434c.f20791a;
                            atomicReference.set(Boolean.valueOf(j1Var.f35597d.K(j1Var.q().E(), e0.f35450a0)));
                            this.f35433b.notify();
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        this.f35433b.notify();
                        throw th3;
                    }
                }
                return;
            case 1:
                AtomicReference atomicReference2 = this.f35433b;
                synchronized (atomicReference2) {
                    try {
                        try {
                            j1 j1Var2 = (j1) this.f35434c.f20791a;
                            atomicReference2.set(j1Var2.f35597d.F(j1Var2.q().E(), e0.f35453b0));
                            this.f35433b.notify();
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    } catch (Throwable th5) {
                        this.f35433b.notify();
                        throw th5;
                    }
                }
                return;
            default:
                AtomicReference atomicReference3 = this.f35433b;
                synchronized (atomicReference3) {
                    try {
                        try {
                            j1 j1Var3 = (j1) this.f35434c.f20791a;
                            atomicReference3.set(Integer.valueOf(j1Var3.f35597d.H(j1Var3.q().E(), e0.f35459d0)));
                            this.f35433b.notify();
                        } catch (Throwable th6) {
                            throw th6;
                        }
                    } catch (Throwable th7) {
                        this.f35433b.notify();
                        throw th7;
                    }
                }
                return;
        }
    }
}
