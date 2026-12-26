package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ba implements ha {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final aa f6514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final bn0 f6515b = new bn0(32);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6516c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6517d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f6518e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f6519f;

    public ba(aa aaVar) {
        this.f6514a = aaVar;
    }

    @Override // com.google.android.gms.internal.ads.ha
    public final void a(int i4, bn0 bn0Var) {
        int iK;
        int i10 = i4 & 1;
        if (i10 != 0) {
            iK = bn0Var.f6618b + bn0Var.K();
        } else {
            iK = -1;
        }
        if (this.f6519f) {
            if (i10 == 0) {
                return;
            }
            this.f6519f = false;
            bn0Var.E(iK);
            this.f6517d = 0;
        }
        while (bn0Var.B() > 0) {
            int i11 = this.f6517d;
            bn0 bn0Var2 = this.f6515b;
            if (i11 < 3) {
                if (i11 == 0) {
                    int iK2 = bn0Var.K();
                    bn0Var.E(bn0Var.f6618b - 1);
                    if (iK2 == 255) {
                        this.f6519f = true;
                        return;
                    }
                }
                int iMin = Math.min(bn0Var.B(), 3 - this.f6517d);
                bn0Var.H(bn0Var2.f6617a, this.f6517d, iMin);
                int i12 = this.f6517d + iMin;
                this.f6517d = i12;
                if (i12 == 3) {
                    bn0Var2.E(0);
                    bn0Var2.C(3);
                    bn0Var2.G(1);
                    int iK3 = bn0Var2.K();
                    boolean z2 = (iK3 & 128) != 0;
                    int iK4 = bn0Var2.K();
                    this.f6518e = z2;
                    int i13 = (((iK3 & 15) << 8) | iK4) + 3;
                    this.f6516c = i13;
                    byte[] bArr = bn0Var2.f6617a;
                    if (bArr.length < i13) {
                        int length = bArr.length;
                        bn0Var2.A(Math.min(4098, Math.max(i13, length + length)));
                    }
                }
            } else {
                int iMin2 = Math.min(bn0Var.B(), this.f6516c - this.f6517d);
                bn0Var.H(bn0Var2.f6617a, this.f6517d, iMin2);
                int i14 = this.f6517d + iMin2;
                this.f6517d = i14;
                int i15 = this.f6516c;
                if (i14 != i15) {
                    continue;
                } else {
                    if (!this.f6518e) {
                        bn0Var2.C(i15);
                    } else {
                        if (zr0.h(0, bn0Var2.f6617a, i15, -1) != 0) {
                            this.f6519f = true;
                            return;
                        }
                        bn0Var2.C(this.f6516c - 4);
                    }
                    bn0Var2.E(0);
                    this.f6514a.d(bn0Var2);
                    this.f6517d = 0;
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.ha
    public final void b(xq0 xq0Var, r2 r2Var, ga gaVar) {
        this.f6514a.b(xq0Var, r2Var, gaVar);
        this.f6519f = true;
    }

    @Override // com.google.android.gms.internal.ads.ha
    public final void zzb() {
        this.f6519f = true;
    }
}
