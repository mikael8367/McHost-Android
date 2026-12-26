package vf;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class l implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f34455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f34456b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f34457c;

    public l(Object obj, Object obj2, Object obj3) {
        this.f34455a = obj;
        this.f34456b = obj2;
        this.f34457c = obj3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return kotlin.jvm.internal.m.a(this.f34455a, lVar.f34455a) && kotlin.jvm.internal.m.a(this.f34456b, lVar.f34456b) && kotlin.jvm.internal.m.a(this.f34457c, lVar.f34457c);
    }

    public final int hashCode() {
        Object obj = this.f34455a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f34456b;
        int iHashCode2 = (iHashCode + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Object obj3 = this.f34457c;
        return iHashCode2 + (obj3 != null ? obj3.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.f34455a + ", " + this.f34456b + ", " + this.f34457c + ')';
    }
}
