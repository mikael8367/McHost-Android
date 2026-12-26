package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6111b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6112c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6113d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6114e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6115f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f6116g;

    public /* synthetic */ a3(dx1 dx1Var) {
        this.f6110a = dx1Var.f7449a;
        this.f6111b = dx1Var.f7450b;
        this.f6112c = dx1Var.f7451c;
        this.f6113d = dx1Var.f7452d;
        this.f6116g = dx1Var.f7453e;
        this.f6114e = dx1Var.f7454f;
        this.f6115f = dx1Var.f7455g;
    }

    public boolean a(int i4, int i10, int i11, boolean z2) {
        od.b bVar = (od.b) this.f6116g;
        if (z2) {
            while (i4 <= i10) {
                if (bVar.c(i4, i11)) {
                    return true;
                }
                i4++;
            }
            return false;
        }
        while (i4 <= i10) {
            if (bVar.c(i11, i4)) {
                return true;
            }
            i4++;
        }
        return false;
    }

    public id.o[] b() throws id.i {
        int i4 = this.f6110a;
        int i10 = this.f6111b;
        int i11 = this.f6112c;
        int i12 = this.f6113d;
        int i13 = this.f6115f;
        int i14 = this.f6114e;
        boolean z2 = false;
        boolean z8 = false;
        boolean z10 = false;
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = true;
        while (z13) {
            boolean z14 = false;
            boolean zA = true;
            while (true) {
                if ((!zA && z8) || i12 >= i10) {
                    break;
                }
                zA = a(i13, i14, i12, false);
                if (zA) {
                    i12++;
                    z8 = true;
                    z14 = true;
                } else if (!z8) {
                    i12++;
                }
            }
            if (i12 < i10) {
                boolean zA2 = true;
                while (true) {
                    if ((!zA2 && z10) || i14 >= i4) {
                        break;
                    }
                    zA2 = a(i11, i12, i14, true);
                    if (zA2) {
                        i14++;
                        z10 = true;
                        z14 = true;
                    } else if (!z10) {
                        i14++;
                    }
                }
                if (i14 < i4) {
                    boolean zA3 = true;
                    while (true) {
                        if ((!zA3 && z11) || i11 < 0) {
                            break;
                        }
                        zA3 = a(i13, i14, i11, false);
                        if (zA3) {
                            i11--;
                            z11 = true;
                            z14 = true;
                        } else if (!z11) {
                            i11--;
                        }
                    }
                    if (i11 >= 0) {
                        z13 = z14;
                        boolean zA4 = true;
                        while (true) {
                            if ((!zA4 && z12) || i13 < 0) {
                                break;
                            }
                            zA4 = a(i11, i12, i13, true);
                            if (zA4) {
                                i13--;
                                z13 = true;
                                z12 = true;
                            } else if (!z12) {
                                i13--;
                            }
                        }
                        if (i13 < 0) {
                        }
                    }
                }
            }
            z2 = true;
            break;
        }
        if (z2) {
            throw id.i.f23856c;
        }
        int i15 = i12 - i11;
        id.o oVarC = null;
        id.o oVarC2 = null;
        for (int i16 = 1; oVarC2 == null && i16 < i15; i16++) {
            oVarC2 = c(i11, i14 - i16, i11 + i16, i14);
        }
        if (oVarC2 == null) {
            throw id.i.f23856c;
        }
        id.o oVarC3 = null;
        for (int i17 = 1; oVarC3 == null && i17 < i15; i17++) {
            oVarC3 = c(i11, i13 + i17, i11 + i17, i13);
        }
        if (oVarC3 == null) {
            throw id.i.f23856c;
        }
        id.o oVarC4 = null;
        for (int i18 = 1; oVarC4 == null && i18 < i15; i18++) {
            oVarC4 = c(i12, i13 + i18, i12 - i18, i13);
        }
        if (oVarC4 == null) {
            throw id.i.f23856c;
        }
        for (int i19 = 1; oVarC == null && i19 < i15; i19++) {
            oVarC = c(i12, i14 - i19, i12 - i19, i14);
        }
        if (oVarC == null) {
            throw id.i.f23856c;
        }
        float f10 = oVarC.f23873a;
        float f11 = oVarC.f23874b;
        float f12 = oVarC2.f23873a;
        float f13 = oVarC2.f23874b;
        float f14 = oVarC4.f23873a;
        float f15 = oVarC4.f23874b;
        float f16 = oVarC3.f23873a;
        float f17 = oVarC3.f23874b;
        return f10 < ((float) i10) / 2.0f ? new id.o[]{new id.o(f16 - 1.0f, f17 + 1.0f), new id.o(f12 + 1.0f, f13 + 1.0f), new id.o(f14 - 1.0f, f15 - 1.0f), new id.o(f10 + 1.0f, f11 - 1.0f)} : new id.o[]{new id.o(f16 + 1.0f, f17 + 1.0f), new id.o(f12 + 1.0f, f13 - 1.0f), new id.o(f14 - 1.0f, f15 + 1.0f), new id.o(f10 - 1.0f, f11 - 1.0f)};
    }

    public id.o c(float f10, float f11, float f12, float f13) {
        int iG = cf.e1.G(cf.e1.q(f10, f11, f12, f13));
        float f14 = iG;
        float f15 = (f12 - f10) / f14;
        float f16 = (f13 - f11) / f14;
        for (int i4 = 0; i4 < iG; i4++) {
            float f17 = i4;
            int iG2 = cf.e1.G((f17 * f15) + f10);
            int iG3 = cf.e1.G((f17 * f16) + f11);
            if (((od.b) this.f6116g).c(iG2, iG3)) {
                return new id.o(iG2, iG3);
            }
        }
        return null;
    }

    public boolean d(int i4) {
        int i10;
        int i11;
        int i12;
        int i13;
        if ((i4 & (-2097152)) != -2097152 || (i10 = (i4 >>> 19) & 3) == 1 || (i11 = (i4 >>> 17) & 3) == 0 || (i12 = (i4 >>> 12) & 15) == 0 || i12 == 15 || (i13 = (i4 >>> 10) & 3) == 3) {
            return false;
        }
        int i14 = i12 - 1;
        this.f6110a = i10;
        this.f6116g = r41.f12312a[3 - i11];
        int i15 = r41.f12313b[i13];
        this.f6112c = i15;
        if (i10 == 2) {
            i15 /= 2;
            this.f6112c = i15;
        } else if (i10 == 0) {
            i15 /= 4;
            this.f6112c = i15;
        }
        int i16 = (i4 >>> 9) & 1;
        int i17 = 1152;
        if (i11 != 1) {
            if (i11 != 2) {
                i17 = 384;
            }
        } else if (i10 != 3) {
            i17 = 576;
        }
        this.f6115f = i17;
        if (i11 == 3) {
            int i18 = i10 == 3 ? r41.f12314c[i14] : r41.f12315d[i14];
            this.f6114e = i18;
            this.f6111b = (((i18 * 12) / i15) + i16) * 4;
        } else {
            if (i10 == 3) {
                int i19 = i11 == 2 ? r41.f12316e[i14] : r41.f12317f[i14];
                this.f6114e = i19;
                this.f6111b = ((i19 * 144) / i15) + i16;
            } else {
                int i20 = r41.C[i14];
                this.f6114e = i20;
                this.f6111b = (((i11 == 1 ? 72 : 144) * i20) / i15) + i16;
            }
        }
        this.f6113d = ((i4 >> 6) & 3) == 3 ? 1 : 2;
        return true;
    }

    public a3(od.b bVar, int i4, int i10, int i11) throws id.i {
        this.f6116g = bVar;
        int i12 = bVar.f28607b;
        this.f6110a = i12;
        int i13 = bVar.f28606a;
        this.f6111b = i13;
        int i14 = i4 / 2;
        int i15 = i10 - i14;
        this.f6112c = i15;
        int i16 = i10 + i14;
        this.f6113d = i16;
        int i17 = i11 - i14;
        this.f6115f = i17;
        int i18 = i11 + i14;
        this.f6114e = i18;
        if (i17 < 0 || i15 < 0 || i18 >= i12 || i16 >= i13) {
            throw id.i.f23856c;
        }
    }

    public a3(od.b bVar) {
        this(bVar, 10, bVar.f28606a / 2, bVar.f28607b / 2);
    }
}
