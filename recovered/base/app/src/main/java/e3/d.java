package e3;

import android.view.DisplayCutout;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DisplayCutout f20539a;

    public d(DisplayCutout displayCutout) {
        this.f20539a = displayCutout;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d.class != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.f20539a, ((d) obj).f20539a);
    }

    public final int hashCode() {
        return this.f20539a.hashCode();
    }

    public final String toString() {
        return "DisplayCutoutCompat{" + this.f20539a + "}";
    }
}
