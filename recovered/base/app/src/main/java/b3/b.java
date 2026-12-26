package b3;

import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f1914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f1915b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List f1916c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Objects.equals(this.f1914a, bVar.f1914a) && Objects.equals(this.f1915b, bVar.f1915b) && Objects.equals(this.f1916c, bVar.f1916c);
    }

    public final int hashCode() {
        return Objects.hash(this.f1914a, this.f1915b, this.f1916c);
    }
}
