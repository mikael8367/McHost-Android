package bi;

import cf.nj;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class d extends nj {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f2899f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f2900g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b f2901h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b f2902i;
    public int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public byte[] f2903k = ci.d.f5512a;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2904l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ g f2905m;

    public d(g gVar, int i4, int[] iArr, int[] iArr2) {
        this.f2905m = gVar;
        this.f2900g = i4;
        this.f2901h = g.k(iArr);
        this.f2902i = g.k(iArr2);
    }

    @Override // cf.nj
    public final int c() {
        return this.f2904l - this.j;
    }

    @Override // cf.nj
    public final boolean n() {
        return !this.f2899f;
    }

    @Override // cf.nj
    public final int u(byte[] bArr, int i4, int i10) {
        int iMin;
        int iMin2;
        int i11;
        int i12 = 0;
        if (i10 == 0) {
            return 0;
        }
        if (this.f2899f) {
            return -1;
        }
        int i13 = this.f2904l - this.j;
        if (i13 > 0) {
            iMin = Math.min(i10, i13);
            System.arraycopy(this.f2903k, this.j, bArr, i4, iMin);
            this.j += iMin;
        } else {
            iMin = 0;
        }
        while (iMin < i10) {
            g gVar = this.f2905m;
            ci.a aVar = gVar.f2912c;
            c cVar = gVar.f2914e;
            byte[] bArr2 = (byte[]) cVar.f2898c;
            int iQ = g.Q(aVar, this.f2901h);
            int i14 = 65535;
            if (iQ >= 256) {
                if (iQ <= 256) {
                    this.f2899f = true;
                    break;
                }
                short s3 = g.f2909f[iQ - 257];
                int iA = ci.d.a(s3 >>> 5, g.X(gVar.f2912c, s3 & 31));
                int i15 = g.C[g.Q(gVar.f2912c, this.f2902i)];
                int iA2 = ci.d.a(i15 >>> 4, g.X(gVar.f2912c, i15 & 15));
                if (this.f2903k.length < iA) {
                    this.f2903k = new byte[iA];
                }
                this.f2904l = iA;
                this.j = i12;
                byte[] bArr3 = this.f2903k;
                if (iA2 > bArr2.length) {
                    throw new IllegalStateException(l.c.e(iA2, "Illegal distance parameter: "));
                }
                int i16 = cVar.f2896a;
                int i17 = (i16 - iA2) & 65535;
                if (!cVar.f2897b && i17 >= i16) {
                    throw new IllegalStateException(l.c.e(iA2, "Attempt to read beyond memory: dist="));
                }
                int i18 = i12;
                while (i18 < iA) {
                    byte b10 = bArr2[i17];
                    int i19 = cVar.f2896a;
                    bArr2[i19] = b10;
                    int i20 = (i19 + 1) & i14;
                    int i21 = i14;
                    if (!cVar.f2897b && i20 < i19) {
                        cVar.f2897b = true;
                    }
                    cVar.f2896a = i20;
                    bArr3[i18] = b10;
                    i18++;
                    int i22 = (i17 + 1) & i21;
                    if (!cVar.f2897b && i22 < i17) {
                        cVar.f2897b = true;
                    }
                    i17 = i22;
                    i14 = i21;
                }
                int i23 = i4 + iMin;
                int i24 = i10 - iMin;
                int i25 = this.f2904l - this.j;
                if (i25 > 0) {
                    iMin2 = Math.min(i24, i25);
                    System.arraycopy(this.f2903k, this.j, bArr, i23, iMin2);
                    this.j += iMin2;
                } else {
                    iMin2 = 0;
                }
                i11 = iMin2 + iMin;
            } else {
                i11 = iMin + 1;
                int i26 = iMin + i4;
                byte b11 = (byte) iQ;
                int i27 = cVar.f2896a;
                bArr2[i27] = b11;
                int i28 = (i27 + 1) & 65535;
                if (!cVar.f2897b && i28 < i27) {
                    cVar.f2897b = true;
                }
                cVar.f2896a = i28;
                bArr[i26] = b11;
            }
            iMin = i11;
            i12 = 0;
        }
        return iMin;
    }

    @Override // cf.nj
    public final int x() {
        if (this.f2899f) {
            return 1;
        }
        return this.f2900g;
    }
}
