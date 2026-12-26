package q9;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w extends s implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f30452a;

    public w(s sVar) {
        this.f30452a = sVar;
    }

    @Override // q9.s
    public final s a() {
        return this.f30452a;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return this.f30452a.compare(obj2, obj);
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof w) {
            return this.f30452a.equals(((w) obj).f30452a);
        }
        return false;
    }

    public final int hashCode() {
        return -this.f30452a.hashCode();
    }

    public final String toString() {
        return this.f30452a.toString().concat(".reverse()");
    }
}
