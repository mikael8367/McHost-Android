package wf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f35063a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f35064b;

    public w(int i4, Object obj) {
        this.f35063a = i4;
        this.f35064b = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return this.f35063a == wVar.f35063a && kotlin.jvm.internal.m.a(this.f35064b, wVar.f35064b);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f35063a) * 31;
        Object obj = this.f35064b;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    public final String toString() {
        return "IndexedValue(index=" + this.f35063a + ", value=" + this.f35064b + ')';
    }
}
