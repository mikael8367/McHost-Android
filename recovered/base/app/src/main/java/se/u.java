package se;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f32161a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f32162b;

    public u(int i4, int i10) {
        this.f32161a = i4;
        this.f32162b = i10;
    }

    public final u a(u uVar) {
        int i4 = uVar.f32162b;
        int i10 = this.f32161a;
        int i11 = i10 * i4;
        int i12 = uVar.f32161a;
        int i13 = this.f32162b;
        return i11 <= i12 * i13 ? new u(i12, (i13 * i12) / i10) : new u((i10 * i4) / i13, i4);
    }

    public final u b(u uVar) {
        int i4 = uVar.f32162b;
        int i10 = this.f32161a;
        int i11 = i10 * i4;
        int i12 = uVar.f32161a;
        int i13 = this.f32162b;
        return i11 >= i12 * i13 ? new u(i12, (i13 * i12) / i10) : new u((i10 * i4) / i13, i4);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        u uVar = (u) obj;
        int i4 = this.f32162b * this.f32161a;
        int i10 = uVar.f32162b * uVar.f32161a;
        if (i10 < i4) {
            return 1;
        }
        return i10 > i4 ? -1 : 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && u.class == obj.getClass()) {
            u uVar = (u) obj;
            if (this.f32161a == uVar.f32161a && this.f32162b == uVar.f32162b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.f32161a * 31) + this.f32162b;
    }

    public final String toString() {
        return this.f32161a + "x" + this.f32162b;
    }
}
