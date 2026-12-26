package vf;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class g implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f34445a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f34446b;

    public g(Object obj, Object obj2) {
        this.f34445a = obj;
        this.f34446b = obj2;
    }

    public final Object a() {
        return this.f34445a;
    }

    public final Object b() {
        return this.f34446b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return kotlin.jvm.internal.m.a(this.f34445a, gVar.f34445a) && kotlin.jvm.internal.m.a(this.f34446b, gVar.f34446b);
    }

    public final int hashCode() {
        Object obj = this.f34445a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f34446b;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.f34445a + ", " + this.f34446b + ')';
    }
}
