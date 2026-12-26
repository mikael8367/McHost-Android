package uh;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f33631c = new int[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f33632a = f33631c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f33633b;

    public final int a() {
        int i4 = this.f33633b;
        int i10 = i4 - 1;
        if (i10 < 0 || i10 >= i4) {
            throw new IndexOutOfBoundsException();
        }
        int[] iArr = this.f33632a;
        int i11 = iArr[i10];
        System.arraycopy(iArr, i4, iArr, i10, (i4 - i10) - 1);
        int[] iArr2 = this.f33632a;
        int i12 = this.f33633b - 1;
        iArr2[i12] = 0;
        this.f33633b = i12;
        return i11;
    }

    public final void b(int i4) {
        int[] iArr = this.f33632a;
        int length = iArr.length;
        int i10 = this.f33633b;
        if (length == i10) {
            int i11 = i10 + 1;
            if (i11 < 0 || i11 > 2147483639) {
                throw new OutOfMemoryError();
            }
            int length2 = iArr.length == 0 ? 4 : iArr.length;
            while (length2 < i11) {
                length2 *= 2;
                if (length2 < 0 || length2 > 2147483639) {
                    length2 = 2147483639;
                }
            }
            this.f33632a = Arrays.copyOf(this.f33632a, length2);
        }
        int[] iArr2 = this.f33632a;
        int i12 = this.f33633b;
        iArr2[i12] = i4;
        this.f33633b = i12 + 1;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f33633b != bVar.f33633b) {
            return false;
        }
        for (int i4 = 0; i4 < this.f33633b; i4++) {
            if (this.f33632a[i4] != bVar.f33632a[i4]) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        int i4 = 1;
        for (int i10 = 0; i10 < this.f33633b; i10++) {
            i4 = (i4 * 31) + this.f33632a[i10];
        }
        return i4;
    }

    public final String toString() {
        int i4 = this.f33633b;
        return Arrays.toString(i4 == 0 ? f33631c : Arrays.copyOf(this.f33632a, i4));
    }
}
