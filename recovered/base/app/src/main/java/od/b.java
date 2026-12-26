package od;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f28606a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f28607b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f28608c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f28609d;

    public b(int i4, int i10) {
        if (i4 <= 0 || i10 <= 0) {
            throw new IllegalArgumentException("Both dimensions must be greater than 0");
        }
        this.f28606a = i4;
        this.f28607b = i10;
        int i11 = (i4 + 31) / 32;
        this.f28608c = i11;
        this.f28609d = new int[i11 * i10];
    }

    public final void b(int i4, int i10) {
        int i11 = (i4 / 32) + (i10 * this.f28608c);
        int[] iArr = this.f28609d;
        iArr[i11] = (1 << (i4 & 31)) ^ iArr[i11];
    }

    public final boolean c(int i4, int i10) {
        return ((this.f28609d[(i4 / 32) + (i10 * this.f28608c)] >>> (i4 & 31)) & 1) != 0;
    }

    public final Object clone() {
        return new b(this.f28606a, this.f28607b, this.f28608c, (int[]) this.f28609d.clone());
    }

    public final int[] d() {
        int[] iArr = this.f28609d;
        int length = iArr.length - 1;
        while (length >= 0 && iArr[length] == 0) {
            length--;
        }
        if (length < 0) {
            return null;
        }
        int i4 = this.f28608c;
        int i10 = length / i4;
        int i11 = (length % i4) << 5;
        int i12 = iArr[length];
        int i13 = 31;
        while ((i12 >>> i13) == 0) {
            i13--;
        }
        return new int[]{i11 + i13, i10};
    }

    public final a e(a aVar, int i4) {
        int i10 = aVar.f28605b;
        int i11 = this.f28606a;
        if (i10 < i11) {
            aVar = new a(i11);
        } else {
            int length = aVar.f28604a.length;
            for (int i12 = 0; i12 < length; i12++) {
                aVar.f28604a[i12] = 0;
            }
        }
        int i13 = this.f28608c;
        int i14 = i4 * i13;
        for (int i15 = 0; i15 < i13; i15++) {
            aVar.f28604a[(i15 << 5) / 32] = this.f28609d[i14 + i15];
        }
        return aVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f28606a == bVar.f28606a && this.f28607b == bVar.f28607b && this.f28608c == bVar.f28608c && Arrays.equals(this.f28609d, bVar.f28609d);
    }

    public final int[] f() {
        int[] iArr;
        int i4 = 0;
        int i10 = 0;
        while (true) {
            iArr = this.f28609d;
            if (i10 >= iArr.length || iArr[i10] != 0) {
                break;
            }
            i10++;
        }
        if (i10 == iArr.length) {
            return null;
        }
        int i11 = this.f28608c;
        int i12 = i10 / i11;
        int i13 = (i10 % i11) << 5;
        while ((iArr[i10] << (31 - i4)) == 0) {
            i4++;
        }
        return new int[]{i13 + i4, i12};
    }

    public final void g(int i4, int i10) {
        int i11 = (i4 / 32) + (i10 * this.f28608c);
        int[] iArr = this.f28609d;
        iArr[i11] = (1 << (i4 & 31)) | iArr[i11];
    }

    public final void h(int i4, int i10, int i11, int i12) {
        if (i10 < 0 || i4 < 0) {
            throw new IllegalArgumentException("Left and top must be nonnegative");
        }
        if (i12 <= 0 || i11 <= 0) {
            throw new IllegalArgumentException("Height and width must be at least 1");
        }
        int i13 = i11 + i4;
        int i14 = i12 + i10;
        if (i14 > this.f28607b || i13 > this.f28606a) {
            throw new IllegalArgumentException("The region must fit inside the matrix");
        }
        while (i10 < i14) {
            int i15 = this.f28608c * i10;
            for (int i16 = i4; i16 < i13; i16++) {
                int i17 = (i16 / 32) + i15;
                int[] iArr = this.f28609d;
                iArr[i17] = iArr[i17] | (1 << (i16 & 31));
            }
            i10++;
        }
    }

    public final int hashCode() {
        int i4 = this.f28606a;
        return Arrays.hashCode(this.f28609d) + (((((((i4 * 31) + i4) * 31) + this.f28607b) * 31) + this.f28608c) * 31);
    }

    public final String toString() {
        int i4 = this.f28606a;
        int i10 = this.f28607b;
        StringBuilder sb2 = new StringBuilder((i4 + 1) * i10);
        for (int i11 = 0; i11 < i10; i11++) {
            for (int i12 = 0; i12 < i4; i12++) {
                sb2.append(c(i12, i11) ? "X " : "  ");
            }
            sb2.append("\n");
        }
        return sb2.toString();
    }

    public b(int i4, int i10, int i11, int[] iArr) {
        this.f28606a = i4;
        this.f28607b = i10;
        this.f28608c = i11;
        this.f28609d = iArr;
    }
}
