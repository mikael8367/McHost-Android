package cf;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class fk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f3729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f3730b;

    public fk(List list, List list2) {
        this.f3729a = list;
        this.f3730b = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fk)) {
            return false;
        }
        fk fkVar = (fk) obj;
        return kotlin.jvm.internal.m.a(this.f3729a, fkVar.f3729a) && kotlin.jvm.internal.m.a(this.f3730b, fkVar.f3730b);
    }

    public final int hashCode() {
        return this.f3730b.hashCode() + (this.f3729a.hashCode() * 31);
    }

    public final String toString() {
        return "Result(kept=" + this.f3729a + ", dropped=" + this.f3730b + ')';
    }
}
