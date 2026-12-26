package pa;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w extends cf.f0 {
    @Override // cf.f0
    public final void i(c0 c0Var, Set set) {
        synchronized (c0Var) {
            try {
                if (c0Var.D == null) {
                    c0Var.D = set;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // cf.f0
    public final int l(c0 c0Var) {
        int i4;
        synchronized (c0Var) {
            i4 = c0Var.E - 1;
            c0Var.E = i4;
        }
        return i4;
    }
}
