package com.google.android.gms.internal.ads;

import com.unity3d.services.core.device.MimeTypes;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e4 implements p2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final bn0 f7536a = new bn0(4);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final bn0 f7537b = new bn0(9);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final bn0 f7538c = new bn0(11);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final bn0 f7539d = new bn0();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f4 f7540e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public r2 f7541f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f7542g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f7543h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f7544i;
    public int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f7545k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f7546l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f7547m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f7548n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public d4 f7549o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public h4 f7550p;

    static {
        int i4 = r41.O;
    }

    public e4() {
        f4 f4Var = new f4(new n2());
        f4Var.f7852b = -9223372036854775807L;
        f4Var.f7853c = new long[0];
        f4Var.f7854d = new long[0];
        this.f7540e = f4Var;
        this.f7542g = 1;
    }

    public final bn0 a(q2 q2Var) {
        int i4 = this.f7546l;
        bn0 bn0Var = this.f7539d;
        byte[] bArr = bn0Var.f6617a;
        if (i4 > bArr.length) {
            int length = bArr.length;
            bn0Var.z(0, new byte[Math.max(length + length, i4)]);
        } else {
            bn0Var.E(0);
        }
        bn0Var.C(this.f7546l);
        q2Var.d(bn0Var.f6617a, 0, this.f7546l);
        return bn0Var;
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final boolean c(q2 q2Var) throws EOFException, InterruptedIOException {
        bn0 bn0Var = this.f7536a;
        k2 k2Var = (k2) q2Var;
        k2Var.l(bn0Var.f6617a, 0, 3, false);
        bn0Var.E(0);
        if (bn0Var.O() == 4607062) {
            k2Var.l(bn0Var.f6617a, 0, 2, false);
            bn0Var.E(0);
            if ((bn0Var.L() & 250) == 0) {
                k2Var.l(bn0Var.f6617a, 0, 4, false);
                bn0Var.E(0);
                int iB = bn0Var.b();
                k2Var.f9650f = 0;
                k2Var.b(iB, false);
                k2Var.l(bn0Var.f6617a, 0, 4, false);
                bn0Var.E(0);
                if (bn0Var.b() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final void d(r2 r2Var) {
        this.f7541f = r2Var;
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final void e(long j, long j10) {
        if (j == 0) {
            this.f7542g = 1;
            this.f7543h = false;
        } else {
            this.f7542g = 3;
        }
        this.j = 0;
    }

    /* JADX WARN: Code duplicated, block: B:148:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:149:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:181:0x03c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:191:0x0009 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x02a1  */
    @Override // com.google.android.gms.internal.ads.p2
    public final int f(q2 q2Var, cf.e4 e4Var) throws ra {
        int i4;
        long j;
        boolean z2;
        boolean z8;
        int i10;
        long j10;
        boolean z10;
        this.f7541f.getClass();
        while (true) {
            int i11 = this.f7542g;
            int i12 = 8;
            if (i11 == 1) {
                bn0 bn0Var = this.f7537b;
                if (!q2Var.j(bn0Var.f6617a, 0, 9, true)) {
                    return -1;
                }
                bn0Var.E(0);
                bn0Var.G(4);
                int iK = bn0Var.K();
                int i13 = iK & 4;
                int i14 = iK & 1;
                if (i13 != 0 && this.f7549o == null) {
                    this.f7549o = new d4(this.f7541f.b(8, 1));
                }
                if (i14 != 0 && this.f7550p == null) {
                    this.f7550p = new h4(this.f7541f.b(9, 2));
                }
                this.f7541f.z();
                this.j = bn0Var.b() - 5;
                this.f7542g = 2;
            } else if (i11 == 2) {
                q2Var.e(this.j);
                this.j = 0;
                this.f7542g = 3;
            } else if (i11 == 3) {
                bn0 bn0Var2 = this.f7538c;
                if (!q2Var.j(bn0Var2.f6617a, 0, 11, true)) {
                    return -1;
                }
                bn0Var2.E(0);
                this.f7545k = bn0Var2.K();
                this.f7546l = bn0Var2.O();
                this.f7547m = bn0Var2.O();
                this.f7547m = (((long) (bn0Var2.K() << 24)) | this.f7547m) * 1000;
                bn0Var2.G(3);
                this.f7542g = 4;
            } else {
                if (i11 != 4) {
                    throw new IllegalStateException();
                }
                boolean z11 = this.f7543h;
                long j11 = -9223372036854775807L;
                f4 f4Var = this.f7540e;
                long j12 = z11 ? this.f7544i + this.f7547m : f4Var.f7852b == -9223372036854775807L ? 0L : this.f7547m;
                int i15 = this.f7545k;
                if (i15 == 8) {
                    if (this.f7549o != null) {
                        if (!this.f7548n) {
                            this.f7541f.A(new t2(-9223372036854775807L, 0L));
                            this.f7548n = true;
                        }
                        d4 d4Var = this.f7549o;
                        bn0 bn0VarA = a(q2Var);
                        l3 l3Var = (l3) d4Var.f14613a;
                        if (d4Var.f7123b) {
                            i4 = 0;
                            bn0VarA.G(1);
                        } else {
                            int iK2 = bn0VarA.K();
                            int i16 = iK2 >> 4;
                            d4Var.f7125d = i16;
                            i4 = 0;
                            if (i16 == 2) {
                                int i17 = d4.f7122e[(iK2 >> 2) & 3];
                                nx1 nx1Var = new nx1();
                                nx1Var.d("video/x-flv");
                                nx1Var.e("audio/mpeg");
                                nx1Var.G = 1;
                                nx1Var.I = i17;
                                l3Var.b(new jy1(nx1Var));
                                d4Var.f7124c = true;
                            } else if (i16 == 7 || i16 == 8) {
                                nx1 nx1Var2 = new nx1();
                                nx1Var2.d("video/x-flv");
                                nx1Var2.e(i16 == 7 ? "audio/g711-alaw" : "audio/g711-mlaw");
                                nx1Var2.G = 1;
                                nx1Var2.I = 8000;
                                l3Var.b(new jy1(nx1Var2));
                                d4Var.f7124c = true;
                            } else if (i16 != 10) {
                                throw new g4(s.f0.m(i16, "Audio format not supported: ", new StringBuilder(String.valueOf(i16).length() + 28)));
                            }
                            d4Var.f7123b = true;
                        }
                        l3 l3Var2 = (l3) d4Var.f14613a;
                        if (d4Var.f7125d == 2) {
                            int iB = bn0VarA.B();
                            l3Var2.a(iB, bn0VarA);
                            l3Var2.e(j12, 1, iB, 0, null);
                        } else {
                            int iK3 = bn0VarA.K();
                            z10 = false;
                            if (iK3 == 0 && !d4Var.f7124c) {
                                int iB2 = bn0VarA.B();
                                byte[] bArr = new byte[iB2];
                                bn0VarA.H(bArr, 0, iB2);
                                t5 t5VarQ = tt.q(new gl0(bArr, iB2), false);
                                nx1 nx1Var3 = new nx1();
                                nx1Var3.d("video/x-flv");
                                nx1Var3.e("audio/mp4a-latm");
                                nx1Var3.j = (String) t5VarQ.f13114c;
                                nx1Var3.G = t5VarQ.f13113b;
                                nx1Var3.I = t5VarQ.f13112a;
                                nx1Var3.f11040q = Collections.singletonList(bArr);
                                l3Var2.b(new jy1(nx1Var3));
                                d4Var.f7124c = true;
                            } else if (d4Var.f7125d != 10 || iK3 == 1) {
                                int iB3 = bn0VarA.B();
                                l3Var2.a(iB3, bn0VarA);
                                l3Var2.e(j12, 1, iB3, 0, null);
                            }
                            z8 = z10;
                            z2 = true;
                            j = -9223372036854775807L;
                        }
                        z10 = true;
                        z8 = z10;
                        z2 = true;
                        j = -9223372036854775807L;
                    }
                    if (!this.f7543h && z8) {
                        this.f7543h = true;
                        if (f4Var.f7852b == j) {
                            j10 = -this.f7547m;
                        } else {
                            j10 = 0;
                        }
                        this.f7544i = j10;
                    }
                    this.j = 4;
                    this.f7542g = 2;
                    if (z2) {
                        return i4;
                    }
                } else {
                    i12 = i15;
                }
                i4 = 0;
                if (i12 != 9) {
                    j = -9223372036854775807L;
                    if (i12 != 18 || this.f7548n) {
                        q2Var.e(this.f7546l);
                        z8 = false;
                        z2 = false;
                    } else {
                        bn0 bn0VarA2 = a(q2Var);
                        f4Var.getClass();
                        f4Var.getClass();
                        if (bn0VarA2.K() == 2 && "onMetaData".equals(f4.A1(bn0VarA2)) && bn0VarA2.B() != 0 && bn0VarA2.K() == 8) {
                            HashMap mapB1 = f4.B1(bn0VarA2);
                            Object obj = mapB1.get("duration");
                            if (obj instanceof Double) {
                                double dDoubleValue = ((Double) obj).doubleValue();
                                if (dDoubleValue > 0.0d) {
                                    f4Var.f7852b = (long) (dDoubleValue * 1000000.0d);
                                }
                            }
                            Object obj2 = mapB1.get("keyframes");
                            if (obj2 instanceof Map) {
                                Map map = (Map) obj2;
                                Object obj3 = map.get("filepositions");
                                Object obj4 = map.get("times");
                                if ((obj3 instanceof List) && (obj4 instanceof List)) {
                                    List list = (List) obj3;
                                    List list2 = (List) obj4;
                                    int size = list2.size();
                                    f4Var.f7853c = new long[size];
                                    f4Var.f7854d = new long[size];
                                    for (int i18 = 0; i18 < size; i18++) {
                                        Object obj5 = list.get(i18);
                                        Object obj6 = list2.get(i18);
                                        if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                                            f4Var.f7853c = new long[0];
                                            f4Var.f7854d = new long[0];
                                            break;
                                        }
                                        f4Var.f7853c[i18] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                                        f4Var.f7854d[i18] = ((Double) obj5).longValue();
                                    }
                                }
                            }
                        }
                        long j13 = f4Var.f7852b;
                        if (j13 != -9223372036854775807L) {
                            this.f7541f.A(new z2(j13, f4Var.f7854d, f4Var.f7853c));
                            this.f7548n = true;
                        }
                        z2 = true;
                        z8 = false;
                    }
                } else if (this.f7550p != null) {
                    if (!this.f7548n) {
                        this.f7541f.A(new t2(-9223372036854775807L, 0L));
                        this.f7548n = true;
                    }
                    h4 h4Var = this.f7550p;
                    bn0 bn0VarA3 = a(q2Var);
                    h4Var.getClass();
                    int iK4 = bn0VarA3.K();
                    int i19 = iK4 >> 4;
                    int i20 = iK4 & 15;
                    if (i20 != 7) {
                        throw new g4(s.f0.m(i20, "Video format not supported: ", new StringBuilder(String.valueOf(i20).length() + 28)));
                    }
                    h4Var.C = i19;
                    if (i19 != 5) {
                        l3 l3Var3 = (l3) h4Var.f14613a;
                        int iK5 = bn0VarA3.K();
                        bn0VarA3.v(3, k6.f9704k);
                        byte[] bArr2 = bn0VarA3.f6617a;
                        int i21 = bn0VarA3.f6618b;
                        int i22 = i21 + 1;
                        bn0VarA3.f6618b = i22;
                        int i23 = bArr2[i21] & 255;
                        int i24 = i21 + 2;
                        bn0VarA3.f6618b = i24;
                        int i25 = bArr2[i22] & 255;
                        bn0VarA3.f6618b = i21 + 3;
                        long j14 = (bArr2[i24] & 255) | ((i23 << 24) >> 8) | (i25 << 8);
                        boolean z12 = false;
                        if (iK5 != 0) {
                            if (iK5 == 1 && h4Var.f8528e) {
                                int i26 = h4Var.C == 1 ? 1 : 0;
                                if (h4Var.f8529f) {
                                    i10 = i26;
                                } else if (i26 != 0) {
                                    i10 = 1;
                                }
                                bn0 bn0Var3 = h4Var.f8526c;
                                byte[] bArr3 = bn0Var3.f6617a;
                                bArr3[0] = 0;
                                bArr3[1] = 0;
                                bArr3[2] = 0;
                                int i27 = 4 - h4Var.f8527d;
                                int i28 = 0;
                                while (bn0VarA3.B() > 0) {
                                    long j15 = j11;
                                    bn0VarA3.H(bn0Var3.f6617a, i27, h4Var.f8527d);
                                    bn0Var3.E(0);
                                    bn0 bn0Var4 = h4Var.f8525b;
                                    int iH = bn0Var3.h();
                                    bn0Var4.E(0);
                                    l3Var3.a(4, bn0Var4);
                                    l3Var3.a(iH, bn0VarA3);
                                    i28 = i28 + 4 + iH;
                                    j11 = j15;
                                }
                                j = j11;
                                ((l3) h4Var.f14613a).e((j14 * 1000) + j12, i10, i28, 0, null);
                                h4Var.f8529f = true;
                                z12 = true;
                            }
                            z8 = z12;
                            z2 = true;
                        } else if (!h4Var.f8528e) {
                            byte[] bArr4 = new byte[bn0VarA3.B()];
                            bn0 bn0Var5 = new bn0(bArr4);
                            bn0VarA3.H(bArr4, 0, bn0VarA3.B());
                            c2 c2VarA = c2.a(bn0Var5);
                            h4Var.f8527d = c2VarA.f6752b;
                            nx1 nx1Var4 = new nx1();
                            nx1Var4.d("video/x-flv");
                            nx1Var4.e(MimeTypes.VIDEO_H264);
                            nx1Var4.j = c2VarA.f6761l;
                            nx1Var4.f11044u = c2VarA.f6753c;
                            nx1Var4.f11045v = c2VarA.f6754d;
                            nx1Var4.B = c2VarA.f6760k;
                            nx1Var4.f11040q = c2VarA.f6751a;
                            l3Var3.b(new jy1(nx1Var4));
                            h4Var.f8528e = true;
                        }
                        j = -9223372036854775807L;
                        if (z12) {
                        }
                        z2 = true;
                    } else {
                        j = -9223372036854775807L;
                    }
                    z2 = true;
                } else {
                    j = -9223372036854775807L;
                    q2Var.e(this.f7546l);
                    z8 = false;
                    z2 = false;
                }
                if (!this.f7543h) {
                    this.f7543h = true;
                    if (f4Var.f7852b == j) {
                        j10 = -this.f7547m;
                    } else {
                        j10 = 0;
                    }
                    this.f7544i = j10;
                }
                this.j = 4;
                this.f7542g = 2;
                if (z2) {
                    return i4;
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final void zzf() {
    }
}
