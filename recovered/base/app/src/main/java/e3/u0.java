package e3;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class u0 extends t0 {
    public u0(z0 z0Var, WindowInsets windowInsets) {
        super(z0Var, windowInsets);
    }

    @Override // e3.x0
    public z0 a() {
        return z0.c(null, this.f20596c.consumeDisplayCutout());
    }

    @Override // e3.x0
    public d e() {
        DisplayCutout displayCutout = this.f20596c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new d(displayCutout);
    }

    @Override // e3.s0, e3.x0
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u0)) {
            return false;
        }
        u0 u0Var = (u0) obj;
        return Objects.equals(this.f20596c, u0Var.f20596c) && Objects.equals(this.f20600g, u0Var.f20600g);
    }

    @Override // e3.x0
    public int hashCode() {
        return this.f20596c.hashCode();
    }
}
