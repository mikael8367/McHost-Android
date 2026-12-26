package uh;

import cf.v;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class f implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f33640a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f33641b;

    public f(Object obj, Object obj2) {
        this.f33640a = obj;
        this.f33641b = obj2;
    }

    public final boolean equals(Object obj) {
        boolean zEquals;
        boolean zEquals2;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        Object obj2 = fVar.f33640a;
        Object obj3 = this.f33640a;
        if (obj3 == null) {
            zEquals = obj2 == null;
        } else {
            zEquals = obj3.equals(obj2);
        }
        if (zEquals) {
            Object obj4 = fVar.f33641b;
            Object obj5 = this.f33641b;
            if (obj5 == null) {
                zEquals2 = obj4 == null;
            } else {
                zEquals2 = obj5.equals(obj4);
            }
            if (zEquals2) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return v.y(v.Q(v.Q(0, this.f33640a), this.f33641b), 2);
    }

    public final String toString() {
        return String.format("(%s, %s)", this.f33640a, this.f33641b);
    }
}
