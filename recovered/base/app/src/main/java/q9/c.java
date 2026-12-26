package q9;

import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f30388a;

    public c(Object obj) {
        this.f30388a = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c) {
            return a.h(this.f30388a, ((c) obj).f30388a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f30388a});
    }

    public final String toString() {
        return s.f0.o("Suppliers.ofInstance(", this.f30388a.toString(), ")");
    }
}
