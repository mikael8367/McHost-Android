package ka;

import cf.nh;
import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m implements j, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f25528a;

    public m(Object obj) {
        this.f25528a = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof m) {
            return nh.f(this.f25528a, ((m) obj).f25528a);
        }
        return false;
    }

    @Override // ka.j
    public final Object get() {
        return this.f25528a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f25528a});
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f25528a);
        return a4.a.h("Suppliers.ofInstance(", strValueOf, strValueOf.length() + 22, ")");
    }
}
