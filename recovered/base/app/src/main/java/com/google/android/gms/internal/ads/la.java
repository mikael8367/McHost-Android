package com.google.android.gms.internal.ads;

import android.util.Pair;
import java.nio.ByteOrder;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class la implements p2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public r2 f10075a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public l3 f10076b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10077c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f10078d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ja f10079e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10080f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f10081g;

    static {
        int i4 = s80.J;
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final boolean c(q2 q2Var) {
        return tt.m(q2Var);
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final void d(r2 r2Var) {
        this.f10075a = r2Var;
        this.f10076b = r2Var.b(0, 1);
        r2Var.z();
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final void e(long j, long j10) {
        this.f10077c = j == 0 ? 0 : 4;
        ja jaVar = this.f10079e;
        if (jaVar != null) {
            jaVar.a(j10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:66:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:67:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:69:0x0202  */
    /* JADX WARN: Code duplicated, block: B:70:0x021a  */
    /* JADX WARN: Code duplicated, block: B:72:0x021f  */
    /* JADX WARN: Code duplicated, block: B:73:0x0235  */
    /* JADX WARN: Code duplicated, block: B:74:0x0237 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x0239 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x023b  */
    /* JADX WARN: Code duplicated, block: B:77:0x023e  */
    /* JADX WARN: Code duplicated, block: B:79:0x0247  */
    /* JADX WARN: Code duplicated, block: B:81:0x0250  */
    /* JADX WARN: Code duplicated, block: B:84:0x0266  */
    @Override // com.google.android.gms.internal.ads.p2
    public final int f(q2 q2Var, cf.e4 e4Var) throws ra {
        byte[] bArr;
        int i4;
        byte[] bArr2;
        ma maVar;
        int iB;
        int i10;
        this.f10076b.getClass();
        String str = zr0.f15760a;
        int i11 = this.f10077c;
        int i12 = 0;
        if (i11 == 0) {
            iz.N(q2Var.zzn() == 0);
            int i13 = this.f10080f;
            if (i13 != -1) {
                q2Var.e(i13);
                this.f10077c = 4;
                return 0;
            }
            if (!tt.m(q2Var)) {
                throw ra.a(null, "Unsupported or unrecognized wav file type.");
            }
            q2Var.e((int) (q2Var.zzm() - q2Var.zzn()));
            this.f10077c = 1;
            return 0;
        }
        long jE = -1;
        if (i11 == 1) {
            bn0 bn0Var = new bn0(8);
            d0 d0VarA = d0.a(q2Var, bn0Var);
            if (d0VarA.f7068a != 1685272116) {
                q2Var.zzl();
            } else {
                q2Var.c(8);
                bn0Var.E(0);
                q2Var.i(bn0Var.f6617a, 0, 8);
                jE = bn0Var.e();
                q2Var.e(((int) d0VarA.f7069b) + 8);
            }
            this.f10078d = jE;
            this.f10077c = 2;
            return 0;
        }
        if (i11 != 2) {
            if (i11 != 3) {
                iz.N(this.f10081g != -1);
                long jZzn = this.f10081g - q2Var.zzn();
                ja jaVar = this.f10079e;
                jaVar.getClass();
                return jaVar.b(q2Var, jZzn) ? -1 : 0;
            }
            q2Var.zzl();
            d0 d0VarZ = tt.z(1684108385, q2Var, new bn0(8));
            q2Var.e(8);
            Pair pairCreate = Pair.create(Long.valueOf(q2Var.zzn()), Long.valueOf(d0VarZ.f7069b));
            this.f10080f = ((Long) pairCreate.first).intValue();
            long jLongValue = ((Long) pairCreate.second).longValue();
            long j = this.f10078d;
            if (j != -1 && jLongValue == 4294967295L) {
                jLongValue = j;
            }
            long j10 = ((long) this.f10080f) + jLongValue;
            this.f10081g = j10;
            long jZzo = q2Var.zzo();
            if (jZzo != -1 && j10 > jZzo) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(j10).length() + 29 + String.valueOf(jZzo).length());
                s.f0.x(sb2, "Data exceeds input length: ", j10, ", ");
                sb2.append(jZzo);
                yv0.A("WavExtractor", sb2.toString());
                this.f10081g = jZzo;
                j10 = jZzo;
            }
            ja jaVar2 = this.f10079e;
            jaVar2.getClass();
            jaVar2.c(this.f10080f, j10);
            this.f10077c = 4;
            return 0;
        }
        bn0 bn0Var2 = new bn0(16);
        long j11 = tt.z(1718449184, q2Var, bn0Var2).f7069b;
        iz.N(j11 >= 16);
        q2Var.i(bn0Var2.f6617a, 0, 16);
        bn0Var2.E(0);
        int iM = bn0Var2.M();
        int iM2 = bn0Var2.M();
        int i14 = bn0Var2.i();
        bn0Var2.i();
        int iM3 = bn0Var2.M();
        int iM4 = bn0Var2.M();
        int i15 = ((int) j11) - 16;
        if (i15 > 0) {
            bArr = new byte[i15];
            q2Var.i(bArr, 0, i15);
            if (iM == 65534) {
                if (i15 == 24) {
                    bn0 bn0Var3 = new bn0(bArr);
                    bn0Var3.M();
                    int iM5 = bn0Var3.M();
                    if (iM5 != 0 && iM5 != iM4) {
                        StringBuilder sb3 = new StringBuilder(String.valueOf(iM4).length() + String.valueOf(iM5).length() + 33 + 19);
                        a4.a.t(sb3, "validBits ( ", iM5, ")  != bitsPerSample( ", iM4);
                        sb3.append(") are not supported");
                        throw ra.b(sb3.toString());
                    }
                    int i16 = bn0Var3.i();
                    if ((i16 >> 18) != 0 || (i16 != 0 && Integer.bitCount(i16) != iM2)) {
                        StringBuilder sb4 = new StringBuilder(String.valueOf(i16).length() + 57 + String.valueOf(iM2).length());
                        sb4.append("Channel mask ");
                        sb4.append(i16);
                        sb4.append(" is invalid or does not match channel count ");
                        sb4.append(iM2);
                        throw ra.b(sb4.toString());
                    }
                    int iM6 = bn0Var3.M();
                    byte[] bArr3 = new byte[14];
                    bn0Var3.H(bArr3, 0, 14);
                    if (!Arrays.equals(bArr3, tt.f13308c) && !Arrays.equals(bArr3, tt.f13309d)) {
                        throw ra.b("invalid wav format extension guid");
                    }
                    i12 = i16;
                    bArr2 = bArr;
                    i4 = iM6;
                } else {
                    i4 = 65534;
                }
                q2Var.e((int) (q2Var.zzm() - q2Var.zzn()));
                maVar = new ma(i4, iM2, i14, iM3, iM4, bArr2, i12);
                if (i4 == 17) {
                    this.f10079e = new ia(this.f10075a, this.f10076b, maVar);
                } else if (i4 == 6) {
                    this.f10079e = new ka(this.f10075a, this.f10076b, maVar, "audio/g711-alaw", -1);
                } else if (i4 == 7) {
                    this.f10079e = new ka(this.f10075a, this.f10076b, maVar, "audio/g711-mlaw", -1);
                } else {
                    if (i4 == 1) {
                        iB = zr0.b(iM4, ByteOrder.LITTLE_ENDIAN);
                        i10 = iB;
                    } else if (i4 == 3) {
                        iB = zr0.c(iM4, ByteOrder.LITTLE_ENDIAN);
                        i10 = iB;
                    } else if (i4 != 65534) {
                        i10 = 0;
                    } else {
                        iB = zr0.b(iM4, ByteOrder.LITTLE_ENDIAN);
                        i10 = iB;
                    }
                    if (i10 == 0) {
                        StringBuilder sb5 = new StringBuilder(String.valueOf(i4).length() + 29);
                        sb5.append("Unsupported WAV format type: ");
                        sb5.append(i4);
                        throw ra.b(sb5.toString());
                    }
                    this.f10079e = new ka(this.f10075a, this.f10076b, maVar, "audio/raw", i10);
                }
                this.f10077c = 3;
                return 0;
            }
            bArr2 = bArr;
            q2Var.e((int) (q2Var.zzm() - q2Var.zzn()));
            maVar = new ma(i4, iM2, i14, iM3, iM4, bArr2, i12);
            if (i4 == 17) {
                this.f10079e = new ia(this.f10075a, this.f10076b, maVar);
            } else if (i4 == 6) {
                this.f10079e = new ka(this.f10075a, this.f10076b, maVar, "audio/g711-alaw", -1);
            } else if (i4 == 7) {
                this.f10079e = new ka(this.f10075a, this.f10076b, maVar, "audio/g711-mlaw", -1);
            } else {
                if (i4 == 1) {
                    iB = zr0.b(iM4, ByteOrder.LITTLE_ENDIAN);
                    i10 = iB;
                } else if (i4 == 3) {
                    iB = zr0.c(iM4, ByteOrder.LITTLE_ENDIAN);
                    i10 = iB;
                } else if (i4 != 65534) {
                    i10 = 0;
                } else {
                    iB = zr0.b(iM4, ByteOrder.LITTLE_ENDIAN);
                    i10 = iB;
                }
                if (i10 == 0) {
                    StringBuilder sb6 = new StringBuilder(String.valueOf(i4).length() + 29);
                    sb6.append("Unsupported WAV format type: ");
                    sb6.append(i4);
                    throw ra.b(sb6.toString());
                }
                this.f10079e = new ka(this.f10075a, this.f10076b, maVar, "audio/raw", i10);
            }
            this.f10077c = 3;
            return 0;
        }
        bArr = zr0.f15761b;
        i4 = iM;
        bArr2 = bArr;
        q2Var.e((int) (q2Var.zzm() - q2Var.zzn()));
        maVar = new ma(i4, iM2, i14, iM3, iM4, bArr2, i12);
        if (i4 == 17) {
            this.f10079e = new ia(this.f10075a, this.f10076b, maVar);
        } else if (i4 == 6) {
            this.f10079e = new ka(this.f10075a, this.f10076b, maVar, "audio/g711-alaw", -1);
        } else if (i4 == 7) {
            this.f10079e = new ka(this.f10075a, this.f10076b, maVar, "audio/g711-mlaw", -1);
        } else {
            if (i4 == 1) {
                iB = zr0.b(iM4, ByteOrder.LITTLE_ENDIAN);
                i10 = iB;
            } else if (i4 == 3) {
                iB = zr0.c(iM4, ByteOrder.LITTLE_ENDIAN);
                i10 = iB;
            } else if (i4 != 65534) {
                i10 = 0;
            } else {
                iB = zr0.b(iM4, ByteOrder.LITTLE_ENDIAN);
                i10 = iB;
            }
            if (i10 == 0) {
                StringBuilder sb7 = new StringBuilder(String.valueOf(i4).length() + 29);
                sb7.append("Unsupported WAV format type: ");
                sb7.append(i4);
                throw ra.b(sb7.toString());
            }
            this.f10079e = new ka(this.f10075a, this.f10076b, maVar, "audio/raw", i10);
        }
        this.f10077c = 3;
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final void zzf() {
    }
}
