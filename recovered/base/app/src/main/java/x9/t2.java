package x9;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35755a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u2 f35756b;

    public t2(u2 u2Var, int i4) {
        this.f35755a = i4;
        switch (i4) {
            case 1:
                Objects.requireNonNull(u2Var);
                this.f35756b = u2Var;
                break;
            default:
                Objects.requireNonNull(u2Var);
                this.f35756b = u2Var;
                break;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f35755a) {
            case 0:
                u2 u2Var = this.f35756b;
                u2Var.f35771e = u2Var.F;
                break;
            default:
                this.f35756b.F = null;
                break;
        }
    }
}
