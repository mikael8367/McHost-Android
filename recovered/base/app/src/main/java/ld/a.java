package ld;

import cf.e1;
import com.google.android.gms.internal.ads.a3;
import com.google.android.gms.internal.ads.f7;
import com.google.android.gms.internal.ads.q3;
import ea.z;
import id.i;
import id.o;
import od.b;
import od.f;
import qd.c;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int[] f26622g = {3808, 476, 2107, 1799};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f26623a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f26624b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f26625c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f26626d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f26627e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f26628f;

    public a(b bVar) {
        this.f26623a = bVar;
    }

    public static o[] b(o[] oVarArr, int i4, int i10) {
        float f10 = i10 / (i4 * 2.0f);
        o oVar = oVarArr[0];
        float f11 = oVar.f23873a;
        o oVar2 = oVarArr[2];
        float f12 = oVar2.f23873a;
        float f13 = f11 - f12;
        float f14 = oVar.f23874b;
        float f15 = oVar2.f23874b;
        float f16 = f14 - f15;
        float f17 = (f11 + f12) / 2.0f;
        float f18 = (f14 + f15) / 2.0f;
        float f19 = f13 * f10;
        float f20 = f16 * f10;
        o oVar3 = new o(f17 + f19, f18 + f20);
        o oVar4 = new o(f17 - f19, f18 - f20);
        o oVar5 = oVarArr[1];
        float f21 = oVar5.f23873a;
        o oVar6 = oVarArr[3];
        float f22 = oVar6.f23873a;
        float f23 = f21 - f22;
        float f24 = oVar5.f23874b;
        float f25 = oVar6.f23874b;
        float f26 = f24 - f25;
        float f27 = (f21 + f22) / 2.0f;
        float f28 = (f24 + f25) / 2.0f;
        float f29 = f23 * f10;
        float f30 = f10 * f26;
        return new o[]{oVar3, new o(f27 + f29, f28 + f30), oVar4, new o(f27 - f29, f28 - f30)};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final f7 a(boolean z2) throws i {
        o oVarA;
        o oVar;
        o oVar2;
        o oVar3;
        o oVarA2;
        o oVarA3;
        o oVar4;
        o oVar5;
        q3 q3Var;
        boolean z8;
        q3 q3Var2;
        q3 q3Var3;
        q3 q3Var4;
        int i4;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        long j;
        int i17;
        b bVar = this.f26623a;
        int i18 = -1;
        int i19 = 1;
        int i20 = 0;
        try {
            o[] oVarArrB = new a3(bVar).b();
            oVar2 = oVarArrB[0];
            oVar3 = oVarArrB[1];
            oVar = oVarArrB[2];
            oVarA = oVarArrB[3];
        } catch (i unused) {
            int i21 = bVar.f28606a / 2;
            int i22 = bVar.f28607b / 2;
            int i23 = i21 + 7;
            int i24 = i22 - 7;
            o oVarA4 = e(new q3(i23, i24, 8), false, 1, -1).a();
            int i25 = i22 + 7;
            o oVarA5 = e(new q3(i23, i25, 8), false, 1, 1).a();
            int i26 = i21 - 7;
            o oVarA6 = e(new q3(i26, i25, 8), false, -1, 1).a();
            oVarA = e(new q3(i26, i24, 8), false, -1, -1).a();
            oVar = oVarA6;
            oVar2 = oVarA4;
            oVar3 = oVarA5;
        }
        int iG = e1.G((((oVar2.f23873a + oVarA.f23873a) + oVar3.f23873a) + oVar.f23873a) / 4.0f);
        int iG2 = e1.G((((oVar2.f23874b + oVarA.f23874b) + oVar3.f23874b) + oVar.f23874b) / 4.0f);
        char c10 = 15;
        try {
            o[] oVarArrB2 = new a3(bVar, 15, iG, iG2).b();
            oVar5 = oVarArrB2[0];
            oVar4 = oVarArrB2[1];
            oVarA2 = oVarArrB2[2];
            oVarA3 = oVarArrB2[3];
            while (true) {
                i4 = q3Var4.f11888c;
                i10 = q3Var4.f11887b;
                i11 = q3Var.f11888c;
                i12 = i20;
                i13 = q3Var.f11887b;
                char c11 = c10;
                if (this.f26627e >= 9) {
                    i14 = i19;
                    break;
                }
                q3 q3VarE = e(q3Var, z8, i19, i18);
                int i27 = q3VarE.f11888c;
                int i28 = q3VarE.f11887b;
                q3 q3VarE2 = e(q3Var2, z8, i19, i19);
                q3 q3VarE3 = e(q3Var3, z8, i18, i19);
                q3 q3VarE4 = e(q3Var4, z8, i18, i18);
                int i29 = q3VarE4.f11888c;
                i14 = i19;
                int i30 = q3VarE4.f11887b;
                boolean z10 = z8;
                if (this.f26627e > 2) {
                    double dR = (e1.r(i30, i29, i28, i27) * this.f26627e) / (e1.r(i10, i4, i13, i11) * (this.f26627e + 2));
                    if (dR < 0.75d || dR > 1.25d) {
                        break;
                    }
                    q3 q3Var5 = new q3(i28 - 3, i27 + 3, 8);
                    q3 q3Var6 = new q3(q3VarE2.f11887b - 3, q3VarE2.f11888c - 3, 8);
                    q3 q3Var7 = new q3(q3VarE3.f11887b + 3, q3VarE3.f11888c - 3, 8);
                    q3 q3Var8 = new q3(i30 + 3, i29 + 3, 8);
                    int iC = c(q3Var8, q3Var5);
                    if (iC == 0 || c(q3Var5, q3Var6) != iC || c(q3Var6, q3Var7) != iC || c(q3Var7, q3Var8) != iC) {
                        break;
                    }
                }
                z8 = !z10;
                this.f26627e++;
                q3Var3 = q3VarE3;
                i20 = i12;
                c10 = c11;
                q3Var = q3VarE;
                i19 = i14;
                q3Var4 = q3VarE4;
                q3Var2 = q3VarE2;
                i18 = -1;
            }
        } catch (i unused2) {
            int i31 = iG + 7;
            int i32 = iG2 - 7;
            o oVarA7 = e(new q3(i31, i32, 8), false, 1, -1).a();
            int i33 = iG2 + 7;
            o oVarA8 = e(new q3(i31, i33, 8), false, 1, 1).a();
            int i34 = iG - 7;
            oVarA2 = e(new q3(i34, i33, 8), false, -1, 1).a();
            oVarA3 = e(new q3(i34, i32, 8), false, -1, -1).a();
            oVar4 = oVarA8;
            oVar5 = oVarA7;
        }
        q3Var = new q3(e1.G((((oVar5.f23873a + oVarA3.f23873a) + oVar4.f23873a) + oVarA2.f23873a) / 4.0f), e1.G((((oVar5.f23874b + oVarA3.f23874b) + oVar4.f23874b) + oVarA2.f23874b) / 4.0f), 8);
        this.f26627e = 1;
        z8 = true;
        q3Var2 = q3Var;
        q3Var3 = q3Var2;
        q3Var4 = q3Var3;
        int i35 = this.f26627e;
        if (i35 != 5 && i35 != 7) {
            throw i.f23856c;
        }
        this.f26624b = i35 == 5 ? i14 : i12;
        int i36 = i35 * 2;
        o[] oVarArrB3 = b(new o[]{new o(i13 + 0.5f, i11 - 0.5f), new o(q3Var2.f11887b + 0.5f, q3Var2.f11888c + 0.5f), new o(q3Var3.f11887b - 0.5f, q3Var3.f11888c + 0.5f), new o(i10 - 0.5f, i4 - 0.5f)}, i36 - 3, i36);
        if (z2) {
            o oVar6 = oVarArrB3[i12];
            oVarArrB3[i12] = oVarArrB3[2];
            oVarArrB3[2] = oVar6;
        }
        if (!g(oVarArrB3[i12]) || !g(oVarArrB3[i14]) || !g(oVarArrB3[2]) || !g(oVarArrB3[r2])) {
            throw i.f23856c;
        }
        int i37 = this.f26627e * 2;
        int[] iArr = {h(oVarArrB3[i12], oVarArrB3[i14], i37), h(oVarArrB3[i14], oVarArrB3[2], i37), h(oVarArrB3[2], oVarArrB3[r2], i37), h(oVarArrB3[3], oVarArrB3[i12], i37)};
        int i38 = i12;
        int i39 = i38;
        while (i38 < 4) {
            int i40 = iArr[i38];
            i39 = (i39 << 3) + ((i40 >> (i37 - 2)) << 1) + (i40 & 1);
            i38++;
        }
        int i41 = ((i39 & 1) << 11) + (i39 >> 1);
        for (int i42 = i12; i42 < 4; i42++) {
            if (Integer.bitCount(f26622g[i42] ^ i41) <= 2) {
                this.f26628f = i42;
                long j10 = 0;
                int i43 = i12;
                while (true) {
                    i15 = 10;
                    if (i43 >= 4) {
                        break;
                    }
                    int i44 = iArr[(this.f26628f + i43) % 4];
                    if (this.f26624b) {
                        j = j10 << 7;
                        i17 = (i44 >> 1) & 127;
                    } else {
                        j = j10 << 10;
                        i17 = ((i44 >> 2) & 992) + ((i44 >> 1) & 31);
                    }
                    j10 = j + ((long) i17);
                    i43++;
                }
                if (this.f26624b) {
                    i15 = 7;
                    i16 = 2;
                } else {
                    i16 = 4;
                }
                int i45 = i15 - i16;
                int[] iArr2 = new int[i15];
                for (int i46 = i15 - 1; i46 >= 0; i46--) {
                    iArr2[i46] = ((int) j10) & 15;
                    j10 >>= 4;
                }
                try {
                    new n6.a(qd.a.f30469k, 5).o(iArr2, i45);
                    int i47 = i12;
                    for (int i48 = i47; i48 < i16; i48++) {
                        i47 = (i47 << 4) + iArr2[i48];
                    }
                    if (this.f26624b) {
                        this.f26625c = (i47 >> 6) + 1;
                        this.f26626d = (i47 & 63) + 1;
                    } else {
                        this.f26625c = (i47 >> 11) + 1;
                        this.f26626d = (i47 & 2047) + 1;
                    }
                    int i49 = this.f26628f;
                    o oVar7 = oVarArrB3[i49 % 4];
                    o oVar8 = oVarArrB3[(i49 + 1) % 4];
                    o oVar9 = oVarArrB3[(i49 + 2) % 4];
                    o oVar10 = oVarArrB3[(i49 + 3) % 4];
                    int iD = d();
                    float f10 = iD / 2.0f;
                    float f11 = this.f26627e;
                    float f12 = f10 - f11;
                    float f13 = f10 + f11;
                    b bVarP = z.p(bVar, iD, iD, f.a(f12, f12, f13, f12, f13, f13, f12, f13, oVar7.f23873a, oVar7.f23874b, oVar8.f23873a, oVar8.f23874b, oVar9.f23873a, oVar9.f23874b, oVar10.f23873a, oVar10.f23874b));
                    o[] oVarArrB4 = b(oVarArrB3, this.f26627e * 2, d());
                    boolean z11 = this.f26624b;
                    int i50 = this.f26626d;
                    int i51 = this.f26625c;
                    f7 f7Var = new f7();
                    f7Var.f7904d = bVarP;
                    f7Var.f7905e = oVarArrB4;
                    f7Var.f7901a = z11;
                    f7Var.f7902b = i50;
                    f7Var.f7903c = i51;
                    return f7Var;
                } catch (c unused3) {
                    throw i.f23856c;
                }
            }
        }
        throw i.f23856c;
    }

    public final int c(q3 q3Var, q3 q3Var2) {
        int i4 = q3Var.f11887b;
        int i10 = q3Var.f11888c;
        int i11 = q3Var2.f11887b;
        int i12 = q3Var2.f11888c;
        float fR = e1.r(i4, i10, i11, i12);
        float f10 = (i11 - i4) / fR;
        float f11 = (i12 - i10) / fR;
        float f12 = i4;
        float f13 = i10;
        b bVar = this.f26623a;
        boolean zC = bVar.c(i4, i10);
        int iCeil = (int) Math.ceil(fR);
        int i13 = 0;
        for (int i14 = 0; i14 < iCeil; i14++) {
            f12 += f10;
            f13 += f11;
            if (bVar.c(e1.G(f12), e1.G(f13)) != zC) {
                i13++;
            }
        }
        float f14 = i13 / fR;
        if (f14 <= 0.1f || f14 >= 0.9f) {
            return (f14 <= 0.1f) == zC ? 1 : -1;
        }
        return 0;
    }

    public final int d() {
        if (this.f26624b) {
            return (this.f26625c * 4) + 11;
        }
        int i4 = this.f26625c;
        if (i4 <= 4) {
            return (i4 * 4) + 15;
        }
        return ((((i4 - 4) / 8) + 1) * 2) + (i4 * 4) + 15;
    }

    public final q3 e(q3 q3Var, boolean z2, int i4, int i10) {
        b bVar;
        int i11 = q3Var.f11887b + i4;
        int i12 = q3Var.f11888c;
        while (true) {
            i12 += i10;
            boolean zF = f(i11, i12);
            bVar = this.f26623a;
            if (!zF || bVar.c(i11, i12) != z2) {
                break;
            }
            i11 += i4;
        }
        int i13 = i11 - i4;
        int i14 = i12 - i10;
        while (f(i13, i14) && bVar.c(i13, i14) == z2) {
            i13 += i4;
        }
        int i15 = i13 - i4;
        while (f(i15, i14) && bVar.c(i15, i14) == z2) {
            i14 += i10;
        }
        return new q3(i15, i14 - i10, 8);
    }

    public final boolean f(int i4, int i10) {
        if (i4 < 0) {
            return false;
        }
        b bVar = this.f26623a;
        return i4 < bVar.f28606a && i10 > 0 && i10 < bVar.f28607b;
    }

    public final boolean g(o oVar) {
        return f(e1.G(oVar.f23873a), e1.G(oVar.f23874b));
    }

    public final int h(o oVar, o oVar2, int i4) {
        float f10 = oVar.f23873a;
        float f11 = oVar.f23874b;
        float f12 = oVar2.f23873a;
        float f13 = oVar2.f23874b;
        float fQ = e1.q(f10, f11, f12, f13);
        float f14 = fQ / i4;
        float f15 = oVar.f23873a;
        float f16 = ((oVar2.f23873a - f15) * f14) / fQ;
        float f17 = ((f13 - f11) * f14) / fQ;
        int i10 = 0;
        for (int i11 = 0; i11 < i4; i11++) {
            float f18 = i11;
            if (this.f26623a.c(e1.G((f18 * f16) + f15), e1.G((f18 * f17) + f11))) {
                i10 |= 1 << ((i4 - i11) - 1);
            }
        }
        return i10;
    }
}
