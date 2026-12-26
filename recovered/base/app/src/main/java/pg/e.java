package pg;

import z7.e0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public class e implements Iterable, lg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f29947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f29948b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f29949c;

    public e(int i4, int i10, int i11) {
        if (i11 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i11 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.f29947a = i4;
        this.f29948b = e0.i(i4, i10, i11);
        this.f29949c = i11;
    }

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final f iterator() {
        return new f(this.f29947a, this.f29948b, this.f29949c);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        if (isEmpty() && ((e) obj).isEmpty()) {
            return true;
        }
        e eVar = (e) obj;
        return this.f29947a == eVar.f29947a && this.f29948b == eVar.f29948b && this.f29949c == eVar.f29949c;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.f29947a * 31) + this.f29948b) * 31) + this.f29949c;
    }

    public boolean isEmpty() {
        int i4 = this.f29949c;
        int i10 = this.f29948b;
        int i11 = this.f29947a;
        if (i4 > 0) {
            return i11 > i10;
        }
        return i11 < i10;
    }

    public String toString() {
        StringBuilder sb2;
        int i4 = this.f29948b;
        int i10 = this.f29947a;
        int i11 = this.f29949c;
        if (i11 > 0) {
            sb2 = new StringBuilder();
            sb2.append(i10);
            sb2.append("..");
            sb2.append(i4);
            sb2.append(" step ");
            sb2.append(i11);
        } else {
            sb2 = new StringBuilder();
            sb2.append(i10);
            sb2.append(" downTo ");
            sb2.append(i4);
            sb2.append(" step ");
            sb2.append(-i11);
        }
        return sb2.toString();
    }
}
