package od;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f28604a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f28605b;

    public a() {
        this.f28605b = 0;
        this.f28604a = new int[1];
    }

    public final void b(boolean z2) {
        d(this.f28605b + 1);
        if (z2) {
            int[] iArr = this.f28604a;
            int i4 = this.f28605b;
            int i10 = i4 / 32;
            iArr[i10] = (1 << (i4 & 31)) | iArr[i10];
        }
        this.f28605b++;
    }

    public final void c(int i4, int i10) {
        if (i10 < 0 || i10 > 32) {
            throw new IllegalArgumentException("Num bits must be between 0 and 32");
        }
        d(this.f28605b + i10);
        while (i10 > 0) {
            boolean z2 = true;
            if (((i4 >> (i10 - 1)) & 1) != 1) {
                z2 = false;
            }
            b(z2);
            i10--;
        }
    }

    public final Object clone() {
        int[] iArr = (int[]) this.f28604a.clone();
        int i4 = this.f28605b;
        a aVar = new a();
        aVar.f28604a = iArr;
        aVar.f28605b = i4;
        return aVar;
    }

    public final void d(int i4) {
        int[] iArr = this.f28604a;
        if (i4 > (iArr.length << 5)) {
            int[] iArr2 = new int[(i4 + 31) / 32];
            System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            this.f28604a = iArr2;
        }
    }

    public final boolean e(int i4) {
        return ((1 << (i4 & 31)) & this.f28604a[i4 / 32]) != 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f28605b == aVar.f28605b && Arrays.equals(this.f28604a, aVar.f28604a);
    }

    public final int f(int i4) {
        int i10 = this.f28605b;
        if (i4 >= i10) {
            return i10;
        }
        int i11 = i4 / 32;
        int i12 = (-(1 << (i4 & 31))) & this.f28604a[i11];
        while (i12 == 0) {
            i11++;
            int[] iArr = this.f28604a;
            if (i11 == iArr.length) {
                return this.f28605b;
            }
            i12 = iArr[i11];
        }
        return Math.min(Integer.numberOfTrailingZeros(i12) + (i11 << 5), this.f28605b);
    }

    public final int g(int i4) {
        int i10 = this.f28605b;
        if (i4 >= i10) {
            return i10;
        }
        int i11 = i4 / 32;
        int i12 = (-(1 << (i4 & 31))) & (~this.f28604a[i11]);
        while (i12 == 0) {
            i11++;
            int[] iArr = this.f28604a;
            if (i11 == iArr.length) {
                return this.f28605b;
            }
            i12 = ~iArr[i11];
        }
        return Math.min(Integer.numberOfTrailingZeros(i12) + (i11 << 5), this.f28605b);
    }

    public final int h() {
        return (this.f28605b + 7) / 8;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f28604a) + (this.f28605b * 31);
    }

    public final boolean i(int i4, int i10) {
        if (i10 < i4 || i4 < 0 || i10 > this.f28605b) {
            throw new IllegalArgumentException();
        }
        if (i10 != i4) {
            int i11 = i10 - 1;
            int i12 = i4 / 32;
            int i13 = i11 / 32;
            int i14 = i12;
            while (i14 <= i13) {
                if ((((2 << (i14 >= i13 ? 31 & i11 : 31)) - (1 << (i14 > i12 ? 0 : i4 & 31))) & this.f28604a[i14]) != 0) {
                    return false;
                }
                i14++;
            }
        }
        return true;
    }

    public final void j() {
        int[] iArr = new int[this.f28604a.length];
        int i4 = (this.f28605b - 1) / 32;
        int i10 = i4 + 1;
        for (int i11 = 0; i11 < i10; i11++) {
            long j = this.f28604a[i11];
            long j10 = ((j & 1431655765) << 1) | ((j >> 1) & 1431655765);
            long j11 = ((j10 & 858993459) << 2) | ((j10 >> 2) & 858993459);
            long j12 = ((j11 & 252645135) << 4) | ((j11 >> 4) & 252645135);
            long j13 = ((j12 & 16711935) << 8) | ((j12 >> 8) & 16711935);
            iArr[i4 - i11] = (int) (((j13 & 65535) << 16) | ((j13 >> 16) & 65535));
        }
        int i12 = this.f28605b;
        int i13 = i10 << 5;
        if (i12 != i13) {
            int i14 = i13 - i12;
            int i15 = iArr[0] >>> i14;
            for (int i16 = 1; i16 < i10; i16++) {
                int i17 = iArr[i16];
                iArr[i16 - 1] = i15 | (i17 << (32 - i14));
                i15 = i17 >>> i14;
            }
            iArr[i4] = i15;
        }
        this.f28604a = iArr;
    }

    public final void l(int i4) {
        int[] iArr = this.f28604a;
        int i10 = i4 / 32;
        iArr[i10] = (1 << (i4 & 31)) | iArr[i10];
    }

    public final String toString() {
        int i4 = this.f28605b;
        StringBuilder sb2 = new StringBuilder((i4 / 8) + i4 + 1);
        for (int i10 = 0; i10 < this.f28605b; i10++) {
            if ((i10 & 7) == 0) {
                sb2.append(' ');
            }
            sb2.append(e(i10) ? 'X' : '.');
        }
        return sb2.toString();
    }

    public a(int i4) {
        this.f28605b = i4;
        this.f28604a = new int[(i4 + 31) / 32];
    }
}
