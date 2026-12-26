package rh;

import java.nio.charset.StandardCharsets;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f31633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f31634b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f31635c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f31636d;

    public b(int i4, Object obj, int i10) {
        this.f31635c = i10;
        this.f31633a = i4;
        this.f31636d = obj;
    }

    @Override // rh.g
    public final int a(int i4) {
        char c10;
        byte b10;
        switch (this.f31635c) {
            case 0:
                char[] cArr = (char[]) this.f31636d;
                int iSignum = Integer.signum(i4);
                if (iSignum == -1) {
                    int i10 = this.f31634b + i4;
                    if (i10 < 0) {
                        return -1;
                    }
                    c10 = cArr[i10];
                } else {
                    if (iSignum == 0) {
                        return 0;
                    }
                    if (iSignum != 1) {
                        throw new UnsupportedOperationException("Not reached");
                    }
                    int i11 = (this.f31634b + i4) - 1;
                    if (i11 >= this.f31633a) {
                        return -1;
                    }
                    c10 = cArr[i11];
                }
                return c10 & 65535;
            case 1:
                int[] iArr = (int[]) this.f31636d;
                int iSignum2 = Integer.signum(i4);
                if (iSignum2 == -1) {
                    int i12 = this.f31634b + i4;
                    if (i12 < 0) {
                        return -1;
                    }
                    return iArr[i12];
                }
                if (iSignum2 == 0) {
                    return 0;
                }
                if (iSignum2 != 1) {
                    throw new UnsupportedOperationException("Not reached");
                }
                int i13 = (this.f31634b + i4) - 1;
                if (i13 >= this.f31633a) {
                    return -1;
                }
                return iArr[i13];
            default:
                byte[] bArr = (byte[]) this.f31636d;
                int iSignum3 = Integer.signum(i4);
                if (iSignum3 == -1) {
                    int i14 = this.f31634b + i4;
                    if (i14 < 0) {
                        return -1;
                    }
                    b10 = bArr[i14];
                } else {
                    if (iSignum3 == 0) {
                        return 0;
                    }
                    if (iSignum3 != 1) {
                        throw new UnsupportedOperationException("Not reached");
                    }
                    int i15 = (this.f31634b + i4) - 1;
                    if (i15 >= this.f31633a) {
                        return -1;
                    }
                    b10 = bArr[i15];
                }
                return b10 & 255;
        }
    }

    public final String b(uh.c cVar) {
        switch (this.f31635c) {
            case 0:
                int i4 = cVar.f33635a;
                int i10 = this.f31633a;
                int iMin = Math.min(i4, i10);
                return new String((char[]) this.f31636d, iMin, Math.min((cVar.f33636b - cVar.f33635a) + 1, i10 - iMin));
            case 1:
                int i11 = cVar.f33635a;
                int i12 = this.f31633a;
                int iMin2 = Math.min(i11, i12);
                return new String((int[]) this.f31636d, iMin2, Math.min((cVar.f33636b - cVar.f33635a) + 1, i12 - iMin2));
            default:
                int i13 = cVar.f33635a;
                int i14 = this.f31633a;
                int iMin3 = Math.min(i13, i14);
                return new String((byte[]) this.f31636d, iMin3, Math.min((cVar.f33636b - cVar.f33635a) + 1, i14 - iMin3), StandardCharsets.ISO_8859_1);
        }
    }

    public final String toString() {
        return b(uh.c.a(0, this.f31633a - 1));
    }
}
