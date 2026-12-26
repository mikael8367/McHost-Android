package com.google.android.gms.internal.ads;

import com.unity3d.services.core.device.MimeTypes;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s6 implements p2 {
    public static final /* synthetic */ int G = 0;
    public int A;
    public long B;
    public r2 C;
    public r6[] D;
    public long[][] E;
    public int F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p7 f12666a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f12667b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final bn0 f12668c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final bn0 f12669d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final bn0 f12670e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final bn0 f12671f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayDeque f12672g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final v6 f12673h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f12674i;
    public final ArrayList j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f12675k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public r71 f12676l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f12677m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f12678n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f12679o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f12680p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public bn0 f12681q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f12682r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f12683s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f12684t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f12685u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f12686v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f12687w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f12688x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f12689y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f12690z;

    static {
        int i4 = r41.O;
    }

    public s6() {
        this(p7.f11546n, 16);
    }

    /* JADX WARN: Code duplicated, block: B:158:0x0319  */
    /* JADX WARN: Code duplicated, block: B:159:0x0329  */
    /* JADX WARN: Code duplicated, block: B:161:0x032e  */
    /* JADX WARN: Code duplicated, block: B:168:0x0345  */
    /* JADX WARN: Code duplicated, block: B:170:0x034a  */
    /* JADX WARN: Code duplicated, block: B:173:0x0369  */
    /* JADX WARN: Code duplicated, block: B:175:0x036f  */
    /* JADX WARN: Code duplicated, block: B:179:0x037c  */
    /* JADX WARN: Code duplicated, block: B:181:0x0384  */
    /* JADX WARN: Code duplicated, block: B:184:0x0396 A[LOOP:8: B:180:0x0382->B:184:0x0396, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:185:0x0399 A[EDGE_INSN: B:185:0x0399->B:186:0x039d BREAK  A[LOOP:8: B:180:0x0382->B:184:0x0396], PHI: r31
      0x0399: PHI (r31v1 java.util.ArrayList) = (r31v0 java.util.ArrayList), (r31v2 java.util.ArrayList) binds: [B:178:0x037a, B:276:0x0399] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:187:0x039f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:188:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:193:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:195:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:197:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:248:0x007a A[EDGE_INSN: B:248:0x007a->B:27:0x007a BREAK  A[LOOP:1: B:14:0x0046->B:25:0x0073], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x0073 A[LOOP:1: B:14:0x0046->B:25:0x0073, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:276:0x0399 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:277:0x0394 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x00ae  */
    public final void a(long j) {
        long j10;
        ArrayList arrayList;
        d8 d8VarD;
        d8 d8VarB;
        ArrayList arrayList2;
        int i4;
        int i10;
        ArrayList arrayList3;
        int i11;
        long j11;
        int i12;
        d8 d8Var;
        ArrayList arrayList4;
        d8 d8Var2;
        d8 d8Var3;
        String str;
        jy1 jy1Var;
        boolean z2;
        int i13;
        ArrayList arrayList5;
        boolean z8;
        r6 r6Var;
        int size;
        ArrayList arrayList6;
        int size2;
        int i14;
        Object obj;
        int i15;
        int i16;
        int i17;
        int i18;
        m7 m7Var;
        m7 m7Var2;
        int i19;
        while (true) {
            ArrayDeque arrayDeque = this.f12672g;
            if (arrayDeque.isEmpty() || ((rx0) arrayDeque.peek()).f12551c != j) {
                break;
            }
            rx0 rx0Var = (rx0) arrayDeque.pop();
            if (rx0Var.f12996b == 1836019574) {
                rx0 rx0VarK = rx0Var.k(1835365473);
                ArrayList arrayList7 = new ArrayList();
                int i20 = 1;
                if (rx0VarK != null) {
                    d8VarD = i6.d(rx0VarK);
                    if (this.f12689y) {
                        d8VarD.getClass();
                        m7[] m7VarArr = d8VarD.f7181a;
                        int length = m7VarArr.length;
                        int i21 = 0;
                        while (true) {
                            if (i21 >= length) {
                                j10 = 0;
                                m7Var = null;
                                break;
                            }
                            m7 m7Var3 = m7VarArr[i21];
                            if (zw0.class.isAssignableFrom(m7Var3.getClass())) {
                                m7Var = (m7) zw0.class.cast(m7Var3);
                                j10 = 0;
                                if (!((zw0) m7Var).f15806a.equals("auxiliary.tracks.interleaved")) {
                                }
                                if (m7Var != null) {
                                    break;
                                } else {
                                    i21++;
                                }
                            } else {
                                j10 = 0;
                            }
                            m7Var = null;
                            if (m7Var != null) {
                                break;
                                break;
                            }
                            i21++;
                        }
                        zw0 zw0Var = (zw0) m7Var;
                        if (zw0Var != null && zw0Var.f15807b[0] == 0) {
                            this.B = j10 + 16;
                        }
                        int length2 = m7VarArr.length;
                        int i22 = 0;
                        while (true) {
                            if (i22 >= length2) {
                                m7Var2 = null;
                                break;
                            }
                            m7 m7Var4 = m7VarArr[i22];
                            if (zw0.class.isAssignableFrom(m7Var4.getClass())) {
                                m7Var2 = (m7) zw0.class.cast(m7Var4);
                                if (!((zw0) m7Var2).f15806a.equals("auxiliary.tracks.map")) {
                                    m7Var2 = null;
                                }
                            } else {
                                m7Var2 = null;
                            }
                            if (m7Var2 != null) {
                                break;
                            } else {
                                i22++;
                            }
                        }
                        zw0 zw0Var2 = (zw0) m7Var2;
                        zw0Var2.getClass();
                        ArrayList arrayListB = zw0Var2.b();
                        ArrayList arrayList8 = new ArrayList(arrayListB.size());
                        for (int i23 = 0; i23 < arrayListB.size(); i23++) {
                            int iIntValue = ((Integer) arrayListB.get(i23)).intValue();
                            if (iIntValue == 0) {
                                i19 = 1;
                            } else if (iIntValue != 1) {
                                i19 = 3;
                                if (iIntValue != 2) {
                                    i19 = iIntValue != 3 ? 0 : 4;
                                }
                            } else {
                                i19 = 2;
                            }
                            arrayList8.add(Integer.valueOf(i19));
                        }
                        arrayList = arrayList8;
                    } else {
                        j10 = 0;
                        arrayList = arrayList7;
                    }
                } else {
                    j10 = 0;
                    arrayList = arrayList7;
                    d8VarD = null;
                }
                ArrayList arrayList9 = new ArrayList();
                int i24 = this.F;
                x2 x2Var = new x2();
                by0 by0VarJ = rx0Var.j(1969517665);
                if (by0VarJ != null) {
                    d8VarB = i6.b(by0VarJ);
                    x2Var.a(d8VarB);
                } else {
                    d8VarB = null;
                }
                by0 by0VarJ2 = rx0Var.j(1836476516);
                by0VarJ2.getClass();
                boolean z10 = 1 == i24;
                d8 d8Var4 = d8VarB;
                d8 d8Var5 = new d8(i6.c(by0VarJ2.f6695c));
                ArrayList arrayListA = i6.a(rx0Var, x2Var, -9223372036854775807L, null, false, z10, new k6(i20));
                if (this.f12689y) {
                    boolean z11 = arrayList.size() == arrayListA.size();
                    Locale locale = Locale.US;
                    iz.P(com.google.android.recaptcha.internal.a.i(arrayList.size(), arrayListA.size(), "The number of auxiliary track types from metadata (", ") is not same as the number of auxiliary tracks (", ")"), z11);
                }
                ArrayList arrayList10 = new ArrayList();
                int size3 = arrayListA.size();
                int i25 = 0;
                while (i25 < size3) {
                    Object obj2 = arrayListA.get(i25);
                    i25++;
                    int i26 = ((a7) obj2).f6151a.f14458l;
                    if (i26 != -1) {
                        Integer numValueOf = Integer.valueOf(i26);
                        if (!arrayList10.contains(numValueOf)) {
                            arrayList10.add(numValueOf);
                        }
                    }
                }
                ArrayList arrayList11 = this.j;
                arrayList11.clear();
                int size4 = arrayListA.size();
                int i27 = 0;
                while (i27 < size4) {
                    Object obj3 = arrayListA.get(i27);
                    i27++;
                    a7 a7Var = (a7) obj3;
                    if (arrayList10.contains(Integer.valueOf(a7Var.f6151a.f14448a))) {
                        arrayList11.add(a7Var);
                    }
                }
                String strE = yv0.e(arrayListA);
                int i28 = -1;
                int i29 = 0;
                int i30 = 0;
                long j12 = -9223372036854775807L;
                while (i29 < arrayListA.size()) {
                    a7 a7Var2 = (a7) arrayListA.get(i29);
                    int i31 = a7Var2.f6152b;
                    ArrayDeque arrayDeque2 = arrayDeque;
                    long[] jArr = a7Var2.f6156f;
                    int[] iArr = a7Var2.f6158h;
                    ArrayList arrayList12 = arrayListA;
                    int i32 = a7Var2.f6155e;
                    if (i31 == 0) {
                        arrayList2 = arrayList9;
                    } else {
                        x6 x6Var = a7Var2.f6151a;
                        arrayList2 = arrayList9;
                        if (x6Var.f14459m) {
                            ArrayList arrayList13 = arrayList11;
                            r2 r2Var = this.C;
                            int i33 = i30 + 1;
                            String str2 = strE;
                            int i34 = x6Var.f14449b;
                            l3 l3VarB = r2Var.b(i30, i34);
                            r6 r6Var2 = new r6(x6Var, a7Var2, l3VarB);
                            long j13 = x6Var.f14452e;
                            if (j13 == -9223372036854775807L) {
                                j13 = a7Var2.f6159i;
                            }
                            l3VarB.getClass();
                            long jMax = Math.max(j12, j13);
                            jy1 jy1Var2 = x6Var.f14454g;
                            String str3 = jy1Var2.f9560o;
                            int i35 = "audio/true-hd".equals(str3) ? i32 * 16 : i32 + 30;
                            nx1 nx1Var = new nx1(jy1Var2);
                            nx1Var.f11038o = i35;
                            if (i34 == 2) {
                                int i36 = jy1Var2.f9552f;
                                if ((this.f12667b & 8) != 0) {
                                    i4 = i28;
                                    i36 |= i4 == -1 ? 1 : 2;
                                } else {
                                    i4 = i28;
                                }
                                int i37 = i36;
                                if (this.f12689y) {
                                    nx1Var.f11031g = ((Integer) arrayList.get(i29)).intValue();
                                    i18 = i37 | 32768;
                                } else {
                                    i18 = i37;
                                }
                                nx1Var.f11030f = i18;
                                i34 = 2;
                            } else {
                                i4 = i28;
                            }
                            if (ea.b(str3)) {
                                i10 = i29;
                                if (jArr.length > 0) {
                                    boolean z12 = a7Var2.j;
                                    int iMin = Math.min(!z12 ? iArr.length : i31, 20);
                                    iz.N(j13 != -9223372036854775807L);
                                    i11 = i4;
                                    long jMin = Math.min(j13, 10000000L);
                                    arrayList3 = arrayList;
                                    int i38 = 0;
                                    int i39 = 0;
                                    int i40 = -1;
                                    while (i38 < iMin) {
                                        int i41 = z12 ? i38 : iArr[i38];
                                        long j14 = jArr[i41];
                                        if (j14 > jMin) {
                                            break;
                                        }
                                        if (j14 >= j10) {
                                            i17 = iMin;
                                            int i42 = a7Var2.f6154d[i41];
                                            if (i42 > i39) {
                                                i39 = i42;
                                                i40 = i41;
                                            }
                                        } else {
                                            i17 = iMin;
                                        }
                                        i38++;
                                        iMin = i17;
                                    }
                                    if (i40 != -1) {
                                        j11 = jArr[i40];
                                    }
                                    if (j11 != -9223372036854775807L) {
                                        p4 p4Var = new p4(j11);
                                        i12 = 1;
                                        d8Var = new d8(p4Var);
                                    } else {
                                        i12 = 1;
                                        d8Var = null;
                                    }
                                    if (i34 == i12 && (i15 = x2Var.f14391a) != -1 && (i16 = x2Var.f14392b) != -1) {
                                        nx1Var.K = i15;
                                        nx1Var.L = i16;
                                    }
                                    d8 d8Var6 = jy1Var2.f9557l;
                                    arrayList4 = this.f12674i;
                                    if (arrayList4.isEmpty()) {
                                        d8Var2 = null;
                                    } else {
                                        d8Var2 = new d8(arrayList4);
                                    }
                                    d8Var3 = d8Var5;
                                    s80.l(i34, d8VarD, nx1Var, d8Var6, d8Var2, d8Var4, d8Var3, d8Var);
                                    str = str2;
                                    nx1Var.d(str);
                                    jy1Var = new jy1(nx1Var);
                                    if (!Objects.equals(str3, "audio/mpeg") || yv0.k(str3)) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    i13 = x6Var.f14458l;
                                    if (i13 == -1) {
                                        arrayList5 = arrayList13;
                                        z8 = false;
                                        break;
                                    }
                                    size2 = arrayList13.size();
                                    i14 = 0;
                                    while (true) {
                                        if (i14 >= size2) {
                                            arrayList5 = arrayList13;
                                            z8 = false;
                                            break;
                                        }
                                        arrayList5 = arrayList13;
                                        obj = arrayList5.get(i14);
                                        i14++;
                                        if (((a7) obj).f6151a.f14448a == i13) {
                                            z8 = true;
                                            break;
                                        }
                                        arrayList13 = arrayList5;
                                    }
                                    if (!z2 || z8) {
                                        r6Var = r6Var2;
                                        r6Var.f12332h = jy1Var;
                                    } else {
                                        l3VarB.b(jy1Var);
                                        r6Var = r6Var2;
                                    }
                                    if (i34 == 2) {
                                        size = i11;
                                        if (size == -1) {
                                            size = arrayList2.size();
                                        }
                                    } else {
                                        size = i11;
                                    }
                                    arrayList6 = arrayList2;
                                    arrayList6.add(r6Var);
                                    i30 = i33;
                                    j12 = jMax;
                                }
                                j11 = -9223372036854775807L;
                                if (j11 != -9223372036854775807L) {
                                    p4 p4Var2 = new p4(j11);
                                    i12 = 1;
                                    d8Var = new d8(p4Var2);
                                } else {
                                    i12 = 1;
                                    d8Var = null;
                                }
                                if (i34 == i12) {
                                    nx1Var.K = i15;
                                    nx1Var.L = i16;
                                }
                                d8 d8Var7 = jy1Var2.f9557l;
                                arrayList4 = this.f12674i;
                                if (arrayList4.isEmpty()) {
                                    d8Var2 = null;
                                } else {
                                    d8Var2 = new d8(arrayList4);
                                }
                                d8Var3 = d8Var5;
                                s80.l(i34, d8VarD, nx1Var, d8Var7, d8Var2, d8Var4, d8Var3, d8Var);
                                str = str2;
                                nx1Var.d(str);
                                jy1Var = new jy1(nx1Var);
                                if (Objects.equals(str3, "audio/mpeg")) {
                                    z2 = true;
                                } else {
                                    z2 = true;
                                }
                                i13 = x6Var.f14458l;
                                if (i13 == -1) {
                                    arrayList5 = arrayList13;
                                    z8 = false;
                                    break;
                                }
                                size2 = arrayList13.size();
                                i14 = 0;
                                while (true) {
                                    if (i14 >= size2) {
                                        arrayList5 = arrayList13;
                                        z8 = false;
                                        break;
                                    }
                                    arrayList5 = arrayList13;
                                    obj = arrayList5.get(i14);
                                    i14++;
                                    if (((a7) obj).f6151a.f14448a == i13) {
                                        z8 = true;
                                        break;
                                    }
                                    arrayList13 = arrayList5;
                                }
                                if (z2) {
                                    r6Var = r6Var2;
                                    r6Var.f12332h = jy1Var;
                                } else {
                                    r6Var = r6Var2;
                                    r6Var.f12332h = jy1Var;
                                }
                                if (i34 == 2) {
                                    size = i11;
                                    if (size == -1) {
                                        size = arrayList2.size();
                                    }
                                } else {
                                    size = i11;
                                }
                                arrayList6 = arrayList2;
                                arrayList6.add(r6Var);
                                i30 = i33;
                                j12 = jMax;
                            } else {
                                i10 = i29;
                            }
                            arrayList3 = arrayList;
                            i11 = i4;
                            j11 = -9223372036854775807L;
                            if (j11 != -9223372036854775807L) {
                                p4 p4Var3 = new p4(j11);
                                i12 = 1;
                                d8Var = new d8(p4Var3);
                            } else {
                                i12 = 1;
                                d8Var = null;
                            }
                            if (i34 == i12) {
                                nx1Var.K = i15;
                                nx1Var.L = i16;
                            }
                            d8 d8Var8 = jy1Var2.f9557l;
                            arrayList4 = this.f12674i;
                            if (arrayList4.isEmpty()) {
                                d8Var2 = null;
                            } else {
                                d8Var2 = new d8(arrayList4);
                            }
                            d8Var3 = d8Var5;
                            s80.l(i34, d8VarD, nx1Var, d8Var8, d8Var2, d8Var4, d8Var3, d8Var);
                            str = str2;
                            nx1Var.d(str);
                            jy1Var = new jy1(nx1Var);
                            if (Objects.equals(str3, "audio/mpeg")) {
                                z2 = true;
                            } else {
                                z2 = true;
                            }
                            i13 = x6Var.f14458l;
                            if (i13 == -1) {
                                arrayList5 = arrayList13;
                                z8 = false;
                                break;
                            }
                            size2 = arrayList13.size();
                            i14 = 0;
                            while (true) {
                                if (i14 >= size2) {
                                    arrayList5 = arrayList13;
                                    z8 = false;
                                    break;
                                }
                                arrayList5 = arrayList13;
                                obj = arrayList5.get(i14);
                                i14++;
                                if (((a7) obj).f6151a.f14448a == i13) {
                                    z8 = true;
                                    break;
                                }
                                arrayList13 = arrayList5;
                            }
                            if (z2) {
                                r6Var = r6Var2;
                                r6Var.f12332h = jy1Var;
                            } else {
                                r6Var = r6Var2;
                                r6Var.f12332h = jy1Var;
                            }
                            if (i34 == 2) {
                                size = i11;
                                if (size == -1) {
                                    size = arrayList2.size();
                                }
                            } else {
                                size = i11;
                            }
                            arrayList6 = arrayList2;
                            arrayList6.add(r6Var);
                            i30 = i33;
                            j12 = jMax;
                        }
                        int i43 = i10 + 1;
                        strE = str;
                        d8Var5 = d8Var3;
                        arrayList11 = arrayList5;
                        i28 = size;
                        arrayDeque = arrayDeque2;
                        arrayList = arrayList3;
                        arrayList9 = arrayList6;
                        i29 = i43;
                        arrayListA = arrayList12;
                    }
                    str = strE;
                    arrayList3 = arrayList;
                    size = i28;
                    arrayList6 = arrayList2;
                    i10 = i29;
                    arrayList5 = arrayList11;
                    d8Var3 = d8Var5;
                    int i44 = i10 + 1;
                    strE = str;
                    d8Var5 = d8Var3;
                    arrayList11 = arrayList5;
                    i28 = size;
                    arrayDeque = arrayDeque2;
                    arrayList = arrayList3;
                    arrayList9 = arrayList6;
                    i29 = i44;
                    arrayListA = arrayList12;
                }
                ArrayDeque arrayDeque3 = arrayDeque;
                ArrayList arrayList14 = arrayList11;
                ArrayList arrayList15 = arrayList9;
                int i45 = i28;
                int i46 = -1;
                r6[] r6VarArr = (r6[]) arrayList15.toArray(new r6[0]);
                this.D = r6VarArr;
                int length3 = r6VarArr.length;
                long[][] jArr2 = new long[length3][];
                int[] iArr2 = new int[length3];
                long[] jArr3 = new long[length3];
                boolean[] zArr = new boolean[length3];
                for (int i47 = 0; i47 < r6VarArr.length; i47++) {
                    jArr2[i47] = new long[r6VarArr[i47].f12326b.f6152b];
                    jArr3[i47] = r6VarArr[i47].f12326b.f6156f[0];
                }
                int i48 = 0;
                while (i48 < r6VarArr.length) {
                    long j15 = Long.MAX_VALUE;
                    int i49 = i46;
                    for (int i50 = 0; i50 < r6VarArr.length; i50++) {
                        if (!zArr[i50]) {
                            long j16 = jArr3[i50];
                            if (j16 <= j15) {
                                i49 = i50;
                                j15 = j16;
                            }
                        }
                    }
                    int i51 = iArr2[i49];
                    long[] jArr4 = jArr2[i49];
                    jArr4[i51] = j10;
                    a7 a7Var3 = r6VarArr[i49].f12326b;
                    r6[] r6VarArr2 = r6VarArr;
                    boolean[] zArr2 = zArr;
                    j10 += (long) a7Var3.f6154d[i51];
                    int i52 = i51 + 1;
                    iArr2[i49] = i52;
                    if (i52 < jArr4.length) {
                        jArr3[i49] = a7Var3.f6156f[i52];
                    } else {
                        zArr2[i49] = true;
                        i48++;
                    }
                    r6VarArr = r6VarArr2;
                    zArr = zArr2;
                    i46 = -1;
                }
                this.E = jArr2;
                this.C.z();
                this.C.A(new q6(j12, this.D, i45));
                arrayDeque3.clear();
                if (!this.f12688x) {
                    this.f12677m = true != arrayList14.isEmpty() ? 4 : 2;
                }
            } else if (!arrayDeque.isEmpty()) {
                ((rx0) arrayDeque.peek()).f12553e.add(rx0Var);
            }
        }
        int i53 = this.f12677m;
        if (i53 == 4 || i53 == 2) {
            return;
        }
        this.f12677m = 0;
        this.f12680p = 0;
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final boolean c(q2 q2Var) {
        r71 r71VarJ;
        g3 g3VarF = bp1.F(q2Var, false);
        if (g3VarF != null) {
            r71VarJ = v61.j(g3VarF);
        } else {
            s61 s61Var = v61.f13811b;
            r71VarJ = r71.f12346e;
        }
        this.f12676l = r71VarJ;
        return g3VarF == null;
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final void d(r2 r2Var) {
        if ((this.f12667b & 16) == 0) {
            r2Var = new com.google.android.gms.common.api.internal.z(r2Var, this.f12666a);
        }
        this.C = r2Var;
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final void e(long j, long j10) {
        this.f12672g.clear();
        this.f12680p = 0;
        this.f12682r = -1;
        this.f12683s = 0;
        this.f12684t = 0;
        this.f12685u = 0;
        this.f12686v = false;
        this.f12690z = 0;
        this.A = 0;
        this.j.clear();
        this.f12675k.clear();
        if (j == 0) {
            if (this.f12677m != 3) {
                this.f12677m = 0;
                this.f12680p = 0;
                return;
            } else {
                v6 v6Var = this.f12673h;
                v6Var.f13805a.clear();
                v6Var.f13806b = 0;
                this.f12674i.clear();
                return;
            }
        }
        for (r6 r6Var : this.D) {
            a7 a7Var = r6Var.f12326b;
            int iA = a7Var.a(j10);
            if (iA == -1) {
                iA = a7Var.b(j10);
            }
            r6Var.f12331g = iA;
            m3 m3Var = r6Var.f12328d;
            if (m3Var != null) {
                m3Var.f10448b = false;
                m3Var.f10449c = 0;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:162:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:166:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:167:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:302:0x068a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:412:0x01f5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:416:0x0693 A[EDGE_INSN: B:416:0x0693->B:306:0x0693 BREAK  A[LOOP:0: B:3:0x0006->B:435:0x0006], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:417:0x0680 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:418:0x068e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:439:0x0006 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:440:0x0006 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:452:0x0231 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:458:0x0241 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:75:0x01be A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:81:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:84:0x01e2  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.google.android.gms.internal.ads.p2
    public final int f(q2 q2Var, cf.e4 e4Var) throws ra {
        long j;
        char c10;
        int i4;
        int iX;
        boolean z2;
        int i10;
        char c11;
        int i11;
        ArrayList arrayList;
        List listO;
        int i12;
        List listO2;
        boolean z8;
        boolean z10;
        int i13;
        while (true) {
            int i14 = this.f12677m;
            ArrayDeque arrayDeque = this.f12672g;
            bn0 bn0Var = this.f12670e;
            boolean z11 = true;
            if (i14 != 0) {
                int i15 = 4;
                if (i14 == 1) {
                    long j10 = this.f12679o - ((long) this.f12680p);
                    long jZzn = q2Var.zzn() + j10;
                    bn0 bn0Var2 = this.f12681q;
                    if (bn0Var2 == null) {
                        if (!this.f12687w && this.f12678n == 1835295092) {
                            this.F = 1;
                        }
                        if (j10 < 262144) {
                            q2Var.e((int) j10);
                        } else {
                            e4Var.f3573a = q2Var.zzn() + j10;
                            z10 = true;
                        }
                        a(jZzn);
                        i10 = 1;
                        if (this.f12688x) {
                            this.f12689y = true;
                            e4Var.f3573a = 0L;
                            this.f12688x = false;
                        } else if (!z10) {
                            continue;
                        }
                        if (this.f12677m != 2) {
                            break;
                        }
                    } else {
                        q2Var.d(bn0Var2.f6617a, this.f12680p, (int) j10);
                        if (this.f12678n == 1718909296) {
                            this.f12687w = true;
                            bn0Var2.E(8);
                            if (bn0Var2.b() == 1903435808) {
                                i13 = 1;
                                break;
                            }
                            bn0Var2.G(4);
                            while (true) {
                                if (bn0Var2.B() <= 0) {
                                    i13 = 0;
                                    break;
                                }
                                if (bn0Var2.b() == 1903435808) {
                                    i13 = 1;
                                    break;
                                }
                            }
                            this.F = i13;
                        } else if (!arrayDeque.isEmpty()) {
                            ((rx0) arrayDeque.peek()).f12552d.add(new by0(this.f12678n, bn0Var2));
                        }
                    }
                    z10 = false;
                    a(jZzn);
                    i10 = 1;
                    if (this.f12688x) {
                        this.f12689y = true;
                        e4Var.f3573a = 0L;
                        this.f12688x = false;
                    } else if (!z10) {
                        continue;
                    }
                    if (this.f12677m != 2) {
                        break;
                        break;
                    }
                } else {
                    if (i14 == 2) {
                        long jZzn2 = q2Var.zzn();
                        int i16 = this.f12682r;
                        if (i16 == -1) {
                            boolean z12 = true;
                            boolean z13 = true;
                            long jMin = Long.MAX_VALUE;
                            int i17 = -1;
                            int i18 = -1;
                            int i19 = -1;
                            int i20 = 0;
                            long j11 = Long.MAX_VALUE;
                            long j12 = Long.MAX_VALUE;
                            long j13 = Long.MAX_VALUE;
                            long j14 = Long.MAX_VALUE;
                            while (true) {
                                r6[] r6VarArr = this.D;
                                z2 = z12;
                                if (i20 >= r6VarArr.length) {
                                    break;
                                }
                                r6 r6Var = r6VarArr[i20];
                                int i21 = r6Var.f12331g;
                                boolean z14 = z13;
                                a7 a7Var = r6Var.f12326b;
                                long j15 = jZzn2;
                                if (i21 == a7Var.f6152b) {
                                    z12 = z2;
                                    z13 = z14;
                                } else {
                                    int i22 = i18;
                                    int i23 = i19;
                                    long j16 = a7Var.f6156f[i21];
                                    if (r6Var.f12329e) {
                                        jMin = Math.min(jMin, j16);
                                    } else if (r6Var.f12330f && j16 < j12) {
                                        j12 = j16;
                                        i17 = i20;
                                    }
                                    long j17 = a7Var.f6153c[i21];
                                    long[][] jArr = this.E;
                                    jArr.getClass();
                                    long j18 = jArr[i20][i21];
                                    long j19 = j17 - j15;
                                    z12 = j19 < 0 || j19 >= 262144;
                                    if (z12) {
                                        z13 = z14;
                                    } else {
                                        if (z14) {
                                            z13 = z12;
                                            j14 = j19;
                                            i19 = i20;
                                            j13 = j18;
                                        } else {
                                            z13 = false;
                                        }
                                        if (j18 < j11) {
                                            i18 = i20;
                                            j11 = j18;
                                        } else {
                                            i18 = i22;
                                            z12 = z2;
                                        }
                                    }
                                    if (z12 != z13 || j19 >= j14) {
                                        i19 = i23;
                                    } else {
                                        z13 = z12;
                                        j14 = j19;
                                        i19 = i20;
                                        j13 = j18;
                                    }
                                    if (j18 < j11) {
                                        i18 = i20;
                                        j11 = j18;
                                    } else {
                                        i18 = i22;
                                        z12 = z2;
                                    }
                                }
                                i20++;
                                jZzn2 = j15;
                            }
                            j = jZzn2;
                            i16 = (jMin == Long.MAX_VALUE || i17 == -1 || j12 > jMin) ? (j11 == Long.MAX_VALUE || !z2 || j13 < j11 + 10485760) ? i19 : i18 : i17;
                            this.f12682r = i16;
                            if (i16 == -1) {
                                return -1;
                            }
                        } else {
                            j = jZzn2;
                        }
                        r6 r6Var2 = this.D[i16];
                        l3 l3Var = r6Var2.f12327c;
                        int i24 = r6Var2.f12331g;
                        a7 a7Var2 = r6Var2.f12326b;
                        long j20 = a7Var2.f6153c[i24] + this.B;
                        int[] iArr = a7Var2.f6154d;
                        int i25 = iArr[i24];
                        m3 m3Var = r6Var2.f12328d;
                        long j21 = (j20 - j) + ((long) this.f12683s);
                        if (j21 < 0 || j21 >= 262144) {
                            e4Var.f3573a = j20;
                            return 1;
                        }
                        x6 x6Var = r6Var2.f12325a;
                        if (x6Var.f14455h == 1) {
                            j21 += 8;
                            i25 -= 8;
                        }
                        q2Var.e((int) j21);
                        jy1 jy1Var = x6Var.f14454g;
                        String str = jy1Var.f9560o;
                        boolean zEquals = Objects.equals(str, MimeTypes.VIDEO_H264);
                        int i26 = this.f12667b;
                        if (!zEquals ? !Objects.equals(str, MimeTypes.VIDEO_H265) ? Objects.equals(str, "video/apv") : (i26 & 128) != 0 : (i26 & 32) != 0) {
                            c10 = 1;
                        } else {
                            c10 = 1;
                            this.f12686v = true;
                        }
                        int i27 = x6Var.f14457k;
                        if (i27 == 0) {
                            jy1 jy1Var2 = r6Var2.f12332h;
                            if ("audio/ac4".equals(str)) {
                                if (this.f12684t == 0) {
                                    s80.G(i25, bn0Var);
                                    l3Var.a(7, bn0Var);
                                    this.f12684t += 7;
                                }
                                i25 += 7;
                            } else if (jy1Var2 != null && Objects.equals(str, "audio/mpeg")) {
                                bn0Var.y(4);
                                q2Var.i(bn0Var.f6617a, 0, 4);
                                q2Var.zzl();
                                a3 a3Var = new a3();
                                if (a3Var.d(bn0Var.b()) && !Objects.equals(jy1Var2.f9560o, (String) a3Var.f6116g)) {
                                    nx1 nx1Var = new nx1(jy1Var2);
                                    String str2 = (String) a3Var.f6116g;
                                    str2.getClass();
                                    nx1Var.e(str2);
                                    jy1Var2 = new jy1(nx1Var);
                                }
                                l3Var.b(jy1Var2);
                                r6Var2.f12332h = null;
                            } else if (jy1Var2 != null && yv0.k(str)) {
                                l3Var.b(yv0.O(q2Var, i25, jy1Var2));
                                r6Var2.f12332h = null;
                            } else if (m3Var != null) {
                                m3Var.a(q2Var);
                            }
                            while (true) {
                                int i28 = this.f12684t;
                                if (i28 >= i25) {
                                    break;
                                }
                                int iD = l3Var.d(q2Var, i25 - i28, false);
                                this.f12683s += iD;
                                this.f12684t += iD;
                                this.f12685u -= iD;
                            }
                        } else {
                            bn0 bn0Var3 = this.f12669d;
                            byte[] bArr = bn0Var3.f6617a;
                            bArr[0] = 0;
                            bArr[c10] = 0;
                            bArr[2] = 0;
                            int i29 = 4 - i27;
                            i25 += i29;
                            while (this.f12684t < i25) {
                                int i30 = this.f12685u;
                                if (i30 == 0) {
                                    if (this.f12686v || iz.x(jy1Var) + i27 > iArr[i24] - this.f12683s) {
                                        i4 = i27;
                                        iX = 0;
                                    } else {
                                        iX = iz.x(jy1Var);
                                        i4 = i27 + iX;
                                    }
                                    q2Var.d(bArr, i29, i4);
                                    this.f12683s += i4;
                                    bn0Var3.E(0);
                                    int iB = bn0Var3.b();
                                    if (iB < 0) {
                                        throw ra.a(null, "Invalid NAL length");
                                    }
                                    this.f12685u = iB - iX;
                                    bn0 bn0Var4 = this.f12668c;
                                    bn0Var4.E(0);
                                    l3Var.a(4, bn0Var4);
                                    this.f12684t += 4;
                                    if (iX > 0) {
                                        l3Var.a(iX, bn0Var3);
                                        this.f12684t += iX;
                                        if (iz.E(bArr, iX, jy1Var)) {
                                            this.f12686v = true;
                                        }
                                    }
                                } else {
                                    int iD2 = l3Var.d(q2Var, i30, false);
                                    this.f12683s += iD2;
                                    this.f12684t += iD2;
                                    this.f12685u -= iD2;
                                }
                            }
                        }
                        long j22 = a7Var2.f6156f[i24];
                        int i31 = a7Var2.f6157g[i24];
                        if (!this.f12686v) {
                            i31 |= 67108864;
                        }
                        int i32 = i31;
                        if (m3Var != null) {
                            m3Var.b(l3Var, j22, i32, i25, 0, null);
                            if (i24 + 1 == a7Var2.f6152b) {
                                m3Var.c(l3Var, null);
                            }
                        } else {
                            l3Var.e(j22, i32, i25, 0, null);
                        }
                        r6Var2.f12331g++;
                        this.f12682r = -1;
                        this.f12683s = 0;
                        this.f12684t = 0;
                        this.f12685u = 0;
                        this.f12686v = false;
                        return 0;
                    }
                    if (i14 != 3) {
                        int i33 = this.f12690z;
                        ArrayList arrayList2 = this.j;
                        a7 a7Var3 = (a7) arrayList2.get(i33);
                        int i34 = this.A;
                        int i35 = a7Var3.f6152b;
                        ArrayList arrayList3 = this.f12675k;
                        if (i34 < i35) {
                            long j23 = a7Var3.f6153c[i34];
                            if (q2Var.zzn() != j23) {
                                e4Var.f3573a = j23;
                                return 1;
                            }
                            int i36 = a7Var3.f6154d[this.A];
                            bn0Var.y(i36);
                            q2Var.d(bn0Var.f6617a, 0, i36);
                            String strK = bn0Var.k(Math.min(bn0Var.L(), bn0Var.B()), StandardCharsets.UTF_8);
                            long[] jArr2 = a7Var3.f6156f;
                            long jT = zr0.t(jArr2[this.A]);
                            int i37 = this.A + 1;
                            arrayList3.add(new n4(jT, i37 < i35 ? zr0.t(jArr2[i37]) : zr0.t(a7Var3.f6159i), false, new iz1(null, strK)));
                            this.A++;
                            return 0;
                        }
                        r6[] r6VarArr2 = this.D;
                        int length = r6VarArr2.length;
                        int i38 = 0;
                        while (i38 < length) {
                            r6 r6Var3 = r6VarArr2[i38];
                            if (r6Var3.f12325a.f14458l == a7Var3.f6151a.f14448a) {
                                jy1 jy1Var3 = r6Var3.f12332h;
                                jy1Var3.getClass();
                                d8 d8Var = jy1Var3.f9557l;
                                ArrayList arrayList4 = new ArrayList();
                                z8 = z11;
                                if (d8Var != null) {
                                    arrayList4.addAll(d8Var.a(m7.class, w2.f14038d));
                                }
                                arrayList4.addAll(arrayList3);
                                nx1 nx1Var2 = new nx1(jy1Var3);
                                nx1Var2.f11034k = new d8(arrayList4);
                                jy1 jy1Var4 = new jy1(nx1Var2);
                                String str3 = jy1Var4.f9560o;
                                if (Objects.equals(str3, "audio/mpeg") || yv0.k(str3)) {
                                    r6Var3.f12332h = jy1Var4;
                                } else {
                                    r6Var3.f12327c.b(jy1Var4);
                                    r6Var3.f12332h = null;
                                }
                            } else {
                                z8 = z11;
                            }
                            i38++;
                            z11 = z8;
                        }
                        this.f12690z++;
                        this.A = 0;
                        arrayList3.clear();
                        if (this.f12690z != arrayList2.size()) {
                            return 0;
                        }
                        this.f12677m = 2;
                        return 0;
                    }
                    v6 v6Var = this.f12673h;
                    ArrayList arrayList5 = v6Var.f13805a;
                    int i39 = v6Var.f13806b;
                    if (i39 != 0) {
                        if (i39 != 1) {
                            char c12 = 2820;
                            short s3 = 2817;
                            int i40 = 8;
                            short s10 = 2816;
                            short s11 = 2192;
                            if (i39 != 2) {
                                long jZzn3 = q2Var.zzn();
                                int iZzo = (int) ((q2Var.zzo() - q2Var.zzn()) - ((long) v6Var.f13807c));
                                bn0 bn0Var5 = new bn0(iZzo);
                                q2Var.d(bn0Var5.f6617a, 0, iZzo);
                                int i41 = 0;
                                while (i41 < arrayList5.size()) {
                                    u6 u6Var = (u6) arrayList5.get(i41);
                                    bn0Var5.E((int) (u6Var.f13493a - jZzn3));
                                    bn0Var5.G(i15);
                                    int iC = bn0Var5.c();
                                    Charset charset = StandardCharsets.UTF_8;
                                    String strK2 = bn0Var5.k(iC, charset);
                                    switch (strK2.hashCode()) {
                                        case -1711564334:
                                            if (!strK2.equals("SlowMotion_Data")) {
                                                throw ra.a(null, "Invalid SEF name");
                                            }
                                            c11 = 2192;
                                            i11 = u6Var.f13494b - (iC + 8);
                                            if (c11 == 2192) {
                                                arrayList = new ArrayList();
                                                listO = v6.f13804e.o(bn0Var5.k(i11, charset));
                                                for (i12 = 0; i12 < listO.size(); i12++) {
                                                    listO2 = v6.f13803d.o((CharSequence) listO.get(i12));
                                                    if (listO2.size() != 3) {
                                                        throw ra.a(null, null);
                                                    }
                                                    try {
                                                        arrayList.add(new h5(1 << (Integer.parseInt((String) listO2.get(2)) - 1), Long.parseLong((String) listO2.get(0)), Long.parseLong((String) listO2.get(1))));
                                                    } catch (NumberFormatException e10) {
                                                        throw ra.a(e10, null);
                                                    }
                                                }
                                                this.f12674i.add(new i5(arrayList));
                                            } else if (c11 == 2816 && c11 != 2817 && c11 != 2819 && c11 != c12) {
                                                throw new IllegalStateException();
                                            }
                                            i41++;
                                            c12 = 2820;
                                            i15 = 4;
                                            break;
                                            break;
                                        case -1332107749:
                                            if (!strK2.equals("Super_SlowMotion_Edit_Data")) {
                                                throw ra.a(null, "Invalid SEF name");
                                            }
                                            c11 = 2819;
                                            i11 = u6Var.f13494b - (iC + 8);
                                            if (c11 == 2192) {
                                                arrayList = new ArrayList();
                                                listO = v6.f13804e.o(bn0Var5.k(i11, charset));
                                                while (i12 < listO.size()) {
                                                    listO2 = v6.f13803d.o((CharSequence) listO.get(i12));
                                                    if (listO2.size() != 3) {
                                                        throw ra.a(null, null);
                                                    }
                                                    arrayList.add(new h5(1 << (Integer.parseInt((String) listO2.get(2)) - 1), Long.parseLong((String) listO2.get(0)), Long.parseLong((String) listO2.get(1))));
                                                }
                                                this.f12674i.add(new i5(arrayList));
                                            } else if (c11 == 2816) {
                                                continue;
                                            }
                                            i41++;
                                            c12 = 2820;
                                            i15 = 4;
                                            break;
                                            break;
                                        case -1251387154:
                                            if (!strK2.equals("Super_SlowMotion_Data")) {
                                                throw ra.a(null, "Invalid SEF name");
                                            }
                                            c11 = 2816;
                                            i11 = u6Var.f13494b - (iC + 8);
                                            if (c11 == 2192) {
                                                arrayList = new ArrayList();
                                                listO = v6.f13804e.o(bn0Var5.k(i11, charset));
                                                while (i12 < listO.size()) {
                                                    listO2 = v6.f13803d.o((CharSequence) listO.get(i12));
                                                    if (listO2.size() != 3) {
                                                        throw ra.a(null, null);
                                                    }
                                                    arrayList.add(new h5(1 << (Integer.parseInt((String) listO2.get(2)) - 1), Long.parseLong((String) listO2.get(0)), Long.parseLong((String) listO2.get(1))));
                                                }
                                                this.f12674i.add(new i5(arrayList));
                                            } else if (c11 == 2816) {
                                                continue;
                                            }
                                            i41++;
                                            c12 = 2820;
                                            i15 = 4;
                                            break;
                                            break;
                                        case -830665521:
                                            if (!strK2.equals("Super_SlowMotion_Deflickering_On")) {
                                                throw ra.a(null, "Invalid SEF name");
                                            }
                                            c11 = c12;
                                            i11 = u6Var.f13494b - (iC + 8);
                                            if (c11 == 2192) {
                                                arrayList = new ArrayList();
                                                listO = v6.f13804e.o(bn0Var5.k(i11, charset));
                                                while (i12 < listO.size()) {
                                                    listO2 = v6.f13803d.o((CharSequence) listO.get(i12));
                                                    if (listO2.size() != 3) {
                                                        throw ra.a(null, null);
                                                    }
                                                    arrayList.add(new h5(1 << (Integer.parseInt((String) listO2.get(2)) - 1), Long.parseLong((String) listO2.get(0)), Long.parseLong((String) listO2.get(1))));
                                                }
                                                this.f12674i.add(new i5(arrayList));
                                            } else if (c11 == 2816) {
                                                continue;
                                            }
                                            i41++;
                                            c12 = 2820;
                                            i15 = 4;
                                            break;
                                            break;
                                        case 1760745220:
                                            if (!strK2.equals("Super_SlowMotion_BGM")) {
                                                throw ra.a(null, "Invalid SEF name");
                                            }
                                            c11 = 2817;
                                            i11 = u6Var.f13494b - (iC + 8);
                                            if (c11 == 2192) {
                                                arrayList = new ArrayList();
                                                listO = v6.f13804e.o(bn0Var5.k(i11, charset));
                                                while (i12 < listO.size()) {
                                                    listO2 = v6.f13803d.o((CharSequence) listO.get(i12));
                                                    if (listO2.size() != 3) {
                                                        throw ra.a(null, null);
                                                    }
                                                    arrayList.add(new h5(1 << (Integer.parseInt((String) listO2.get(2)) - 1), Long.parseLong((String) listO2.get(0)), Long.parseLong((String) listO2.get(1))));
                                                }
                                                this.f12674i.add(new i5(arrayList));
                                            } else if (c11 == 2816) {
                                                continue;
                                            }
                                            i41++;
                                            c12 = 2820;
                                            i15 = 4;
                                            break;
                                            break;
                                        default:
                                            throw ra.a(null, "Invalid SEF name");
                                    }
                                }
                                e4Var.f3573a = 0L;
                            } else {
                                long jZzo = q2Var.zzo();
                                int i42 = v6Var.f13807c - 20;
                                bn0 bn0Var6 = new bn0(i42);
                                q2Var.d(bn0Var6.f6617a, 0, i42);
                                int i43 = 0;
                                while (i43 < i42 / 12) {
                                    bn0Var6.G(2);
                                    bn0Var6.v(2, k6.f9704k);
                                    byte[] bArr2 = bn0Var6.f6617a;
                                    int i44 = bn0Var6.f6618b;
                                    int i45 = i44 + 1;
                                    bn0Var6.f6618b = i45;
                                    int i46 = bArr2[i44] & 255;
                                    bn0Var6.f6618b = i44 + 2;
                                    short s12 = (short) (((bArr2[i45] & 255) << 8) | i46);
                                    if (s12 != s11 && s12 != s10 && s12 != s3) {
                                        if (s12 != 2819 && s12 != 2820) {
                                            bn0Var6.G(i40);
                                        }
                                        i43++;
                                        s11 = 2192;
                                        s3 = 2817;
                                        s10 = 2816;
                                        i40 = 8;
                                    }
                                    arrayList5.add(new u6(bn0Var6.c(), (jZzo - ((long) v6Var.f13807c)) - ((long) bn0Var6.c())));
                                    i43++;
                                    s11 = 2192;
                                    s3 = 2817;
                                    s10 = 2816;
                                    i40 = 8;
                                }
                                if (arrayList5.isEmpty()) {
                                    e4Var.f3573a = 0L;
                                } else {
                                    v6Var.f13806b = 3;
                                    e4Var.f3573a = ((u6) arrayList5.get(0)).f13493a;
                                }
                            }
                        } else {
                            bn0 bn0Var7 = new bn0(8);
                            q2Var.d(bn0Var7.f6617a, 0, 8);
                            v6Var.f13807c = bn0Var7.c() + 8;
                            if (bn0Var7.b() != 1397048916) {
                                e4Var.f3573a = 0L;
                            } else {
                                e4Var.f3573a = q2Var.zzn() - ((long) (v6Var.f13807c - 12));
                                v6Var.f13806b = 2;
                            }
                        }
                        i10 = 1;
                    } else {
                        long jZzo2 = q2Var.zzo();
                        e4Var.f3573a = (jZzo2 == -1 || jZzo2 < 8) ? 0L : jZzo2 - 8;
                        i10 = 1;
                        v6Var.f13806b = 1;
                    }
                    if (e4Var.f3573a == 0) {
                        this.f12677m = 0;
                        this.f12680p = 0;
                        return i10;
                    }
                }
            } else {
                int i47 = this.f12680p;
                bn0 bn0Var8 = this.f12671f;
                if (i47 == 0) {
                    if (!q2Var.j(bn0Var8.f6617a, 0, 8, true)) {
                        return -1;
                    }
                    this.f12680p = 8;
                    bn0Var8.E(0);
                    this.f12679o = bn0Var8.P();
                    this.f12678n = bn0Var8.b();
                }
                long j24 = this.f12679o;
                if (j24 == 1) {
                    q2Var.d(bn0Var8.f6617a, 8, 8);
                    this.f12680p += 8;
                    this.f12679o = bn0Var8.j();
                } else if (j24 == 0) {
                    long jZzo3 = q2Var.zzo();
                    if (jZzo3 == -1) {
                        rx0 rx0Var = (rx0) arrayDeque.peek();
                        jZzo3 = rx0Var != null ? rx0Var.f12551c : -1L;
                    }
                    if (jZzo3 != -1) {
                        this.f12679o = (jZzo3 - q2Var.zzn()) + ((long) this.f12680p);
                    }
                }
                long j25 = this.f12679o;
                int i48 = this.f12680p;
                long j26 = i48;
                if (j25 < j26) {
                    if (this.f12678n != 1718773093 || i48 != 8) {
                        throw ra.b("Atom size less than header length (unsupported).");
                    }
                    this.f12679o = j26;
                    i48 = 8;
                }
                int i49 = this.f12678n;
                if (i49 == 1836019574 || i49 == 1953653099 || i49 == 1835297121 || i49 == 1835626086 || i49 == 1937007212 || i49 == 1701082227 || i49 == 1835365473 || i49 == 1635284069 || i49 == 1953654118) {
                    long jZzn4 = q2Var.zzn();
                    long j27 = this.f12679o;
                    long j28 = jZzn4 + j27;
                    long j29 = this.f12680p;
                    if (j27 != j29 && this.f12678n == 1835365473) {
                        bn0Var.y(8);
                        q2Var.i(bn0Var.f6617a, 0, 8);
                        i6.e(bn0Var);
                        q2Var.e(bn0Var.f6618b);
                        q2Var.zzl();
                    }
                    long j30 = j28 - j29;
                    arrayDeque.push(new rx0(this.f12678n, j30));
                    if (this.f12679o == this.f12680p) {
                        a(j30);
                    } else {
                        this.f12677m = 0;
                        this.f12680p = 0;
                    }
                } else {
                    if (i49 == 1835296868 || i49 == 1836476516 || i49 == 1751411826 || i49 == 1937011556 || i49 == 1937011827 || i49 == 1937011571 || i49 == 1668576371 || i49 == 1701606260 || i49 == 1937011555 || i49 == 1937011578 || i49 == 1937013298 || i49 == 1937007471 || i49 == 1668232756 || i49 == 1953196132 || i49 == 1718909296 || i49 == 1969517665 || i49 == 1801812339 || i49 == 1768715124 || i49 == 1667785072) {
                        iz.N(i48 == 8);
                        iz.N(this.f12679o <= 2147483647L);
                        bn0 bn0Var9 = new bn0((int) this.f12679o);
                        System.arraycopy(bn0Var8.f6617a, 0, bn0Var9.f6617a, 0, 8);
                        this.f12681q = bn0Var9;
                    } else {
                        this.f12681q = null;
                    }
                    this.f12677m = 1;
                }
            }
        }
        return i10;
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final /* synthetic */ List zzb() {
        return this.f12676l;
    }

    public s6(p7 p7Var, int i4) {
        this.f12666a = p7Var;
        this.f12667b = i4;
        s61 s61Var = v61.f13811b;
        this.f12676l = r71.f12346e;
        this.f12677m = 0;
        this.f12673h = new v6();
        this.f12674i = new ArrayList();
        this.f12671f = new bn0(16);
        this.f12672g = new ArrayDeque();
        this.f12668c = new bn0(iz.f9220q);
        this.f12669d = new bn0(6);
        this.f12670e = new bn0();
        this.f12682r = -1;
        this.C = r2.f12250m;
        this.D = new r6[0];
        this.j = new ArrayList();
        this.f12675k = new ArrayList();
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final void zzf() {
    }
}
