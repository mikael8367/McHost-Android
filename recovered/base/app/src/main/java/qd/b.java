package qd;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f30481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f30482b;

    public b(a aVar, int[] iArr) {
        if (iArr.length == 0) {
            throw new IllegalArgumentException();
        }
        this.f30481a = aVar;
        int length = iArr.length;
        int i4 = 1;
        if (length <= 1 || iArr[0] != 0) {
            this.f30482b = iArr;
            return;
        }
        while (i4 < length && iArr[i4] == 0) {
            i4++;
        }
        if (i4 == length) {
            this.f30482b = new int[]{0};
            return;
        }
        int i10 = length - i4;
        int[] iArr2 = new int[i10];
        this.f30482b = iArr2;
        System.arraycopy(iArr, i4, iArr2, 0, i10);
    }

    public final b a(b bVar) {
        a aVar = bVar.f30481a;
        a aVar2 = this.f30481a;
        if (!aVar2.equals(aVar)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        }
        if (e()) {
            return bVar;
        }
        if (bVar.e()) {
            return this;
        }
        int[] iArr = bVar.f30482b;
        int[] iArr2 = this.f30482b;
        if (iArr2.length > iArr.length) {
            iArr2 = iArr;
            iArr = iArr2;
        }
        int[] iArr3 = new int[iArr.length];
        int length = iArr.length - iArr2.length;
        System.arraycopy(iArr, 0, iArr3, 0, length);
        for (int i4 = length; i4 < iArr.length; i4++) {
            iArr3[i4] = iArr2[i4 - length] ^ iArr[i4];
        }
        return new b(aVar2, iArr3);
    }

    public final int b(int i4) {
        if (i4 == 0) {
            return c(0);
        }
        int[] iArr = this.f30482b;
        if (i4 != 1) {
            int iC = iArr[0];
            int length = iArr.length;
            for (int i10 = 1; i10 < length; i10++) {
                iC = this.f30481a.c(i4, iC) ^ iArr[i10];
            }
            return iC;
        }
        int i11 = 0;
        for (int i12 : iArr) {
            a aVar = a.f30467h;
            i11 ^= i12;
        }
        return i11;
    }

    public final int c(int i4) {
        int[] iArr = this.f30482b;
        return iArr[(iArr.length - 1) - i4];
    }

    public final int d() {
        return this.f30482b.length - 1;
    }

    public final boolean e() {
        return this.f30482b[0] == 0;
    }

    public final b f(int i4) {
        a aVar = this.f30481a;
        if (i4 == 0) {
            return aVar.f30476c;
        }
        if (i4 == 1) {
            return this;
        }
        int[] iArr = this.f30482b;
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i10 = 0; i10 < length; i10++) {
            iArr2[i10] = aVar.c(iArr[i10], i4);
        }
        return new b(aVar, iArr2);
    }

    public final b g(b bVar) {
        a aVar = bVar.f30481a;
        a aVar2 = this.f30481a;
        if (!aVar2.equals(aVar)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        }
        if (e() || bVar.e()) {
            return aVar2.f30476c;
        }
        int[] iArr = this.f30482b;
        int length = iArr.length;
        int[] iArr2 = bVar.f30482b;
        int length2 = iArr2.length;
        int[] iArr3 = new int[(length + length2) - 1];
        for (int i4 = 0; i4 < length; i4++) {
            int i10 = iArr[i4];
            for (int i11 = 0; i11 < length2; i11++) {
                int i12 = i4 + i11;
                iArr3[i12] = iArr3[i12] ^ aVar2.c(i10, iArr2[i11]);
            }
        }
        return new b(aVar2, iArr3);
    }

    public final b h(int i4, int i10) {
        if (i4 < 0) {
            throw new IllegalArgumentException();
        }
        a aVar = this.f30481a;
        if (i10 == 0) {
            return aVar.f30476c;
        }
        int[] iArr = this.f30482b;
        int length = iArr.length;
        int[] iArr2 = new int[i4 + length];
        for (int i11 = 0; i11 < length; i11++) {
            iArr2[i11] = aVar.c(iArr[i11], i10);
        }
        return new b(aVar, iArr2);
    }

    public final String toString() {
        if (e()) {
            return "0";
        }
        StringBuilder sb2 = new StringBuilder(d() * 8);
        for (int iD = d(); iD >= 0; iD--) {
            int iC = c(iD);
            if (iC != 0) {
                if (iC < 0) {
                    if (iD == d()) {
                        sb2.append("-");
                    } else {
                        sb2.append(" - ");
                    }
                    iC = -iC;
                } else if (sb2.length() > 0) {
                    sb2.append(" + ");
                }
                if (iD == 0 || iC != 1) {
                    a aVar = this.f30481a;
                    if (iC == 0) {
                        aVar.getClass();
                        throw new IllegalArgumentException();
                    }
                    int i4 = aVar.f30475b[iC];
                    if (i4 == 0) {
                        sb2.append('1');
                    } else if (i4 == 1) {
                        sb2.append('a');
                    } else {
                        sb2.append("a^");
                        sb2.append(i4);
                    }
                }
                if (iD != 0) {
                    if (iD == 1) {
                        sb2.append('x');
                    } else {
                        sb2.append("x^");
                        sb2.append(iD);
                    }
                }
            }
        }
        return sb2.toString();
    }
}
