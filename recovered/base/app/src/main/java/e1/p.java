package e1;

import com.unity3d.services.UnityAdsConstants;
import d1.h0;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p extends c {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final a6.o f20488r = new a6.o(16);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final r f20489d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f20490e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f20491f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final q f20492g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f20493h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float[] f20494i;
    public final float[] j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final h f20495k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final o f20496l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final l f20497m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final h f20498n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final o f20499o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final l f20500p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f20501q;

    public p(String str, float[] fArr, r rVar, final q qVar, int i4) {
        h hVar;
        h hVar2;
        double d10 = qVar.f20507f;
        double d11 = qVar.f20508g;
        if (d10 == 0.0d && d11 == 0.0d) {
            final int i10 = 0;
            hVar = new h() { // from class: e1.n
                @Override // e1.h
                public final double d(double d12) {
                    switch (i10) {
                        case 0:
                            q qVar2 = qVar;
                            double d13 = qVar2.f20503b;
                            double d14 = qVar2.f20504c;
                            double d15 = qVar2.f20505d;
                            return d12 >= qVar2.f20506e * d15 ? (Math.pow(d12, 1.0d / qVar2.f20502a) - d14) / d13 : d12 / d15;
                        case 1:
                            q qVar3 = qVar;
                            double d16 = qVar3.f20503b;
                            double d17 = qVar3.f20504c;
                            double d18 = qVar3.f20505d;
                            return d12 >= qVar3.f20506e * d18 ? (Math.pow(d12 - qVar3.f20507f, 1.0d / qVar3.f20502a) - d17) / d16 : (d12 - qVar3.f20508g) / d18;
                        case 2:
                            q qVar4 = qVar;
                            double d19 = qVar4.f20503b;
                            return d12 >= qVar4.f20506e ? Math.pow((d19 * d12) + qVar4.f20504c, qVar4.f20502a) : d12 * qVar4.f20505d;
                        default:
                            q qVar5 = qVar;
                            double d20 = qVar5.f20503b;
                            double d21 = qVar5.f20504c;
                            double d22 = qVar5.f20505d;
                            return d12 >= qVar5.f20506e ? Math.pow((d12 * d20) + d21, qVar5.f20502a) + qVar5.f20507f : (d22 * d12) + qVar5.f20508g;
                    }
                }
            };
        } else {
            final int i11 = 1;
            hVar = new h() { // from class: e1.n
                @Override // e1.h
                public final double d(double d12) {
                    switch (i11) {
                        case 0:
                            q qVar2 = qVar;
                            double d13 = qVar2.f20503b;
                            double d14 = qVar2.f20504c;
                            double d15 = qVar2.f20505d;
                            return d12 >= qVar2.f20506e * d15 ? (Math.pow(d12, 1.0d / qVar2.f20502a) - d14) / d13 : d12 / d15;
                        case 1:
                            q qVar3 = qVar;
                            double d16 = qVar3.f20503b;
                            double d17 = qVar3.f20504c;
                            double d18 = qVar3.f20505d;
                            return d12 >= qVar3.f20506e * d18 ? (Math.pow(d12 - qVar3.f20507f, 1.0d / qVar3.f20502a) - d17) / d16 : (d12 - qVar3.f20508g) / d18;
                        case 2:
                            q qVar4 = qVar;
                            double d19 = qVar4.f20503b;
                            return d12 >= qVar4.f20506e ? Math.pow((d19 * d12) + qVar4.f20504c, qVar4.f20502a) : d12 * qVar4.f20505d;
                        default:
                            q qVar5 = qVar;
                            double d20 = qVar5.f20503b;
                            double d21 = qVar5.f20504c;
                            double d22 = qVar5.f20505d;
                            return d12 >= qVar5.f20506e ? Math.pow((d12 * d20) + d21, qVar5.f20502a) + qVar5.f20507f : (d22 * d12) + qVar5.f20508g;
                    }
                }
            };
        }
        if (d10 == 0.0d && d11 == 0.0d) {
            final int i12 = 2;
            hVar2 = new h() { // from class: e1.n
                @Override // e1.h
                public final double d(double d12) {
                    switch (i12) {
                        case 0:
                            q qVar2 = qVar;
                            double d13 = qVar2.f20503b;
                            double d14 = qVar2.f20504c;
                            double d15 = qVar2.f20505d;
                            return d12 >= qVar2.f20506e * d15 ? (Math.pow(d12, 1.0d / qVar2.f20502a) - d14) / d13 : d12 / d15;
                        case 1:
                            q qVar3 = qVar;
                            double d16 = qVar3.f20503b;
                            double d17 = qVar3.f20504c;
                            double d18 = qVar3.f20505d;
                            return d12 >= qVar3.f20506e * d18 ? (Math.pow(d12 - qVar3.f20507f, 1.0d / qVar3.f20502a) - d17) / d16 : (d12 - qVar3.f20508g) / d18;
                        case 2:
                            q qVar4 = qVar;
                            double d19 = qVar4.f20503b;
                            return d12 >= qVar4.f20506e ? Math.pow((d19 * d12) + qVar4.f20504c, qVar4.f20502a) : d12 * qVar4.f20505d;
                        default:
                            q qVar5 = qVar;
                            double d20 = qVar5.f20503b;
                            double d21 = qVar5.f20504c;
                            double d22 = qVar5.f20505d;
                            return d12 >= qVar5.f20506e ? Math.pow((d12 * d20) + d21, qVar5.f20502a) + qVar5.f20507f : (d22 * d12) + qVar5.f20508g;
                    }
                }
            };
        } else {
            final int i13 = 3;
            hVar2 = new h() { // from class: e1.n
                @Override // e1.h
                public final double d(double d12) {
                    switch (i13) {
                        case 0:
                            q qVar2 = qVar;
                            double d13 = qVar2.f20503b;
                            double d14 = qVar2.f20504c;
                            double d15 = qVar2.f20505d;
                            return d12 >= qVar2.f20506e * d15 ? (Math.pow(d12, 1.0d / qVar2.f20502a) - d14) / d13 : d12 / d15;
                        case 1:
                            q qVar3 = qVar;
                            double d16 = qVar3.f20503b;
                            double d17 = qVar3.f20504c;
                            double d18 = qVar3.f20505d;
                            return d12 >= qVar3.f20506e * d18 ? (Math.pow(d12 - qVar3.f20507f, 1.0d / qVar3.f20502a) - d17) / d16 : (d12 - qVar3.f20508g) / d18;
                        case 2:
                            q qVar4 = qVar;
                            double d19 = qVar4.f20503b;
                            return d12 >= qVar4.f20506e ? Math.pow((d19 * d12) + qVar4.f20504c, qVar4.f20502a) : d12 * qVar4.f20505d;
                        default:
                            q qVar5 = qVar;
                            double d20 = qVar5.f20503b;
                            double d21 = qVar5.f20504c;
                            double d22 = qVar5.f20505d;
                            return d12 >= qVar5.f20506e ? Math.pow((d12 * d20) + d21, qVar5.f20502a) + qVar5.f20507f : (d22 * d12) + qVar5.f20508g;
                    }
                }
            };
        }
        this(str, fArr, rVar, null, hVar, hVar2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, qVar, i4);
    }

    @Override // e1.c
    public final float a(int i4) {
        return this.f20491f;
    }

    @Override // e1.c
    public final float b(int i4) {
        return this.f20490e;
    }

    @Override // e1.c
    public final boolean c() {
        return this.f20501q;
    }

    @Override // e1.c
    public final long d(float f10, float f11, float f12) {
        double d10 = f10;
        l lVar = this.f20500p;
        float fD = (float) lVar.d(d10);
        float fD2 = (float) lVar.d(f11);
        float fD3 = (float) lVar.d(f12);
        float[] fArr = this.f20494i;
        return (((long) Float.floatToRawIntBits(i.i(fD, fD2, fD3, fArr))) << 32) | (((long) Float.floatToRawIntBits(i.j(fD, fD2, fD3, fArr))) & 4294967295L);
    }

    @Override // e1.c
    public final float e(float f10, float f11, float f12) {
        double d10 = f10;
        l lVar = this.f20500p;
        return i.k((float) lVar.d(d10), (float) lVar.d(f11), (float) lVar.d(f12), this.f20494i);
    }

    @Override // e1.c
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || p.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        p pVar = (p) obj;
        q qVar = pVar.f20492g;
        if (Float.compare(pVar.f20490e, this.f20490e) != 0 || Float.compare(pVar.f20491f, this.f20491f) != 0 || !kotlin.jvm.internal.m.a(this.f20489d, pVar.f20489d) || !Arrays.equals(this.f20493h, pVar.f20493h)) {
            return false;
        }
        q qVar2 = this.f20492g;
        if (qVar2 != null) {
            return kotlin.jvm.internal.m.a(qVar2, qVar);
        }
        if (qVar == null) {
            return true;
        }
        if (kotlin.jvm.internal.m.a(this.f20495k, pVar.f20495k)) {
            return kotlin.jvm.internal.m.a(this.f20498n, pVar.f20498n);
        }
        return false;
    }

    @Override // e1.c
    public final long f(float f10, float f11, float f12, float f13, c cVar) {
        float[] fArr = this.j;
        float fI = i.i(f10, f11, f12, fArr);
        float fJ = i.j(f10, f11, f12, fArr);
        float fK = i.k(f10, f11, f12, fArr);
        l lVar = this.f20497m;
        return h0.b((float) lVar.d(fI), (float) lVar.d(fJ), (float) lVar.d(fK), f13, cVar);
    }

    @Override // e1.c
    public final int hashCode() {
        int iHashCode = (Arrays.hashCode(this.f20493h) + ((this.f20489d.hashCode() + (super.hashCode() * 31)) * 31)) * 31;
        float f10 = this.f20490e;
        int iFloatToIntBits = (iHashCode + (f10 == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? 0 : Float.floatToIntBits(f10))) * 31;
        float f11 = this.f20491f;
        int iFloatToIntBits2 = (iFloatToIntBits + (f11 == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? 0 : Float.floatToIntBits(f11))) * 31;
        q qVar = this.f20492g;
        int iHashCode2 = iFloatToIntBits2 + (qVar != null ? qVar.hashCode() : 0);
        if (qVar == null) {
            return this.f20498n.hashCode() + ((this.f20495k.hashCode() + (iHashCode2 * 31)) * 31);
        }
        return iHashCode2;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0210  */
    /* JADX WARN: Code duplicated, block: B:45:0x0215  */
    /* JADX WARN: Code duplicated, block: B:47:0x0219  */
    /* JADX WARN: Code duplicated, block: B:53:0x0237  */
    /* JADX WARN: Code duplicated, block: B:56:0x0240  */
    /* JADX WARN: Code duplicated, block: B:63:0x0254  */
    /* JADX WARN: Code duplicated, block: B:65:0x026c  */
    /* JADX WARN: Code duplicated, block: B:68:0x0286 A[EDGE_INSN: B:68:0x0286->B:69:0x0288 BREAK  A[LOOP:1: B:61:0x024e->B:67:0x027f]] */
    /* JADX WARN: Code duplicated, block: B:76:0x0237 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x0286 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public p(String str, float[] fArr, r rVar, float[] fArr2, h hVar, h hVar2, float f10, float f11, q qVar, int i4) {
        int i10;
        float f12;
        float f13;
        float[] fArr3;
        p pVar;
        double d10;
        int i11;
        super(str, b.f20433a, i4);
        this.f20489d = rVar;
        this.f20490e = f10;
        this.f20491f = f11;
        this.f20492g = qVar;
        this.f20495k = hVar;
        boolean z2 = 1;
        z2 = 1;
        this.f20496l = new o(this, z2 ? 1 : 0);
        int i12 = 0;
        this.f20497m = new l(this, i12);
        this.f20498n = hVar2;
        this.f20499o = new o(this, i12);
        this.f20500p = new l(this, z2 ? 1 : 0);
        if (fArr.length != 6 && fArr.length != 9) {
            throw new IllegalArgumentException("The color space's primaries must be defined as an array of 6 floats in xyY or 9 floats in XYZ");
        }
        if (f10 < f11) {
            float[] fArr4 = new float[6];
            if (fArr.length == 9) {
                float f14 = fArr[0];
                float f15 = fArr[1];
                float f16 = f14 + f15 + fArr[2];
                fArr4[0] = f14 / f16;
                fArr4[1] = f15 / f16;
                float f17 = fArr[3];
                float f18 = fArr[4];
                float f19 = f17 + f18 + fArr[5];
                fArr4[2] = f17 / f19;
                fArr4[3] = f18 / f19;
                float f20 = fArr[6];
                float f21 = fArr[7];
                float f22 = f20 + f21 + fArr[8];
                fArr4[4] = f20 / f22;
                fArr4[5] = f21 / f22;
            } else {
                System.arraycopy(fArr, 0, fArr4, 0, 6);
            }
            this.f20493h = fArr4;
            if (fArr2 == null) {
                float f23 = fArr4[0];
                float f24 = fArr4[1];
                float f25 = fArr4[2];
                float f26 = fArr4[3];
                float f27 = fArr4[4];
                float f28 = fArr4[5];
                f12 = 1.0f;
                float f29 = rVar.f20509a;
                i10 = 0;
                float f30 = rVar.f20510b;
                float f31 = 1;
                float f32 = (f31 - f23) / f24;
                float f33 = (f31 - f25) / f26;
                float f34 = (f31 - f27) / f28;
                float f35 = (f31 - f29) / f30;
                float f36 = f23 / f24;
                float f37 = (f25 / f26) - f36;
                float f38 = (f29 / f30) - f36;
                float f39 = f33 - f32;
                float f40 = (f27 / f28) - f36;
                float f41 = (((f35 - f32) * f37) - (f38 * f39)) / (((f34 - f32) * f37) - (f39 * f40));
                float f42 = (f38 - (f40 * f41)) / f37;
                float f43 = (1.0f - f42) - f41;
                float f44 = f43 / f24;
                float f45 = f42 / f26;
                float f46 = f41 / f28;
                this.f20494i = new float[]{f44 * f23, f43, ((1.0f - f23) - f24) * f44, f45 * f25, f42, ((1.0f - f25) - f26) * f45, f46 * f27, f41, ((1.0f - f27) - f28) * f46};
            } else {
                i10 = 0;
                f12 = 1.0f;
                if (fArr2.length == 9) {
                    this.f20494i = fArr2;
                } else {
                    throw new IllegalArgumentException("Transform must have 9 entries! Has " + fArr2.length);
                }
            }
            this.j = i.f(this.f20494i);
            float fB = i.b(fArr4);
            float[] fArr5 = d.f20441a;
            if (fB / i.b(d.f20442b) > 0.9f) {
                float[] fArr6 = d.f20441a;
                float f47 = fArr4[i10];
                float f48 = fArr6[i10];
                float f49 = fArr4[1];
                float f50 = fArr6[1];
                float f51 = fArr4[2] - fArr6[2];
                float f52 = fArr4[3] - fArr6[3];
                float f53 = fArr4[4];
                float f54 = fArr6[4];
                float f55 = fArr4[5];
                float f56 = fArr6[5];
                f13 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                float[] fArr7 = new float[6];
                fArr7[i10] = f47 - f48;
                fArr7[1] = f49 - f50;
                fArr7[2] = f51;
                fArr7[3] = f52;
                fArr7[4] = f53 - f54;
                fArr7[5] = f55 - f56;
                if (i.e(fArr7[i10], fArr7[1], f48 - f54, f50 - f56) < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || i.e(fArr6[i10] - fArr6[2], fArr6[1] - fArr6[3], fArr7[i10], fArr7[1]) < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || i.e(fArr7[2], fArr7[3], fArr6[2] - fArr6[i10], fArr6[3] - fArr6[1]) < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || i.e(fArr6[2] - fArr6[4], fArr6[3] - fArr6[5], fArr7[2], fArr7[3]) < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || i.e(fArr7[4], fArr7[5], fArr6[4] - fArr6[2], fArr6[5] - fArr6[3]) < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || i.e(fArr6[4] - fArr6[i10], fArr6[5] - fArr6[1], fArr7[4], fArr7[5]) < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                }
                if (i4 != 0) {
                    fArr3 = d.f20441a;
                    if (fArr4 == fArr3) {
                        i11 = i10;
                        while (true) {
                            if (i11 < 6) {
                                if (Float.compare(fArr4[i11], fArr3[i11]) != 0 || Math.abs(fArr4[i11] - fArr3[i11]) <= 0.001f) {
                                    i11++;
                                }
                            } else {
                                if (i.d(rVar, i.f20473d)) {
                                    break;
                                }
                                float[] fArr8 = d.f20441a;
                                pVar = d.f20443c;
                                while (d10 <= 1.0d) {
                                    if (Math.abs(hVar.d(d10) - pVar.f20495k.d(d10)) <= 0.001d) {
                                    }
                                }
                            }
                            z2 = i10;
                            break;
                        }
                    }
                    if (i.d(rVar, i.f20473d) || f10 != f13 || f11 != f12) {
                        z2 = i10;
                        break;
                    }
                    float[] fArr9 = d.f20441a;
                    pVar = d.f20443c;
                    for (d10 = 0.0d; d10 <= 1.0d; d10 += 0.00392156862745098d) {
                        if (Math.abs(hVar.d(d10) - pVar.f20495k.d(d10)) <= 0.001d || Math.abs(hVar2.d(d10) - pVar.f20498n.d(d10)) > 0.001d) {
                            z2 = i10;
                            break;
                        }
                    }
                }
                this.f20501q = z2;
                return;
            }
            f13 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            int i13 = (f10 > f13 ? 1 : (f10 == f13 ? 0 : -1));
            if (i4 != 0) {
                fArr3 = d.f20441a;
                if (fArr4 == fArr3) {
                    i11 = i10;
                    while (true) {
                        if (i11 < 6) {
                            if (Float.compare(fArr4[i11], fArr3[i11]) != 0) {
                            }
                            i11++;
                        } else {
                            if (i.d(rVar, i.f20473d)) {
                                break;
                            }
                            float[] fArr10 = d.f20441a;
                            pVar = d.f20443c;
                            while (d10 <= 1.0d) {
                                if (Math.abs(hVar.d(d10) - pVar.f20495k.d(d10)) <= 0.001d) {
                                }
                            }
                        }
                        z2 = i10;
                        break;
                    }
                }
                if (i.d(rVar, i.f20473d)) {
                    z2 = i10;
                    break;
                }
                float[] fArr11 = d.f20441a;
                pVar = d.f20443c;
                while (d10 <= 1.0d) {
                    if (Math.abs(hVar.d(d10) - pVar.f20495k.d(d10)) <= 0.001d) {
                    }
                    z2 = i10;
                }
            }
            this.f20501q = z2;
            return;
        }
        throw new IllegalArgumentException("Invalid range: min=" + f10 + ", max=" + f11 + "; min must be strictly < max");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public p(String str, float[] fArr, r rVar, final double d10, float f10, float f11, int i4) {
        h hVar;
        h hVar2 = f20488r;
        if (d10 == 1.0d) {
            hVar = hVar2;
        } else {
            final int i10 = 0;
            hVar = new h() { // from class: e1.m
                @Override // e1.h
                public final double d(double d11) {
                    switch (i10) {
                        case 0:
                            if (d11 < 0.0d) {
                                d11 = 0.0d;
                            }
                            return Math.pow(d11, 1.0d / d10);
                        default:
                            if (d11 < 0.0d) {
                                d11 = 0.0d;
                            }
                            return Math.pow(d11, d10);
                    }
                }
            };
        }
        if (d10 != 1.0d) {
            final int i11 = 1;
            hVar2 = new h() { // from class: e1.m
                @Override // e1.h
                public final double d(double d11) {
                    switch (i11) {
                        case 0:
                            if (d11 < 0.0d) {
                                d11 = 0.0d;
                            }
                            return Math.pow(d11, 1.0d / d10);
                        default:
                            if (d11 < 0.0d) {
                                d11 = 0.0d;
                            }
                            return Math.pow(d11, d10);
                    }
                }
            };
        }
        this(str, fArr, rVar, null, hVar, hVar2, f10, f11, new q(d10, 1.0d, 0.0d, 0.0d, 0.0d), i4);
    }
}
