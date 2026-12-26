package ti;

import oi.c;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f33034a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f33035b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f33036c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f33037d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f33038e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f33039f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f33040g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f33041h = 0;

    public a(int i4, oi.a aVar) {
        this.f33035b = i4;
        aVar.getClass();
        this.f33034a = new byte[i4];
    }

    public final void a(int i4, int i10) throws c {
        int i11;
        if (i4 < 0 || i4 >= this.f33038e) {
            throw new c();
        }
        int iMin = Math.min(this.f33039f - this.f33037d, i10);
        this.f33040g = i10 - iMin;
        this.f33041h = i4;
        int i12 = (this.f33037d - i4) - 1;
        byte[] bArr = this.f33034a;
        if (i12 < 0) {
            int i13 = this.f33035b;
            int i14 = i12 + i13;
            int iMin2 = Math.min(i13 - i14, iMin);
            System.arraycopy(bArr, i14, bArr, this.f33037d, iMin2);
            this.f33037d += iMin2;
            iMin -= iMin2;
            if (iMin == 0) {
                return;
            } else {
                i12 = 0;
            }
        }
        do {
            int iMin3 = Math.min(iMin, this.f33037d - i12);
            System.arraycopy(bArr, i12, bArr, this.f33037d, iMin3);
            i11 = this.f33037d + iMin3;
            this.f33037d = i11;
            iMin -= iMin3;
        } while (iMin > 0);
        if (this.f33038e < i11) {
            this.f33038e = i11;
        }
    }
}
