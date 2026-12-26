package com.google.android.gms.internal.ads;

import android.util.Pair;
import android.util.SparseArray;
import com.unity3d.services.core.device.MimeTypes;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import java.util.PriorityQueue;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o6 implements p2 {
    public static final byte[] N = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    public static final jy1 O;
    public n6 A;
    public int B;
    public int C;
    public int D;
    public boolean E;
    public boolean F;
    public r2 G;
    public l3[] H;
    public l3[] I;
    public boolean J;
    public boolean K;
    public long L;
    public long M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p7 f11186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f11187b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f11188c;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final byte[] f11193h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final bn0 f11194i;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ba0 f11198n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final dl0 f11199o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public r71 f11200p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f11201q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f11202r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f11203s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f11204t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public bn0 f11205u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f11206v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f11207w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public long f11208x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public long f11209y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public long f11210z;
    public final oa0 j = new oa0(15);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final bn0 f11195k = new bn0(16);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final bn0 f11190e = new bn0(iz.f9220q);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final bn0 f11191f = new bn0(6);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final bn0 f11192g = new bn0();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayDeque f11196l = new ArrayDeque();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayDeque f11197m = new ArrayDeque();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SparseArray f11189d = new SparseArray();

    static {
        nx1 nx1Var = new nx1();
        nx1Var.e("application/x-emsg");
        O = new jy1(nx1Var);
    }

    public o6(p7 p7Var, int i4, r71 r71Var) {
        this.f11186a = p7Var;
        this.f11187b = i4;
        this.f11188c = Collections.unmodifiableList(r71Var);
        byte[] bArr = new byte[16];
        this.f11193h = bArr;
        this.f11194i = new bn0(bArr);
        s61 s61Var = v61.f13811b;
        this.f11200p = r71.f12346e;
        this.f11209y = -9223372036854775807L;
        this.f11208x = -9223372036854775807L;
        this.f11210z = -9223372036854775807L;
        this.G = r2.f12250m;
        this.H = new l3[0];
        this.I = new l3[0];
        this.f11198n = new ba0(new wy0(this, 3));
        this.f11199o = new dl0(3);
        this.L = -1L;
        this.M = -1L;
    }

    public static void g(int i4) throws ra {
        if (i4 >= 0) {
            return;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(i4).length() + 27);
        sb2.append("Unexpected negative value: ");
        sb2.append(i4);
        throw ra.a(null, sb2.toString());
    }

    public static void h(bn0 bn0Var, int i4, z6 z6Var) throws ra {
        bn0Var.E(i4 + 8);
        int iB = bn0Var.b();
        byte[] bArr = i6.f8926a;
        if ((iB & 1) != 0) {
            throw ra.b("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z2 = (iB & 2) != 0;
        int iH = bn0Var.h();
        if (iH == 0) {
            Arrays.fill(z6Var.f15567l, 0, z6Var.f15561e, false);
            return;
        }
        int i10 = z6Var.f15561e;
        bn0 bn0Var2 = z6Var.f15569n;
        if (iH != i10) {
            throw ra.a(null, x8.b.b(new StringBuilder(String.valueOf(iH).length() + 58 + String.valueOf(i10).length()), "Senc sample count ", iH, " is different from fragment sample count", i10));
        }
        Arrays.fill(z6Var.f15567l, 0, iH, z2);
        bn0Var2.y(bn0Var.B());
        z6Var.f15566k = true;
        z6Var.f15570o = true;
        bn0Var.H(bn0Var2.f6617a, 0, bn0Var2.f6619c);
        bn0Var2.E(0);
        z6Var.f15570o = false;
    }

    public static Pair i(long j, bn0 bn0Var) throws ra {
        long j10;
        long j11;
        bn0 bn0Var2 = bn0Var;
        bn0Var2.E(8);
        int iB = bn0Var2.b();
        byte[] bArr = i6.f8926a;
        bn0Var2.G(4);
        int i4 = (iB >> 24) & 255;
        long jP = bn0Var2.P();
        if (i4 == 0) {
            j10 = bn0Var2.P();
            j11 = bn0Var2.P();
        } else {
            j10 = bn0Var2.j();
            j11 = bn0Var2.j();
        }
        long j12 = j11 + j;
        long jW = zr0.w(j10, 1000000L, jP, RoundingMode.DOWN);
        bn0Var2.G(2);
        int iL = bn0Var2.L();
        int[] iArr = new int[iL];
        long[] jArr = new long[iL];
        long[] jArr2 = new long[iL];
        long[] jArr3 = new long[iL];
        long j13 = j12;
        long j14 = jW;
        int i10 = 0;
        while (i10 < iL) {
            int iB2 = bn0Var2.b();
            if ((Integer.MIN_VALUE & iB2) != 0) {
                throw ra.a(null, "Unhandled indirect reference");
            }
            long jP2 = bn0Var2.P();
            iArr[i10] = iB2 & Integer.MAX_VALUE;
            jArr[i10] = j13;
            jArr3[i10] = j14;
            j10 += jP2;
            long[] jArr4 = jArr2;
            long[] jArr5 = jArr3;
            long jW2 = zr0.w(j10, 1000000L, jP, RoundingMode.DOWN);
            jArr4[i10] = jW2 - jArr5[i10];
            bn0Var2.G(4);
            j13 += (long) iArr[i10];
            i10++;
            iL = iL;
            bn0Var2 = bn0Var;
            j14 = jW2;
            jArr2 = jArr4;
            jArr3 = jArr5;
        }
        return Pair.create(Long.valueOf(jW), new j2(iArr, jArr, jArr2, jArr3));
    }

    public static kw1 j(List list) {
        int i4;
        UUID uuid;
        vf vfVar;
        int size = list.size();
        int i10 = 0;
        ArrayList arrayList = null;
        while (i10 < size) {
            by0 by0Var = (by0) list.get(i10);
            if (by0Var.f12996b == 1886614376) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                byte[] bArr = by0Var.f6695c.f6617a;
                bn0 bn0Var = new bn0(bArr);
                if (bn0Var.f6619c < 32) {
                    i4 = i10;
                    vfVar = null;
                    uuid = null;
                } else {
                    bn0Var.E(0);
                    int iB = bn0Var.B();
                    int iB2 = bn0Var.b();
                    if (iB2 != iB) {
                        yv0.A("PsshAtomUtil", x8.b.b(new StringBuilder(String.valueOf(iB2).length() + 52 + String.valueOf(iB).length()), "Advertised atom size (", iB2, ") does not match buffer size: ", iB));
                    } else {
                        int iB3 = bn0Var.b();
                        if (iB3 != 1886614376) {
                            a4.a.s(new StringBuilder(String.valueOf(iB3).length() + 23), "Atom type is not pssh: ", iB3, "PsshAtomUtil");
                        } else {
                            int iB4 = bn0Var.b();
                            byte[] bArr2 = i6.f8926a;
                            int i11 = (iB4 >> 24) & 255;
                            if (i11 > 1) {
                                a4.a.s(new StringBuilder(String.valueOf(i11).length() + 26), "Unsupported pssh version: ", i11, "PsshAtomUtil");
                            } else {
                                UUID uuid2 = new UUID(bn0Var.d(), bn0Var.d());
                                if (i11 == 1) {
                                    int iH = bn0Var.h();
                                    UUID[] uuidArr = new UUID[iH];
                                    int i12 = 0;
                                    while (i12 < iH) {
                                        uuidArr[i12] = new UUID(bn0Var.d(), bn0Var.d());
                                        i12++;
                                        i10 = i10;
                                    }
                                }
                                i4 = i10;
                                uuid = null;
                                int iH2 = bn0Var.h();
                                int iB5 = bn0Var.B();
                                if (iH2 != iB5) {
                                    yv0.A("PsshAtomUtil", x8.b.b(new StringBuilder(String.valueOf(iH2).length() + 49 + String.valueOf(iB5).length()), "Atom data size (", iH2, ") does not match the bytes left: ", iB5));
                                    vfVar = null;
                                } else {
                                    bn0Var.H(new byte[iH2], 0, iH2);
                                    vfVar = new vf(uuid2, 4);
                                }
                            }
                        }
                    }
                    i4 = i10;
                    vfVar = null;
                    uuid = null;
                }
                UUID uuid3 = vfVar == null ? uuid : (UUID) vfVar.f13881b;
                if (uuid3 == null) {
                    yv0.A("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList.add(new iw1(uuid3, "video/mp4", bArr));
                }
            } else {
                i4 = i10;
            }
            i10 = i4 + 1;
        }
        if (arrayList == null) {
            return null;
        }
        return new kw1(null, false, (iw1[]) arrayList.toArray(new iw1[0]));
    }

    public final void a() {
        this.f11201q = 0;
        this.f11204t = 0;
    }

    /* JADX WARN: Code duplicated, block: B:163:0x0454 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:164:0x0456  */
    /* JADX WARN: Code duplicated, block: B:165:0x045b  */
    /* JADX WARN: Code duplicated, block: B:168:0x0462  */
    /* JADX WARN: Code duplicated, block: B:169:0x046b  */
    /* JADX WARN: Code duplicated, block: B:172:0x0474  */
    /* JADX WARN: Code duplicated, block: B:173:0x047b  */
    /* JADX WARN: Code duplicated, block: B:174:0x047d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:175:0x047f  */
    /* JADX WARN: Code duplicated, block: B:176:0x0483  */
    /* JADX WARN: Code duplicated, block: B:177:0x0484 A[PHI: r12
      0x0484: PHI (r12v28 int) = (r12v26 int), (r12v29 int) binds: [B:173:0x047b, B:176:0x0483] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:179:0x0488  */
    /* JADX WARN: Code duplicated, block: B:181:0x0495  */
    /* JADX WARN: Code duplicated, block: B:184:0x04ac  */
    /* JADX WARN: Code duplicated, block: B:187:0x04c0  */
    /* JADX WARN: Code duplicated, block: B:188:0x04c2  */
    public final void b(long j) throws ra {
        d8 d8Var;
        int i4;
        int i10;
        long j10;
        j6 j6Var;
        int i11;
        j6 j6Var2;
        ArrayList arrayList;
        int i12;
        ArrayList arrayList2;
        int i13;
        int i14;
        int i15;
        byte[] bArr;
        int i16;
        boolean z2;
        int i17;
        int i18;
        int i19;
        int[] iArr;
        long[] jArr;
        boolean[] zArr;
        int i20;
        long j11;
        long j12;
        int iB;
        int iB2;
        int iB3;
        int iB4;
        long jW;
        boolean z8;
        t81 t81Var;
        t81 t81Var2;
        int i21;
        while (true) {
            ArrayDeque arrayDeque = this.f11196l;
            if (arrayDeque.isEmpty() || ((rx0) arrayDeque.peek()).f12551c != j) {
                break;
            }
            rx0 rx0Var = (rx0) arrayDeque.pop();
            int i22 = rx0Var.f12996b;
            ArrayList arrayList3 = rx0Var.f12552d;
            SparseArray sparseArray = this.f11189d;
            int i23 = 12;
            int i24 = 8;
            if (i22 == 1836019574) {
                kw1 kw1VarJ = j(arrayList3);
                rx0 rx0VarK = rx0Var.k(1836475768);
                rx0VarK.getClass();
                SparseArray sparseArray2 = new SparseArray();
                ArrayList arrayList4 = rx0VarK.f12552d;
                int size = arrayList4.size();
                int i25 = 0;
                long jP = -9223372036854775807L;
                while (i25 < size) {
                    by0 by0Var = (by0) arrayList4.get(i25);
                    int i26 = by0Var.f12996b;
                    bn0 bn0Var = by0Var.f6695c;
                    if (i26 == 1953654136) {
                        bn0Var.E(i23);
                        Pair pairCreate = Pair.create(Integer.valueOf(bn0Var.b()), new j6(bn0Var.b() - 1, bn0Var.b(), bn0Var.b(), bn0Var.b()));
                        sparseArray2.put(((Integer) pairCreate.first).intValue(), (j6) pairCreate.second);
                    } else if (i26 == 1835362404) {
                        bn0Var.E(8);
                        int iB5 = bn0Var.b();
                        byte[] bArr2 = i6.f8926a;
                        jP = ((iB5 >> 24) & 255) == 0 ? bn0Var.P() : bn0Var.j();
                    }
                    i25++;
                    i23 = 12;
                }
                int i27 = -1;
                int i28 = 0;
                rx0 rx0VarK2 = rx0Var.k(1835365473);
                d8 d8VarD = rx0VarK2 != null ? i6.d(rx0VarK2) : null;
                x2 x2Var = new x2();
                by0 by0VarJ = rx0Var.j(1969517665);
                if (by0VarJ != null) {
                    d8 d8VarB = i6.b(by0VarJ);
                    x2Var.a(d8VarB);
                    d8Var = d8VarB;
                } else {
                    d8Var = null;
                }
                by0 by0VarJ2 = rx0Var.j(1836476516);
                by0VarJ2.getClass();
                d8 d8Var2 = new d8(i6.c(by0VarJ2.f6695c));
                ArrayList arrayListA = i6.a(rx0Var, x2Var, jP, kw1VarJ, false, false, new k6(i28));
                int size2 = arrayListA.size();
                if (sparseArray.size() == 0) {
                    String strE = yv0.e(arrayListA);
                    int i29 = 0;
                    while (i29 < size2) {
                        a7 a7Var = (a7) arrayListA.get(i29);
                        x6 x6Var = a7Var.f6151a;
                        if (x6Var.f14459m) {
                            r2 r2Var = this.G;
                            int i30 = x6Var.f14449b;
                            l3 l3VarB = r2Var.b(i29, i30);
                            int i31 = i29;
                            long j13 = x6Var.f14452e;
                            l3VarB.getClass();
                            i10 = i31;
                            jy1 jy1Var = x6Var.f14454g;
                            jy1Var.getClass();
                            nx1 nx1Var = new nx1(jy1Var);
                            nx1Var.d(strE);
                            if (i30 == 1) {
                                int i32 = x2Var.f14391a;
                                i4 = size2;
                                int i33 = i27;
                                j10 = j13;
                                if (i32 != i33 && (i11 = x2Var.f14392b) != i33) {
                                    nx1Var.K = i32;
                                    nx1Var.L = i11;
                                }
                            } else {
                                i4 = size2;
                                j10 = j13;
                            }
                            s80.l(i30, d8VarD, nx1Var, jy1Var.f9557l, d8Var, d8Var2);
                            int i34 = x6Var.f14448a;
                            if (sparseArray2.size() == 1) {
                                j6Var = (j6) sparseArray2.valueAt(0);
                            } else {
                                j6Var = (j6) sparseArray2.get(i34);
                                j6Var.getClass();
                            }
                            sparseArray.put(i34, new n6(l3VarB, a7Var, j6Var, new jy1(nx1Var)));
                            this.f11209y = Math.max(this.f11209y, j10);
                        } else {
                            i4 = size2;
                            i10 = i29;
                        }
                        i29 = i10 + 1;
                        arrayListA = arrayListA;
                        strE = strE;
                        size2 = i4;
                        i27 = -1;
                    }
                    this.G.z();
                } else {
                    ArrayList arrayList5 = arrayListA;
                    int i35 = 0;
                    int i36 = 0;
                    while (i35 < size2) {
                        ArrayList arrayList6 = arrayList5;
                        if (((a7) arrayList6.get(i35)).f6151a.f14459m) {
                            i36++;
                        }
                        i35++;
                        arrayList5 = arrayList6;
                    }
                    ArrayList arrayList7 = arrayList5;
                    iz.N(sparseArray.size() == i36);
                    for (int i37 = 0; i37 < size2; i37++) {
                        a7 a7Var2 = (a7) arrayList7.get(i37);
                        x6 x6Var2 = a7Var2.f6151a;
                        if (x6Var2.f14459m) {
                            int i38 = x6Var2.f14448a;
                            n6 n6Var = (n6) sparseArray.get(i38);
                            if (sparseArray2.size() == 1) {
                                j6Var2 = (j6) sparseArray2.valueAt(0);
                            } else {
                                j6Var2 = (j6) sparseArray2.get(i38);
                                j6Var2.getClass();
                            }
                            n6Var.f10784d = a7Var2;
                            n6Var.f10785e = j6Var2;
                            if (n6Var.f10791l == null) {
                                n6Var.f10781a.b(n6Var.f10792m);
                            }
                            n6Var.a();
                        }
                    }
                }
            } else if (i22 == 1836019558) {
                ArrayList arrayList8 = rx0Var.f12553e;
                int size3 = arrayList8.size();
                int i39 = 0;
                while (i39 < size3) {
                    rx0 rx0Var2 = (rx0) arrayList8.get(i39);
                    if (rx0Var2.f12996b == 1953653094) {
                        by0 by0VarJ3 = rx0Var2.j(1952868452);
                        by0VarJ3.getClass();
                        bn0 bn0Var2 = by0VarJ3.f6695c;
                        bn0Var2.E(i24);
                        int iB6 = bn0Var2.b();
                        byte[] bArr3 = i6.f8926a;
                        n6 n6Var2 = (n6) sparseArray.get(bn0Var2.b());
                        if (n6Var2 == null) {
                            n6Var2 = null;
                        } else {
                            z6 z6Var = n6Var2.f10782b;
                            if ((iB6 & 1) != 0) {
                                long j14 = bn0Var2.j();
                                z6Var.f15558b = j14;
                                z6Var.f15559c = j14;
                            }
                            j6 j6Var3 = n6Var2.f10785e;
                            z6Var.f15557a = new j6((iB6 & 2) != 0 ? bn0Var2.b() - 1 : j6Var3.f9284a, (iB6 & 8) != 0 ? bn0Var2.b() : j6Var3.f9285b, (iB6 & 16) != 0 ? bn0Var2.b() : j6Var3.f9286c, (iB6 & 32) != 0 ? bn0Var2.b() : j6Var3.f9287d);
                        }
                        if (n6Var2 == null) {
                            arrayList = arrayList8;
                            i12 = size3;
                            arrayList2 = arrayList3;
                            i13 = i39;
                            i14 = i24;
                        } else {
                            z6 z6Var2 = n6Var2.f10782b;
                            long j15 = z6Var2.f15571p;
                            boolean z10 = z6Var2.f15572q;
                            n6Var2.a();
                            n6Var2.f10793n = true;
                            by0 by0VarJ4 = rx0Var2.j(1952867444);
                            if (by0VarJ4 != null) {
                                bn0 bn0Var3 = by0VarJ4.f6695c;
                                bn0Var3.E(i24);
                                z6Var2.f15571p = ((bn0Var3.b() >> 24) & 255) == 1 ? bn0Var3.j() : bn0Var3.P();
                                z6Var2.f15572q = true;
                            } else {
                                z6Var2.f15571p = j15;
                                z6Var2.f15572q = z10;
                            }
                            ArrayList arrayList9 = rx0Var2.f12552d;
                            int size4 = arrayList9.size();
                            int i40 = 0;
                            int i41 = 0;
                            int i42 = 0;
                            while (true) {
                                i15 = 1953658222;
                                if (i40 >= size4) {
                                    break;
                                }
                                by0 by0Var2 = (by0) arrayList9.get(i40);
                                ArrayList arrayList10 = arrayList8;
                                if (by0Var2.f12996b == 1953658222) {
                                    bn0 bn0Var4 = by0Var2.f6695c;
                                    bn0Var4.E(12);
                                    int iH = bn0Var4.h();
                                    if (iH > 0) {
                                        i42 += iH;
                                        i41++;
                                    }
                                }
                                i40++;
                                arrayList8 = arrayList10;
                            }
                            arrayList = arrayList8;
                            n6Var2.f10788h = 0;
                            n6Var2.f10787g = 0;
                            n6Var2.f10786f = 0;
                            z6Var2.f15560d = i41;
                            z6Var2.f15561e = i42;
                            if (z6Var2.f15563g.length < i41) {
                                z6Var2.f15562f = new long[i41];
                                z6Var2.f15563g = new int[i41];
                            }
                            if (z6Var2.f15564h.length < i42) {
                                int i43 = (i42 * 125) / 100;
                                z6Var2.f15564h = new int[i43];
                                z6Var2.f15565i = new long[i43];
                                z6Var2.j = new boolean[i43];
                                z6Var2.f15567l = new boolean[i43];
                            }
                            int i44 = 0;
                            int i45 = 0;
                            int i46 = 0;
                            while (true) {
                                long jA = 0;
                                if (i44 >= size4) {
                                    break;
                                }
                                by0 by0Var3 = (by0) arrayList9.get(i44);
                                if (by0Var3.f12996b == i15) {
                                    int i47 = i45 + 1;
                                    bn0 bn0Var5 = by0Var3.f6695c;
                                    bn0Var5.E(8);
                                    int iB7 = bn0Var5.b();
                                    x6 x6Var3 = n6Var2.f10784d.f6151a;
                                    j6 j6Var4 = z6Var2.f15557a;
                                    String str = zr0.f15760a;
                                    z6Var2.f15563g[i45] = bn0Var5.h();
                                    long[] jArr2 = z6Var2.f15562f;
                                    long j16 = z6Var2.f15558b;
                                    jArr2[i45] = j16;
                                    if ((iB7 & 1) != 0) {
                                        jArr2[i45] = j16 + ((long) bn0Var5.b());
                                    }
                                    boolean z11 = (iB7 & 4) != 0;
                                    int i48 = j6Var4.f9287d;
                                    int iB8 = z11 ? bn0Var5.b() : i48;
                                    boolean z12 = z11;
                                    int i49 = iB7 & 256;
                                    int i50 = iB7 & 512;
                                    int i51 = iB7 & 1024;
                                    int i52 = iB7 & 2048;
                                    t81 t81Var3 = x6Var3.f14456i;
                                    if (t81Var3 != null) {
                                        i18 = i48;
                                        i17 = size4;
                                        if (t81Var3.f13165b == 1 && (t81Var = x6Var3.j) != null) {
                                            if (t81Var3.a(0) == 0) {
                                                t81Var2 = t81Var;
                                                i21 = 0;
                                                i19 = i45;
                                            } else {
                                                long jA2 = t81Var3.a(0);
                                                long j17 = x6Var3.f14451d;
                                                RoundingMode roundingMode = RoundingMode.DOWN;
                                                long jW2 = zr0.w(jA2, 1000000L, j17, roundingMode);
                                                i19 = i45;
                                                if (jW2 + zr0.w(t81Var.a(0), 1000000L, x6Var3.f14450c, roundingMode) >= x6Var3.f14452e) {
                                                    t81Var2 = t81Var;
                                                    i21 = 0;
                                                }
                                            }
                                            jA = t81Var2.a(i21);
                                        }
                                        iArr = z6Var2.f15564h;
                                        jArr = z6Var2.f15565i;
                                        zArr = z6Var2.j;
                                        i20 = z6Var2.f15563g[i19] + i46;
                                        j11 = x6Var3.f14450c;
                                        j12 = z6Var2.f15571p;
                                        while (i46 < i20) {
                                            if (i49 != 0) {
                                                iB = bn0Var5.b();
                                            } else {
                                                iB = j6Var4.f9285b;
                                            }
                                            g(iB);
                                            if (i50 != 0) {
                                                iB2 = bn0Var5.b();
                                            } else {
                                                iB2 = j6Var4.f9286c;
                                            }
                                            g(iB2);
                                            if (i51 != 0) {
                                                iB3 = bn0Var5.b();
                                            } else if (i46 != 0) {
                                                iB3 = i18;
                                            } else if (z12) {
                                                iB3 = iB8;
                                                i46 = 0;
                                            } else {
                                                i46 = 0;
                                                iB3 = i18;
                                            }
                                            if (i52 != 0) {
                                                iB4 = bn0Var5.b();
                                            } else {
                                                iB4 = 0;
                                            }
                                            int i53 = iB2;
                                            int i54 = i20;
                                            jW = zr0.w((((long) iB4) + j12) - jA, 1000000L, j11, RoundingMode.DOWN);
                                            jArr[i46] = jW;
                                            if (!z6Var2.f15572q) {
                                                jArr[i46] = jW + n6Var2.f10784d.f6159i;
                                            }
                                            iArr[i46] = i53;
                                            if (((iB3 >> 16) & 1) == 0) {
                                                z8 = true;
                                            } else {
                                                z8 = false;
                                            }
                                            zArr[i46] = z8;
                                            j12 += (long) iB;
                                            i46++;
                                            zArr = zArr;
                                            j6Var4 = j6Var4;
                                            i20 = i54;
                                        }
                                        int i55 = i20;
                                        z6Var2.f15571p = j12;
                                        i45 = i47;
                                        i46 = i55;
                                    } else {
                                        i18 = i48;
                                        i17 = size4;
                                    }
                                    i19 = i45;
                                    iArr = z6Var2.f15564h;
                                    jArr = z6Var2.f15565i;
                                    zArr = z6Var2.j;
                                    i20 = z6Var2.f15563g[i19] + i46;
                                    j11 = x6Var3.f14450c;
                                    j12 = z6Var2.f15571p;
                                    while (i46 < i20) {
                                        if (i49 != 0) {
                                            iB = bn0Var5.b();
                                        } else {
                                            iB = j6Var4.f9285b;
                                        }
                                        g(iB);
                                        if (i50 != 0) {
                                            iB2 = bn0Var5.b();
                                        } else {
                                            iB2 = j6Var4.f9286c;
                                        }
                                        g(iB2);
                                        if (i51 != 0) {
                                            iB3 = bn0Var5.b();
                                        } else if (i46 != 0) {
                                            iB3 = i18;
                                        } else if (z12) {
                                            iB3 = iB8;
                                            i46 = 0;
                                        } else {
                                            i46 = 0;
                                            iB3 = i18;
                                        }
                                        if (i52 != 0) {
                                            iB4 = bn0Var5.b();
                                        } else {
                                            iB4 = 0;
                                        }
                                        int i56 = iB2;
                                        int i57 = i20;
                                        jW = zr0.w((((long) iB4) + j12) - jA, 1000000L, j11, RoundingMode.DOWN);
                                        jArr[i46] = jW;
                                        if (!z6Var2.f15572q) {
                                            jArr[i46] = jW + n6Var2.f10784d.f6159i;
                                        }
                                        iArr[i46] = i56;
                                        if (((iB3 >> 16) & 1) == 0) {
                                            z8 = true;
                                        } else {
                                            z8 = false;
                                        }
                                        zArr[i46] = z8;
                                        j12 += (long) iB;
                                        i46++;
                                        zArr = zArr;
                                        j6Var4 = j6Var4;
                                        i20 = i57;
                                    }
                                    int i58 = i20;
                                    z6Var2.f15571p = j12;
                                    i45 = i47;
                                    i46 = i58;
                                } else {
                                    i17 = size4;
                                }
                                i44++;
                                size3 = size3;
                                arrayList3 = arrayList3;
                                i39 = i39;
                                size4 = i17;
                                i15 = 1953658222;
                            }
                            i12 = size3;
                            arrayList2 = arrayList3;
                            i13 = i39;
                            x6 x6Var4 = n6Var2.f10784d.f6151a;
                            j6 j6Var5 = z6Var2.f15557a;
                            j6Var5.getClass();
                            int i59 = j6Var5.f9284a;
                            y6[] y6VarArr = x6Var4.f14460n;
                            y6 y6Var = y6VarArr == null ? null : y6VarArr[i59];
                            by0 by0VarJ5 = rx0Var2.j(1935763834);
                            if (by0VarJ5 != null) {
                                y6Var.getClass();
                                int i60 = y6Var.f14772d;
                                bn0 bn0Var6 = by0VarJ5.f6695c;
                                bn0Var6.E(8);
                                if ((bn0Var6.b() & 1) == 1) {
                                    bn0Var6.G(8);
                                }
                                int iK = bn0Var6.K();
                                int iH2 = bn0Var6.h();
                                int i61 = z6Var2.f15561e;
                                if (iH2 > i61) {
                                    throw ra.a(null, x8.b.b(new StringBuilder(String.valueOf(iH2).length() + 56 + String.valueOf(i61).length()), "Saiz sample count ", iH2, " is greater than fragment sample count", i61));
                                }
                                if (iK == 0) {
                                    boolean[] zArr2 = z6Var2.f15567l;
                                    i16 = 0;
                                    for (int i62 = 0; i62 < iH2; i62++) {
                                        int iK2 = bn0Var6.K();
                                        i16 += iK2;
                                        zArr2[i62] = iK2 > i60;
                                    }
                                    z2 = false;
                                } else {
                                    boolean z13 = iK > i60;
                                    i16 = iK * iH2;
                                    z2 = false;
                                    Arrays.fill(z6Var2.f15567l, 0, iH2, z13);
                                }
                                Arrays.fill(z6Var2.f15567l, iH2, z6Var2.f15561e, z2);
                                if (i16 > 0) {
                                    z6Var2.f15569n.y(i16);
                                    z6Var2.f15566k = true;
                                    z6Var2.f15570o = true;
                                }
                            }
                            by0 by0VarJ6 = rx0Var2.j(1935763823);
                            if (by0VarJ6 != null) {
                                bn0 bn0Var7 = by0VarJ6.f6695c;
                                bn0Var7.E(8);
                                int iB9 = bn0Var7.b();
                                if ((iB9 & 1) == 1) {
                                    bn0Var7.G(8);
                                }
                                int iH3 = bn0Var7.h();
                                if (iH3 != 1) {
                                    StringBuilder sb2 = new StringBuilder(String.valueOf(iH3).length() + 29);
                                    sb2.append("Unexpected saio entry count: ");
                                    sb2.append(iH3);
                                    throw ra.a(null, sb2.toString());
                                }
                                z6Var2.f15559c += ((iB9 >> 24) & 255) == 0 ? bn0Var7.P() : bn0Var7.j();
                            }
                            by0 by0VarJ7 = rx0Var2.j(1936027235);
                            if (by0VarJ7 != null) {
                                h(by0VarJ7.f6695c, 0, z6Var2);
                            }
                            String str2 = y6Var != null ? y6Var.f14770b : null;
                            bn0 bn0Var8 = null;
                            bn0 bn0Var9 = null;
                            for (int i63 = 0; i63 < arrayList9.size(); i63++) {
                                by0 by0Var4 = (by0) arrayList9.get(i63);
                                bn0 bn0Var10 = by0Var4.f6695c;
                                int i64 = by0Var4.f12996b;
                                if (i64 == 1935828848) {
                                    bn0Var10.E(12);
                                    if (bn0Var10.b() == 1936025959) {
                                        bn0Var8 = bn0Var10;
                                    }
                                } else if (i64 == 1936158820) {
                                    bn0Var10.E(12);
                                    if (bn0Var10.b() == 1936025959) {
                                        bn0Var9 = bn0Var10;
                                    }
                                }
                            }
                            if (bn0Var8 != null && bn0Var9 != null) {
                                bn0Var8.E(8);
                                int iB10 = bn0Var8.b() >> 24;
                                bn0Var8.G(4);
                                if ((iB10 & 255) == 1) {
                                    bn0Var8.G(4);
                                }
                                if (bn0Var8.b() != 1) {
                                    throw ra.b("Entry count in sbgp != 1 (unsupported).");
                                }
                                bn0Var9.E(8);
                                int iB11 = bn0Var9.b() >> 24;
                                bn0Var9.G(4);
                                int i65 = iB11 & 255;
                                long jP2 = i65 > 0 ? bn0Var9.P() : 0L;
                                if (i65 >= 2) {
                                    bn0Var9.G(4);
                                }
                                if (bn0Var9.P() != 1) {
                                    throw ra.b("Entry count in sgpd != 1 (unsupported).");
                                }
                                if (i65 > 0 && jP2 == 0) {
                                    bn0Var9.G(4);
                                }
                                bn0Var9.G(1);
                                int iK3 = bn0Var9.K();
                                int i66 = (iK3 & 240) >> 4;
                                int i67 = iK3 & 15;
                                if (bn0Var9.K() == 1) {
                                    int iK4 = bn0Var9.K();
                                    byte[] bArr4 = new byte[16];
                                    bn0Var9.H(bArr4, 0, 16);
                                    if (iK4 == 0) {
                                        int iK5 = bn0Var9.K();
                                        byte[] bArr5 = new byte[iK5];
                                        bn0Var9.H(bArr5, 0, iK5);
                                        bArr = bArr5;
                                    } else {
                                        bArr = null;
                                    }
                                    z6Var2.f15566k = true;
                                    z6Var2.f15568m = new y6(true, str2, iK4, bArr4, i66, i67, bArr);
                                }
                            }
                            int size5 = arrayList9.size();
                            for (int i68 = 0; i68 < size5; i68++) {
                                by0 by0Var5 = (by0) arrayList9.get(i68);
                                if (by0Var5.f12996b == 1970628964) {
                                    bn0 bn0Var11 = by0Var5.f6695c;
                                    bn0Var11.E(8);
                                    byte[] bArr6 = this.f11193h;
                                    bn0Var11.H(bArr6, 0, 16);
                                    if (Arrays.equals(bArr6, N)) {
                                        h(bn0Var11, 16, z6Var2);
                                    }
                                }
                            }
                            i14 = 8;
                        }
                    } else {
                        arrayList = arrayList8;
                        i12 = size3;
                        arrayList2 = arrayList3;
                        i13 = i39;
                        i14 = i24;
                    }
                    i39 = i13 + 1;
                    i24 = i14;
                    arrayList8 = arrayList;
                    size3 = i12;
                    arrayList3 = arrayList2;
                }
                kw1 kw1VarJ2 = j(arrayList3);
                if (kw1VarJ2 != null) {
                    int size6 = sparseArray.size();
                    for (int i69 = 0; i69 < size6; i69++) {
                        n6 n6Var3 = (n6) sparseArray.valueAt(i69);
                        x6 x6Var5 = n6Var3.f10784d.f6151a;
                        j6 j6Var6 = n6Var3.f10782b.f15557a;
                        String str3 = zr0.f15760a;
                        int i70 = j6Var6.f9284a;
                        y6[] y6VarArr2 = x6Var5.f14460n;
                        y6 y6Var2 = y6VarArr2 == null ? null : y6VarArr2[i70];
                        kw1 kw1VarA = kw1VarJ2.a(y6Var2 != null ? y6Var2.f14770b : null);
                        jy1 jy1Var2 = n6Var3.f10792m;
                        jy1Var2.getClass();
                        nx1 nx1Var2 = new nx1(jy1Var2);
                        nx1Var2.f11041r = kw1VarA;
                        jy1 jy1Var3 = new jy1(nx1Var2);
                        if (n6Var3.f10791l != null) {
                            n6Var3.f10791l = jy1Var3;
                        } else {
                            n6Var3.f10781a.b(jy1Var3);
                        }
                    }
                }
                if (this.f11208x != -9223372036854775807L) {
                    int size7 = sparseArray.size();
                    for (int i71 = 0; i71 < size7; i71++) {
                        n6 n6Var4 = (n6) sparseArray.valueAt(i71);
                        long j18 = this.f11208x;
                        int i72 = n6Var4.f10786f;
                        while (true) {
                            z6 z6Var3 = n6Var4.f10782b;
                            if (i72 >= z6Var3.f15561e || z6Var3.f15565i[i72] > j18) {
                                break;
                            }
                            if (z6Var3.j[i72]) {
                                n6Var4.f10789i = i72;
                            }
                            i72++;
                        }
                    }
                    this.f11208x = -9223372036854775807L;
                }
            } else if (!arrayDeque.isEmpty()) {
                ((rx0) arrayDeque.peek()).f12553e.add(rx0Var);
            }
        }
        a();
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final boolean c(q2 q2Var) {
        r71 r71VarJ;
        g3 g3VarF = bp1.F(q2Var, true);
        if (g3VarF != null) {
            r71VarJ = v61.j(g3VarF);
        } else {
            s61 s61Var = v61.f13811b;
            r71VarJ = r71.f12346e;
        }
        this.f11200p = r71VarJ;
        return g3VarF == null;
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final void d(r2 r2Var) {
        if ((this.f11187b & 32) == 0) {
            r2Var = new com.google.android.gms.common.api.internal.z(r2Var, this.f11186a);
        }
        this.G = r2Var;
        a();
        l3[] l3VarArr = new l3[2];
        this.H = l3VarArr;
        int i4 = 0;
        l3[] l3VarArr2 = (l3[]) zr0.o(l3VarArr, 0);
        this.H = l3VarArr2;
        for (l3 l3Var : l3VarArr2) {
            l3Var.b(O);
        }
        List list = this.f11188c;
        this.I = new l3[list.size()];
        int i10 = 100;
        while (i4 < this.I.length) {
            int i11 = i10 + 1;
            l3 l3VarB = this.G.b(i10, 3);
            l3VarB.b((jy1) list.get(i4));
            this.I[i4] = l3VarB;
            i4++;
            i10 = i11;
        }
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final void e(long j, long j10) {
        SparseArray sparseArray = this.f11189d;
        int size = sparseArray.size();
        for (int i4 = 0; i4 < size; i4++) {
            ((n6) sparseArray.valueAt(i4)).a();
        }
        this.f11197m.clear();
        this.f11207w = 0;
        ((PriorityQueue) this.f11198n.f6524e).clear();
        this.f11208x = j10;
        this.f11196l.clear();
        this.M = -1L;
        a();
    }

    /* JADX WARN: Code duplicated, block: B:109:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:410:0x08e5  */
    /* JADX WARN: Code duplicated, block: B:417:0x08fd  */
    /* JADX WARN: Code duplicated, block: B:420:0x0905  */
    /* JADX WARN: Code duplicated, block: B:422:0x090c  */
    /* JADX WARN: Code duplicated, block: B:423:0x0936  */
    /* JADX WARN: Code duplicated, block: B:425:0x0942  */
    /* JADX WARN: Code duplicated, block: B:432:0x0960  */
    /* JADX WARN: Code duplicated, block: B:440:0x098e  */
    /* JADX WARN: Code duplicated, block: B:442:0x0995 A[LOOP:2: B:441:0x0993->B:442:0x0995, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:445:0x09a8  */
    /* JADX WARN: Code duplicated, block: B:446:0x09b5  */
    /* JADX WARN: Code duplicated, block: B:448:0x09bd  */
    /* JADX WARN: Code duplicated, block: B:542:0x0ac7  */
    /* JADX WARN: Code duplicated, block: B:544:0x0ad5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:548:0x0b03  */
    /* JADX WARN: Code duplicated, block: B:549:0x0b07  */
    /* JADX WARN: Code duplicated, block: B:554:0x0b12  */
    /* JADX WARN: Code duplicated, block: B:563:0x05b5 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.p2
    public final int f(q2 q2Var, cf.e4 e4Var) throws ra {
        dl0 dl0Var;
        int i4;
        ArrayDeque arrayDeque;
        ba0 ba0Var;
        bn0 bn0Var;
        ArrayDeque arrayDeque2;
        String strM;
        String strM2;
        long jW;
        long jP;
        long j;
        long jW2;
        long j10;
        char c10;
        n6 n6Var;
        boolean z2;
        ArrayDeque arrayDeque3;
        ArrayDeque arrayDeque4;
        int i10;
        int iD;
        int i11;
        boolean z8;
        String strA0;
        int i12;
        int iD2;
        int i13;
        int i14;
        int i15;
        long j11;
        long j12;
        long jP2;
        long j13;
        long j14;
        long j15;
        long jZzn;
        int i16;
        int i17;
        long j16;
        long j17;
        int size;
        int i18;
        loop0: while (true) {
            cf.e4 e4Var2 = e4Var;
            while (true) {
                int i19 = this.f11201q;
                dl0Var = this.f11199o;
                i4 = this.f11187b;
                arrayDeque = this.f11196l;
                ba0Var = this.f11198n;
                bn0Var = this.f11194i;
                SparseArray sparseArray = this.f11189d;
                boolean z10 = true;
                if (i19 != 0) {
                    arrayDeque2 = this.f11197m;
                    if (i19 != 1) {
                        long j18 = Long.MAX_VALUE;
                        if (i19 != 2) {
                            c10 = 6;
                            int i20 = 2;
                            if (i19 == 5) {
                                bn0Var.y(16);
                                if (q2Var.j(bn0Var.f6617a, 0, 16, true)) {
                                    bn0Var.E(0);
                                    int iB = bn0Var.b();
                                    int iB2 = bn0Var.b();
                                    if (iB == 16 && iB2 == 1835430511) {
                                        bn0Var.G(4);
                                        long jP3 = bn0Var.P();
                                        long jZzo = q2Var.zzo() - jP3;
                                        if (jP3 <= 0 || jP3 > 2147483647L || jZzo < 0 || jZzo < this.M) {
                                            k(new t2(this.f11209y, this.M), e4Var2);
                                        } else {
                                            e4Var2.f3573a = jZzo;
                                            this.f11201q = 6;
                                        }
                                    } else {
                                        k(new t2(this.f11209y, this.M), e4Var2);
                                    }
                                } else {
                                    k(new t2(this.f11209y, this.M), e4Var2);
                                }
                                int i21 = this.f11201q;
                                if (i21 == 6 || i21 == 0) {
                                    return 1;
                                }
                            } else if (i19 != 6) {
                                n6Var = this.A;
                                if (n6Var != null) {
                                    z2 = true;
                                    break loop0;
                                }
                                int size2 = sparseArray.size();
                                int i22 = 0;
                                n6 n6Var2 = null;
                                while (i22 < size2) {
                                    n6 n6Var3 = (n6) sparseArray.valueAt(i22);
                                    boolean z11 = z10;
                                    boolean z12 = n6Var3.f10793n;
                                    z6 z6Var = n6Var3.f10782b;
                                    if (z12) {
                                        i13 = size2;
                                    } else {
                                        i13 = size2;
                                        if (n6Var3.f10786f != n6Var3.f10784d.f6152b) {
                                        }
                                        i22++;
                                        size2 = i13;
                                        z10 = z11;
                                    }
                                    if (!z12 || n6Var3.f10788h != z6Var.f15560d) {
                                        long j19 = !z12 ? n6Var3.f10784d.f6153c[n6Var3.f10786f] : z6Var.f15562f[n6Var3.f10788h];
                                        if (j19 < j18) {
                                            n6Var2 = n6Var3;
                                            j18 = j19;
                                        }
                                    }
                                    i22++;
                                    size2 = i13;
                                    z10 = z11;
                                }
                                z2 = z10;
                                if (n6Var2 != null) {
                                    int iZzn = (int) ((!n6Var2.f10793n ? n6Var2.f10784d.f6153c[n6Var2.f10786f] : n6Var2.f10782b.f15562f[n6Var2.f10788h]) - q2Var.zzn());
                                    if (iZzn < 0) {
                                        yv0.A("FragmentedMp4Extractor", "Ignoring negative offset to sample data.");
                                        iZzn = 0;
                                    }
                                    q2Var.e(iZzn);
                                    this.A = n6Var2;
                                    n6Var = n6Var2;
                                    break loop0;
                                }
                                int iZzn2 = (int) (this.f11206v - q2Var.zzn());
                                if (iZzn2 < 0) {
                                    throw ra.a(null, "Offset to end of mdat was negative.");
                                }
                                q2Var.e(iZzn2);
                                a();
                            } else {
                                long jZzo2 = q2Var.zzo() - q2Var.zzn();
                                bn0Var.y(8);
                                if (q2Var.l(bn0Var.f6617a, 0, 8, true)) {
                                    bn0Var.E(0);
                                    int iB3 = bn0Var.b();
                                    if (bn0Var.b() != 1835430497) {
                                        k(new t2(this.f11209y, this.M), e4Var2);
                                    } else {
                                        int i23 = (int) jZzo2;
                                        bn0 bn0Var2 = new bn0(i23);
                                        q2Var.d(bn0Var2.f6617a, 0, i23);
                                        bn0Var2.E(iB3 == 1 ? 16 : 8);
                                        SparseArray sparseArray2 = new SparseArray();
                                        SparseArray sparseArray3 = new SparseArray();
                                        while (bn0Var2.B() >= 8) {
                                            int i24 = bn0Var2.f6618b;
                                            long jP4 = bn0Var2.P();
                                            int iB4 = bn0Var2.b();
                                            if (jP4 == 1) {
                                                if (bn0Var2.B() < 8) {
                                                    break;
                                                }
                                                jP4 = bn0Var2.d();
                                            } else if (jP4 == 0) {
                                                jP4 = ((long) bn0Var2.f6619c) - ((long) i24);
                                            }
                                            int i25 = jP4 == 1 ? 16 : 8;
                                            if (jP4 < i25) {
                                                break;
                                            }
                                            long j20 = i24;
                                            if (jP4 > ((long) bn0Var2.f6619c) - j20) {
                                                break;
                                            }
                                            if (iB4 != 1952871009) {
                                                j11 = jP4;
                                                j12 = j20;
                                            } else if (jP4 < i25 + 16) {
                                                bn0Var2.E((int) (j20 + jP4));
                                            } else {
                                                int iB5 = bn0Var2.b();
                                                byte[] bArr = i6.f8926a;
                                                int i26 = iB5 >> 24;
                                                int iB6 = bn0Var2.b();
                                                n6 n6Var4 = (n6) sparseArray.get(iB6);
                                                if (n6Var4 == null) {
                                                    bn0Var2.E((int) (j20 + jP4));
                                                } else {
                                                    int i27 = i26 & 255;
                                                    long j21 = n6Var4.f10784d.f6151a.f14450c;
                                                    int iB7 = bn0Var2.b();
                                                    int i28 = iB7 >> 4;
                                                    int i29 = iB7 >> 2;
                                                    int i30 = iB7 & 3;
                                                    j11 = jP4;
                                                    long jP5 = bn0Var2.P();
                                                    int i31 = (i28 & 3) + 1;
                                                    j12 = j20;
                                                    int i32 = (i29 & 3) + 1;
                                                    int i33 = i30 + 1;
                                                    if (((i27 == 1 ? 16L : 8L) + ((long) i31) + ((long) i32) + ((long) i33)) * jP5 > bn0Var2.B()) {
                                                        bn0Var2.E((int) (j12 + j11));
                                                    } else {
                                                        int i34 = (int) jP5;
                                                        long[] jArr = new long[i34];
                                                        long[] jArr2 = new long[i34];
                                                        int i35 = 0;
                                                        while (i35 < i34) {
                                                            int i36 = i31;
                                                            if (i27 == 1) {
                                                                jP2 = bn0Var2.j();
                                                                i27 = 1;
                                                            } else {
                                                                jP2 = bn0Var2.P();
                                                            }
                                                            long j22 = jP2;
                                                            long j23 = i27 == 1 ? bn0Var2.j() : bn0Var2.P();
                                                            bn0Var2.G(i36 + i32 + i33);
                                                            jArr[i35] = zr0.w(j22, 1000000L, j21, RoundingMode.DOWN);
                                                            jArr2[i35] = j23;
                                                            i35++;
                                                            i31 = i36;
                                                            i27 = i27;
                                                        }
                                                        sparseArray2.put(iB6, jArr);
                                                        sparseArray3.put(iB6, jArr2);
                                                    }
                                                }
                                            }
                                            bn0Var2.E((int) (j12 + j11));
                                        }
                                        if (sparseArray2.size() == 0) {
                                            k(new t2(this.f11209y, this.M), e4Var2);
                                        } else {
                                            int iKeyAt = -1;
                                            int i37 = -1;
                                            int i38 = 0;
                                            while (i38 < sparseArray2.size()) {
                                                int iKeyAt2 = sparseArray2.keyAt(i38);
                                                n6 n6Var5 = (n6) sparseArray.get(iKeyAt2);
                                                if (n6Var5 != null) {
                                                    int i39 = n6Var5.f10784d.f6151a.f14449b;
                                                    if (iKeyAt != -1) {
                                                        i15 = iKeyAt;
                                                    } else if (i39 == i20) {
                                                        iKeyAt = iKeyAt2;
                                                    } else {
                                                        i15 = -1;
                                                    }
                                                    if (i37 == -1) {
                                                        i37 = i39 == 1 ? iKeyAt2 : -1;
                                                    }
                                                    iKeyAt = i15;
                                                }
                                                i38++;
                                                i20 = 2;
                                            }
                                            if (iKeyAt != -1) {
                                                i14 = iKeyAt;
                                            } else if (i37 != -1) {
                                                i14 = i37;
                                            } else {
                                                iKeyAt = sparseArray2.keyAt(0);
                                                i14 = iKeyAt;
                                            }
                                            k(new m6(sparseArray2, sparseArray3, this.f11209y, this.M, i14), e4Var2);
                                        }
                                    }
                                } else {
                                    k(new t2(this.f11209y, this.M), e4Var2);
                                }
                                if (this.f11201q == 0) {
                                    return 1;
                                }
                            }
                        } else {
                            int size3 = sparseArray.size();
                            n6 n6Var6 = null;
                            for (int i40 = 0; i40 < size3; i40++) {
                                z6 z6Var2 = ((n6) sparseArray.valueAt(i40)).f10782b;
                                if (z6Var2.f15570o) {
                                    long j24 = z6Var2.f15559c;
                                    if (j24 < j18) {
                                        n6Var6 = (n6) sparseArray.valueAt(i40);
                                        j18 = j24;
                                    }
                                }
                            }
                            if (n6Var6 == null) {
                                this.f11201q = 3;
                            } else {
                                int iZzn3 = (int) (j18 - q2Var.zzn());
                                if (iZzn3 < 0) {
                                    throw ra.a(null, "Offset to encryption data was negative.");
                                }
                                q2Var.e(iZzn3);
                                z6 z6Var3 = n6Var6.f10782b;
                                bn0 bn0Var3 = z6Var3.f15569n;
                                q2Var.d(bn0Var3.f6617a, 0, bn0Var3.f6619c);
                                bn0Var3.E(0);
                                z6Var3.f15570o = false;
                            }
                        }
                    }
                } else {
                    int i41 = this.f11204t;
                    bn0 bn0Var4 = this.f11195k;
                    if (i41 == 0) {
                        if (!q2Var.j(bn0Var4.f6617a, 0, 8, true)) {
                            long j25 = this.L;
                            if (j25 == -1) {
                                ba0Var.v(0);
                                return -1;
                            }
                            e4Var.f3573a = j25;
                            this.L = -1L;
                            this.G.A(dl0Var.l());
                            this.K = true;
                            return 1;
                        }
                        this.f11204t = 8;
                        bn0Var4.E(0);
                        this.f11203s = bn0Var4.P();
                        this.f11202r = bn0Var4.b();
                    }
                    long j26 = this.f11203s;
                    if (j26 == 1) {
                        q2Var.d(bn0Var4.f6617a, 8, 8);
                        this.f11204t += 8;
                        this.f11203s = bn0Var4.j();
                    } else {
                        if (j26 == 0) {
                            long jZzo3 = q2Var.zzo();
                            if (jZzo3 == -1) {
                                jZzo3 = !arrayDeque.isEmpty() ? ((rx0) arrayDeque.peek()).f12551c : -1L;
                            }
                            if (jZzo3 != -1) {
                                this.f11203s = (jZzo3 - q2Var.zzn()) + ((long) this.f11204t);
                            }
                        }
                        j13 = this.f11203s;
                        int i42 = this.f11204t;
                        j14 = i42;
                        if (j13 >= j14) {
                            j15 = j14;
                        } else {
                            if (this.f11202r == 1718773093 || i42 != 8) {
                                throw ra.b("Atom size less than header length (unsupported).");
                            }
                            this.f11203s = j14;
                            j13 = j14;
                            j15 = j13;
                        }
                        if (this.L != r11) {
                            if (this.f11202r == 1936286840) {
                                bn0Var.y((int) j13);
                                System.arraycopy(bn0Var4.f6617a, 0, bn0Var.f6617a, 0, 8);
                                q2Var.d(bn0Var.f6617a, 8, (int) (this.f11203s - ((long) this.f11204t)));
                                dl0Var.d((j2) i(q2Var.zzm(), bn0Var).second);
                            } else {
                                q2Var.h((int) (j13 - j15), true);
                            }
                            a();
                        } else {
                            jZzn = q2Var.zzn() - j15;
                            i16 = this.f11202r;
                            if ((i16 == 1836019558 && i16 != 1835295092) || this.J) {
                                if (this.f11202r == 1836019558) {
                                    size = sparseArray.size();
                                    for (i18 = 0; i18 < size; i18++) {
                                        z6 z6Var4 = ((n6) sparseArray.valueAt(i18)).f10782b;
                                        z6Var4.f15559c = jZzn;
                                        z6Var4.f15558b = jZzn;
                                    }
                                }
                                i17 = this.f11202r;
                                if (i17 == 1835295092) {
                                    this.A = null;
                                    this.f11206v = jZzn + this.f11203s;
                                    this.f11201q = 2;
                                } else if (i17 != 1836019574) {
                                    long jZzn2 = q2Var.zzn();
                                    j16 = this.f11203s;
                                    long j27 = jZzn2 + j16;
                                    if (j16 != this.f11204t) {
                                        bn0Var.y(8);
                                        q2Var.i(bn0Var.f6617a, 0, 8);
                                        i6.e(bn0Var);
                                        q2Var.e(bn0Var.f6618b);
                                        q2Var.zzl();
                                    }
                                    j17 = j27 - 8;
                                    arrayDeque.push(new rx0(this.f11202r, j17));
                                    if (this.f11203s == this.f11204t) {
                                        b(j17);
                                    } else {
                                        a();
                                    }
                                } else {
                                    long jZzn3 = q2Var.zzn();
                                    j16 = this.f11203s;
                                    long j28 = jZzn3 + j16;
                                    if (j16 != this.f11204t) {
                                        bn0Var.y(8);
                                        q2Var.i(bn0Var.f6617a, 0, 8);
                                        i6.e(bn0Var);
                                        q2Var.e(bn0Var.f6618b);
                                        q2Var.zzl();
                                    }
                                    j17 = j28 - 8;
                                    arrayDeque.push(new rx0(this.f11202r, j17));
                                    if (this.f11203s == this.f11204t) {
                                        b(j17);
                                    } else {
                                        a();
                                    }
                                }
                            } else if (q2Var.zzo() == r11 && this.M == -1 && (i4 & 512) != 0) {
                                this.M = jZzn;
                                e4Var.f3573a = q2Var.zzo() - 16;
                                this.f11201q = 5;
                            } else {
                                this.G.A(new t2(this.f11209y, jZzn));
                                this.J = true;
                                if (this.f11202r == 1836019558) {
                                    size = sparseArray.size();
                                    while (i18 < size) {
                                        z6 z6Var5 = ((n6) sparseArray.valueAt(i18)).f10782b;
                                        z6Var5.f15559c = jZzn;
                                        z6Var5.f15558b = jZzn;
                                    }
                                }
                                i17 = this.f11202r;
                                if (i17 == 1835295092) {
                                    this.A = null;
                                    this.f11206v = jZzn + this.f11203s;
                                    this.f11201q = 2;
                                } else if (i17 != 1836019574 || i17 == 1953653099 || i17 == 1835297121 || i17 == 1835626086 || i17 == 1937007212 || i17 == 1836019558 || i17 == 1953653094 || i17 == 1836475768 || i17 == 1701082227 || i17 == 1835365473) {
                                    long jZzn4 = q2Var.zzn();
                                    j16 = this.f11203s;
                                    long j29 = jZzn4 + j16;
                                    if (j16 != this.f11204t && i17 == 1835365473) {
                                        bn0Var.y(8);
                                        q2Var.i(bn0Var.f6617a, 0, 8);
                                        i6.e(bn0Var);
                                        q2Var.e(bn0Var.f6618b);
                                        q2Var.zzl();
                                    }
                                    j17 = j29 - 8;
                                    arrayDeque.push(new rx0(this.f11202r, j17));
                                    if (this.f11203s == this.f11204t) {
                                        b(j17);
                                    } else {
                                        a();
                                    }
                                } else if (i17 == 1751411826 || i17 == 1835296868 || i17 == 1836476516 || i17 == 1936286840 || i17 == 1937011556 || i17 == 1937011827 || i17 == 1668576371 || i17 == 1937011555 || i17 == 1937011578 || i17 == 1937013298 || i17 == 1937007471 || i17 == 1668232756 || i17 == 1937011571 || i17 == 1952867444 || i17 == 1952868452 || i17 == 1953196132 || i17 == 1953654136 || i17 == 1953658222 || i17 == 1886614376 || i17 == 1935763834 || i17 == 1935763823 || i17 == 1936027235 || i17 == 1970628964 || i17 == 1935828848 || i17 == 1936158820 || i17 == 1701606260 || i17 == 1835362404 || i17 == 1701671783 || i17 == 1969517665 || i17 == 1801812339 || i17 == 1768715124) {
                                    if (this.f11204t != 8) {
                                        throw ra.b("Leaf atom defines extended atom size (unsupported).");
                                    }
                                    if (this.f11203s > 2147483647L) {
                                        throw ra.b("Leaf atom with length > 2147483647 (unsupported).");
                                    }
                                    bn0 bn0Var5 = new bn0((int) this.f11203s);
                                    System.arraycopy(bn0Var4.f6617a, 0, bn0Var5.f6617a, 0, 8);
                                    this.f11205u = bn0Var5;
                                    this.f11201q = 1;
                                } else {
                                    if (this.f11203s > 2147483647L) {
                                        throw ra.b("Skipping atom with length > 2147483647 (unsupported).");
                                    }
                                    this.f11205u = null;
                                    this.f11201q = 1;
                                }
                            }
                        }
                        if (this.f11201q == 5) {
                            return 1;
                        }
                        e4Var2 = e4Var;
                    }
                    j13 = this.f11203s;
                    int i43 = this.f11204t;
                    j14 = i43;
                    if (j13 >= j14) {
                        if (this.f11202r == 1718773093) {
                        }
                        throw ra.b("Atom size less than header length (unsupported).");
                    }
                    j15 = j14;
                    if (this.L != r11) {
                        if (this.f11202r == 1936286840) {
                            bn0Var.y((int) j13);
                            System.arraycopy(bn0Var4.f6617a, 0, bn0Var.f6617a, 0, 8);
                            q2Var.d(bn0Var.f6617a, 8, (int) (this.f11203s - ((long) this.f11204t)));
                            dl0Var.d((j2) i(q2Var.zzm(), bn0Var).second);
                        } else {
                            q2Var.h((int) (j13 - j15), true);
                        }
                        a();
                    } else {
                        jZzn = q2Var.zzn() - j15;
                        i16 = this.f11202r;
                        if (i16 == 1836019558) {
                            if (q2Var.zzo() == r11) {
                            }
                            this.G.A(new t2(this.f11209y, jZzn));
                            this.J = true;
                            if (this.f11202r == 1836019558) {
                                size = sparseArray.size();
                                while (i18 < size) {
                                    z6 z6Var6 = ((n6) sparseArray.valueAt(i18)).f10782b;
                                    z6Var6.f15559c = jZzn;
                                    z6Var6.f15558b = jZzn;
                                }
                            }
                            i17 = this.f11202r;
                            if (i17 == 1835295092) {
                                this.A = null;
                                this.f11206v = jZzn + this.f11203s;
                                this.f11201q = 2;
                            } else if (i17 != 1836019574) {
                                long jZzn5 = q2Var.zzn();
                                j16 = this.f11203s;
                                long j210 = jZzn5 + j16;
                                if (j16 != this.f11204t) {
                                    bn0Var.y(8);
                                    q2Var.i(bn0Var.f6617a, 0, 8);
                                    i6.e(bn0Var);
                                    q2Var.e(bn0Var.f6618b);
                                    q2Var.zzl();
                                }
                                j17 = j210 - 8;
                                arrayDeque.push(new rx0(this.f11202r, j17));
                                if (this.f11203s == this.f11204t) {
                                    b(j17);
                                } else {
                                    a();
                                }
                            } else {
                                long jZzn6 = q2Var.zzn();
                                j16 = this.f11203s;
                                long j211 = jZzn6 + j16;
                                if (j16 != this.f11204t) {
                                    bn0Var.y(8);
                                    q2Var.i(bn0Var.f6617a, 0, 8);
                                    i6.e(bn0Var);
                                    q2Var.e(bn0Var.f6618b);
                                    q2Var.zzl();
                                }
                                j17 = j211 - 8;
                                arrayDeque.push(new rx0(this.f11202r, j17));
                                if (this.f11203s == this.f11204t) {
                                    b(j17);
                                } else {
                                    a();
                                }
                            }
                        } else {
                            if (q2Var.zzo() == r11) {
                            }
                            this.G.A(new t2(this.f11209y, jZzn));
                            this.J = true;
                            if (this.f11202r == 1836019558) {
                                size = sparseArray.size();
                                while (i18 < size) {
                                    z6 z6Var7 = ((n6) sparseArray.valueAt(i18)).f10782b;
                                    z6Var7.f15559c = jZzn;
                                    z6Var7.f15558b = jZzn;
                                }
                            }
                            i17 = this.f11202r;
                            if (i17 == 1835295092) {
                                this.A = null;
                                this.f11206v = jZzn + this.f11203s;
                                this.f11201q = 2;
                            } else if (i17 != 1836019574) {
                                long jZzn7 = q2Var.zzn();
                                j16 = this.f11203s;
                                long j212 = jZzn7 + j16;
                                if (j16 != this.f11204t) {
                                    bn0Var.y(8);
                                    q2Var.i(bn0Var.f6617a, 0, 8);
                                    i6.e(bn0Var);
                                    q2Var.e(bn0Var.f6618b);
                                    q2Var.zzl();
                                }
                                j17 = j212 - 8;
                                arrayDeque.push(new rx0(this.f11202r, j17));
                                if (this.f11203s == this.f11204t) {
                                    b(j17);
                                } else {
                                    a();
                                }
                            } else {
                                long jZzn8 = q2Var.zzn();
                                j16 = this.f11203s;
                                long j213 = jZzn8 + j16;
                                if (j16 != this.f11204t) {
                                    bn0Var.y(8);
                                    q2Var.i(bn0Var.f6617a, 0, 8);
                                    i6.e(bn0Var);
                                    q2Var.e(bn0Var.f6618b);
                                    q2Var.zzl();
                                }
                                j17 = j213 - 8;
                                arrayDeque.push(new rx0(this.f11202r, j17));
                                if (this.f11203s == this.f11204t) {
                                    b(j17);
                                } else {
                                    a();
                                }
                            }
                        }
                    }
                    if (this.f11201q == 5) {
                        return 1;
                    }
                    e4Var2 = e4Var;
                }
            }
            long j30 = this.f11203s - ((long) this.f11204t);
            bn0 bn0Var6 = this.f11205u;
            int i44 = (int) j30;
            if (bn0Var6 != null) {
                q2Var.d(bn0Var6.f6617a, 8, i44);
                int i45 = this.f11202r;
                by0 by0Var = new by0(i45, bn0Var6);
                if (!arrayDeque.isEmpty()) {
                    ((rx0) arrayDeque.peek()).f12552d.add(by0Var);
                } else if (i45 == 1936286840) {
                    Pair pairI = i(q2Var.zzn(), bn0Var6);
                    dl0Var.d((j2) pairI.second);
                    this.f11210z = ((Long) pairI.first).longValue();
                    if (!this.K) {
                        this.G.A(((LinkedHashMap) dl0Var.f7314b).size() == 1 ? (c3) pairI.second : dl0Var.l());
                        this.J = true;
                    }
                } else if (i45 == 1701671783 && this.H.length != 0) {
                    bn0Var6.E(8);
                    int iB8 = bn0Var6.b();
                    byte[] bArr2 = i6.f8926a;
                    int i46 = (iB8 >> 24) & 255;
                    if (i46 == 0) {
                        strM = bn0Var6.m();
                        strM.getClass();
                        strM2 = bn0Var6.m();
                        strM2.getClass();
                        long jP6 = bn0Var6.P();
                        long jP7 = bn0Var6.P();
                        RoundingMode roundingMode = RoundingMode.DOWN;
                        long jW3 = zr0.w(jP7, 1000000L, jP6, roundingMode);
                        long j31 = this.f11210z;
                        long j32 = j31 != -9223372036854775807L ? j31 + jW3 : -9223372036854775807L;
                        jW = zr0.w(bn0Var6.P(), 1000L, jP6, roundingMode);
                        jP = bn0Var6.P();
                        long j33 = j32;
                        j = jW3;
                        jW2 = j33;
                        j10 = -9223372036854775807L;
                    } else if (i46 != 1) {
                        a4.a.s(new StringBuilder(String.valueOf(i46).length() + 35), "Skipping unsupported emsg version: ", i46, "FragmentedMp4Extractor");
                    } else {
                        long jP8 = bn0Var6.P();
                        long j34 = bn0Var6.j();
                        RoundingMode roundingMode2 = RoundingMode.DOWN;
                        jW2 = zr0.w(j34, 1000000L, jP8, roundingMode2);
                        long jW4 = zr0.w(bn0Var6.P(), 1000L, jP8, roundingMode2);
                        long jP9 = bn0Var6.P();
                        strM = bn0Var6.m();
                        strM.getClass();
                        strM2 = bn0Var6.m();
                        strM2.getClass();
                        j10 = -9223372036854775807L;
                        jP = jP9;
                        jW = jW4;
                        j = -9223372036854775807L;
                    }
                    byte[] bArr3 = new byte[bn0Var6.B()];
                    bn0Var6.H(bArr3, 0, bn0Var6.B());
                    oa0 oa0Var = this.j;
                    ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) oa0Var.f11258b;
                    byteArrayOutputStream.reset();
                    try {
                        DataOutputStream dataOutputStream = (DataOutputStream) oa0Var.f11259c;
                        dataOutputStream.writeBytes(strM);
                        dataOutputStream.writeByte(0);
                        dataOutputStream.writeBytes(strM2);
                        dataOutputStream.writeByte(0);
                        dataOutputStream.writeLong(jW);
                        dataOutputStream.writeLong(jP);
                        dataOutputStream.write(bArr3);
                        dataOutputStream.flush();
                        bn0 bn0Var7 = new bn0(byteArrayOutputStream.toByteArray());
                        int iB9 = bn0Var7.B();
                        for (l3 l3Var : this.H) {
                            bn0Var7.E(0);
                            l3Var.a(iB9, bn0Var7);
                        }
                        if (jW2 == j10) {
                            arrayDeque2.addLast(new l6(iB9, j, true));
                            this.f11207w += iB9;
                        } else if (arrayDeque2.isEmpty()) {
                            for (l3 l3Var2 : this.H) {
                                l3Var2.e(jW2, 1, iB9, 0, null);
                            }
                        } else {
                            arrayDeque2.addLast(new l6(iB9, jW2, false));
                            this.f11207w += iB9;
                        }
                    } catch (IOException e10) {
                        throw new RuntimeException(e10);
                    }
                }
            } else {
                q2Var.e(i44);
            }
            b(q2Var.zzn());
        }
        l3 l3Var3 = n6Var.f10781a;
        z6 z6Var8 = n6Var.f10782b;
        if (this.f11201q == 3) {
            this.B = !n6Var.f10793n ? n6Var.f10784d.f6154d[n6Var.f10786f] : z6Var8.f15564h[n6Var.f10786f];
            String str = n6Var.f10784d.f6151a.f14454g.f9560o;
            this.E = !((!Objects.equals(str, MimeTypes.VIDEO_H264) ? !(!Objects.equals(str, MimeTypes.VIDEO_H265) || (i4 & 128) == 0) : (i4 & 64) != 0) ? false : z2);
            if (n6Var.f10786f < n6Var.f10789i) {
                q2Var.e(this.B);
                y6 y6VarE = n6Var.e();
                if (y6VarE != null) {
                    bn0 bn0Var8 = z6Var8.f15569n;
                    int i47 = y6VarE.f14772d;
                    if (i47 != 0) {
                        bn0Var8.G(i47);
                    }
                    int i48 = n6Var.f10786f;
                    if (z6Var8.f15566k && z6Var8.f15567l[i48]) {
                        bn0Var8.G(bn0Var8.L() * 6);
                    }
                }
                if (!n6Var.c()) {
                    this.A = null;
                }
                this.f11201q = 3;
                return 0;
            }
            if (n6Var.f10784d.f6151a.f14455h == z2) {
                this.B -= 8;
                q2Var.e(8);
            }
            if ("audio/ac4".equals(n6Var.f10784d.f6151a.f14454g.f9560o)) {
                this.C = n6Var.d(this.B, 7);
                s80.G(this.B, bn0Var);
                l3Var3.a(7, bn0Var);
                iD2 = this.C + 7;
                this.C = iD2;
                i12 = 0;
            } else {
                i12 = 0;
                iD2 = n6Var.d(this.B, 0);
                this.C = iD2;
            }
            this.B += iD2;
            this.f11201q = 4;
            this.D = i12;
        }
        a7 a7Var = n6Var.f10784d;
        x6 x6Var = a7Var.f6151a;
        long j35 = !n6Var.f10793n ? a7Var.f6156f[n6Var.f10786f] : z6Var8.f15565i[n6Var.f10786f];
        int i49 = x6Var.f14457k;
        jy1 jy1Var = x6Var.f14454g;
        if (i49 == 0) {
            arrayDeque3 = arrayDeque2;
            jy1 jy1Var2 = n6Var.f10791l;
            if (jy1Var2 != null && yv0.k(jy1Var.f9560o)) {
                jy1 jy1VarO = yv0.O(q2Var, this.B, n6Var.f10792m);
                n6Var.f10792m = jy1VarO;
                jy1VarO.getClass();
                nx1 nx1Var = new nx1(jy1VarO);
                nx1Var.f11041r = jy1Var2.f9564s;
                l3Var3.b(new jy1(nx1Var));
                n6Var.f10791l = null;
            }
            while (true) {
                int i50 = this.C;
                int i51 = this.B;
                if (i50 >= i51) {
                    break;
                }
                this.C += l3Var3.d(q2Var, i51 - i50, false);
            }
        } else {
            bn0 bn0Var9 = this.f11191f;
            byte[] bArr4 = bn0Var9.f6617a;
            bArr4[0] = 0;
            bArr4[1] = 0;
            bArr4[2] = 0;
            int i52 = 4 - i49;
            while (true) {
                int i53 = i49;
                if (this.C >= this.B) {
                    arrayDeque3 = arrayDeque2;
                    break;
                }
                int i54 = this.D;
                if (i54 == 0) {
                    if (this.I.length > 0 || !this.E) {
                        int iX = iz.x(jy1Var);
                        if (i53 + iX > this.B - this.C) {
                            i11 = 0;
                        } else {
                            i11 = iX;
                        }
                    } else {
                        i11 = 0;
                    }
                    q2Var.d(bArr4, i52, i53 + i11);
                    bn0Var9.E(0);
                    int iB10 = bn0Var9.b();
                    if (iB10 < 0) {
                        throw ra.a(null, "Invalid NAL length");
                    }
                    this.D = iB10 - i11;
                    bn0 bn0Var10 = this.f11190e;
                    i10 = i52;
                    bn0Var10.E(0);
                    l3Var3.a(4, bn0Var10);
                    this.C += 4;
                    this.B += i10;
                    if (this.I.length <= 0 || i11 <= 0 || (strA0 = iz.a0(jy1Var)) == null) {
                        arrayDeque4 = arrayDeque2;
                    } else {
                        int iHashCode = strA0.hashCode();
                        arrayDeque4 = arrayDeque2;
                        if (iHashCode == -1662541442 ? !(!strA0.equals(MimeTypes.VIDEO_H265) || ((bArr4[4] & 126) >> 1) != 39) : !(iHashCode == 1331836730 ? !strA0.equals(MimeTypes.VIDEO_H264) || (bArr4[4] & 31) != c10 : iHashCode != 1331856911 || !strA0.equals("video/vvc") || ((bArr4[5] & 248) >> 3) != 23)) {
                            z8 = true;
                        }
                        this.F = z8;
                        l3Var3.a(i11, bn0Var9);
                        this.C += i11;
                        if (i11 <= 0 && !this.E && iz.E(bArr4, i11, jy1Var)) {
                            this.E = true;
                        }
                    }
                    z8 = false;
                    this.F = z8;
                    l3Var3.a(i11, bn0Var9);
                    this.C += i11;
                    if (i11 <= 0) {
                    }
                } else {
                    arrayDeque4 = arrayDeque2;
                    i10 = i52;
                    if (this.F) {
                        bn0 bn0Var11 = this.f11192g;
                        bn0Var11.y(i54);
                        q2Var.d(bn0Var11.f6617a, 0, this.D);
                        l3Var3.a(this.D, bn0Var11);
                        int i55 = this.D;
                        int iC = iz.c(bn0Var11.f6619c, bn0Var11.f6617a);
                        bn0Var11.E(0);
                        bn0Var11.C(iC);
                        int i56 = jy1Var.f9562q;
                        if (i56 == -1) {
                            if (ba0Var.f6520a != 0) {
                                ba0Var.t(0);
                            }
                        } else if (ba0Var.f6520a != i56) {
                            ba0Var.t(i56);
                        }
                        ba0Var.u(j35, bn0Var11);
                        if ((n6Var.b() & 4) != 0) {
                            ba0Var.v(0);
                        }
                        iD = i55;
                    } else {
                        iD = l3Var3.d(q2Var, i54, false);
                    }
                    this.C += iD;
                    this.D -= iD;
                }
                i52 = i10;
                i49 = i53;
                arrayDeque2 = arrayDeque4;
                c10 = 6;
            }
        }
        int iB11 = n6Var.b();
        if (!this.E) {
            iB11 |= 67108864;
        }
        int i57 = iB11;
        y6 y6VarE2 = n6Var.e();
        long j36 = j35;
        l3Var3.e(j36, i57, this.B, 0, y6VarE2 != null ? y6VarE2.f14771c : null);
        while (!arrayDeque3.isEmpty()) {
            l6 l6Var = (l6) arrayDeque3.removeFirst();
            int i58 = this.f11207w;
            int i59 = l6Var.f10044c;
            this.f11207w = i58 - i59;
            long j37 = l6Var.f10042a;
            if (l6Var.f10043b) {
                j37 += j36;
            }
            long j38 = j37;
            for (l3 l3Var4 : this.H) {
                l3Var4.e(j38, 1, i59, this.f11207w, null);
            }
        }
        if (!n6Var.c()) {
            this.A = null;
        }
        this.f11201q = 3;
        return 0;
    }

    public final void k(c3 c3Var, cf.e4 e4Var) {
        this.G.A(c3Var);
        this.J = true;
        e4Var.f3573a = this.M;
        a();
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final /* synthetic */ List zzb() {
        return this.f11200p;
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final void zzf() {
    }
}
