package mi;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f28235a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f28236b;

    public x(int i4, int i10) {
        this.f28235a = i4;
        this.f28236b = i10;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return this.f28235a == xVar.f28235a && this.f28236b == xVar.f28236b;
    }

    public final int hashCode() {
        return (this.f28235a * 31) + this.f28236b;
    }

    public final String toString() {
        return "line " + this.f28235a + ", column " + this.f28236b;
    }

    public x(rh.m mVar, int i4) {
        rh.c cVar = mVar.f31667d;
        this.f28235a = cVar.f31638b;
        this.f28236b = cVar.f31639c + 1 + i4;
    }
}
