package com.google.android.gms.internal.ads;

import android.util.Pair;
import com.unity3d.services.UnityAdsConstants;
import com.unity3d.services.core.device.MimeTypes;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class i6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f8926a;

    static {
        String str = zr0.f15760a;
        f8926a = "OpusHead".getBytes(StandardCharsets.UTF_8);
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:329:0x0704  */
    /* JADX WARN: Code duplicated, block: B:330:0x0738  */
    /* JADX WARN: Code duplicated, block: B:674:0x10a7  */
    /* JADX WARN: Code duplicated, block: B:696:0x1170  */
    /* JADX WARN: Code duplicated, block: B:697:0x119a  */
    /* JADX WARN: Code duplicated, block: B:69:0x0140  */
    /* JADX WARN: Code duplicated, block: B:70:0x014b  */
    /* JADX WARN: Code duplicated, block: B:72:0x0151  */
    /* JADX WARN: Code duplicated, block: B:73:0x0153  */
    /* JADX WARN: Code duplicated, block: B:75:0x0157 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x0159 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x015b  */
    /* JADX WARN: Code duplicated, block: B:78:0x015e  */
    /* JADX WARN: Code duplicated, block: B:81:0x0164  */
    /* JADX WARN: Code duplicated, block: B:82:0x0165 A[PHI: r10
      0x0165: PHI (r10v8 int) = (r10v1 int), (r10v11 int) binds: [B:72:0x0151, B:81:0x0164] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:83:0x016e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x0170  */
    /* JADX WARN: Code duplicated, block: B:85:0x0173  */
    /* JADX WARN: Code duplicated, block: B:87:0x0177  */
    /* JADX WARN: Code duplicated, block: B:90:0x0181  */
    /* JADX WARN: Code duplicated, block: B:91:0x018c  */
    /* JADX WARN: Code duplicated, block: B:93:0x0194  */
    /* JADX WARN: Code duplicated, block: B:96:0x0199  */
    /* JADX WARN: Code duplicated, block: B:97:0x019d  */
    /* JADX WARN: Code duplicated, block: B:99:0x01a0 A[ADDED_TO_REGION] */
    /* JADX WARN: Multi-variable type inference failed */
    public static ArrayList a(rx0 rx0Var, x2 x2Var, long j, kw1 kw1Var, boolean z2, boolean z8, y41 y41Var) {
        int i4;
        ArrayList arrayList;
        long jP;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        boolean z10;
        long j10;
        long jW;
        long jW2;
        String str;
        int i17;
        rx0 rx0Var2;
        int iB;
        t81 t81Var;
        t81 t81Var2;
        boolean z11;
        x6 x6Var;
        d8 d8Var;
        rx0 rx0VarK;
        Pair pairG;
        by0 by0VarJ;
        kw1 kw1VarA;
        String str2;
        String str3;
        String str4;
        int i18;
        String str5;
        int i19;
        String str6;
        String str7;
        int i20;
        char c10;
        boolean z12;
        int i21;
        int i22;
        ry0 ry0Var;
        int i23;
        boolean z13;
        boolean z14;
        boolean z15;
        char c11;
        long j11;
        r71 r71VarJ;
        boolean z16;
        boolean z17;
        x6 x6Var2;
        ArrayList arrayList2;
        ArrayList arrayList3 = new ArrayList();
        int i24 = 0;
        while (true) {
            ArrayList arrayList4 = rx0Var.f12553e;
            if (i24 >= arrayList4.size()) {
                return arrayList3;
            }
            rx0 rx0Var3 = (rx0) arrayList4.get(i24);
            if (rx0Var3.f12996b != 1953653099) {
                arrayList2 = arrayList3;
                i17 = i24;
            } else {
                by0 by0VarJ2 = rx0Var.j(1836476516);
                by0VarJ2.getClass();
                rx0 rx0VarK2 = rx0Var3.k(1835297121);
                rx0VarK2.getClass();
                by0 by0VarJ3 = rx0VarK2.j(1751411826);
                by0VarJ3.getClass();
                bn0 bn0Var = by0VarJ3.f6695c;
                bn0Var.E(16);
                int iB2 = bn0Var.b();
                if (iB2 == 1936684398) {
                    i4 = 1;
                } else if (iB2 == 1986618469) {
                    i4 = 2;
                } else if (iB2 == 1952807028 || iB2 == 1935832172 || iB2 == 1937072756 || iB2 == 1668047728 || iB2 == 1937072752) {
                    i4 = 3;
                } else {
                    i4 = iB2 == 1835365473 ? 5 : -1;
                }
                int i25 = 0;
                if (i4 == -1) {
                    arrayList = arrayList3;
                } else {
                    by0 by0VarJ4 = rx0Var3.j(1953196132);
                    by0VarJ4.getClass();
                    bn0 bn0Var2 = by0VarJ4.f6695c;
                    bn0Var2.E(8);
                    int iB3 = (bn0Var2.b() >> 24) & 255;
                    bn0Var2.G(iB3 == 0 ? 8 : 16);
                    int iB4 = bn0Var2.b();
                    bn0Var2.G(4);
                    int i26 = bn0Var2.f6618b;
                    int i27 = 0;
                    while (true) {
                        int i28 = iB3 == 0 ? 4 : 8;
                        arrayList = arrayList3;
                        if (i27 >= i28) {
                            bn0Var2.G(i28);
                        } else {
                            if (bn0Var2.f6617a[i26 + i27] != -1) {
                                jP = iB3 == 0 ? bn0Var2.P() : bn0Var2.j();
                                if (jP != 0) {
                                    break;
                                }
                                break;
                            }
                            i27++;
                            arrayList3 = arrayList;
                        }
                        jP = -9223372036854775807L;
                        break;
                    }
                    bn0Var2.G(10);
                    int iL = bn0Var2.L();
                    bn0Var2.G(4);
                    int iB5 = bn0Var2.b();
                    int iB6 = bn0Var2.b();
                    bn0Var2.G(4);
                    int iB7 = bn0Var2.b();
                    int iB8 = bn0Var2.b();
                    int i29 = -65536;
                    if (iB5 != 0) {
                        if (iB5 == 0) {
                            if (iB6 != -65536) {
                                i10 = iB6;
                                i11 = iB7;
                                i12 = 0;
                                iB5 = 0;
                            } else {
                                if (iB7 != 65536) {
                                    if (iB7 == -65536) {
                                        if (iB8 == 0) {
                                            z10 = false;
                                        } else {
                                            z10 = true;
                                        }
                                        iB7 = -65536;
                                    } else {
                                        iB6 = -65536;
                                        i10 = iB6;
                                        i11 = iB7;
                                        i12 = 0;
                                        iB5 = 0;
                                    }
                                } else if (iB8 == 0) {
                                    z10 = false;
                                } else {
                                    z10 = true;
                                }
                                i11 = iB7;
                                if (true != z10) {
                                    int i30 = iB6;
                                    i15 = 270;
                                    i14 = i30;
                                } else {
                                    i12 = 0;
                                    iB5 = 0;
                                    i29 = -65536;
                                    iB6 = -65536;
                                    i10 = -65536;
                                }
                            }
                            i13 = iB5;
                            i16 = 16;
                        } else {
                            i10 = iB6;
                            i11 = iB7;
                            i12 = iB5;
                        }
                        if (i12 != i29) {
                            i13 = 65536;
                            if (i12 != 65536) {
                                i14 = iB6;
                                i15 = 0;
                                i13 = iB5;
                            }
                            i16 = 16;
                        } else {
                            i13 = i12;
                        }
                        if (i10 != 0 && i11 == 0 && iB8 == -65536) {
                            iB8 = -65536;
                            i14 = iB6;
                            i15 = 180;
                        } else {
                            i14 = iB6;
                            i15 = 0;
                        }
                        i16 = 16;
                    } else if (iB6 != 65536) {
                        iB5 = 0;
                        if (iB5 == 0) {
                            if (iB6 != -65536) {
                                i10 = iB6;
                                i11 = iB7;
                                i12 = 0;
                                iB5 = 0;
                            } else {
                                if (iB7 != 65536) {
                                    if (iB7 == -65536) {
                                        if (iB8 == 0) {
                                            z10 = false;
                                        } else {
                                            z10 = true;
                                        }
                                        iB7 = -65536;
                                    } else {
                                        iB6 = -65536;
                                        i10 = iB6;
                                        i11 = iB7;
                                        i12 = 0;
                                        iB5 = 0;
                                    }
                                } else if (iB8 == 0) {
                                    z10 = false;
                                } else {
                                    z10 = true;
                                }
                                i11 = iB7;
                                if (true != z10) {
                                    int i31 = iB6;
                                    i15 = 270;
                                    i14 = i31;
                                } else {
                                    i12 = 0;
                                    iB5 = 0;
                                    i29 = -65536;
                                    iB6 = -65536;
                                    i10 = -65536;
                                }
                            }
                            i13 = iB5;
                            i16 = 16;
                        } else {
                            i10 = iB6;
                            i11 = iB7;
                            i12 = iB5;
                        }
                        if (i12 != i29) {
                            i13 = 65536;
                            if (i12 != 65536) {
                                i14 = iB6;
                                i15 = 0;
                                i13 = iB5;
                            }
                            i16 = 16;
                        } else {
                            i13 = i12;
                        }
                        if (i10 != 0) {
                            i14 = iB6;
                            i15 = 0;
                        } else {
                            i14 = iB6;
                            i15 = 0;
                        }
                        i16 = 16;
                    } else {
                        if (iB7 == -65536) {
                            if (iB8 == 0) {
                                z17 = false;
                            } else {
                                z16 = true;
                                z17 = true;
                            }
                            if (z16 != z17) {
                                i15 = 90;
                                i13 = 0;
                                i16 = 16;
                                i14 = 65536;
                            } else {
                                iB5 = 0;
                                iB6 = 65536;
                                if (iB5 == 0) {
                                    if (iB6 != -65536) {
                                        i10 = iB6;
                                        i11 = iB7;
                                        i12 = 0;
                                        iB5 = 0;
                                    } else {
                                        if (iB7 != 65536) {
                                            if (iB7 == -65536) {
                                                if (iB8 == 0) {
                                                    z10 = false;
                                                } else {
                                                    z10 = true;
                                                }
                                                iB7 = -65536;
                                            } else {
                                                iB6 = -65536;
                                                i10 = iB6;
                                                i11 = iB7;
                                                i12 = 0;
                                                iB5 = 0;
                                            }
                                        } else if (iB8 == 0) {
                                            z10 = false;
                                        } else {
                                            z10 = true;
                                        }
                                        i11 = iB7;
                                        if (true != z10) {
                                            int i32 = iB6;
                                            i15 = 270;
                                            i14 = i32;
                                        } else {
                                            i12 = 0;
                                            iB5 = 0;
                                            i29 = -65536;
                                            iB6 = -65536;
                                            i10 = -65536;
                                        }
                                    }
                                    i13 = iB5;
                                    i16 = 16;
                                } else {
                                    i10 = iB6;
                                    i11 = iB7;
                                    i12 = iB5;
                                }
                                if (i12 != i29) {
                                    i13 = 65536;
                                    if (i12 != 65536) {
                                        i14 = iB6;
                                        i15 = 0;
                                        i13 = iB5;
                                    }
                                    i16 = 16;
                                } else {
                                    i13 = i12;
                                }
                                if (i10 != 0) {
                                    i14 = iB6;
                                    i15 = 0;
                                } else {
                                    i14 = iB6;
                                    i15 = 0;
                                }
                                i16 = 16;
                            }
                        } else if (iB7 == 65536) {
                            z17 = iB8 != 0;
                            iB7 = 65536;
                        } else {
                            iB6 = 65536;
                            iB5 = 0;
                            if (iB5 == 0) {
                                if (iB6 != -65536) {
                                    i10 = iB6;
                                    i11 = iB7;
                                    i12 = 0;
                                    iB5 = 0;
                                } else {
                                    if (iB7 != 65536) {
                                        if (iB7 == -65536) {
                                            if (iB8 == 0) {
                                                z10 = false;
                                            } else {
                                                z10 = true;
                                            }
                                            iB7 = -65536;
                                        } else {
                                            iB6 = -65536;
                                            i10 = iB6;
                                            i11 = iB7;
                                            i12 = 0;
                                            iB5 = 0;
                                        }
                                    } else if (iB8 == 0) {
                                        z10 = false;
                                    } else {
                                        z10 = true;
                                    }
                                    i11 = iB7;
                                    if (true != z10) {
                                        int i33 = iB6;
                                        i15 = 270;
                                        i14 = i33;
                                    } else {
                                        i12 = 0;
                                        iB5 = 0;
                                        i29 = -65536;
                                        iB6 = -65536;
                                        i10 = -65536;
                                    }
                                }
                                i13 = iB5;
                                i16 = 16;
                            } else {
                                i10 = iB6;
                                i11 = iB7;
                                i12 = iB5;
                            }
                            if (i12 != i29) {
                                i13 = 65536;
                                if (i12 != 65536) {
                                    i14 = iB6;
                                    i15 = 0;
                                    i13 = iB5;
                                }
                                i16 = 16;
                            } else {
                                i13 = i12;
                            }
                            if (i10 != 0) {
                                i14 = iB6;
                                i15 = 0;
                            } else {
                                i14 = iB6;
                                i15 = 0;
                            }
                            i16 = 16;
                        }
                        z16 = true;
                        if (z16 != z17) {
                            i15 = 90;
                            i13 = 0;
                            i16 = 16;
                            i14 = 65536;
                        } else {
                            iB5 = 0;
                            iB6 = 65536;
                            if (iB5 == 0) {
                                if (iB6 != -65536) {
                                    i10 = iB6;
                                    i11 = iB7;
                                    i12 = 0;
                                    iB5 = 0;
                                } else {
                                    if (iB7 != 65536) {
                                        if (iB7 == -65536) {
                                            if (iB8 == 0) {
                                                z10 = false;
                                            } else {
                                                z10 = true;
                                            }
                                            iB7 = -65536;
                                        } else {
                                            iB6 = -65536;
                                            i10 = iB6;
                                            i11 = iB7;
                                            i12 = 0;
                                            iB5 = 0;
                                        }
                                    } else if (iB8 == 0) {
                                        z10 = false;
                                    } else {
                                        z10 = true;
                                    }
                                    i11 = iB7;
                                    if (true != z10) {
                                        int i34 = iB6;
                                        i15 = 270;
                                        i14 = i34;
                                    } else {
                                        i12 = 0;
                                        iB5 = 0;
                                        i29 = -65536;
                                        iB6 = -65536;
                                        i10 = -65536;
                                    }
                                }
                                i13 = iB5;
                                i16 = 16;
                            } else {
                                i10 = iB6;
                                i11 = iB7;
                                i12 = iB5;
                            }
                            if (i12 != i29) {
                                i13 = 65536;
                                if (i12 != 65536) {
                                    i14 = iB6;
                                    i15 = 0;
                                    i13 = iB5;
                                }
                                i16 = 16;
                            } else {
                                i13 = i12;
                            }
                            if (i10 != 0) {
                                i14 = iB6;
                                i15 = 0;
                            } else {
                                i14 = iB6;
                                i15 = 0;
                            }
                            i16 = 16;
                        }
                    }
                    bn0Var2.G(i16);
                    short sN = bn0Var2.N();
                    int i35 = i4;
                    bn0Var2.G(2);
                    short sN2 = bn0Var2.N();
                    int i36 = iL;
                    boolean z18 = (((long) iB8) * ((long) i13)) - (((long) i14) * ((long) iB7)) < 0;
                    long j12 = j == -9223372036854775807L ? jP : j;
                    long j13 = c(by0VarJ2.f6695c).f9988c;
                    if (j12 == -9223372036854775807L) {
                        j10 = j13;
                        jW = -9223372036854775807L;
                    } else {
                        j10 = j13;
                        jW = zr0.w(j12, 1000000L, j10, RoundingMode.DOWN);
                    }
                    rx0 rx0VarK3 = rx0VarK2.k(1835626086);
                    rx0VarK3.getClass();
                    rx0 rx0VarK4 = rx0VarK3.k(1937007212);
                    rx0VarK4.getClass();
                    by0 by0VarJ5 = rx0VarK2.j(1835296868);
                    by0VarJ5.getClass();
                    bn0 bn0Var3 = by0VarJ5.f6695c;
                    bn0Var3.E(8);
                    int iB9 = (bn0Var3.b() >> 24) & 255;
                    bn0Var3.G(iB9 == 0 ? 8 : 16);
                    long jP2 = bn0Var3.P();
                    int i37 = bn0Var3.f6618b;
                    int i38 = 0;
                    while (true) {
                        int i39 = iB9 == 0 ? 4 : 8;
                        if (i38 >= i39) {
                            bn0Var3.G(i39);
                            jW2 = -9223372036854775807L;
                            break;
                        }
                        if (bn0Var3.f6617a[i37 + i38] != -1) {
                            long jP3 = iB9 == 0 ? bn0Var3.P() : bn0Var3.j();
                            jW2 = jP3 == 0 ? -9223372036854775807L : zr0.w(jP3, 1000000L, jP2, RoundingMode.DOWN);
                            break;
                        }
                        i38++;
                    }
                    int iL2 = bn0Var3.L();
                    int i40 = 3;
                    char c12 = 2;
                    char[] cArr = {(char) (((iL2 >> 10) & 31) + 96), (char) (((iL2 >> 5) & 31) + 96), (char) ((iL2 & 31) + 96)};
                    int i41 = 0;
                    while (true) {
                        if (i41 >= i40) {
                            str = new String(cArr);
                            break;
                        }
                        char c13 = cArr[i41];
                        if (c13 < 'a' || c13 > 'z') {
                            str = null;
                            break;
                        }
                        i41++;
                        i40 = 3;
                    }
                    by0 by0VarJ6 = rx0VarK4.j(1937011556);
                    String str8 = "BoxParsers";
                    if (by0VarJ6 == null) {
                        yv0.A("BoxParsers", "Ignoring track where sample table (stbl) box is missing a sample description (stsd).");
                    } else {
                        bn0 bn0Var4 = by0VarJ6.f6695c;
                        bn0Var4.E(12);
                        int iB10 = bn0Var4.b();
                        long j14 = jW;
                        char c14 = 3;
                        bi.b bVar = new bi.b(iB10, 3);
                        int i42 = i15;
                        int i43 = 0;
                        while (i43 < iB10) {
                            char c15 = c14;
                            int i44 = bn0Var4.f6618b;
                            int i45 = i42;
                            int iB11 = bn0Var4.b();
                            boolean z19 = iB11 > 0 ? 1 : i25;
                            int i46 = iB11;
                            String str9 = "childAtomSize must be positive";
                            tt.l("childAtomSize must be positive", z19);
                            int iB12 = bn0Var4.b();
                            long j15 = jW2;
                            if (iB12 == 1635148593 || iB12 == 1635148595 || iB12 == 1701733238 || iB12 == 1831958048 || iB12 == 1836070006 || iB12 == 1752589105 || iB12 == 1751479857 || iB12 == 1987470129 || iB12 == 1987471665 || iB12 == 1932670515 || iB12 == 1211250227 || iB12 == 1748121139 || iB12 == 1987063864 || iB12 == 1987063865 || iB12 == 1635135537 || iB12 == 1685479798 || iB12 == 1685479729 || iB12 == 1685481573 || iB12 == 1685481521 || iB12 == 1634760241 || iB12 == 1684108849) {
                                sN = sN;
                                iB10 = iB10;
                                sN2 = sN2;
                                i24 = i24;
                                i35 = i35;
                                i36 = i36;
                                j14 = j14;
                                int i47 = i46;
                                j15 = j15;
                                bi.b bVar2 = bVar;
                                int i48 = iB4;
                                i44 = i44;
                                String str10 = str;
                                bn0Var4.E(i44 + 16);
                                bn0Var4.G(16);
                                int iL3 = bn0Var4.L();
                                int iL4 = bn0Var4.L();
                                bn0Var4.G(50);
                                int i49 = bn0Var4.f6618b;
                                i43 = i43;
                                int iIntValue = 1701733238;
                                if (iB12 == 1701733238) {
                                    Pair pairJ = j(bn0Var4, i44, i47);
                                    if (pairJ != null) {
                                        iIntValue = ((Integer) pairJ.first).intValue();
                                        kw1VarA = kw1Var == null ? null : kw1Var.a(((y6) pairJ.second).f14770b);
                                        ((y6[]) bVar2.f2894d)[i43] = (y6) pairJ.second;
                                    } else {
                                        i44 = i44;
                                        kw1VarA = kw1Var;
                                    }
                                    bn0Var4.E(i49);
                                } else {
                                    i44 = i44;
                                    kw1VarA = kw1Var;
                                    iIntValue = iB12;
                                }
                                if (iIntValue == 1831958048) {
                                    str2 = "video/mpeg";
                                } else if (iIntValue == 1211250227) {
                                    iIntValue = 1211250227;
                                    str2 = "video/3gpp";
                                } else {
                                    str2 = null;
                                }
                                kw1 kw1Var2 = kw1VarA;
                                int i50 = i49;
                                boolean z20 = z18;
                                float fH = 1.0f;
                                rx0Var3 = rx0Var3;
                                String str11 = str8;
                                int iC = -1;
                                List listJ = null;
                                int i51 = -1;
                                int i52 = -1;
                                int i53 = -1;
                                hx hxVar = null;
                                int i54 = 8;
                                int i55 = 8;
                                int i56 = -1;
                                int i57 = -1;
                                int i58 = -1;
                                boolean z21 = false;
                                ByteBuffer byteBufferOrder = null;
                                String strB = null;
                                mc1 mc1VarA = null;
                                int i59 = -1;
                                byte[] bArrCopyOfRange = null;
                                j1 j1Var = null;
                                e6 e6Var = null;
                                while (i50 - i44 < i47) {
                                    bn0Var4.E(i50);
                                    int i60 = bn0Var4.f6618b;
                                    int iB13 = bn0Var4.b();
                                    int i61 = i50;
                                    if (iB13 != 0) {
                                        i19 = iB13;
                                    } else {
                                        if (bn0Var4.f6618b - i44 == i47) {
                                            break;
                                        }
                                        i19 = 0;
                                    }
                                    tt.l(str9, i19 > 0);
                                    int iB14 = bn0Var4.b();
                                    if (iB14 == 1635148611) {
                                        int i62 = i60 + 8;
                                        tt.l(null, str2 == null);
                                        bn0Var4.E(i62);
                                        c2 c2VarA = c2.a(bn0Var4);
                                        listJ = c2VarA.f6751a;
                                        bVar2.f2892b = c2VarA.f6752b;
                                        if (z21) {
                                            z15 = true;
                                        } else {
                                            fH = c2VarA.f6760k;
                                            z15 = false;
                                        }
                                        String str12 = c2VarA.f6761l;
                                        int i63 = c2VarA.j;
                                        i53 = c2VarA.f6757g;
                                        int i64 = c2VarA.f6758h;
                                        int i65 = c2VarA.f6759i;
                                        int i66 = c2VarA.f6755e;
                                        i55 = c2VarA.f6756f;
                                        iC = i65;
                                        z21 = z15;
                                        str7 = str9;
                                        strB = str12;
                                        bVar2 = bVar2;
                                        iIntValue = iIntValue;
                                        i20 = i64;
                                        i54 = i66;
                                        str6 = MimeTypes.VIDEO_H264;
                                        str11 = str11;
                                        i56 = i63;
                                    } else {
                                        if (iB14 == 1752589123) {
                                            int i67 = i60 + 8;
                                            tt.l(null, str2 == null);
                                            bn0Var4.E(i67);
                                            y2 y2VarA = y2.a(bn0Var4, false, null);
                                            listJ = y2VarA.f14707a;
                                            bVar2.f2892b = y2VarA.f14708b;
                                            if (z21) {
                                                z14 = true;
                                            } else {
                                                fH = y2VarA.f14717l;
                                                z14 = false;
                                            }
                                            int i68 = y2VarA.f14718m;
                                            int i69 = y2VarA.f14709c;
                                            String str13 = y2VarA.f14719n;
                                            int i70 = y2VarA.f14716k;
                                            if (i70 == -1) {
                                                i70 = i51;
                                            }
                                            int i71 = y2VarA.f14710d;
                                            int i72 = y2VarA.f14711e;
                                            int i73 = y2VarA.f14714h;
                                            int i74 = y2VarA.f14715i;
                                            boolean z22 = z14;
                                            int i75 = y2VarA.j;
                                            int i76 = y2VarA.f14712f;
                                            int i77 = y2VarA.f14713g;
                                            int i78 = i70;
                                            hxVar = y2VarA.f14720o;
                                            iC = i75;
                                            i57 = i72;
                                            i54 = i76;
                                            i58 = i71;
                                            i51 = i78;
                                            str7 = str9;
                                            i59 = i69;
                                            bVar2 = bVar2;
                                            iIntValue = iIntValue;
                                            strB = str13;
                                            i53 = i73;
                                            i20 = i74;
                                            str6 = MimeTypes.VIDEO_H265;
                                            str11 = str11;
                                            i55 = i77;
                                            z21 = z22;
                                            i56 = i68;
                                        } else if (iB14 == 1818785347) {
                                            int i79 = i60 + 8;
                                            tt.l("lhvC must follow hvcC atom", MimeTypes.VIDEO_H265.equals(str2));
                                            if (hxVar != null) {
                                                z13 = ((v61) hxVar.f8821b).size() >= 2;
                                            } else {
                                                z13 = false;
                                                hxVar = null;
                                            }
                                            tt.l("must have at least two layers", z13);
                                            bn0Var4.E(i79);
                                            hxVar.getClass();
                                            y2 y2VarA2 = y2.a(bn0Var4, true, hxVar);
                                            tt.l("nalUnitLengthFieldLength must be same for both hvcC and lhvC atoms", bVar2.f2892b == y2VarA2.f14708b);
                                            int i80 = y2VarA2.f14714h;
                                            if (i80 != -1) {
                                                tt.l("colorSpace must be the same for both views", i53 == i80);
                                            }
                                            int i81 = y2VarA2.f14715i;
                                            if (i81 != -1) {
                                                tt.l("colorRange must be the same for both views", i52 == i81);
                                            }
                                            int i82 = y2VarA2.j;
                                            if (i82 != -1) {
                                                tt.l("colorTransfer must be the same for both views", iC == i82);
                                            }
                                            tt.l("bitdepthLuma must be the same for both views", i54 == y2VarA2.f14712f);
                                            tt.l("bitdepthChroma must be the same for both views", i55 == y2VarA2.f14713g);
                                            if (listJ == null) {
                                                throw ra.a(null, "initializationData must be already set from hvcC atom");
                                            }
                                            s61 s61Var = v61.f13811b;
                                            r61 r61Var = new r61(4);
                                            r61Var.b(listJ);
                                            r61Var.b(y2VarA2.f14707a);
                                            listJ = r61Var.f();
                                            strB = y2VarA2.f14719n;
                                            str7 = str9;
                                            str6 = "video/mv-hevc";
                                            i20 = i52;
                                            bVar2 = bVar2;
                                            iIntValue = iIntValue;
                                            str11 = str11;
                                        } else if (iB14 == 1987470147) {
                                            int i83 = i60 + 8;
                                            tt.l(null, str2 == null);
                                            bn0Var4.E(i83);
                                            bi.b bVarK = bi.b.k(bn0Var4);
                                            listJ = (List) bVarK.f2894d;
                                            bVar2.f2892b = bVarK.f2892b;
                                            strB = (String) bVarK.f2895e;
                                            i54 = bVarK.f2893c;
                                            i55 = i54;
                                            str7 = str9;
                                            str6 = "video/vvc";
                                            i20 = i52;
                                            bVar2 = bVar2;
                                            iIntValue = iIntValue;
                                            str11 = str11;
                                            i56 = 16;
                                        } else if (iB14 == 1986361461) {
                                            bn0Var4.E(i60 + 8);
                                            int i84 = bn0Var4.f6618b;
                                            str6 = str2;
                                            dl0 dl0Var = null;
                                            while (i84 - i60 < i19) {
                                                bn0Var4.E(i84);
                                                int iB15 = bn0Var4.b();
                                                tt.l(str9, iB15 > 0);
                                                int i85 = i52;
                                                if (bn0Var4.b() == 1702454643) {
                                                    bn0Var4.E(i84 + 8);
                                                    int i86 = bn0Var4.f6618b;
                                                    while (true) {
                                                        if (i86 - i84 >= iB15) {
                                                            i23 = iB15;
                                                            dl0Var = null;
                                                            break;
                                                        }
                                                        bn0Var4.E(i86);
                                                        int iB16 = bn0Var4.b();
                                                        tt.l(str9, iB16 > 0);
                                                        i23 = iB15;
                                                        if (bn0Var4.b() == 1937011305) {
                                                            bn0Var4.G(4);
                                                            int iK = bn0Var4.K();
                                                            dl0Var = new dl0(new g6(1 == (iK & 1), (iK & 2) == 2, (iK & 8) == 8), 4);
                                                            break;
                                                        }
                                                        i86 += iB16;
                                                        iB15 = i23;
                                                    }
                                                } else {
                                                    i23 = iB15;
                                                }
                                                i84 += i23;
                                                i52 = i85;
                                                str9 = str9;
                                            }
                                            str7 = str9;
                                            i20 = i52;
                                            if (dl0Var == null) {
                                                ry0Var = null;
                                                c10 = 3;
                                            } else {
                                                c10 = 3;
                                                ry0Var = new ry0(dl0Var, 3);
                                            }
                                            if (ry0Var != null) {
                                                dl0 dl0Var2 = (dl0) ry0Var.f12567b;
                                                if (hxVar == null) {
                                                    hxVar = null;
                                                } else if (((v61) hxVar.f8821b).size() >= 2) {
                                                    g6 g6Var = (g6) dl0Var2.f7314b;
                                                    tt.l("both eye views must be marked as available", g6Var.f8190a && g6Var.f8191b);
                                                    tt.l("for MV-HEVC, eye_views_reversed must be set to false", !((g6) dl0Var2.f7314b).f8192c);
                                                }
                                                if (i51 == -1) {
                                                    if (true != ((g6) dl0Var2.f7314b).f8192c) {
                                                        bVar2 = bVar2;
                                                        iIntValue = iIntValue;
                                                        i51 = 4;
                                                    } else {
                                                        i51 = 5;
                                                    }
                                                }
                                            }
                                            bVar2 = bVar2;
                                            iIntValue = iIntValue;
                                            hxVar = hxVar;
                                            i54 = i54;
                                            i55 = i55;
                                            hxVar = hxVar;
                                            i54 = i54;
                                            i55 = i55;
                                        } else {
                                            str6 = str2;
                                            str7 = str9;
                                            i20 = i52;
                                            c10 = 3;
                                            if (iB14 == 1685480259 || iB14 == 1685485123 || iB14 == 1685485379) {
                                                bVar2 = bVar2;
                                                iIntValue = iIntValue;
                                                hxVar = hxVar;
                                                i54 = i54;
                                                i55 = i55;
                                                mc1VarA = mc1.a(bn0Var4);
                                            } else if (iB14 == 1987076931) {
                                                int i87 = i60 + 12;
                                                tt.l(null, str6 == null);
                                                bn0Var4.E(i87);
                                                byte bK = (byte) bn0Var4.K();
                                                byte bK2 = (byte) bn0Var4.K();
                                                int iK2 = bn0Var4.K();
                                                int i88 = iK2 >> 4;
                                                int i89 = iK2 >> 1;
                                                String str14 = iIntValue == 1987063864 ? "video/x-vnd.on2.vp8" : "video/x-vnd.on2.vp9";
                                                if (str14.equals("video/x-vnd.on2.vp9")) {
                                                    byte[] bArr = eb0.f7605a;
                                                    i21 = 2;
                                                    i22 = 1;
                                                    listJ = v61.j(new byte[]{1, 1, bK, 2, 1, bK2, 3, 1, (byte) i88, 4, 1, (byte) (i89 & 7)});
                                                } else {
                                                    i21 = 2;
                                                    i22 = 1;
                                                }
                                                int i90 = iK2 & 1;
                                                int iK3 = bn0Var4.K();
                                                int iK4 = bn0Var4.K();
                                                int iB17 = bm1.b(iK3);
                                                i20 = i22 != i90 ? i21 : 1;
                                                iC = bm1.c(iK4);
                                                bVar2 = bVar2;
                                                iIntValue = iIntValue;
                                                i54 = i88;
                                                str6 = str14;
                                                str11 = str11;
                                                i53 = iB17;
                                                i55 = i54;
                                            } else {
                                                if (iB14 == 1635135811) {
                                                    int i91 = i19 - 8;
                                                    byte[] bArr2 = new byte[i91];
                                                    bn0Var4.H(bArr2, 0, i91);
                                                    listJ = v61.j(bArr2);
                                                    b2 b2VarI = b2.i(bArr2);
                                                    if (b2VarI != null) {
                                                        strB = (String) b2VarI.f6416f;
                                                        iC = b2VarI.f6415e;
                                                        int i92 = b2VarI.f6414d;
                                                        i53 = b2VarI.f6413c;
                                                        i54 = b2VarI.f6412b;
                                                        i20 = i92;
                                                        i55 = i54;
                                                    }
                                                    str6 = MimeTypes.VIDEO_AV1;
                                                } else if (iB14 == 1668050025) {
                                                    if (byteBufferOrder == null) {
                                                        byteBufferOrder = ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN);
                                                    }
                                                    ByteBuffer byteBuffer = byteBufferOrder;
                                                    byteBuffer.position(21);
                                                    byteBuffer.putShort(bn0Var4.N());
                                                    byteBuffer.putShort(bn0Var4.N());
                                                    byteBufferOrder = byteBuffer;
                                                } else if (iB14 == 1835295606) {
                                                    if (byteBufferOrder == null) {
                                                        byteBufferOrder = ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN);
                                                    }
                                                    ByteBuffer byteBuffer2 = byteBufferOrder;
                                                    short sN3 = bn0Var4.N();
                                                    short sN4 = bn0Var4.N();
                                                    short sN5 = bn0Var4.N();
                                                    short sN6 = bn0Var4.N();
                                                    iIntValue = iIntValue;
                                                    short sN7 = bn0Var4.N();
                                                    hx hxVar2 = hxVar;
                                                    short sN8 = bn0Var4.N();
                                                    int i93 = i54;
                                                    short sN9 = bn0Var4.N();
                                                    int i94 = i55;
                                                    short sN10 = bn0Var4.N();
                                                    long jP4 = bn0Var4.P();
                                                    long jP5 = bn0Var4.P();
                                                    bVar2 = bVar2;
                                                    byteBuffer2.position(1);
                                                    byteBuffer2.putShort(sN7);
                                                    byteBuffer2.putShort(sN8);
                                                    byteBuffer2.putShort(sN3);
                                                    byteBuffer2.putShort(sN4);
                                                    byteBuffer2.putShort(sN5);
                                                    byteBuffer2.putShort(sN6);
                                                    byteBuffer2.putShort(sN9);
                                                    byteBuffer2.putShort(sN10);
                                                    byteBuffer2.putShort((short) (jP4 / 10000));
                                                    byteBuffer2.putShort((short) (jP5 / 10000));
                                                    byteBufferOrder = byteBuffer2;
                                                    hxVar = hxVar2;
                                                    i54 = i93;
                                                    i55 = i94;
                                                } else {
                                                    bVar2 = bVar2;
                                                    iIntValue = iIntValue;
                                                    hxVar = hxVar;
                                                    i54 = i54;
                                                    i55 = i55;
                                                    if (iB14 == 1681012275) {
                                                        tt.l(null, str6 == null);
                                                        str6 = "video/3gpp";
                                                        hxVar = hxVar;
                                                        i54 = i54;
                                                        i55 = i55;
                                                    } else {
                                                        if (iB14 == 1702061171) {
                                                            tt.l(null, str6 == null);
                                                            e6 e6VarI = i(i60, bn0Var4);
                                                            String str15 = (String) e6VarI.f7565c;
                                                            byte[] bArr3 = (byte[]) e6VarI.f7566d;
                                                            if (bArr3 != null) {
                                                                listJ = v61.j(bArr3);
                                                            }
                                                            e6Var = e6VarI;
                                                            str6 = str15;
                                                        } else if (iB14 == 1651798644) {
                                                            bn0Var4.E(i60 + 8);
                                                            bn0Var4.G(4);
                                                            j1Var = new j1(bn0Var4.P(), bn0Var4.P());
                                                        } else if (iB14 == 1885434736) {
                                                            bn0Var4.E(i60 + 8);
                                                            fH = bn0Var4.h() / bn0Var4.h();
                                                            str11 = str11;
                                                            hxVar = hxVar;
                                                            i54 = i54;
                                                            i55 = i55;
                                                            z21 = true;
                                                        } else if (iB14 == 1937126244) {
                                                            int i95 = i60 + 8;
                                                            while (true) {
                                                                if (i95 - i60 >= i19) {
                                                                    bArrCopyOfRange = null;
                                                                    break;
                                                                }
                                                                bn0Var4.E(i95);
                                                                int iB18 = bn0Var4.b() + i95;
                                                                if (bn0Var4.b() == 1886547818) {
                                                                    bArrCopyOfRange = Arrays.copyOfRange(bn0Var4.f6617a, i95, iB18);
                                                                    break;
                                                                }
                                                                i95 = iB18;
                                                            }
                                                        } else if (iB14 == 1936995172) {
                                                            int iK5 = bn0Var4.K();
                                                            bn0Var4.G(3);
                                                            if (iK5 == 0) {
                                                                int iK6 = bn0Var4.K();
                                                                if (iK6 == 0) {
                                                                    str11 = str11;
                                                                    i51 = 0;
                                                                } else if (iK6 == 1) {
                                                                    str11 = str11;
                                                                    i51 = 1;
                                                                } else if (iK6 == 2) {
                                                                    str11 = str11;
                                                                    i51 = 2;
                                                                } else if (iK6 == 3) {
                                                                    i51 = 3;
                                                                    str11 = str11;
                                                                }
                                                            }
                                                        } else if (iB14 == 1634760259) {
                                                            int i96 = i19 - 12;
                                                            byte[] bArr4 = new byte[i96];
                                                            bn0Var4.E(i60 + 12);
                                                            bn0Var4.H(bArr4, 0, i96);
                                                            strB = eb0.b(bArr4);
                                                            listJ = v61.j(bArr4);
                                                            bn0 bn0Var5 = new bn0(bArr4);
                                                            byte[] bArr5 = bn0Var5.f6617a;
                                                            gl0 gl0Var = new gl0(bArr5, bArr5.length);
                                                            gl0Var.d(bn0Var5.f6618b * 8);
                                                            int i97 = 1;
                                                            gl0Var.l(1);
                                                            int i98 = 8;
                                                            int iH = gl0Var.h(8);
                                                            int i99 = 0;
                                                            int iB19 = -1;
                                                            int i100 = -1;
                                                            int iC2 = -1;
                                                            int i101 = -1;
                                                            int iH2 = -1;
                                                            while (i99 < iH) {
                                                                gl0Var.l(i97);
                                                                int iH3 = gl0Var.h(i98);
                                                                int i102 = 0;
                                                                while (i102 < iH3) {
                                                                    gl0Var.f(6);
                                                                    boolean zG = gl0Var.g();
                                                                    gl0Var.e();
                                                                    gl0Var.l(11);
                                                                    gl0Var.f(4);
                                                                    iH2 = gl0Var.h(4) + 8;
                                                                    gl0Var.l(1);
                                                                    if (zG) {
                                                                        int iH4 = gl0Var.h(i98);
                                                                        int iH5 = gl0Var.h(i98);
                                                                        gl0Var.l(1);
                                                                        boolean zG2 = gl0Var.g();
                                                                        iB19 = bm1.b(iH4);
                                                                        int i103 = true != zG2 ? 2 : 1;
                                                                        iC2 = bm1.c(iH5);
                                                                        i100 = i103;
                                                                    }
                                                                    i102++;
                                                                    i101 = iH2;
                                                                    i98 = 8;
                                                                }
                                                                i99++;
                                                                i98 = 8;
                                                                i97 = 1;
                                                            }
                                                            bm1 bm1Var = new bm1(iB19, i100, iC2, null, i101, iH2);
                                                            int i104 = bm1Var.f6601e;
                                                            int i105 = bm1Var.f6602f;
                                                            int i106 = bm1Var.f6597a;
                                                            int i107 = bm1Var.f6598b;
                                                            iC = bm1Var.f6599c;
                                                            i54 = i104;
                                                            i55 = i105;
                                                            i20 = i107;
                                                            str6 = "video/apv";
                                                            str11 = str11;
                                                            hxVar = hxVar;
                                                            i53 = i106;
                                                        } else if (iB14 == 1668246642 && i53 == -1) {
                                                            if (iC == -1) {
                                                                int iB20 = bn0Var4.b();
                                                                if (iB20 == 1852009592 || iB20 == 1852009571) {
                                                                    int iL5 = bn0Var4.L();
                                                                    int iL6 = bn0Var4.L();
                                                                    bn0Var4.G(2);
                                                                    if (i19 != 19) {
                                                                        z12 = false;
                                                                    } else if ((bn0Var4.K() & 128) != 0) {
                                                                        i19 = 19;
                                                                        z12 = true;
                                                                    } else {
                                                                        i19 = 19;
                                                                        z12 = false;
                                                                    }
                                                                    int iB21 = bm1.b(iL5);
                                                                    int i108 = true != z12 ? 2 : 1;
                                                                    i53 = iB21;
                                                                    iC = bm1.c(iL6);
                                                                    i20 = i108;
                                                                } else {
                                                                    str11 = str11;
                                                                    yv0.A(str11, "Unsupported color type: ".concat(sy0.h(iB20)));
                                                                    iC = -1;
                                                                    i53 = -1;
                                                                }
                                                            } else {
                                                                str11 = str11;
                                                                hxVar = hxVar;
                                                                i54 = i54;
                                                                i55 = i55;
                                                                i53 = -1;
                                                            }
                                                        }
                                                        str11 = str11;
                                                        hxVar = hxVar;
                                                        i54 = i54;
                                                        i55 = i55;
                                                    }
                                                }
                                                bVar2 = bVar2;
                                                iIntValue = iIntValue;
                                                str11 = str11;
                                            }
                                            hxVar = hxVar;
                                            i54 = i54;
                                            i55 = i55;
                                        }
                                        i50 = i61 + i19;
                                        str11 = str11;
                                        str2 = str6;
                                        iIntValue = iIntValue;
                                        i52 = i20;
                                        str9 = str7;
                                        i47 = i47;
                                        bVar2 = bVar2;
                                    }
                                    i50 = i61 + i19;
                                    str11 = str11;
                                    str2 = str6;
                                    iIntValue = iIntValue;
                                    i52 = i20;
                                    str9 = str7;
                                    i47 = i47;
                                    bVar2 = bVar2;
                                }
                                String str16 = str2;
                                i46 = i47;
                                int i109 = i52;
                                bi.b bVar3 = bVar2;
                                int i110 = i54;
                                int i111 = i55;
                                str8 = str11;
                                c15 = 3;
                                c12 = 2;
                                if (mc1VarA != null) {
                                    str3 = mc1VarA.f10574b;
                                    str4 = "video/dolby-vision";
                                } else {
                                    str3 = strB;
                                    str4 = str16;
                                }
                                if (str4 == null) {
                                    str5 = str10;
                                    z18 = z20;
                                    i18 = i48;
                                    i45 = i45;
                                    bVar = bVar3;
                                } else {
                                    nx1 nx1Var = new nx1();
                                    i18 = i48;
                                    nx1Var.c(i18);
                                    nx1Var.e(str4);
                                    nx1Var.j = str3;
                                    nx1Var.f11044u = iL3;
                                    nx1Var.f11045v = iL4;
                                    nx1Var.f11046w = i58;
                                    nx1Var.f11047x = i57;
                                    nx1Var.B = fH;
                                    i45 = i45;
                                    nx1Var.f11049z = i45;
                                    z18 = z20;
                                    nx1Var.A = z18;
                                    nx1Var.C = bArrCopyOfRange;
                                    nx1Var.D = i51;
                                    nx1Var.f11040q = listJ;
                                    nx1Var.f11039p = i56;
                                    nx1Var.F = i59;
                                    nx1Var.f11041r = kw1Var2;
                                    str5 = str10;
                                    nx1Var.f11028d = str5;
                                    nx1Var.E = new bm1(i53, i109, iC, byteBufferOrder != null ? byteBufferOrder.array() : null, i110, i111);
                                    j1 j1Var2 = j1Var;
                                    if (j1Var2 != null) {
                                        nx1Var.f11032h = bp1.u(j1Var2.f9240a);
                                        nx1Var.f11033i = bp1.u(j1Var2.f9241b);
                                    } else {
                                        e6 e6Var2 = e6Var;
                                        if (e6Var2 != null) {
                                            nx1Var.f11032h = bp1.u(e6Var2.f7563a);
                                            nx1Var.f11033i = bp1.u(e6Var2.f7564b);
                                        }
                                    }
                                    bVar = bVar3;
                                    bVar.f2895e = nx1Var.b();
                                }
                            } else if (iB12 == 1836069985 || iB12 == 1701733217 || iB12 == 1633889587 || iB12 == 1700998451 || iB12 == 1633889588 || iB12 == 1835823201 || iB12 == 1685353315 || iB12 == 1685353317 || iB12 == 1685353320 || iB12 == 1685353324 || iB12 == 1685353336 || iB12 == 1935764850 || iB12 == 1935767394 || iB12 == 1819304813 || iB12 == 1936684916 || iB12 == 1953984371 || iB12 == 778924082 || iB12 == 778924083 || iB12 == 1835557169 || iB12 == 1835560241 || iB12 == 1634492771 || iB12 == 1634492791 || iB12 == 1970037111 || iB12 == 1332770163 || iB12 == 1716281667 || iB12 == 1767992678 || iB12 == 1768973165 || iB12 == 1718641517) {
                                bi.b bVar4 = bVar;
                                int i112 = iB4;
                                str5 = str;
                                bn0 bn0Var6 = bn0Var4;
                                h(bn0Var6, iB12, i44, i46, i112, str5, z8, kw1Var, bVar4, i43);
                                bn0Var4 = bn0Var6;
                                i44 = i44;
                                i46 = i46;
                                i43 = i43;
                                z18 = z18;
                                rx0Var3 = rx0Var3;
                                str8 = str8;
                                i45 = i45;
                                c12 = 2;
                                i18 = i112;
                                bVar = bVar4;
                                c15 = 3;
                            } else {
                                if (iB12 == 1414810956 || iB12 == 1954034535 || iB12 == 2004251764 || iB12 == 1937010800 || iB12 == 1664495672 || iB12 == 1836070003 || iB12 == 1952807028) {
                                    bn0Var4.E(i44 + 16);
                                    String str17 = "application/ttml+xml";
                                    if (iB12 == 1414810956) {
                                        j11 = Long.MAX_VALUE;
                                        r71VarJ = null;
                                        c11 = 255;
                                        if (str17 != null) {
                                            nx1 nx1Var2 = new nx1();
                                            nx1Var2.c(iB4);
                                            nx1Var2.e(str17);
                                            nx1Var2.f11028d = str;
                                            nx1Var2.f11042s = j11;
                                            nx1Var2.f11040q = r71VarJ;
                                            bVar.f2895e = new jy1(nx1Var2);
                                            bn0Var4 = bn0Var4;
                                        } else {
                                            bn0Var4 = bn0Var4;
                                        }
                                    } else if (iB12 == 1954034535) {
                                        int i113 = i46 - 16;
                                        byte[] bArr6 = new byte[i113];
                                        bn0Var4.H(bArr6, 0, i113);
                                        str17 = "application/x-quicktime-tx3g";
                                        bn0Var4 = bn0Var4;
                                        r71VarJ = v61.j(bArr6);
                                        iB10 = iB10;
                                        j11 = Long.MAX_VALUE;
                                        c11 = 255;
                                        if (str17 != null) {
                                            nx1 nx1Var3 = new nx1();
                                            nx1Var3.c(iB4);
                                            nx1Var3.e(str17);
                                            nx1Var3.f11028d = str;
                                            nx1Var3.f11042s = j11;
                                            nx1Var3.f11040q = r71VarJ;
                                            bVar.f2895e = new jy1(nx1Var3);
                                            bn0Var4 = bn0Var4;
                                        } else {
                                            bn0Var4 = bn0Var4;
                                        }
                                    } else {
                                        if (iB12 == 2004251764) {
                                            str17 = "application/x-mp4-vtt";
                                        } else if (iB12 == 1937010800) {
                                            j11 = 0;
                                            r71VarJ = null;
                                            c11 = 255;
                                            if (str17 != null) {
                                                nx1 nx1Var4 = new nx1();
                                                nx1Var4.c(iB4);
                                                nx1Var4.e(str17);
                                                nx1Var4.f11028d = str;
                                                nx1Var4.f11042s = j11;
                                                nx1Var4.f11040q = r71VarJ;
                                                bVar.f2895e = new jy1(nx1Var4);
                                                bn0Var4 = bn0Var4;
                                            } else {
                                                bn0Var4 = bn0Var4;
                                            }
                                        } else if (iB12 == 1664495672) {
                                            bVar.f2893c = 1;
                                            str17 = "application/x-mp4-cea-608";
                                        } else {
                                            if (iB12 == 1836070003) {
                                                int i114 = bn0Var4.f6618b;
                                                bn0Var4.G(4);
                                                if (bn0Var4.b() == 1702061171) {
                                                    byte[] bArr7 = (byte[]) i(i114, bn0Var4).f7566d;
                                                    if (bArr7 == null || bArr7.length != 64) {
                                                        c11 = 255;
                                                        iB10 = iB10;
                                                    } else {
                                                        iz.N(bArr7.length == 64);
                                                        ArrayList arrayList5 = new ArrayList(16);
                                                        int i115 = 0;
                                                        while (i115 < bArr7.length - 3) {
                                                            bn0 bn0Var7 = bn0Var4;
                                                            byte[] bArr8 = bArr7;
                                                            int i116 = (bArr7[i115] << 24) | ((bArr7[i115 + 1] & 255) << 16) | ((bArr8[i115 + 2] & 255) << 8) | (bArr8[i115 + 3] & 255);
                                                            String str18 = zr0.f15760a;
                                                            int i117 = ((i116 >> 8) & 255) - 128;
                                                            int i118 = (i116 >> 16) & 255;
                                                            int i119 = (i116 & 255) - 128;
                                                            arrayList5.add(String.format("%06x", Integer.valueOf(Math.max(0, Math.min(((i119 * 17790) / UnityAdsConstants.AdOperations.SHOW_TIMEOUT_MS) + i118, 255)) | (Math.max(0, Math.min(((i117 * 14075) / UnityAdsConstants.AdOperations.SHOW_TIMEOUT_MS) + i118, 255)) << 16) | (Math.max(0, Math.min((i118 - ((i119 * 3455) / UnityAdsConstants.AdOperations.SHOW_TIMEOUT_MS)) - ((i117 * 7169) / UnityAdsConstants.AdOperations.SHOW_TIMEOUT_MS), 255)) << 8))));
                                                            i115 += 4;
                                                            iB10 = iB10;
                                                            bArr7 = bArr8;
                                                            bn0Var4 = bn0Var7;
                                                        }
                                                        bn0Var4 = bn0Var4;
                                                        iB10 = iB10;
                                                        c11 = 255;
                                                        Iterator it = arrayList5.iterator();
                                                        StringBuilder sb2 = new StringBuilder();
                                                        bp1.H(sb2, it, ", ");
                                                        String string = sb2.toString();
                                                        StringBuilder sb3 = new StringBuilder(a4.a.c(a4.a.c(String.valueOf((int) sN).length() + 7, 10, String.valueOf((int) sN2)), 1, string));
                                                        sb3.append("size: ");
                                                        sb3.append((int) sN);
                                                        sb3.append("x");
                                                        sb3.append((int) sN2);
                                                        String strJ = a4.a.j(sb3, "\npalette: ", string, "\n");
                                                        String str19 = zr0.f15760a;
                                                        r71VarJ = v61.j(strJ.getBytes(StandardCharsets.UTF_8));
                                                        str17 = "application/vobsub";
                                                    }
                                                } else {
                                                    bn0Var4 = bn0Var4;
                                                    iB10 = iB10;
                                                    c11 = 255;
                                                    r71VarJ = null;
                                                    str17 = null;
                                                }
                                                j11 = Long.MAX_VALUE;
                                            } else {
                                                bn0Var4 = bn0Var4;
                                                iB10 = iB10;
                                                c11 = 255;
                                                str17 = "text/x-unknown";
                                                j11 = Long.MAX_VALUE;
                                                r71VarJ = null;
                                            }
                                            if (str17 != null) {
                                                nx1 nx1Var5 = new nx1();
                                                nx1Var5.c(iB4);
                                                nx1Var5.e(str17);
                                                nx1Var5.f11028d = str;
                                                nx1Var5.f11042s = j11;
                                                nx1Var5.f11040q = r71VarJ;
                                                bVar.f2895e = new jy1(nx1Var5);
                                                bn0Var4 = bn0Var4;
                                            } else {
                                                bn0Var4 = bn0Var4;
                                            }
                                        }
                                        j11 = Long.MAX_VALUE;
                                        r71VarJ = null;
                                        c11 = 255;
                                        if (str17 != null) {
                                            nx1 nx1Var6 = new nx1();
                                            nx1Var6.c(iB4);
                                            nx1Var6.e(str17);
                                            nx1Var6.f11028d = str;
                                            nx1Var6.f11042s = j11;
                                            nx1Var6.f11040q = r71VarJ;
                                            bVar.f2895e = new jy1(nx1Var6);
                                            bn0Var4 = bn0Var4;
                                        } else {
                                            bn0Var4 = bn0Var4;
                                        }
                                    }
                                    i45 = i45;
                                    i18 = iB4;
                                    str5 = str;
                                } else {
                                    if (iB12 == 1835365492 || iB12 == 1769222965) {
                                        bn0Var4.E(i44 + 16);
                                        if (iB12 == 1835365492) {
                                            bn0Var4.m();
                                            String strM = bn0Var4.m();
                                            if (strM != null) {
                                                nx1 nx1Var7 = new nx1();
                                                nx1Var7.c(iB4);
                                                nx1Var7.e(strM);
                                                bVar.f2895e = new jy1(nx1Var7);
                                            }
                                        } else if (iB12 == 1769222965) {
                                            int iK7 = bn0Var4.K();
                                            byte[] bArr9 = new byte[iK7];
                                            bn0Var4.H(bArr9, i25, iK7);
                                            nx1 nx1Var8 = new nx1();
                                            nx1Var8.c(iB4);
                                            nx1Var8.e("application/x-itut-t35");
                                            nx1Var8.f11040q = v61.j(bArr9);
                                            bVar.f2895e = new jy1(nx1Var8);
                                        }
                                        iB10 = iB10;
                                    } else {
                                        if (iB12 == 1667329389) {
                                            nx1 nx1Var9 = new nx1();
                                            nx1Var9.c(iB4);
                                            nx1Var9.e("application/x-camera-motion");
                                            bVar.f2895e = new jy1(nx1Var9);
                                        }
                                        sN = sN;
                                        iB10 = iB10;
                                        z18 = z18;
                                        sN2 = sN2;
                                        i24 = i24;
                                        str8 = str8;
                                        c15 = c15;
                                        c12 = c12;
                                        i35 = i35;
                                        i36 = i36;
                                        j14 = j14;
                                        i45 = i45;
                                        i46 = i46;
                                        j15 = j15;
                                    }
                                    i18 = iB4;
                                    str5 = str;
                                }
                                i18 = iB4;
                                str5 = str;
                            }
                            bn0Var4.E(i44 + i46);
                            int i120 = i43 + 1;
                            str = str5;
                            z18 = z18;
                            iB4 = i18;
                            i24 = i24;
                            sN2 = sN2;
                            rx0Var3 = rx0Var3;
                            i35 = i35;
                            i36 = i36;
                            j14 = j14;
                            jW2 = j15;
                            i25 = 0;
                            i43 = i120;
                            c12 = c12;
                            sN = sN;
                            str8 = str8;
                            i42 = i45;
                            c14 = c15;
                            iB10 = iB10;
                        }
                        int i121 = iB4;
                        long j16 = jW2;
                        i17 = i24;
                        int i122 = i35;
                        int i123 = i36;
                        long j17 = j14;
                        rx0Var2 = rx0Var3;
                        rx0 rx0VarK5 = rx0Var2.k(1953654118);
                        if (rx0VarK5 == null || (by0VarJ = rx0VarK5.j(1667785072)) == null) {
                            iB = -1;
                        } else {
                            bn0 bn0Var8 = by0VarJ.f6695c;
                            bn0Var8.E(8);
                            if (bn0Var8.B() >= 4) {
                                iB = bn0Var8.b();
                            } else {
                                iB = -1;
                            }
                        }
                        if (z2 || (rx0VarK = rx0Var2.k(1701082227)) == null || (pairG = g(rx0VarK)) == null) {
                            t81Var = null;
                            t81Var2 = null;
                        } else {
                            t81Var2 = (t81) pairG.first;
                            t81Var = (t81) pairG.second;
                        }
                        jy1 jy1VarB = (jy1) bVar.f2895e;
                        if (jy1VarB == null) {
                            y41Var = y41Var;
                            x6Var = null;
                        } else {
                            if (i123 != 0) {
                                px0 px0Var = new px0(i123);
                                nx1 nx1VarA = jy1VarB.a();
                                d8 d8Var2 = jy1VarB.f9557l;
                                if (d8Var2 != null) {
                                    z11 = true;
                                    d8Var = d8Var2.c(px0Var);
                                } else {
                                    z11 = true;
                                    d8Var = new d8(px0Var);
                                }
                                nx1VarA.f11034k = d8Var;
                                jy1VarB = nx1VarA.b();
                            } else {
                                z11 = true;
                            }
                            boolean zEquals = Objects.equals(jy1VarB.f9560o, "text/x-unknown") ^ z11;
                            w6 w6Var = new w6();
                            w6Var.f14101b = -1;
                            w6Var.f14102c = -1L;
                            w6Var.f14103d = -1L;
                            w6Var.f14104e = -9223372036854775807L;
                            w6Var.f14105f = -9223372036854775807L;
                            w6Var.f14107h = 0;
                            w6Var.f14111m = z11;
                            w6Var.f14112n = -1;
                            w6Var.f14100a = i121;
                            w6Var.f14101b = i122;
                            w6Var.f14102c = jP2;
                            w6Var.f14103d = j10;
                            w6Var.f14104e = j17;
                            w6Var.f14105f = j16;
                            w6Var.f14106g = jy1VarB;
                            w6Var.f14107h = bVar.f2893c;
                            w6Var.f14108i = (y6[]) ((y6[]) bVar.f2894d).clone();
                            w6Var.j = bVar.f2892b;
                            w6Var.f14109k = t81Var2;
                            w6Var.f14110l = t81Var;
                            w6Var.f14111m = zEquals;
                            w6Var.f14112n = iB;
                            w6Var.f14106g.getClass();
                            x6Var = new x6(w6Var);
                            y41Var = y41Var;
                        }
                    }
                    x6Var2 = (x6) y41Var.apply(x6Var);
                    if (x6Var2 != null) {
                        rx0 rx0VarK6 = rx0Var2.k(1835297121);
                        rx0VarK6.getClass();
                        rx0 rx0VarK7 = rx0VarK6.k(1835626086);
                        rx0VarK7.getClass();
                        rx0 rx0VarK8 = rx0VarK7.k(1937007212);
                        rx0VarK8.getClass();
                        a7 a7VarF = f(x6Var2, rx0VarK8, x2Var);
                        arrayList2 = arrayList;
                        arrayList2.add(a7VarF);
                    } else {
                        arrayList2 = arrayList;
                    }
                }
                i17 = i24;
                rx0Var2 = rx0Var3;
                x6Var = null;
                x6Var2 = (x6) y41Var.apply(x6Var);
                if (x6Var2 != null) {
                    rx0 rx0VarK9 = rx0Var2.k(1835297121);
                    rx0VarK9.getClass();
                    rx0 rx0VarK10 = rx0VarK9.k(1835626086);
                    rx0VarK10.getClass();
                    rx0 rx0VarK11 = rx0VarK10.k(1937007212);
                    rx0VarK11.getClass();
                    a7 a7VarF2 = f(x6Var2, rx0VarK11, x2Var);
                    arrayList2 = arrayList;
                    arrayList2.add(a7VarF2);
                } else {
                    arrayList2 = arrayList;
                }
            }
            i24 = i17 + 1;
            arrayList3 = arrayList2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:160:0x0305 A[Catch: all -> 0x0095, TryCatch #2 {all -> 0x0095, blocks: (B:19:0x0070, B:21:0x0076, B:32:0x00b1, B:34:0x00bd, B:35:0x00c8, B:38:0x00d3, B:41:0x00e0, B:44:0x00ed, B:47:0x00fa, B:50:0x0107, B:52:0x0113, B:60:0x012f, B:61:0x014d, B:62:0x0160, B:65:0x016c, B:68:0x0179, B:71:0x0186, B:74:0x0193, B:77:0x01a0, B:80:0x01ad, B:83:0x01ba, B:86:0x01c7, B:89:0x01d4, B:92:0x01e1, B:96:0x01f3, B:98:0x01f7, B:100:0x0208, B:102:0x0211, B:104:0x0218, B:110:0x0225, B:116:0x0234, B:160:0x0305, B:117:0x024a, B:119:0x0251, B:121:0x025d, B:122:0x0271, B:135:0x029a, B:138:0x02a7, B:141:0x02b4, B:144:0x02c1, B:147:0x02cd, B:150:0x02d9, B:153:0x02e3, B:156:0x02ef, B:159:0x02fb, B:161:0x0323, B:162:0x032a), top: B:261:0x0070 }] */
    /* JADX WARN: Code duplicated, block: B:210:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:219:0x03e7  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static d8 b(by0 by0Var) {
        int i4;
        boolean z2;
        d8 d8Var;
        d8 d8Var2;
        d8 d8VarB;
        d8 d8Var3;
        d8 d8Var4;
        int iF;
        d8 d8Var5;
        Object objK;
        String str;
        bn0 bn0Var = by0Var.f6695c;
        int i10 = 8;
        bn0Var.E(8);
        boolean z8 = false;
        d8 d8Var6 = new d8(new m7[0]);
        while (bn0Var.B() >= i10) {
            int i11 = bn0Var.f6618b;
            int iB = bn0Var.b() + i11;
            int iB2 = bn0Var.b();
            boolean z10 = true;
            String str2 = null;
            if (iB2 == 1835365473) {
                bn0Var.E(i11);
                bn0Var.G(i10);
                e(bn0Var);
                boolean z11 = z8;
                while (true) {
                    int i12 = bn0Var.f6618b;
                    if (i12 < iB) {
                        int iB3 = bn0Var.b() + i12;
                        if (bn0Var.b() == 1768715124) {
                            bn0Var.E(i12);
                            bn0Var.G(i10);
                            ArrayList arrayList = new ArrayList();
                            ?? r7 = z11;
                            while (true) {
                                int i13 = bn0Var.f6618b;
                                if (i13 >= iB3) {
                                    break;
                                }
                                int iB4 = bn0Var.b();
                                if (iB4 < i10) {
                                    yv0.A("MetadataUtil", "Skipped empty metadata entry");
                                    objK = str2;
                                } else {
                                    int i14 = i13 + iB4;
                                    int iB5 = bn0Var.b();
                                    int i15 = iB5 >> 24;
                                    try {
                                        if (i14 - bn0Var.f6618b < i10) {
                                            String strH = sy0.h(iB5);
                                            StringBuilder sb2 = new StringBuilder(strH.length() + 30);
                                            sb2.append("Skipped empty metadata entry: ");
                                            sb2.append(strH);
                                            yv0.A("MetadataUtil", sb2.toString());
                                        } else {
                                            int i16 = i15 & 255;
                                            if (i16 == 169 || i16 == 253) {
                                                int i17 = iB5 & 16777215;
                                                if (i17 == 6516084) {
                                                    int iB6 = bn0Var.b();
                                                    if (bn0Var.b() == 1684108385) {
                                                        bn0Var.G(8);
                                                        String strL = bn0Var.l(iB6 - 16);
                                                        objK = new y4("und", strL, strL);
                                                    } else {
                                                        yv0.A("MetadataUtil", "Failed to parse comment attribute: ".concat(sy0.h(iB5)));
                                                        objK = null;
                                                    }
                                                } else if (i17 == 7233901 || i17 == 7631467) {
                                                    objK = s80.K(iB5, "TIT2", bn0Var);
                                                } else if (i17 == 6516589 || i17 == 7828084) {
                                                    objK = s80.K(iB5, "TCOM", bn0Var);
                                                } else if (i17 == 6578553) {
                                                    objK = s80.K(iB5, "TDRC", bn0Var);
                                                } else if (i17 == 4280916) {
                                                    objK = s80.K(iB5, "TPE1", bn0Var);
                                                } else if (i17 == 7630703) {
                                                    objK = s80.K(iB5, "TSSE", bn0Var);
                                                } else if (i17 == 6384738) {
                                                    objK = s80.K(iB5, "TALB", bn0Var);
                                                } else if (i17 == 7108978) {
                                                    objK = s80.K(iB5, "USLT", bn0Var);
                                                } else if (i17 == 6776174) {
                                                    objK = s80.K(iB5, "TCON", bn0Var);
                                                } else if (i17 == 6779504) {
                                                    objK = s80.K(iB5, "TIT1", bn0Var);
                                                } else if (i17 == 7173742) {
                                                    objK = s80.K(iB5, "MVNM", bn0Var);
                                                } else if (i17 == 7173737) {
                                                    objK = s80.Q(iB5, "MVIN", bn0Var, true, false);
                                                } else {
                                                    String strH2 = sy0.h(iB5);
                                                    StringBuilder sb3 = new StringBuilder(strH2.length() + 32);
                                                    sb3.append("Skipped unknown metadata entry: ");
                                                    sb3.append(strH2);
                                                    yv0.i("MetadataUtil", sb3.toString());
                                                    objK = null;
                                                }
                                            } else if (iB5 == 1735291493) {
                                                String strA = b5.a(s80.V(bn0Var) - 1);
                                                if (strA != null) {
                                                    objK = new f5("TCON", str2, v61.j(strA));
                                                } else {
                                                    yv0.A("MetadataUtil", "Failed to parse standard genre code");
                                                }
                                            } else if (iB5 == 1684632427) {
                                                objK = s80.Z(1684632427, "TPOS", bn0Var);
                                            } else if (iB5 == 1953655662) {
                                                objK = s80.Z(1953655662, "TRCK", bn0Var);
                                            } else if (iB5 == 1953329263) {
                                                objK = s80.Q(1953329263, "TBPM", bn0Var, z10, r7);
                                            } else if (iB5 == 1668311404) {
                                                objK = s80.Q(1668311404, "TCMP", bn0Var, z10, z10);
                                            } else if (iB5 == 1668249202) {
                                                int iB7 = bn0Var.b();
                                                if (bn0Var.b() == 1684108385) {
                                                    int iB8 = bn0Var.b() & 16777215;
                                                    if (iB8 == 13) {
                                                        str = "image/jpeg";
                                                    } else if (iB8 == 14) {
                                                        str = "image/png";
                                                        iB8 = 14;
                                                    } else {
                                                        str = str2;
                                                    }
                                                    if (str == null) {
                                                        StringBuilder sb4 = new StringBuilder(String.valueOf(iB8).length() + 30);
                                                        sb4.append("Unrecognized cover art flags: ");
                                                        sb4.append(iB8);
                                                        yv0.A("MetadataUtil", sb4.toString());
                                                    } else {
                                                        bn0Var.G(4);
                                                        int i18 = iB7 - 16;
                                                        byte[] bArr = new byte[i18];
                                                        bn0Var.H(bArr, r7, i18);
                                                        objK = new t4(str, str2, 3, bArr);
                                                    }
                                                } else {
                                                    yv0.A("MetadataUtil", "Failed to parse cover art attribute");
                                                }
                                            } else if (iB5 == 1631670868) {
                                                objK = s80.K(1631670868, "TPE2", bn0Var);
                                            } else if (iB5 == 1936682605) {
                                                objK = s80.K(1936682605, "TSOT", bn0Var);
                                            } else if (iB5 == 1936679276) {
                                                objK = s80.K(1936679276, "TSOA", bn0Var);
                                            } else if (iB5 == 1936679282) {
                                                objK = s80.K(1936679282, "TSOP", bn0Var);
                                            } else if (iB5 == 1936679265) {
                                                objK = s80.K(1936679265, "TSO2", bn0Var);
                                            } else if (iB5 == 1936679791) {
                                                objK = s80.K(1936679791, "TSOC", bn0Var);
                                            } else if (iB5 == 1920233063) {
                                                objK = s80.Q(1920233063, "ITUNESADVISORY", bn0Var, r7, r7);
                                            } else if (iB5 == 1885823344) {
                                                objK = s80.Q(1885823344, "ITUNESGAPLESS", bn0Var, r7, z10);
                                            } else if (iB5 == 1936683886) {
                                                objK = s80.K(1936683886, "TVSHOWSORT", bn0Var);
                                            } else if (iB5 == 1953919848) {
                                                objK = s80.K(1953919848, "TVSHOW", bn0Var);
                                            } else {
                                                if (iB5 == 757935405) {
                                                    String strL2 = str2;
                                                    String strL3 = strL2;
                                                    int i19 = -1;
                                                    int i20 = -1;
                                                    while (true) {
                                                        int i21 = bn0Var.f6618b;
                                                        if (i21 >= i14) {
                                                            break;
                                                        }
                                                        int iB9 = bn0Var.b();
                                                        int iB10 = bn0Var.b();
                                                        bn0Var.G(4);
                                                        if (iB10 == 1835360622) {
                                                            strL2 = bn0Var.l(iB9 - 12);
                                                        } else {
                                                            int i22 = iB9 - 12;
                                                            if (iB10 == 1851878757) {
                                                                strL3 = bn0Var.l(i22);
                                                            } else {
                                                                if (iB10 == 1684108385) {
                                                                    i20 = iB9;
                                                                }
                                                                if (iB10 == 1684108385) {
                                                                    i19 = i21;
                                                                }
                                                                bn0Var.G(i22);
                                                            }
                                                        }
                                                    }
                                                    if (strL2 != null && strL3 != null && i19 != -1) {
                                                        bn0Var.E(i19);
                                                        bn0Var.G(16);
                                                        objK = new c5(strL2, strL3, bn0Var.l(i20 - 16));
                                                    }
                                                } else {
                                                    String strH3 = sy0.h(iB5);
                                                    StringBuilder sb5 = new StringBuilder(strH3.length() + 32);
                                                    sb5.append("Skipped unknown metadata entry: ");
                                                    sb5.append(strH3);
                                                    yv0.i("MetadataUtil", sb5.toString());
                                                }
                                                objK = null;
                                            }
                                            bn0Var.E(i14);
                                        }
                                        objK = str2;
                                        bn0Var.E(i14);
                                    } catch (Throwable th2) {
                                        bn0Var.E(i14);
                                        throw th2;
                                    }
                                }
                                if (objK != null) {
                                    arrayList.add(objK);
                                }
                                i10 = 8;
                                r7 = 0;
                                z10 = true;
                                str2 = null;
                            }
                            if (!arrayList.isEmpty()) {
                                d8Var5 = new d8(arrayList);
                                break;
                            }
                            break;
                        }
                        bn0Var.E(iB3);
                        i10 = 8;
                        z11 = false;
                        z10 = true;
                        str2 = null;
                    }
                    d8Var5 = null;
                    break;
                }
                d8Var6 = d8Var6.b(d8Var5);
                i4 = 8;
            } else {
                if (iB2 == 1936553057) {
                    bn0Var.E(i11);
                    bn0Var.G(12);
                    while (true) {
                        int i23 = bn0Var.f6618b;
                        if (i23 < iB) {
                            int iB11 = bn0Var.b();
                            if (bn0Var.b() == 1935766900) {
                                if (iB11 >= 16) {
                                    bn0Var.G(4);
                                    int i24 = 0;
                                    int i25 = -1;
                                    for (int i26 = 0; i26 < 2; i26++) {
                                        int iK = bn0Var.K();
                                        int iK2 = bn0Var.K();
                                        if (iK == 0) {
                                            i25 = iK2;
                                        } else if (iK == 1) {
                                            i24 = iK2;
                                        }
                                    }
                                    if (i25 == 12) {
                                        iF = 240;
                                    } else if (i25 == 13) {
                                        iF = 120;
                                    } else {
                                        if (i25 != 21) {
                                            iF = -2147483647;
                                        } else {
                                            i4 = 8;
                                            if (bn0Var.B() < 8 || bn0Var.f6618b + 8 > iB) {
                                                iF = -2147483647;
                                            } else {
                                                int iB12 = bn0Var.b();
                                                int iB13 = bn0Var.b();
                                                if (iB12 < 12 || iB13 != 1936877170) {
                                                    iF = -2147483647;
                                                } else {
                                                    iF = bn0Var.f();
                                                }
                                            }
                                        }
                                        if (iF == -2147483647) {
                                            d8Var4 = new d8(new j5(i24, iF));
                                        }
                                        d8Var6 = d8Var6.b(d8Var4);
                                    }
                                    i4 = 8;
                                    if (iF == -2147483647) {
                                        d8Var4 = new d8(new j5(i24, iF));
                                    }
                                    d8Var6 = d8Var6.b(d8Var4);
                                }
                                d8Var4 = null;
                                d8Var6 = d8Var6.b(d8Var4);
                            } else {
                                bn0Var.E(i23 + iB11);
                            }
                        }
                        i4 = 8;
                        d8Var4 = null;
                        d8Var6 = d8Var6.b(d8Var4);
                    }
                } else {
                    i4 = 8;
                    if (iB2 == -1451722374) {
                        short sN = bn0Var.N();
                        bn0Var.G(2);
                        String strK = bn0Var.k(sN, StandardCharsets.UTF_8);
                        int iMax = Math.max(strK.lastIndexOf(43), strK.lastIndexOf(45));
                        try {
                            try {
                                cz0 cz0Var = new cz0(Float.parseFloat(strK.substring(0, iMax)), Float.parseFloat(strK.substring(iMax, strK.length() - 1)));
                                m7[] m7VarArr = new m7[1];
                                z2 = false;
                                try {
                                    m7VarArr[0] = cz0Var;
                                    d8Var3 = new d8(m7VarArr);
                                } catch (IndexOutOfBoundsException | NumberFormatException unused) {
                                    d8Var3 = null;
                                }
                            } catch (IndexOutOfBoundsException | NumberFormatException unused2) {
                                z2 = false;
                            }
                        } catch (IndexOutOfBoundsException | NumberFormatException unused3) {
                            z2 = false;
                        }
                        d8VarB = d8Var6.b(d8Var3);
                    } else {
                        z2 = false;
                        if (iB2 == 1667788908) {
                            try {
                                bn0Var.G(5);
                                int iB14 = bn0Var.b();
                                ArrayList arrayList2 = new ArrayList();
                                for (int i27 = 0; i27 < iB14; i27++) {
                                    long jD = bn0Var.d() / 10000;
                                    if (jD < 0) {
                                        jD = -9223372036854775807L;
                                    }
                                    d8Var = null;
                                    try {
                                        arrayList2.add(new n4(jD, -9223372036854775807L, false, new iz1(null, bn0Var.k(bn0Var.K(), StandardCharsets.UTF_8))));
                                    } catch (IndexOutOfBoundsException unused4) {
                                    }
                                }
                                d8Var = null;
                                d8Var2 = arrayList2.isEmpty() ? d8Var : new d8(arrayList2);
                            } catch (IndexOutOfBoundsException unused5) {
                                d8Var = null;
                            }
                            d8VarB = d8Var6.b(d8Var2);
                        }
                    }
                    d8Var6 = d8VarB;
                }
                bn0Var.E(iB);
                i10 = i4;
                z8 = z2;
            }
            z2 = false;
            bn0Var.E(iB);
            i10 = i4;
            z8 = z2;
        }
        return d8Var6;
    }

    public static kz0 c(bn0 bn0Var) {
        long jD;
        long jD2;
        bn0Var.E(8);
        if (((bn0Var.b() >> 24) & 255) == 0) {
            jD = bn0Var.P();
            jD2 = bn0Var.P();
        } else {
            jD = bn0Var.d();
            jD2 = bn0Var.d();
        }
        return new kz0(jD, jD2, bn0Var.P());
    }

    public static d8 d(rx0 rx0Var) {
        zw0 zw0Var;
        by0 by0VarJ = rx0Var.j(1751411826);
        by0 by0VarJ2 = rx0Var.j(1801812339);
        by0 by0VarJ3 = rx0Var.j(1768715124);
        if (by0VarJ != null && by0VarJ2 != null && by0VarJ3 != null) {
            bn0 bn0Var = by0VarJ.f6695c;
            bn0Var.E(16);
            if (bn0Var.b() == 1835299937) {
                bn0 bn0Var2 = by0VarJ2.f6695c;
                bn0Var2.E(12);
                int iB = bn0Var2.b();
                String[] strArr = new String[iB];
                for (int i4 = 0; i4 < iB; i4++) {
                    int iB2 = bn0Var2.b();
                    bn0Var2.G(4);
                    strArr[i4] = bn0Var2.k(iB2 - 8, StandardCharsets.UTF_8);
                }
                bn0 bn0Var3 = by0VarJ3.f6695c;
                bn0Var3.E(8);
                ArrayList arrayList = new ArrayList();
                while (bn0Var3.B() > 8) {
                    int iB3 = bn0Var3.b() + bn0Var3.f6618b;
                    int iB4 = bn0Var3.b() - 1;
                    if (iB4 < 0 || iB4 >= iB) {
                        a4.a.s(new StringBuilder(String.valueOf(iB4).length() + 41), "Skipped metadata with unknown key index: ", iB4, "BoxParsers");
                    } else {
                        String str = strArr[iB4];
                        while (true) {
                            int i10 = bn0Var3.f6618b;
                            if (i10 < iB3) {
                                int iB5 = bn0Var3.b();
                                if (bn0Var3.b() == 1684108385) {
                                    int iB6 = bn0Var3.b();
                                    int iB7 = bn0Var3.b();
                                    int i11 = iB5 - 16;
                                    byte[] bArr = new byte[i11];
                                    bn0Var3.H(bArr, 0, i11);
                                    try {
                                        zw0Var = new zw0(str, bArr, iB7, iB6);
                                        break;
                                    } catch (Exception unused) {
                                        a4.a.r(str, "Failed to parse metadata entry with key: ", "MetadataUtil");
                                        zw0Var = null;
                                        break;
                                    }
                                }
                                bn0Var3.E(i10 + iB5);
                            }
                            zw0Var = null;
                            break;
                        }
                        if (zw0Var != null) {
                            arrayList.add(zw0Var);
                        }
                    }
                    bn0Var3.E(iB3);
                }
                if (!arrayList.isEmpty()) {
                    return new d8(arrayList);
                }
            }
        }
        return null;
    }

    public static void e(bn0 bn0Var) {
        int i4 = bn0Var.f6618b;
        bn0Var.G(4);
        if (bn0Var.b() != 1751411826) {
            i4 += 4;
        }
        bn0Var.E(i4);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02a7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:103:0x02aa A[ADDED_TO_REGION, LOOP:14: B:103:0x02aa->B:105:0x02ae, LOOP_START, PHI: r11 r35 r36
      0x02aa: PHI (r11v10 int) = (r11v7 int), (r11v11 int) binds: [B:101:0x02a7, B:105:0x02ae] A[DONT_GENERATE, DONT_INLINE]
      0x02aa: PHI (r35v4 int) = (r35v1 int), (r35v8 int) binds: [B:101:0x02a7, B:105:0x02ae] A[DONT_GENERATE, DONT_INLINE]
      0x02aa: PHI (r36v5 int) = (r36v1 int), (r36v6 int) binds: [B:101:0x02a7, B:105:0x02ae] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:104:0x02ac A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:105:0x02ae A[LOOP:14: B:103:0x02aa->B:105:0x02ae, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:110:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:113:0x02da  */
    /* JADX WARN: Code duplicated, block: B:121:0x02fb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:122:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:123:0x030b  */
    /* JADX WARN: Code duplicated, block: B:124:0x030e  */
    /* JADX WARN: Code duplicated, block: B:129:0x0335 A[DONT_INVERT, LOOP:15: B:129:0x0335->B:133:0x033f, LOOP_START, PHI: r36
      0x0335: PHI (r36v2 int) = (r36v1 int), (r36v3 int) binds: [B:128:0x0333, B:133:0x033f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:130:0x0337  */
    /* JADX WARN: Code duplicated, block: B:133:0x033f A[LOOP:15: B:129:0x0335->B:133:0x033f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:134:0x0345 A[EDGE_INSN: B:134:0x0345->B:135:0x0346 BREAK  A[LOOP:15: B:129:0x0335->B:133:0x033f]] */
    /* JADX WARN: Code duplicated, block: B:136:0x0348 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:137:0x034a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:138:0x034c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:139:0x034e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:140:0x0350 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:141:0x0352  */
    /* JADX WARN: Code duplicated, block: B:142:0x0362  */
    /* JADX WARN: Code duplicated, block: B:143:0x0370  */
    /* JADX WARN: Code duplicated, block: B:144:0x0380  */
    /* JADX WARN: Code duplicated, block: B:145:0x0391  */
    /* JADX WARN: Code duplicated, block: B:147:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:148:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:151:0x040f  */
    /* JADX WARN: Code duplicated, block: B:152:0x0412  */
    /* JADX WARN: Code duplicated, block: B:157:0x0459  */
    /* JADX WARN: Code duplicated, block: B:162:0x048e  */
    /* JADX WARN: Code duplicated, block: B:165:0x04ac  */
    /* JADX WARN: Code duplicated, block: B:167:0x04b9  */
    /* JADX WARN: Code duplicated, block: B:195:0x056d  */
    /* JADX WARN: Code duplicated, block: B:197:0x0571  */
    /* JADX WARN: Code duplicated, block: B:199:0x057c  */
    /* JADX WARN: Code duplicated, block: B:202:0x0587 A[LOOP:4: B:200:0x0584->B:202:0x0587, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:205:0x05ac  */
    /* JADX WARN: Code duplicated, block: B:208:0x05b9  */
    /* JADX WARN: Code duplicated, block: B:209:0x05bb  */
    /* JADX WARN: Code duplicated, block: B:212:0x05ca  */
    /* JADX WARN: Code duplicated, block: B:214:0x05d8  */
    /* JADX WARN: Code duplicated, block: B:216:0x0614  */
    /* JADX WARN: Code duplicated, block: B:217:0x0616 A[LOOP:9: B:217:0x0616->B:222:0x0622, LOOP_START, PHI: r7
      0x0616: PHI (r7v25 int) = (r7v24 int), (r7v27 int) binds: [B:215:0x0612, B:222:0x0622] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:224:0x0626  */
    /* JADX WARN: Code duplicated, block: B:228:0x062f  */
    /* JADX WARN: Code duplicated, block: B:230:0x0635  */
    /* JADX WARN: Code duplicated, block: B:231:0x0637  */
    /* JADX WARN: Code duplicated, block: B:243:0x065c  */
    /* JADX WARN: Code duplicated, block: B:245:0x0664  */
    /* JADX WARN: Code duplicated, block: B:251:0x0679  */
    /* JADX WARN: Code duplicated, block: B:254:0x0682  */
    /* JADX WARN: Code duplicated, block: B:255:0x0684  */
    /* JADX WARN: Code duplicated, block: B:257:0x068d  */
    /* JADX WARN: Code duplicated, block: B:261:0x06d2  */
    /* JADX WARN: Code duplicated, block: B:262:0x06d4  */
    /* JADX WARN: Code duplicated, block: B:265:0x06da  */
    /* JADX WARN: Code duplicated, block: B:266:0x06dd  */
    /* JADX WARN: Code duplicated, block: B:268:0x06e1  */
    /* JADX WARN: Code duplicated, block: B:270:0x06e6  */
    /* JADX WARN: Code duplicated, block: B:272:0x06eb  */
    /* JADX WARN: Code duplicated, block: B:274:0x06ef  */
    /* JADX WARN: Code duplicated, block: B:275:0x06f3  */
    /* JADX WARN: Code duplicated, block: B:277:0x06f7  */
    /* JADX WARN: Code duplicated, block: B:278:0x06fd  */
    /* JADX WARN: Code duplicated, block: B:281:0x0709  */
    /* JADX WARN: Code duplicated, block: B:283:0x0717  */
    /* JADX WARN: Code duplicated, block: B:284:0x072b  */
    /* JADX WARN: Code duplicated, block: B:287:0x0739  */
    /* JADX WARN: Code duplicated, block: B:289:0x0776  */
    /* JADX WARN: Code duplicated, block: B:291:0x077a  */
    /* JADX WARN: Code duplicated, block: B:297:0x078e  */
    /* JADX WARN: Code duplicated, block: B:307:0x07f6  */
    /* JADX WARN: Code duplicated, block: B:321:0x0641 A[EDGE_INSN: B:321:0x0641->B:235:0x0641 BREAK  A[LOOP:6: B:226:0x062c->B:234:0x063e], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:323:0x063e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:336:0x0324 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:337:0x028c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:341:0x0285 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:342:0x0281 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:344:0x02b9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:345:0x0345 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:346:0x033d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x0198  */
    /* JADX WARN: Code duplicated, block: B:72:0x019b  */
    /* JADX WARN: Code duplicated, block: B:74:0x019f  */
    /* JADX WARN: Code duplicated, block: B:77:0x01ab A[LOOP:0: B:75:0x01a5->B:77:0x01ab, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:80:0x01c3 A[LOOP:1: B:79:0x01c1->B:80:0x01c3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:83:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:85:0x01f1 A[LOOP:3: B:84:0x01ef->B:85:0x01f1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:89:0x0239  */
    /* JADX WARN: Code duplicated, block: B:91:0x0264  */
    /* JADX WARN: Code duplicated, block: B:93:0x026a  */
    /* JADX WARN: Code duplicated, block: B:95:0x0272 A[LOOP:13: B:92:0x0268->B:95:0x0272, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v63 */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Type inference failed for: r16v10 */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v40 */
    /* JADX WARN: Type inference failed for: r1v43, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v66 */
    /* JADX WARN: Type inference failed for: r1v67 */
    /* JADX WARN: Type inference failed for: r30v10, types: [int[]] */
    /* JADX WARN: Type inference failed for: r30v11 */
    /* JADX WARN: Type inference failed for: r30v12 */
    /* JADX WARN: Type inference failed for: r30v13 */
    /* JADX WARN: Type inference failed for: r30v14 */
    /* JADX WARN: Type inference failed for: r30v17 */
    /* JADX WARN: Type inference failed for: r30v2 */
    /* JADX WARN: Type inference failed for: r30v7, types: [int[]] */
    /* JADX WARN: Type inference failed for: r30v8 */
    /* JADX WARN: Type inference failed for: r30v9 */
    /* JADX WARN: Type inference failed for: r32v0 */
    /* JADX WARN: Type inference failed for: r32v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r32v2 */
    /* JADX WARN: Type inference failed for: r5v42 */
    /* JADX WARN: Type inference failed for: r7v3, types: [int[]] */
    /* JADX WARN: Type inference failed for: r7v33 */
    /* JADX WARN: Type inference failed for: r7v35 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v64 */
    /* JADX WARN: Type inference failed for: r7v65 */
    /* JADX WARN: Type inference failed for: r7v7 */
    public static a7 f(x6 x6Var, rx0 rx0Var, x2 x2Var) throws ra {
        f6 b2Var;
        boolean z2;
        int iH;
        int iH2;
        int iH3;
        int i4;
        boolean z8;
        ArrayList arrayList;
        ?? r32;
        long[] jArr;
        int[] iArr;
        long[] jArr2;
        ?? r7;
        int i10;
        bn0 bn0Var;
        int iH4;
        int iH5;
        long j;
        long j10;
        int i11;
        int i12;
        int iB;
        int i13;
        int i14;
        int iH6;
        f6 f6Var;
        long j11;
        int i15;
        jy1 jy1Var;
        x6 x6Var2;
        long[] jArrCopyOf;
        int[] iArrCopyOf;
        long[] jArrCopyOf2;
        ?? CopyOf;
        boolean z10;
        int i16;
        int i17;
        ?? r16;
        int i18;
        ?? r30;
        long j12;
        long j13;
        long[] jArr3;
        int i19;
        String str;
        long j14;
        boolean zA;
        int i20;
        int iZzc;
        int i21;
        int[] iArr2;
        long j15;
        x6 x6Var3;
        int i22;
        jy1 jy1Var2;
        t81 t81Var;
        long j16;
        long jW;
        int[] iArrR;
        t81 t81Var2;
        int i23;
        int i24;
        x6 x6Var4;
        long[] jArr4;
        x6 x6Var5;
        long[] jArr5;
        int[] iArr3;
        ?? r15;
        boolean z11;
        int[] iArr4;
        int[] iArr5;
        int i25;
        int i26;
        int i27;
        boolean z12;
        x6 x6Var6;
        int[] iArr6;
        int[] iArr7;
        int i28;
        t81 t81Var3;
        int[] iArr8;
        ?? r31;
        long[] jArr6;
        long[] jArr7;
        boolean z13;
        boolean z14;
        long[] jArr8;
        int[] iArr9;
        ?? r17;
        ArrayList arrayList2;
        long[] jArr9;
        int i29;
        boolean z15;
        int i30;
        long jA;
        ?? r33;
        boolean z16;
        x6 x6Var7;
        long jA2;
        int i31;
        int i32;
        boolean z17;
        ?? r10;
        int i33;
        int i34;
        int i35;
        boolean z18;
        ?? r11;
        int i36;
        long jW2;
        boolean z19;
        ?? r34;
        long jA3;
        boolean z20;
        int[] iArr10;
        int[] iArr11;
        int i37;
        long[] jArr10;
        int i38;
        long jW3;
        int iBinarySearch;
        int i39;
        int i40;
        int i41;
        int i42;
        int i43;
        int i44;
        boolean z21;
        boolean z22;
        long jA4;
        int i45;
        long j17;
        long jW4;
        int i46;
        long[] jArr11;
        int[] iArr12;
        long j18;
        int iMax;
        int i47;
        int i48;
        long[] jArr12;
        int[] iArr13;
        int i49;
        int i50;
        int i51;
        int iMax2;
        int i52;
        long j19;
        int i53;
        x6 x6Var8 = x6Var;
        jy1 jy1Var3 = x6Var8.f14454g;
        by0 by0VarJ = rx0Var.j(1937011578);
        if (by0VarJ != null) {
            t5 t5Var = new t5();
            bn0 bn0Var2 = by0VarJ.f6695c;
            t5Var.f13114c = bn0Var2;
            bn0Var2.E(12);
            int iH7 = bn0Var2.h();
            if ("audio/raw".equals(jy1Var3.f9560o)) {
                int iF = zr0.f(jy1Var3.K) * jy1Var3.H;
                if (iH7 % iF != 0) {
                    yv0.A("BoxParsers", x8.b.b(new StringBuilder(String.valueOf(iF).length() + 66 + String.valueOf(iH7).length()), "Audio sample size mismatch. stsd sample size: ", iF, ", stsz sample size: ", iH7));
                    iH7 = iF;
                }
            }
            if (iH7 == 0) {
                iH7 = -1;
            }
            t5Var.f13112a = iH7;
            t5Var.f13113b = bn0Var2.h();
            b2Var = t5Var;
        } else {
            by0 by0VarJ2 = rx0Var.j(1937013298);
            if (by0VarJ2 == null) {
                throw ra.a(null, "Track has no sample table size information");
            }
            b2Var = new b2(by0VarJ2);
        }
        int iZza = b2Var.zza();
        if (iZza == 0) {
            return new a7(x6Var8, new long[0], new int[0], 0, new long[0], new int[0], new int[0], false, 0L, 0);
        }
        if (x6Var8.f14449b == 2) {
            long j20 = x6Var8.f14453f;
            if (j20 > 0) {
                jy1Var3.getClass();
                nx1 nx1Var = new nx1(jy1Var3);
                float f10 = iZza / (j20 / 1000000.0f);
                iz.l(f10 == -1.0f || f10 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                nx1Var.f11048y = f10;
                jy1 jy1Var4 = new jy1(nx1Var);
                w6 w6Var = new w6(x6Var8);
                w6Var.f14106g = jy1Var4;
                x6Var8 = new x6(w6Var);
            }
        }
        by0 by0VarJ3 = rx0Var.j(1937007471);
        if (by0VarJ3 == null) {
            by0VarJ3 = rx0Var.j(1668232756);
            by0VarJ3.getClass();
            z2 = true;
        } else {
            z2 = false;
        }
        by0 by0VarJ4 = rx0Var.j(1937011555);
        by0VarJ4.getClass();
        bn0 bn0Var3 = by0VarJ4.f6695c;
        by0 by0VarJ5 = rx0Var.j(1937011827);
        by0VarJ5.getClass();
        bn0 bn0Var4 = by0VarJ5.f6695c;
        by0 by0VarJ6 = rx0Var.j(1937011571);
        bn0 bn0Var5 = by0VarJ6 != null ? by0VarJ6.f6695c : null;
        by0 by0VarJ7 = rx0Var.j(1668576371);
        bn0 bn0Var6 = by0VarJ7 != null ? by0VarJ7.f6695c : null;
        d6 d6Var = new d6(bn0Var3, by0VarJ3.f6695c, z2);
        bn0Var4.E(12);
        int iH8 = bn0Var4.h() - 1;
        int iH9 = bn0Var4.h();
        int iH10 = bn0Var4.h();
        if (bn0Var6 != null) {
            bn0Var6.E(12);
            iH = bn0Var6.h();
        } else {
            iH = 0;
        }
        if (bn0Var5 != null) {
            bn0Var5.E(12);
            iH3 = bn0Var5.h();
            if (iH3 > 0) {
                iH2 = bn0Var5.h() - 1;
            } else {
                iH2 = -1;
                bn0Var5 = null;
            }
        } else {
            iH2 = -1;
            iH3 = 0;
        }
        int iZzb = b2Var.zzb();
        bn0 bn0Var7 = bn0Var6;
        jy1 jy1Var5 = x6Var8.f14454g;
        if (iZzb != -1) {
            String str2 = jy1Var5.f9560o;
            if (("audio/raw".equals(str2) || "audio/g711-mlaw".equals(str2) || "audio/g711-alaw".equals(str2)) && iH8 == 0) {
                z8 = iH == 0 && iH3 == 0;
                i4 = 0;
            }
            arrayList = new ArrayList();
            if (bn0Var5 == null) {
                r32 = 1;
            } else {
                r32 = 0;
            }
            if (z8) {
                i46 = d6Var.f7150a;
                jArr11 = new long[i46];
                iArr12 = new int[i46];
                while (d6Var.a()) {
                    int i54 = d6Var.f7151b;
                    jArr11[i54] = d6Var.f7153d;
                    iArr12[i54] = d6Var.f7152c;
                }
                j18 = iH10;
                iMax = Math.max(1, 8192 / iZzb);
                i48 = 0;
                for (i47 = 0; i47 < i46; i47++) {
                    int i55 = iArr12[i47];
                    String str3 = zr0.f15760a;
                    i48 += ((i55 + iMax) - 1) / iMax;
                }
                jArr12 = new long[i48];
                iArrCopyOf = new int[i48];
                jArrCopyOf = new long[i48];
                iArr13 = new int[i48];
                i49 = 0;
                i50 = 0;
                i51 = 0;
                iMax2 = 0;
                i52 = 0;
                while (i49 < i46) {
                    int i56 = iArr12[i49];
                    j19 = jArr11[i49];
                    int i57 = i46;
                    i53 = i56;
                    while (i53 > 0) {
                        int iMin = Math.min(iMax, i53);
                        jArr12[i52] = j19;
                        int i58 = i53;
                        int i59 = iZzb * iMin;
                        iArrCopyOf[i52] = i59;
                        i51 += i59;
                        iMax2 = Math.max(iMax2, i59);
                        jArrCopyOf[i52] = ((long) i50) * j18;
                        iArr13[i52] = 1;
                        j19 += (long) iArrCopyOf[i52];
                        i50 += iMin;
                        i53 = i58 - iMin;
                        i52++;
                        i49 = i49;
                    }
                    i49++;
                    i46 = i57;
                }
                long j21 = ((long) i50) * j18;
                j13 = i51;
                jy1Var = jy1Var5;
                j12 = j21;
                i19 = iMax2;
                arrayList = arrayList;
                jArr3 = jArr12;
                i18 = i48;
                r30 = iArr13;
                x6Var2 = x6Var8;
            } else {
                jArr = new long[iZza];
                iArr = new int[iZza];
                int i60 = i4;
                jArr2 = new long[iZza];
                int i61 = iH3;
                r7 = new int[iZza];
                i10 = i60;
                bn0Var = bn0Var5;
                iH4 = iH9;
                iH5 = iH2;
                j = 0;
                j10 = 0;
                i11 = iH;
                i12 = i61;
                iB = 0;
                i13 = 0;
                i14 = 0;
                iH6 = 0;
                f6Var = b2Var;
                j11 = 0;
                i15 = 0;
                while (true) {
                    if (i15 < iZza) {
                        jy1Var = jy1Var5;
                        x6Var2 = x6Var8;
                        jArrCopyOf = jArr2;
                        iArrCopyOf = iArr;
                        jArrCopyOf2 = jArr;
                        CopyOf = r7;
                        break;
                    }
                    j14 = j11;
                    zA = true;
                    while (true) {
                        if (i14 == 0) {
                            jy1Var = jy1Var5;
                            i20 = i14;
                            break;
                        }
                        zA = d6Var.a();
                        jy1Var = jy1Var5;
                        if (zA) {
                            i20 = 0;
                            break;
                        }
                        j14 = d6Var.f7153d;
                        i14 = d6Var.f7152c;
                        x6Var8 = x6Var8;
                        jy1Var5 = jy1Var;
                    }
                    x6Var2 = x6Var8;
                    if (!zA) {
                        yv0.A("BoxParsers", "Unexpected end of chunk data");
                        jArrCopyOf2 = Arrays.copyOf(jArr, i15);
                        iArrCopyOf = Arrays.copyOf(iArr, i15);
                        jArrCopyOf = Arrays.copyOf(jArr2, i15);
                        CopyOf = Arrays.copyOf((int[]) r7, i15);
                        iZza = i15;
                        break;
                    }
                    if (bn0Var7 != null) {
                        while (iH6 == 0) {
                            if (i11 > 0) {
                                iH6 = 0;
                                break;
                            }
                            i11--;
                            iH6 = bn0Var7.h();
                            iB = bn0Var7.b();
                        }
                        iH6--;
                    }
                    iZzc = f6Var.zzc();
                    long[] jArr13 = jArr;
                    int i62 = iZza;
                    long j22 = iZzc;
                    j10 += j22;
                    if (iZzc > i13) {
                        i13 = iZzc;
                    }
                    jArr13[i15] = j14;
                    iArr[i15] = iZzc;
                    int i63 = i20;
                    jArr2[i15] = j + ((long) iB);
                    r7[i15] = r32;
                    if (i15 == iH5) {
                        r7[i15] = 1;
                        arrayList.add(Integer.valueOf(i15));
                    }
                    if (bn0Var != null && i15 == iH5 && (i12 = i12 - 1) > 0) {
                        iH5 = bn0Var.h() - 1;
                    }
                    j += (long) iH10;
                    i21 = iH4 - 1;
                    if (i21 == 0) {
                        iH4 = i21;
                    } else if (i10 > 0) {
                        i10--;
                        iH4 = bn0Var4.h();
                        iH10 = bn0Var4.b();
                    } else {
                        iH4 = 0;
                    }
                    long j23 = j14 + j22;
                    i14 = i63 - 1;
                    i15++;
                    iZza = i62;
                    jArr = jArr13;
                    x6Var8 = x6Var2;
                    j11 = j23;
                    jy1Var5 = jy1Var;
                }
                long j24 = j + ((long) iB);
                if (bn0Var7 != null) {
                    z10 = true;
                    break;
                }
                while (true) {
                    if (i11 > 0) {
                        z10 = true;
                        break;
                    }
                    if (bn0Var7.h() != 0) {
                        z10 = false;
                        break;
                    }
                    bn0Var7.b();
                    i11--;
                }
                if (i12 == 0) {
                    i16 = iH4;
                    i17 = i12;
                } else if (iH4 == 0) {
                    if (i14 == 0) {
                        if (i10 == 0) {
                            jArrCopyOf2 = jArrCopyOf2;
                            z10 = z10;
                            iZza = iZza;
                            x6Var2 = x6Var2;
                            i10 = i10;
                            iH6 = iH6;
                            i17 = 0;
                            i16 = 0;
                            i14 = 0;
                        } else if (iH6 == 0) {
                            jArrCopyOf2 = jArrCopyOf2;
                            z10 = z10;
                            iZza = iZza;
                            x6Var2 = x6Var2;
                            iH6 = iH6;
                            i17 = 0;
                            i16 = 0;
                            i14 = 0;
                            i10 = 0;
                        } else if (z10) {
                            jArrCopyOf2 = jArrCopyOf2;
                            iZza = iZza;
                            r16 = CopyOf;
                            x6Var2 = x6Var2;
                        } else {
                            jArrCopyOf2 = jArrCopyOf2;
                            iZza = iZza;
                            x6Var2 = x6Var2;
                            z10 = false;
                            i17 = 0;
                            i16 = 0;
                            i14 = 0;
                            i10 = 0;
                            iH6 = 0;
                        }
                        int i64 = x6Var2.f14448a;
                        int length = String.valueOf(i10).length() + String.valueOf(i14).length() + String.valueOf(i16).length() + String.valueOf(i17).length() + String.valueOf(i64).length() + 66 + 35 + 26 + 33 + 36;
                        int length2 = String.valueOf(iH6).length();
                        if (true != z10) {
                            str = ", ctts invalid";
                        } else {
                            str = "";
                        }
                        StringBuilder sb2 = new StringBuilder(str.length() + length + length2);
                        a4.a.t(sb2, "Inconsistent stbl box for track ", i64, ": remainingSynchronizationSamples ", i17);
                        a4.a.t(sb2, ", remainingSamplesAtTimestampDelta ", i16, ", remainingSamplesInChunk ", i14);
                        a4.a.t(sb2, ", remainingTimestampDeltaChanges ", i10, ", remainingSamplesAtTimestampOffset ", iH6);
                        sb2.append(str);
                        yv0.A("BoxParsers", sb2.toString());
                        r16 = CopyOf;
                    } else {
                        i17 = 0;
                        i16 = 0;
                    }
                    i18 = iZza;
                    r30 = r16;
                    j12 = j24;
                    j13 = j10;
                    jArr3 = jArrCopyOf2;
                    i19 = i13;
                } else {
                    i16 = iH4;
                    i17 = 0;
                }
                int i65 = x6Var2.f14448a;
                int length3 = String.valueOf(i10).length() + String.valueOf(i14).length() + String.valueOf(i16).length() + String.valueOf(i17).length() + String.valueOf(i65).length() + 66 + 35 + 26 + 33 + 36;
                int length4 = String.valueOf(iH6).length();
                if (true != z10) {
                    str = ", ctts invalid";
                } else {
                    str = "";
                }
                StringBuilder sb3 = new StringBuilder(str.length() + length3 + length4);
                a4.a.t(sb3, "Inconsistent stbl box for track ", i65, ": remainingSynchronizationSamples ", i17);
                a4.a.t(sb3, ", remainingSamplesAtTimestampDelta ", i16, ", remainingSamplesInChunk ", i14);
                a4.a.t(sb3, ", remainingTimestampDeltaChanges ", i10, ", remainingSamplesAtTimestampOffset ", iH6);
                sb3.append(str);
                yv0.A("BoxParsers", sb3.toString());
                r16 = CopyOf;
                i18 = iZza;
                r30 = r16;
                j12 = j24;
                j13 = j10;
                jArr3 = jArrCopyOf2;
                i19 = i13;
            }
            iArr2 = iArrCopyOf;
            j15 = x6Var2.f14453f;
            if (j15 > 0) {
                jW4 = zr0.w(j13 * 8, 1000000L, j15, RoundingMode.HALF_DOWN);
                if (jW4 > 0 || jW4 >= 2147483647L) {
                    x6Var3 = x6Var2;
                } else {
                    jy1Var.getClass();
                    nx1 nx1Var2 = new nx1(jy1Var);
                    nx1Var2.f11032h = (int) jW4;
                    jy1 jy1Var6 = new jy1(nx1Var2);
                    w6 w6Var2 = new w6(x6Var2);
                    w6Var2.f14106g = jy1Var6;
                    x6Var3 = new x6(w6Var2);
                }
            } else {
                x6Var3 = x6Var2;
            }
            i22 = x6Var3.f14449b;
            jy1Var2 = x6Var3.f14454g;
            t81Var = x6Var3.j;
            j16 = x6Var3.f14450c;
            RoundingMode roundingMode = RoundingMode.DOWN;
            jW = zr0.w(j12, 1000000L, j16, roundingMode);
            iArrR = bp1.R(arrayList);
            t81Var2 = x6Var3.f14456i;
            if (t81Var2 == null) {
                zr0.x(jArrCopyOf, j16);
                return new a7(x6Var3, jArr3, iArr2, i19, jArrCopyOf, r30, iArrR, r32, jW, i18);
            }
            i23 = t81Var2.f13165b;
            i24 = 1;
            if (i23 == 1 || i22 != 1) {
                x6Var4 = x6Var3;
            } else {
                int length5 = jArrCopyOf.length;
                if (length5 >= 2) {
                    t81Var.getClass();
                    long jA5 = t81Var.a(0);
                    long jA6 = t81Var2.a(0);
                    long j25 = x6Var3.f14451d;
                    long jW5 = zr0.w(jA6, j16, j25, roundingMode);
                    j16 = j16;
                    long j26 = jA5 + jW5;
                    int i66 = length5 - 1;
                    int iMax3 = Math.max(0, Math.min(4, i66));
                    x6Var4 = x6Var3;
                    int iMax4 = Math.max(0, Math.min(length5 - 4, i66));
                    if (jArrCopyOf[0] <= jA5 && jA5 < jArrCopyOf[iMax3] && jArrCopyOf[iMax4] < j26 && j26 <= j12 + 2) {
                        long jMax = Math.max(0L, j12 - j26);
                        long j27 = jA5 - jArrCopyOf[0];
                        long j28 = jy1Var2.J;
                        long jW6 = zr0.w(j27, j28, j16, roundingMode);
                        long jW7 = zr0.w(jMax, j28, j16, roundingMode);
                        if (jW6 != 0) {
                            j17 = jW6;
                        } else if (jW7 != 0) {
                            j17 = 0;
                        }
                        if (j17 <= 2147483647L && jW7 <= 2147483647L) {
                            x2Var.f14391a = (int) j17;
                            x2Var.f14392b = (int) jW7;
                            zr0.x(jArrCopyOf, j16);
                            return new a7(x6Var4, jArr3, iArr2, i19, jArrCopyOf, r30, iArrR, r32, zr0.w(t81Var2.a(0), 1000000L, j25, roundingMode), i18);
                        }
                    }
                } else {
                    x6Var4 = x6Var3;
                }
                i24 = 1;
            }
            if (i23 == i24) {
                if (t81Var2.a(0) == 0) {
                    t81Var.getClass();
                    jA4 = t81Var.a(0);
                    for (i45 = 0; i45 < jArrCopyOf.length; i45++) {
                        jArrCopyOf[i45] = zr0.w(jArrCopyOf[i45] - jA4, 1000000L, j16, RoundingMode.DOWN);
                    }
                    return new a7(x6Var4, jArr3, iArr2, i19, jArrCopyOf, r30, iArrR, r32, zr0.w(j12 - jA4, 1000000L, j16, RoundingMode.DOWN), i18);
                }
                i24 = 1;
            }
            jArr4 = jArrCopyOf;
            x6Var5 = x6Var4;
            jArr5 = jArr3;
            iArr3 = iArr2;
            r15 = r30;
            if (i22 == i24) {
                z11 = true;
            } else {
                z11 = false;
            }
            iArr4 = new int[i23];
            iArr5 = new int[i23];
            t81Var.getClass();
            i25 = 0;
            i26 = 0;
            i27 = 0;
            z12 = false;
            while (i25 < i23) {
                int[] iArr14 = iArr3;
                r34 = r15;
                jA3 = t81Var.a(i25);
                if (jA3 != -1) {
                    long j29 = j16;
                    i38 = i27;
                    iArr11 = iArr5;
                    iArr10 = iArr4;
                    jArr10 = jArr4;
                    z20 = z11;
                    i37 = i25;
                    int i67 = i26;
                    j16 = j29;
                    jW3 = zr0.w(t81Var2.a(i25), j29, x6Var5.f14451d, RoundingMode.DOWN) + jA3;
                    iArr10[i37] = zr0.s(jArr10, jA3, true);
                    iBinarySearch = Arrays.binarySearch(jArr10, jW3);
                    if (iBinarySearch < 0) {
                        iBinarySearch = ~iBinarySearch;
                    } else {
                        while (true) {
                            i39 = iBinarySearch + 1;
                            if (i39 >= jArr10.length || jArr10[i39] != jW3) {
                                break;
                            }
                            iBinarySearch = i39;
                        }
                        if (!z20) {
                            iBinarySearch = i39;
                        }
                    }
                    i40 = iBinarySearch - 1;
                    i42 = 0;
                    for (i41 = iBinarySearch; i41 < jArr10.length; i41++) {
                        if (jArr10[i41] < jW3) {
                            i42++;
                            if (i42 > jy1Var2.f9562q) {
                                break;
                            }
                        } else {
                            i40 = i41;
                        }
                    }
                    iArr11[i37] = i40 + 1;
                    i43 = iArr10[i37];
                    while (true) {
                        i44 = iArr10[i37];
                        if (i44 > 0 || (r34[i44] & 1) != 0) {
                            break;
                            break;
                        }
                        iArr10[i37] = i44 - 1;
                    }
                    if (i44 == 0) {
                        z21 = false;
                        if ((r34[0] & 1) == 0) {
                            iArr10[i37] = i43;
                            while (true) {
                                i44 = iArr10[i37];
                                if (i44 >= iArr11[i37] || (r34[i44] & 1) != 0) {
                                    break;
                                }
                                iArr10[i37] = i44 + 1;
                            }
                        }
                    } else {
                        z21 = false;
                    }
                    int i68 = iArr11[i37];
                    int i69 = (i68 - i44) + i67;
                    if (i38 != i44) {
                        z22 = true;
                    } else {
                        z22 = z21;
                    }
                    z12 |= z22;
                    i27 = i68;
                    i26 = i69;
                } else {
                    z20 = z11;
                    iArr10 = iArr4;
                    iArr11 = iArr5;
                    i37 = i25;
                    jArr10 = jArr4;
                }
                i25 = i37 + 1;
                i18 = i18;
                iArr4 = iArr10;
                iArr5 = iArr11;
                x6Var5 = x6Var5;
                iArr3 = iArr14;
                jArr5 = jArr5;
                r15 = r34;
                z11 = z20;
                jArr4 = jArr10;
                t81Var2 = t81Var2;
            }
            x6Var6 = x6Var5;
            iArr6 = iArr4;
            iArr7 = iArr5;
            i28 = i26;
            t81Var3 = t81Var2;
            iArr8 = iArr3;
            r31 = r15;
            jArr6 = jArr4;
            jArr7 = jArr5;
            if (i28 != i18) {
                z13 = true;
            } else {
                z13 = false;
            }
            z14 = z12 | z13;
            if (z14) {
                jArr8 = new long[i28];
            } else {
                jArr8 = jArr7;
            }
            if (z14) {
                iArr9 = new int[i28];
            } else {
                iArr9 = iArr8;
            }
            if (true == z14) {
                i19 = 0;
            }
            if (z14) {
                r17 = new int[i28];
            } else {
                r17 = r31;
            }
            if (z14) {
                arrayList2 = new ArrayList();
            } else {
                arrayList2 = arrayList;
            }
            jArr9 = new long[i28];
            i29 = 0;
            z15 = false;
            i30 = 0;
            jA = 0;
            r33 = r31;
            while (i29 < i23) {
                jA2 = t81Var.a(i29);
                i31 = iArr6[i29];
                boolean z23 = z15;
                i32 = iArr7[i29];
                z17 = z14;
                if (z14) {
                    int i70 = i32 - i31;
                    System.arraycopy(jArr7, i31, jArr8, i30, i70);
                    System.arraycopy(iArr8, i31, iArr9, i30, i70);
                    ?? r12 = r33;
                    System.arraycopy(r12, i31, r17, i30, i70);
                    r10 = r12;
                } else {
                    r10 = r33;
                }
                int i71 = i19;
                i33 = i30;
                i34 = i31;
                i35 = i71;
                z18 = z23;
                r11 = r10;
                while (i34 < i32) {
                    boolean z24 = z18;
                    ?? r35 = r11;
                    int i72 = i32;
                    long j30 = x6Var6.f14451d;
                    RoundingMode roundingMode2 = RoundingMode.DOWN;
                    long jW8 = zr0.w(jA, 1000000L, j30, roundingMode2);
                    long j31 = jArr6[i34] - jA2;
                    int i73 = i34;
                    i36 = i35;
                    x6 x6Var9 = x6Var6;
                    t81 t81Var4 = t81Var;
                    ArrayList arrayList3 = arrayList2;
                    long[] jArr14 = jArr6;
                    int i74 = i29;
                    jW2 = zr0.w(j31, 1000000L, j16, roundingMode2);
                    if (jW2 < 0) {
                        z19 = false;
                    } else {
                        z19 = true;
                    }
                    boolean z25 = (!z19) | z24;
                    jArr9[i33] = jW8 + jW2;
                    if (z17 || iArr9[i33] <= i36) {
                        i35 = i36;
                    } else {
                        i35 = iArr8[i73];
                    }
                    if (!z17 && r32 == 0 && (r17[i33] & 1) != 0) {
                        arrayList3.add(Integer.valueOf(i33));
                    }
                    i33++;
                    i34 = i73 + 1;
                    arrayList2 = arrayList3;
                    z18 = z25;
                    i29 = i74;
                    t81Var = t81Var4;
                    jArr6 = jArr14;
                    i32 = i72;
                    x6Var6 = x6Var9;
                    r11 = r35;
                }
                r33 = r11;
                long[] jArr15 = jArr6;
                int i75 = i29;
                jA = t81Var3.a(i75) + jA;
                i29 = i75 + 1;
                z15 = z18;
                i30 = i33;
                jArr6 = jArr15;
                i19 = i35;
                arrayList2 = arrayList2;
                t81Var = t81Var;
                z14 = z17;
                x6Var6 = x6Var6;
                jArr9 = jArr9;
            }
            long[] jArr16 = jArr9;
            ArrayList arrayList4 = arrayList2;
            z16 = z15;
            x6Var7 = x6Var6;
            long jW9 = zr0.w(jA, 1000000L, x6Var7.f14451d, RoundingMode.DOWN);
            if (z16) {
                jy1Var2.getClass();
                nx1 nx1Var3 = new nx1(jy1Var2);
                nx1Var3.f11043t = true;
                jy1 jy1Var7 = new jy1(nx1Var3);
                w6 w6Var3 = new w6(x6Var7);
                w6Var3.f14106g = jy1Var7;
                x6Var7 = new x6(w6Var3);
            }
            return new a7(x6Var7, jArr8, iArr9, i19, jArr16, r17, bp1.R(arrayList4), r32, jW9, jArr8.length);
        }
        i4 = iH8;
        z8 = false;
        arrayList = new ArrayList();
        if (bn0Var5 == null) {
            r32 = 1;
        } else {
            r32 = 0;
        }
        if (z8) {
            i46 = d6Var.f7150a;
            jArr11 = new long[i46];
            iArr12 = new int[i46];
            while (d6Var.a()) {
                int i510 = d6Var.f7151b;
                jArr11[i510] = d6Var.f7153d;
                iArr12[i510] = d6Var.f7152c;
            }
            j18 = iH10;
            iMax = Math.max(1, 8192 / iZzb);
            i48 = 0;
            while (i47 < i46) {
                int i511 = iArr12[i47];
                String str4 = zr0.f15760a;
                i48 += ((i511 + iMax) - 1) / iMax;
            }
            jArr12 = new long[i48];
            iArrCopyOf = new int[i48];
            jArrCopyOf = new long[i48];
            iArr13 = new int[i48];
            i49 = 0;
            i50 = 0;
            i51 = 0;
            iMax2 = 0;
            i52 = 0;
            while (i49 < i46) {
                int i512 = iArr12[i49];
                j19 = jArr11[i49];
                int i513 = i46;
                i53 = i512;
                while (i53 > 0) {
                    int iMin2 = Math.min(iMax, i53);
                    jArr12[i52] = j19;
                    int i514 = i53;
                    int i515 = iZzb * iMin2;
                    iArrCopyOf[i52] = i515;
                    i51 += i515;
                    iMax2 = Math.max(iMax2, i515);
                    jArrCopyOf[i52] = ((long) i50) * j18;
                    iArr13[i52] = 1;
                    j19 += (long) iArrCopyOf[i52];
                    i50 += iMin2;
                    i53 = i514 - iMin2;
                    i52++;
                    i49 = i49;
                }
                i49++;
                i46 = i513;
            }
            long j210 = ((long) i50) * j18;
            j13 = i51;
            jy1Var = jy1Var5;
            j12 = j210;
            i19 = iMax2;
            arrayList = arrayList;
            jArr3 = jArr12;
            i18 = i48;
            r30 = iArr13;
            x6Var2 = x6Var8;
        } else {
            jArr = new long[iZza];
            iArr = new int[iZza];
            int i610 = i4;
            jArr2 = new long[iZza];
            int i611 = iH3;
            r7 = new int[iZza];
            i10 = i610;
            bn0Var = bn0Var5;
            iH4 = iH9;
            iH5 = iH2;
            j = 0;
            j10 = 0;
            i11 = iH;
            i12 = i611;
            iB = 0;
            i13 = 0;
            i14 = 0;
            iH6 = 0;
            f6Var = b2Var;
            j11 = 0;
            i15 = 0;
            while (true) {
                if (i15 < iZza) {
                    jy1Var = jy1Var5;
                    x6Var2 = x6Var8;
                    jArrCopyOf = jArr2;
                    iArrCopyOf = iArr;
                    jArrCopyOf2 = jArr;
                    CopyOf = r7;
                    break;
                }
                j14 = j11;
                zA = true;
                while (true) {
                    if (i14 == 0) {
                        jy1Var = jy1Var5;
                        i20 = i14;
                        break;
                    }
                    zA = d6Var.a();
                    jy1Var = jy1Var5;
                    if (zA) {
                        i20 = 0;
                        break;
                    }
                    j14 = d6Var.f7153d;
                    i14 = d6Var.f7152c;
                    x6Var8 = x6Var8;
                    jy1Var5 = jy1Var;
                }
                x6Var2 = x6Var8;
                if (!zA) {
                    yv0.A("BoxParsers", "Unexpected end of chunk data");
                    jArrCopyOf2 = Arrays.copyOf(jArr, i15);
                    iArrCopyOf = Arrays.copyOf(iArr, i15);
                    jArrCopyOf = Arrays.copyOf(jArr2, i15);
                    CopyOf = Arrays.copyOf((int[]) r7, i15);
                    iZza = i15;
                    break;
                }
                if (bn0Var7 != null) {
                    while (iH6 == 0) {
                        if (i11 > 0) {
                            iH6 = 0;
                            break;
                        }
                        i11--;
                        iH6 = bn0Var7.h();
                        iB = bn0Var7.b();
                    }
                    iH6--;
                }
                iZzc = f6Var.zzc();
                long[] jArr17 = jArr;
                int i612 = iZza;
                long j211 = iZzc;
                j10 += j211;
                if (iZzc > i13) {
                    i13 = iZzc;
                }
                jArr17[i15] = j14;
                iArr[i15] = iZzc;
                int i613 = i20;
                jArr2[i15] = j + ((long) iB);
                r7[i15] = r32;
                if (i15 == iH5) {
                    r7[i15] = 1;
                    arrayList.add(Integer.valueOf(i15));
                }
                if (bn0Var != null) {
                    iH5 = bn0Var.h() - 1;
                }
                j += (long) iH10;
                i21 = iH4 - 1;
                if (i21 == 0) {
                    iH4 = i21;
                } else if (i10 > 0) {
                    i10--;
                    iH4 = bn0Var4.h();
                    iH10 = bn0Var4.b();
                } else {
                    iH4 = 0;
                }
                long j212 = j14 + j211;
                i14 = i613 - 1;
                i15++;
                iZza = i612;
                jArr = jArr17;
                x6Var8 = x6Var2;
                j11 = j212;
                jy1Var5 = jy1Var;
            }
            long j213 = j + ((long) iB);
            if (bn0Var7 != null) {
                z10 = true;
                break;
            }
            while (true) {
                if (i11 > 0) {
                    z10 = true;
                    break;
                }
                if (bn0Var7.h() != 0) {
                    z10 = false;
                    break;
                }
                bn0Var7.b();
                i11--;
            }
            if (i12 == 0) {
                i16 = iH4;
                i17 = i12;
            } else if (iH4 == 0) {
                if (i14 == 0) {
                    if (i10 == 0) {
                        jArrCopyOf2 = jArrCopyOf2;
                        z10 = z10;
                        iZza = iZza;
                        x6Var2 = x6Var2;
                        i10 = i10;
                        iH6 = iH6;
                        i17 = 0;
                        i16 = 0;
                        i14 = 0;
                    } else if (iH6 == 0) {
                        jArrCopyOf2 = jArrCopyOf2;
                        z10 = z10;
                        iZza = iZza;
                        x6Var2 = x6Var2;
                        iH6 = iH6;
                        i17 = 0;
                        i16 = 0;
                        i14 = 0;
                        i10 = 0;
                    } else if (z10) {
                        jArrCopyOf2 = jArrCopyOf2;
                        iZza = iZza;
                        x6Var2 = x6Var2;
                        z10 = false;
                        i17 = 0;
                        i16 = 0;
                        i14 = 0;
                        i10 = 0;
                        iH6 = 0;
                    } else {
                        jArrCopyOf2 = jArrCopyOf2;
                        iZza = iZza;
                        r16 = CopyOf;
                        x6Var2 = x6Var2;
                    }
                    int i614 = x6Var2.f14448a;
                    int length6 = String.valueOf(i10).length() + String.valueOf(i14).length() + String.valueOf(i16).length() + String.valueOf(i17).length() + String.valueOf(i614).length() + 66 + 35 + 26 + 33 + 36;
                    int length7 = String.valueOf(iH6).length();
                    if (true != z10) {
                        str = ", ctts invalid";
                    } else {
                        str = "";
                    }
                    StringBuilder sb4 = new StringBuilder(str.length() + length6 + length7);
                    a4.a.t(sb4, "Inconsistent stbl box for track ", i614, ": remainingSynchronizationSamples ", i17);
                    a4.a.t(sb4, ", remainingSamplesAtTimestampDelta ", i16, ", remainingSamplesInChunk ", i14);
                    a4.a.t(sb4, ", remainingTimestampDeltaChanges ", i10, ", remainingSamplesAtTimestampOffset ", iH6);
                    sb4.append(str);
                    yv0.A("BoxParsers", sb4.toString());
                    r16 = CopyOf;
                } else {
                    i17 = 0;
                    i16 = 0;
                }
                i18 = iZza;
                r30 = r16;
                j12 = j213;
                j13 = j10;
                jArr3 = jArrCopyOf2;
                i19 = i13;
            } else {
                i16 = iH4;
                i17 = 0;
            }
            int i615 = x6Var2.f14448a;
            int length8 = String.valueOf(i10).length() + String.valueOf(i14).length() + String.valueOf(i16).length() + String.valueOf(i17).length() + String.valueOf(i615).length() + 66 + 35 + 26 + 33 + 36;
            int length9 = String.valueOf(iH6).length();
            if (true != z10) {
                str = ", ctts invalid";
            } else {
                str = "";
            }
            StringBuilder sb5 = new StringBuilder(str.length() + length8 + length9);
            a4.a.t(sb5, "Inconsistent stbl box for track ", i615, ": remainingSynchronizationSamples ", i17);
            a4.a.t(sb5, ", remainingSamplesAtTimestampDelta ", i16, ", remainingSamplesInChunk ", i14);
            a4.a.t(sb5, ", remainingTimestampDeltaChanges ", i10, ", remainingSamplesAtTimestampOffset ", iH6);
            sb5.append(str);
            yv0.A("BoxParsers", sb5.toString());
            r16 = CopyOf;
            i18 = iZza;
            r30 = r16;
            j12 = j213;
            j13 = j10;
            jArr3 = jArrCopyOf2;
            i19 = i13;
        }
        iArr2 = iArrCopyOf;
        j15 = x6Var2.f14453f;
        if (j15 > 0) {
            jW4 = zr0.w(j13 * 8, 1000000L, j15, RoundingMode.HALF_DOWN);
            if (jW4 > 0) {
                x6Var3 = x6Var2;
            } else {
                x6Var3 = x6Var2;
            }
        } else {
            x6Var3 = x6Var2;
        }
        i22 = x6Var3.f14449b;
        jy1Var2 = x6Var3.f14454g;
        t81Var = x6Var3.j;
        j16 = x6Var3.f14450c;
        RoundingMode roundingMode3 = RoundingMode.DOWN;
        jW = zr0.w(j12, 1000000L, j16, roundingMode3);
        iArrR = bp1.R(arrayList);
        t81Var2 = x6Var3.f14456i;
        if (t81Var2 == null) {
            zr0.x(jArrCopyOf, j16);
            return new a7(x6Var3, jArr3, iArr2, i19, jArrCopyOf, r30, iArrR, r32, jW, i18);
        }
        i23 = t81Var2.f13165b;
        i24 = 1;
        if (i23 == 1) {
            x6Var4 = x6Var3;
        } else {
            x6Var4 = x6Var3;
        }
        if (i23 == i24) {
            if (t81Var2.a(0) == 0) {
                t81Var.getClass();
                jA4 = t81Var.a(0);
                while (i45 < jArrCopyOf.length) {
                    jArrCopyOf[i45] = zr0.w(jArrCopyOf[i45] - jA4, 1000000L, j16, RoundingMode.DOWN);
                }
                return new a7(x6Var4, jArr3, iArr2, i19, jArrCopyOf, r30, iArrR, r32, zr0.w(j12 - jA4, 1000000L, j16, RoundingMode.DOWN), i18);
            }
            i24 = 1;
        }
        jArr4 = jArrCopyOf;
        x6Var5 = x6Var4;
        jArr5 = jArr3;
        iArr3 = iArr2;
        r15 = r30;
        if (i22 == i24) {
            z11 = true;
        } else {
            z11 = false;
        }
        iArr4 = new int[i23];
        iArr5 = new int[i23];
        t81Var.getClass();
        i25 = 0;
        i26 = 0;
        i27 = 0;
        z12 = false;
        while (i25 < i23) {
            int[] iArr15 = iArr3;
            r34 = r15;
            jA3 = t81Var.a(i25);
            if (jA3 != -1) {
                long j214 = j16;
                i38 = i27;
                iArr11 = iArr5;
                iArr10 = iArr4;
                jArr10 = jArr4;
                z20 = z11;
                i37 = i25;
                int i616 = i26;
                j16 = j214;
                jW3 = zr0.w(t81Var2.a(i25), j214, x6Var5.f14451d, RoundingMode.DOWN) + jA3;
                iArr10[i37] = zr0.s(jArr10, jA3, true);
                iBinarySearch = Arrays.binarySearch(jArr10, jW3);
                if (iBinarySearch < 0) {
                    iBinarySearch = ~iBinarySearch;
                } else {
                    while (true) {
                        i39 = iBinarySearch + 1;
                        if (i39 >= jArr10.length) {
                            break;
                        }
                        break;
                        break;
                        iBinarySearch = i39;
                    }
                    if (!z20) {
                        iBinarySearch = i39;
                    }
                }
                i40 = iBinarySearch - 1;
                i42 = 0;
                while (i41 < jArr10.length) {
                    if (jArr10[i41] < jW3) {
                        i42++;
                        if (i42 > jy1Var2.f9562q) {
                            break;
                            break;
                        }
                    } else {
                        i40 = i41;
                    }
                }
                iArr11[i37] = i40 + 1;
                i43 = iArr10[i37];
                while (true) {
                    i44 = iArr10[i37];
                    if (i44 > 0) {
                        break;
                    }
                    iArr10[i37] = i44 - 1;
                }
                if (i44 == 0) {
                    z21 = false;
                    if ((r34[0] & 1) == 0) {
                        iArr10[i37] = i43;
                        while (true) {
                            i44 = iArr10[i37];
                            if (i44 >= iArr11[i37]) {
                                break;
                            }
                            break;
                            break;
                            iArr10[i37] = i44 + 1;
                        }
                    }
                } else {
                    z21 = false;
                }
                int i617 = iArr11[i37];
                int i618 = (i617 - i44) + i616;
                if (i38 != i44) {
                    z22 = true;
                } else {
                    z22 = z21;
                }
                z12 |= z22;
                i27 = i617;
                i26 = i618;
            } else {
                z20 = z11;
                iArr10 = iArr4;
                iArr11 = iArr5;
                i37 = i25;
                jArr10 = jArr4;
            }
            i25 = i37 + 1;
            i18 = i18;
            iArr4 = iArr10;
            iArr5 = iArr11;
            x6Var5 = x6Var5;
            iArr3 = iArr15;
            jArr5 = jArr5;
            r15 = r34;
            z11 = z20;
            jArr4 = jArr10;
            t81Var2 = t81Var2;
        }
        x6Var6 = x6Var5;
        iArr6 = iArr4;
        iArr7 = iArr5;
        i28 = i26;
        t81Var3 = t81Var2;
        iArr8 = iArr3;
        r31 = r15;
        jArr6 = jArr4;
        jArr7 = jArr5;
        if (i28 != i18) {
            z13 = true;
        } else {
            z13 = false;
        }
        z14 = z12 | z13;
        if (z14) {
            jArr8 = new long[i28];
        } else {
            jArr8 = jArr7;
        }
        if (z14) {
            iArr9 = new int[i28];
        } else {
            iArr9 = iArr8;
        }
        if (true == z14) {
            i19 = 0;
        }
        if (z14) {
            r17 = new int[i28];
        } else {
            r17 = r31;
        }
        if (z14) {
            arrayList2 = new ArrayList();
        } else {
            arrayList2 = arrayList;
        }
        jArr9 = new long[i28];
        i29 = 0;
        z15 = false;
        i30 = 0;
        jA = 0;
        r33 = r31;
        while (i29 < i23) {
            jA2 = t81Var.a(i29);
            i31 = iArr6[i29];
            boolean z26 = z15;
            i32 = iArr7[i29];
            z17 = z14;
            if (z14) {
                int i76 = i32 - i31;
                System.arraycopy(jArr7, i31, jArr8, i30, i76);
                System.arraycopy(iArr8, i31, iArr9, i30, i76);
                ?? r13 = r33;
                System.arraycopy(r13, i31, r17, i30, i76);
                r10 = r13;
            } else {
                r10 = r33;
            }
            int i77 = i19;
            i33 = i30;
            i34 = i31;
            i35 = i77;
            z18 = z26;
            r11 = r10;
            while (i34 < i32) {
                boolean z27 = z18;
                ?? r36 = r11;
                int i78 = i32;
                long j32 = x6Var6.f14451d;
                RoundingMode roundingMode4 = RoundingMode.DOWN;
                long jW10 = zr0.w(jA, 1000000L, j32, roundingMode4);
                long j33 = jArr6[i34] - jA2;
                int i79 = i34;
                i36 = i35;
                x6 x6Var10 = x6Var6;
                t81 t81Var5 = t81Var;
                ArrayList arrayList5 = arrayList2;
                long[] jArr18 = jArr6;
                int i710 = i29;
                jW2 = zr0.w(j33, 1000000L, j16, roundingMode4);
                if (jW2 < 0) {
                    z19 = false;
                } else {
                    z19 = true;
                }
                boolean z28 = (!z19) | z27;
                jArr9[i33] = jW10 + jW2;
                if (z17) {
                    i35 = i36;
                } else {
                    i35 = i36;
                }
                if (!z17) {
                }
                i33++;
                i34 = i79 + 1;
                arrayList2 = arrayList5;
                z18 = z28;
                i29 = i710;
                t81Var = t81Var5;
                jArr6 = jArr18;
                i32 = i78;
                x6Var6 = x6Var10;
                r11 = r36;
            }
            r33 = r11;
            long[] jArr19 = jArr6;
            int i711 = i29;
            jA = t81Var3.a(i711) + jA;
            i29 = i711 + 1;
            z15 = z18;
            i30 = i33;
            jArr6 = jArr19;
            i19 = i35;
            arrayList2 = arrayList2;
            t81Var = t81Var;
            z14 = z17;
            x6Var6 = x6Var6;
            jArr9 = jArr9;
        }
        long[] jArr110 = jArr9;
        ArrayList arrayList6 = arrayList2;
        z16 = z15;
        x6Var7 = x6Var6;
        long jW11 = zr0.w(jA, 1000000L, x6Var7.f14451d, RoundingMode.DOWN);
        if (z16) {
            jy1Var2.getClass();
            nx1 nx1Var4 = new nx1(jy1Var2);
            nx1Var4.f11043t = true;
            jy1 jy1Var8 = new jy1(nx1Var4);
            w6 w6Var4 = new w6(x6Var7);
            w6Var4.f14106g = jy1Var8;
            x6Var7 = new x6(w6Var4);
        }
        return new a7(x6Var7, jArr8, iArr9, i19, jArr110, r17, bp1.R(arrayList6), r32, jW11, jArr8.length);
    }

    public static Pair g(rx0 rx0Var) {
        by0 by0VarJ = rx0Var.j(1701606260);
        if (by0VarJ == null) {
            return null;
        }
        bn0 bn0Var = by0VarJ.f6695c;
        bn0Var.E(8);
        int iB = bn0Var.b() >> 24;
        int iH = bn0Var.h();
        long[] jArrCopyOf = new long[iH];
        long[] jArrCopyOf2 = new long[iH];
        int i4 = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < iH; i11++) {
            int i12 = iB & 255;
            long j = i12 == 1 ? bn0Var.j() : bn0Var.P();
            int i13 = i4 + 1;
            int length = jArrCopyOf.length;
            if (i13 > length) {
                int i14 = length + (length >> 1) + 1;
                if (i14 < i13) {
                    int iHighestOneBit = Integer.highestOneBit(i4);
                    i14 = iHighestOneBit + iHighestOneBit;
                }
                if (i14 < 0) {
                    i14 = Integer.MAX_VALUE;
                }
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, i14);
            }
            jArrCopyOf[i4] = j;
            i4++;
            long jD = i12 == 1 ? bn0Var.d() : bn0Var.b();
            int i15 = i10 + 1;
            int length2 = jArrCopyOf2.length;
            if (i15 > length2) {
                int i16 = length2 + (length2 >> 1) + 1;
                if (i16 < i15) {
                    int iHighestOneBit2 = Integer.highestOneBit(i10);
                    i16 = iHighestOneBit2 + iHighestOneBit2;
                }
                jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i16 >= 0 ? i16 : Integer.MAX_VALUE);
            }
            jArrCopyOf2[i10] = jD;
            i10++;
            if (bn0Var.N() != 1) {
                throw new IllegalArgumentException("Unsupported media rate.");
            }
            bn0Var.G(2);
        }
        t81 t81Var = t81.f13163c;
        t81 t81Var2 = i4 == 0 ? t81Var : new t81(jArrCopyOf, i4);
        if (i10 != 0) {
            t81Var = new t81(jArrCopyOf2, i10);
        }
        return Pair.create(t81Var2, t81Var);
    }

    /* JADX WARN: Code duplicated, block: B:204:0x0456  */
    /* JADX WARN: Code duplicated, block: B:297:0x062f  */
    /* JADX WARN: Code duplicated, block: B:359:0x06ed A[LOOP:5: B:358:0x06eb->B:359:0x06ed, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:378:0x0741  */
    /* JADX WARN: Code duplicated, block: B:419:0x07ee A[PHI: r35
      0x07ee: PHI (r35v16 int) = (r35v14 int), (r35v13 int) binds: [B:424:0x07f9, B:417:0x07eb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:79:0x0153  */
    public static void h(bn0 bn0Var, int i4, int i10, int i11, int i12, String str, boolean z2, kw1 kw1Var, bi.b bVar, int i13) throws ra {
        int iL;
        int iL2;
        int iB;
        int i14;
        int iC;
        String str2;
        String str3;
        String str4;
        int i15;
        int i16;
        String str5;
        e6 e6Var;
        int i17;
        List listJ;
        int i18;
        String str6;
        int i19;
        int i20;
        int i21;
        int i22;
        int iH;
        int i23;
        boolean z8;
        boolean z10;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        boolean z11;
        int iH2;
        int i31;
        String str7;
        bn0 bn0Var2 = bn0Var;
        int i32 = i4;
        int i33 = i11;
        kw1 kw1VarA = kw1Var;
        int[] iArr = iz.f9209e;
        int[] iArr2 = iz.f9207c;
        bn0Var2.E(i10 + 16);
        if (z2) {
            iL = bn0Var2.L();
            bn0Var2.G(6);
        } else {
            bn0Var2.G(8);
            iL = 0;
        }
        int i34 = 2;
        if (iL == 0 || iL == 1) {
            iL2 = bn0Var2.L();
            bn0Var2.G(6);
            int iF = bn0Var2.f();
            bn0Var2.E(bn0Var2.f6618b - 4);
            iB = bn0Var2.b();
            if (iL == 1) {
                bn0Var2.G(16);
            }
            i14 = iF;
            iC = -1;
        } else {
            if (iL != 2) {
                return;
            }
            bn0Var2.G(16);
            int iRound = (int) Math.round(Double.longBitsToDouble(bn0Var2.d()));
            int iH3 = bn0Var2.h();
            bn0Var2.G(4);
            int iH4 = bn0Var2.h();
            int iH5 = bn0Var2.h();
            int i35 = iH5 & 1;
            int i36 = iH5 & 2;
            iC = i35 != 0 ? zr0.c(iH4, i36 != 0 ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN) : zr0.b(iH4, i36 != 0 ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
            if (iC == 0) {
                iC = -1;
            }
            bn0Var2.G(8);
            i14 = iRound;
            iL2 = iH3;
            iB = 0;
        }
        if (i32 == 1767992678) {
            i14 = -1;
            iL2 = -1;
        } else {
            if (i32 == 1935764850) {
                i14 = 8000;
            } else if (i32 == 1935767394) {
                i14 = 16000;
                i32 = 1935767394;
            }
            iL2 = 1;
        }
        int i37 = bn0Var2.f6618b;
        int iIntValue = 1701733217;
        if (i32 == 1701733217) {
            Pair pairJ = j(bn0Var2, i10, i33);
            if (pairJ != null) {
                iIntValue = ((Integer) pairJ.first).intValue();
                kw1VarA = kw1VarA == null ? null : kw1VarA.a(((y6) pairJ.second).f14770b);
                ((y6[]) bVar.f2894d)[i13] = (y6) pairJ.second;
            }
            i32 = iIntValue;
            bn0Var2.E(i37);
        }
        String str8 = "audio/mhm1";
        String str9 = "audio/ac3";
        if (i32 == 1633889587) {
            str2 = "audio/ac3";
        } else if (i32 == 1700998451) {
            str2 = "audio/eac3";
        } else if (i32 == 1633889588) {
            str2 = "audio/ac4";
        } else if (i32 == 1685353315) {
            str2 = "audio/vnd.dts";
        } else if (i32 == 1685353320 || i32 == 1685353324) {
            str2 = "audio/vnd.dts.hd";
        } else if (i32 == 1685353317) {
            str2 = "audio/vnd.dts.hd;profile=lbr";
        } else if (i32 == 1685353336) {
            str2 = "audio/vnd.dts.uhd;profile=p2";
        } else if (i32 == 1935764850) {
            str2 = "audio/3gpp";
        } else if (i32 == 1935767394) {
            str2 = "audio/amr-wb";
        } else if (i32 != 1936684916) {
            if (i32 == 1953984371) {
                iC = 268435456;
            } else if (i32 == 1819304813) {
                if (iC == -1) {
                    iC = i34;
                }
            } else if (i32 == 778924082 || i32 == 778924083) {
                str2 = "audio/mpeg";
            } else if (i32 == 1835557169) {
                str2 = "audio/mha1";
            } else if (i32 == 1835560241) {
                str2 = "audio/mhm1";
            } else if (i32 == 1634492771) {
                str2 = "audio/alac";
            } else if (i32 == 1634492791) {
                str2 = "audio/g711-alaw";
            } else if (i32 == 1970037111) {
                str2 = "audio/g711-mlaw";
            } else if (i32 == 1332770163) {
                str2 = "audio/opus";
            } else if (i32 == 1716281667) {
                str2 = "audio/flac";
            } else if (i32 == 1835823201) {
                str2 = "audio/true-hd";
            } else if (i32 == 1767992678) {
                str2 = "audio/iamf";
                i32 = 1767992678;
            } else {
                str2 = null;
            }
            str2 = "audio/raw";
        } else {
            iC = i34;
            str2 = "audio/raw";
        }
        int i38 = i14;
        int i39 = iC;
        List listJ2 = null;
        String strJ = null;
        e6 e6Var2 = null;
        j1 j1Var = null;
        while (i37 - i10 < i33) {
            bn0Var2.E(i37);
            int iB2 = bn0Var2.b();
            iL2 = iL2;
            tt.l("childAtomSize must be positive", iB2 > 0);
            int iB3 = bn0Var2.b();
            if (iB3 == 1835557187) {
                bn0Var2.E(i37 + 8);
                bn0Var2.G(1);
                int iK = bn0Var2.K();
                bn0Var2.G(1);
                String str10 = Objects.equals(str2, str8) ? String.format("mhm1.%02X", Integer.valueOf(iK)) : String.format("mha1.%02X", Integer.valueOf(iK));
                int iL3 = bn0Var2.L();
                byte[] bArr = new byte[iL3];
                strJ = str10;
                bn0Var2.H(bArr, 0, iL3);
                if (listJ2 == null) {
                    listJ2 = v61.j(bArr);
                    iL2 = iL2;
                    str9 = str9;
                    str2 = str2;
                    i37 = i37;
                    iB2 = iB2;
                    str3 = str8;
                    i32 = i32;
                } else {
                    listJ2 = v61.k(bArr, (byte[]) listJ2.get(0));
                    str3 = str8;
                    i32 = i32;
                }
            } else if (iB3 == 1835557200) {
                bn0Var2.E(i37 + 8);
                int iK2 = bn0Var2.K();
                if (iK2 > 0) {
                    byte[] bArr2 = new byte[iK2];
                    bn0Var2.H(bArr2, 0, iK2);
                    if (listJ2 == null) {
                        listJ2 = v61.j(bArr2);
                        str9 = str9;
                        str2 = str2;
                        i37 = i37;
                        iB2 = iB2;
                        str3 = str8;
                        i32 = i32;
                        iL2 = iL2;
                    } else {
                        listJ2 = v61.k((byte[]) listJ2.get(0), bArr2);
                        str3 = str8;
                        i32 = i32;
                    }
                } else {
                    str4 = str2;
                    i37 = i37;
                    str3 = str8;
                    str2 = str4;
                    i38 = i38;
                    listJ2 = listJ2;
                }
            } else {
                str3 = str8;
                if (iB3 == 1702061171) {
                    str4 = str2;
                    i37 = i37;
                    i15 = i37;
                    i16 = -1;
                } else if (z2 && iB3 == 2002876005) {
                    int i40 = bn0Var2.f6618b;
                    tt.l(null, i40 >= i37);
                    while (true) {
                        if (i40 - i37 < iB2) {
                            bn0Var2.E(i40);
                            int iB4 = bn0Var2.b();
                            tt.l("childAtomSize must be positive", iB4 > 0);
                            int i41 = i40;
                            if (bn0Var2.b() != 1702061171) {
                                i40 = i41 + iB4;
                            } else {
                                str4 = str2;
                                i37 = i37;
                                i16 = -1;
                                i15 = i41;
                            }
                        } else {
                            str4 = str2;
                            i37 = i37;
                            i16 = -1;
                            i15 = -1;
                        }
                    }
                } else if (iB3 == 1651798644) {
                    bn0Var2.E(i37 + 8);
                    bn0Var2.G(4);
                    j1Var = new j1(bn0Var2.P(), bn0Var2.P());
                    i32 = i32;
                } else {
                    i37 = i37;
                    if (iB3 == 1684103987) {
                        bn0Var2.E(i37 + 8);
                        String string = Integer.toString(i12);
                        gl0 gl0Var = new gl0();
                        gl0Var.a(bn0Var2);
                        int i42 = iArr2[gl0Var.h(i34)];
                        gl0Var.f(8);
                        int i43 = iArr[gl0Var.h(3)];
                        if (gl0Var.h(1) != 0) {
                            i43++;
                        }
                        int i44 = iz.f9210f[gl0Var.h(5)] * 1000;
                        gl0Var.k();
                        bn0Var2.E(gl0Var.c());
                        nx1 nx1Var = new nx1();
                        nx1Var.f11025a = string;
                        nx1Var.e(str9);
                        nx1Var.G = i43;
                        nx1Var.I = i42;
                        nx1Var.f11041r = kw1VarA;
                        nx1Var.f11028d = str;
                        nx1Var.f11032h = i44;
                        nx1Var.f11033i = i44;
                        bVar.f2895e = new jy1(nx1Var);
                        str4 = str2;
                    } else if (iB3 == 1684366131) {
                        int i45 = iB2 - 8;
                        int i46 = i37 + 8;
                        byte[] bArr3 = new byte[i45];
                        bn0Var2.E(i46);
                        bn0Var2.H(bArr3, 0, i45);
                        bn0Var2.E(i46);
                        String string2 = Integer.toString(i12);
                        gl0 gl0Var2 = new gl0();
                        gl0Var2.a(bn0Var2);
                        int iH6 = gl0Var2.h(13) * 1000;
                        gl0Var2.f(3);
                        int i47 = iArr2[gl0Var2.h(2)];
                        gl0Var2.f(10);
                        int i48 = iArr[gl0Var2.h(3)];
                        if (gl0Var2.h(1) != 0) {
                            i48++;
                        }
                        gl0Var2.f(3);
                        int iH7 = gl0Var2.h(4);
                        gl0Var2.f(1);
                        if (iH7 > 0) {
                            gl0Var2.f(6);
                            if (gl0Var2.h(1) != 0) {
                                i48 += 2;
                            }
                            gl0Var2.f(1);
                        }
                        int i49 = i48;
                        if (gl0Var2.b() > 7) {
                            gl0Var2.f(7);
                            if (gl0Var2.h(1) != 0) {
                                str7 = "audio/eac3-joc";
                            } else {
                                str7 = "audio/eac3";
                            }
                        } else {
                            str7 = "audio/eac3";
                        }
                        gl0Var2.k();
                        bn0Var2.E(gl0Var2.c());
                        nx1 nx1Var2 = new nx1();
                        nx1Var2.f11025a = string2;
                        nx1Var2.e(str7);
                        nx1Var2.G = i49;
                        nx1Var2.I = i47;
                        nx1Var2.f11041r = kw1VarA;
                        nx1Var2.f11028d = str;
                        nx1Var2.f11033i = iH6;
                        nx1 nx1Var3 = new nx1(new jy1(nx1Var2));
                        nx1Var3.f11040q = v61.j(bArr3);
                        bVar.f2895e = new jy1(nx1Var3);
                        str4 = str2;
                    } else {
                        str9 = str9;
                        iB2 = iB2;
                        if (iB3 == 1684103988) {
                            bn0Var2.E(i37 + 8);
                            String string3 = Integer.toString(i12);
                            gl0 gl0Var3 = new gl0();
                            gl0Var3.a(bn0Var2);
                            int iB5 = gl0Var3.b();
                            int iH8 = gl0Var3.h(3);
                            if (iH8 > 1) {
                                StringBuilder sb2 = new StringBuilder(String.valueOf(iH8).length() + 30);
                                sb2.append("Unsupported AC-4 DSI version: ");
                                sb2.append(iH8);
                                throw ra.b(sb2.toString());
                            }
                            int iH9 = gl0Var3.h(7);
                            int i50 = true != gl0Var3.g() ? 44100 : 48000;
                            gl0Var3.f(4);
                            int iH10 = gl0Var3.h(9);
                            if (iH9 > 1) {
                                if (iH8 == 0) {
                                    throw ra.b("Invalid AC-4 DSI version: 0");
                                }
                                if (gl0Var3.g()) {
                                    gl0Var3.f(16);
                                    if (gl0Var3.g()) {
                                        gl0Var3.f(128);
                                    }
                                }
                            }
                            if (iH8 == 1) {
                                if (gl0Var3.b() < 66) {
                                    throw ra.b("Invalid AC-4 DSI bitrate.");
                                }
                                gl0Var3.f(66);
                                gl0Var3.k();
                            }
                            a2 a2Var = new a2();
                            a2Var.f6092a = true;
                            a2Var.f6093b = -1;
                            a2Var.f6094c = -1;
                            a2Var.f6095d = true;
                            a2Var.f6096e = 2;
                            a2Var.f6097f = 1;
                            a2Var.f6098g = 0;
                            int i51 = 0;
                            while (true) {
                                if (i51 < iH10) {
                                    if (iH8 == 0) {
                                        boolean zG = gl0Var3.g();
                                        int iH11 = gl0Var3.h(5);
                                        i18 = i32;
                                        str6 = str2;
                                        iH = gl0Var3.h(5);
                                        i23 = 0;
                                        z8 = false;
                                        z10 = zG;
                                        i24 = iH11;
                                        i25 = 0;
                                    } else {
                                        int i52 = iH10;
                                        int iH12 = gl0Var3.h(8);
                                        str6 = str2;
                                        int iH13 = gl0Var3.h(8);
                                        i18 = i32;
                                        int iH14 = iH13 == 255 ? gl0Var3.h(16) + 255 : iH13;
                                        if (iH12 > 2) {
                                            gl0Var3.f(iH14 * 8);
                                            i51++;
                                            iH10 = i52;
                                            str2 = str6;
                                            i32 = i18;
                                        } else {
                                            int iB6 = (iB5 - gl0Var3.b()) / 8;
                                            int i53 = iH14;
                                            int iH15 = gl0Var3.h(5);
                                            z8 = iH15 == 31;
                                            i25 = iB6;
                                            iH = iH12;
                                            z10 = false;
                                            i24 = iH15;
                                            i23 = i53;
                                        }
                                    }
                                    a2Var.f6097f = iH;
                                    boolean z12 = z8;
                                    if (z10 || z12 || i24 != 6) {
                                        a2Var.f6098g = gl0Var3.h(3);
                                        if (gl0Var3.g()) {
                                            gl0Var3.f(5);
                                        }
                                        gl0Var3.f(2);
                                        if (iH8 == 1) {
                                            if (iH == 1) {
                                                gl0Var3.f(2);
                                            } else if (iH == 2) {
                                                iH = 2;
                                                gl0Var3.f(2);
                                            }
                                        }
                                        gl0Var3.f(5);
                                        gl0Var3.f(10);
                                        if (iH8 == 1) {
                                            if (iH > 0) {
                                                a2Var.f6092a = gl0Var3.g();
                                            }
                                            if (a2Var.f6092a) {
                                                if (iH != 1) {
                                                    if (iH == 2) {
                                                        i30 = 2;
                                                    } else {
                                                        i28 = iH;
                                                    }
                                                    gl0Var3.f(24);
                                                    i27 = 1;
                                                } else {
                                                    i30 = 1;
                                                }
                                                int iH16 = gl0Var3.h(5);
                                                if (iH16 >= 0 && iH16 <= 15) {
                                                    a2Var.f6093b = iH16;
                                                }
                                                if (iH16 >= 11 && iH16 <= 14) {
                                                    a2Var.f6095d = gl0Var3.g();
                                                    a2Var.f6096e = gl0Var3.h(2);
                                                }
                                                i28 = i30;
                                                gl0Var3.f(24);
                                                i27 = 1;
                                            } else {
                                                i27 = 1;
                                                i28 = iH;
                                            }
                                            if (iH != i27) {
                                                i29 = 2;
                                                if (iH != 2) {
                                                    i26 = i28;
                                                }
                                            } else {
                                                i29 = 2;
                                            }
                                            if (gl0Var3.g() && gl0Var3.g()) {
                                                gl0Var3.f(i29);
                                            }
                                            if (gl0Var3.g()) {
                                                gl0Var3.e();
                                                int i54 = 8;
                                                int iH17 = gl0Var3.h(8);
                                                i26 = i28;
                                                int i55 = 0;
                                                while (i55 < iH17) {
                                                    gl0Var3.f(i54);
                                                    i55++;
                                                    i54 = 8;
                                                }
                                            } else {
                                                i26 = i28;
                                            }
                                        } else {
                                            i26 = iH;
                                        }
                                        if (!z10 && !z12) {
                                            gl0Var3.e();
                                            if (i24 == 0 || i24 == 1 || i24 == 2) {
                                                if (i26 == 0) {
                                                    for (int i56 = 0; i56 < 2; i56++) {
                                                        s80.O(gl0Var3, a2Var);
                                                    }
                                                    i26 = 0;
                                                } else {
                                                    for (int i57 = 0; i57 < 2; i57++) {
                                                        s80.U(gl0Var3, a2Var);
                                                    }
                                                }
                                            } else if (i24 == 3 || i24 == 4) {
                                                if (i26 == 0) {
                                                    for (int i58 = 0; i58 < 3; i58++) {
                                                        s80.O(gl0Var3, a2Var);
                                                    }
                                                    i26 = 0;
                                                } else {
                                                    for (int i59 = 0; i59 < 3; i59++) {
                                                        s80.U(gl0Var3, a2Var);
                                                    }
                                                }
                                            } else if (i24 != 5) {
                                                int iH18 = gl0Var3.h(7);
                                                for (int i60 = 0; i60 < iH18; i60++) {
                                                    gl0Var3.f(8);
                                                }
                                            } else if (i26 == 0) {
                                                s80.O(gl0Var3, a2Var);
                                                i26 = 0;
                                            } else {
                                                int iH19 = gl0Var3.h(3);
                                                for (int i61 = 0; i61 < iH19 + 2; i61++) {
                                                    s80.U(gl0Var3, a2Var);
                                                }
                                            }
                                        } else if (i26 == 0) {
                                            s80.O(gl0Var3, a2Var);
                                            i26 = 0;
                                        } else {
                                            s80.U(gl0Var3, a2Var);
                                        }
                                        gl0Var3.e();
                                        if (gl0Var3.g()) {
                                            iH = i26;
                                            iH2 = gl0Var3.h(7);
                                            for (i31 = 0; i31 < iH2; i31++) {
                                                gl0Var3.f(15);
                                            }
                                            i26 = iH;
                                        }
                                    } else {
                                        iH2 = gl0Var3.h(7);
                                        while (i31 < iH2) {
                                            gl0Var3.f(15);
                                        }
                                        i26 = iH;
                                    }
                                    if (i26 > 0) {
                                        if (gl0Var3.g()) {
                                            if (gl0Var3.b() < 66) {
                                                z11 = false;
                                            } else {
                                                gl0Var3.f(66);
                                                z11 = true;
                                            }
                                            if (!z11) {
                                                throw ra.b("Can't parse bitrate DSI.");
                                            }
                                        }
                                        if (gl0Var3.g()) {
                                            gl0Var3.k();
                                            gl0Var3.l(gl0Var3.h(16));
                                            int iH20 = gl0Var3.h(5);
                                            for (int i62 = 0; i62 < iH20; i62++) {
                                                gl0Var3.f(3);
                                                gl0Var3.f(8);
                                            }
                                        }
                                    }
                                    i19 = 8;
                                    gl0Var3.k();
                                    if (iH8 == 1) {
                                        int iB7 = ((iB5 - gl0Var3.b()) / 8) - i25;
                                        if (i23 < iB7) {
                                            throw ra.b("pres_bytes is smaller than presentation bytes read.");
                                        }
                                        gl0Var3.l(i23 - iB7);
                                    }
                                    if (a2Var.f6092a && a2Var.f6093b == -1) {
                                        StringBuilder sb3 = new StringBuilder(String.valueOf(i51).length() + 45);
                                        sb3.append("Can't determine channel mode of presentation ");
                                        sb3.append(i51);
                                        throw ra.b(sb3.toString());
                                    }
                                } else {
                                    i18 = i32;
                                    str6 = str2;
                                    i19 = 8;
                                }
                                if (a2Var.f6092a) {
                                    int i63 = a2Var.f6093b;
                                    boolean z13 = a2Var.f6095d;
                                    int i64 = a2Var.f6096e;
                                    switch (i63) {
                                        case 0:
                                            i21 = 11;
                                            i22 = 1;
                                            break;
                                        case 1:
                                            i21 = 11;
                                            i22 = 2;
                                            break;
                                        case 2:
                                            i21 = 11;
                                            i22 = 3;
                                            break;
                                        case 3:
                                            i21 = 11;
                                            i22 = 5;
                                            break;
                                        case 4:
                                            i21 = 11;
                                            i22 = 6;
                                            break;
                                        case 5:
                                        case 7:
                                        case 9:
                                            i21 = 11;
                                            i22 = 7;
                                            break;
                                        case 6:
                                        case 8:
                                        case 10:
                                            i22 = i19;
                                            i21 = 11;
                                            break;
                                        case 11:
                                            i21 = 11;
                                            i22 = 11;
                                            break;
                                        case 12:
                                            i22 = 12;
                                            i21 = 11;
                                            break;
                                        case 13:
                                            i21 = 11;
                                            i22 = 13;
                                            break;
                                        case 14:
                                            i21 = 11;
                                            i22 = 14;
                                            break;
                                        case 15:
                                            i21 = 11;
                                            i22 = 24;
                                            break;
                                        default:
                                            i21 = 11;
                                            i22 = -1;
                                            break;
                                    }
                                    if (i63 == i21 || i63 == 12 || i63 == 13 || i63 == 14) {
                                        if (!z13) {
                                            i22 -= 2;
                                        }
                                        if (i64 == 0) {
                                            i20 = i22 - 4;
                                        } else if (i64 != 1) {
                                            i20 = i22;
                                        } else {
                                            i20 = i22 - 2;
                                        }
                                    } else {
                                        i20 = i22;
                                    }
                                } else {
                                    int i65 = a2Var.f6094c;
                                    if (i65 > 0) {
                                        i20 = i65 + 1;
                                        if (a2Var.f6098g == 4 && i20 == 17) {
                                            i20 = 21;
                                        }
                                    } else {
                                        int i66 = a2Var.f6098g;
                                        if (i66 == 0) {
                                            i20 = 2;
                                        } else if (i66 == 1) {
                                            i20 = 6;
                                        } else if (i66 == 2) {
                                            i20 = i19;
                                        } else if (i66 == 3) {
                                            i20 = 10;
                                        } else if (i66 != 4) {
                                            StringBuilder sb4 = new StringBuilder(String.valueOf(i66).length() + 33);
                                            sb4.append("AC-4 level ");
                                            sb4.append(i66);
                                            sb4.append(" has not been defined.");
                                            yv0.A("Ac4Util", sb4.toString());
                                            i20 = 2;
                                        } else {
                                            i20 = 12;
                                        }
                                    }
                                }
                                if (i20 <= 0) {
                                    throw ra.b("Cannot determine channel count of presentation.");
                                }
                                Object[] objArr = {Integer.valueOf(iH9), Integer.valueOf(a2Var.f6097f), Integer.valueOf(a2Var.f6098g)};
                                String str11 = zr0.f15760a;
                                String str12 = String.format(Locale.US, "ac-4.%02d.%02d.%02d", objArr);
                                nx1 nx1Var4 = new nx1();
                                nx1Var4.f11025a = string3;
                                nx1Var4.e("audio/ac4");
                                nx1Var4.G = i20;
                                nx1Var4.I = i50;
                                nx1Var4.f11041r = kw1VarA;
                                nx1Var4.f11028d = str;
                                nx1Var4.j = str12;
                                bVar.f2895e = new jy1(nx1Var4);
                                iL2 = iL2;
                                str4 = str6;
                                i32 = i18;
                                str2 = str4;
                                i38 = i38;
                                listJ2 = listJ2;
                            }
                        } else {
                            i32 = i32;
                            str2 = str2;
                            listJ2 = listJ2;
                            if (iB3 != 1684892784) {
                                if (iB3 == 1684305011 || iB3 == 1969517683) {
                                    i32 = i32;
                                    nx1 nx1Var5 = new nx1();
                                    nx1Var5.c(i12);
                                    str4 = str2;
                                    nx1Var5.e(str4);
                                    iL2 = iL2;
                                    nx1Var5.G = iL2;
                                    i38 = i38;
                                    nx1Var5.I = i38;
                                    nx1Var5.f11041r = kw1VarA;
                                    nx1Var5.f11028d = str;
                                    bVar.f2895e = new jy1(nx1Var5);
                                } else {
                                    if (iB3 == 1682927731) {
                                        int i67 = iB2 - 8;
                                        byte[] bArr4 = f8926a;
                                        int length = bArr4.length;
                                        byte[] bArrCopyOf = Arrays.copyOf(bArr4, length + i67);
                                        bn0Var.E(i37 + 8);
                                        bn0Var.H(bArrCopyOf, length, i67);
                                        listJ = tt.i(bArrCopyOf);
                                    } else if (iB3 == 1684425825) {
                                        byte[] bArr5 = new byte[iB2 - 8];
                                        bArr5[0] = 102;
                                        bArr5[1] = 76;
                                        bArr5[2] = 97;
                                        bArr5[3] = 67;
                                        bn0Var.E(i37 + 12);
                                        bn0Var.H(bArr5, 4, iB2 - 12);
                                        listJ = v61.j(bArr5);
                                    } else if (iB3 == 1634492771) {
                                        int i68 = iB2 - 12;
                                        byte[] bArr6 = new byte[i68];
                                        bn0Var.E(i37 + 12);
                                        bn0Var.H(bArr6, 0, i68);
                                        byte[] bArr7 = eb0.f7605a;
                                        bn0 bn0Var3 = new bn0(bArr6);
                                        bn0Var3.E(5);
                                        int iK3 = bn0Var3.K();
                                        bn0Var3.E(9);
                                        int iK4 = bn0Var3.K();
                                        bn0Var3.E(20);
                                        int[] iArr3 = {bn0Var3.h(), iK4, iK3};
                                        int i69 = iArr3[0];
                                        int i70 = iArr3[1];
                                        int iB8 = zr0.b(iK3, ByteOrder.LITTLE_ENDIAN);
                                        if (iB8 == 0) {
                                            iB8 = -1;
                                        }
                                        listJ2 = v61.j(bArr6);
                                        iL2 = i70;
                                        i39 = iB8;
                                        i38 = i69;
                                    } else if (iB3 == 1767990114) {
                                        bn0Var.E(i37 + 9);
                                        int iG = bp1.g(bn0Var.p());
                                        byte[] bArr8 = new byte[iG];
                                        bn0Var.H(bArr8, 0, iG);
                                        byte[] bArr9 = eb0.f7605a;
                                        bn0 bn0Var4 = new bn0(bArr8);
                                        String str13 = null;
                                        String str14 = null;
                                        while (bn0Var4.B() > 0 && (str13 == null || str14 == null)) {
                                            int iK5 = bn0Var4.K();
                                            int i71 = iK5 >> 3;
                                            int i72 = iK5 & 2;
                                            int i73 = iK5 & 1;
                                            int iG2 = bp1.g(bn0Var4.p());
                                            if (i71 > 4 && i71 < 24 && i72 != 0) {
                                                do {
                                                } while ((bn0Var4.K() & 128) != 0);
                                                for (i17 = 128; (bn0Var4.K() & i17) != 0; i17 = 128) {
                                                }
                                            }
                                            if (i73 != 0) {
                                                bn0Var4.G(bp1.g(bn0Var4.p()));
                                            }
                                            int i74 = bn0Var4.f6618b + iG2;
                                            if (i71 == 31) {
                                                bn0Var4.G(4);
                                                Object[] objArr2 = {Integer.valueOf(bn0Var4.K()), Integer.valueOf(bn0Var4.K())};
                                                String str15 = zr0.f15760a;
                                                str13 = String.format(Locale.US, "iamf.%03X.%03X", objArr2);
                                            } else {
                                                if (i71 == 0) {
                                                    while ((bn0Var4.K() & 128) != 0) {
                                                    }
                                                    String strK = bn0Var4.k(4, StandardCharsets.UTF_8);
                                                    if (strK.equals("mp4a")) {
                                                        while ((bn0Var4.K() & 128) != 0) {
                                                        }
                                                        bn0Var4.G(2);
                                                        gl0 gl0Var4 = new gl0();
                                                        gl0Var4.a(bn0Var4);
                                                        int iH21 = gl0Var4.h(5);
                                                        if (iH21 == 31) {
                                                            iH21 = gl0Var4.h(6) + 32;
                                                        }
                                                        StringBuilder sb5 = new StringBuilder(strK.length() + 4 + String.valueOf(iH21).length());
                                                        sb5.append(strK);
                                                        sb5.append(".40.");
                                                        sb5.append(iH21);
                                                        strK = sb5.toString();
                                                    }
                                                    str14 = strK;
                                                }
                                                bn0Var4.E(i74);
                                            }
                                            bn0Var4.E(i74);
                                        }
                                        strJ = (str13 == null || str14 == null) ? null : a4.a.j(new StringBuilder(str13.length() + 1 + str14.length()), str13, ".", str14);
                                        listJ2 = v61.j(bArr8);
                                        i32 = i32;
                                    } else if (iB3 == 1885564227) {
                                        bn0Var.E(i37 + 12);
                                        ByteOrder byteOrder = (bn0Var.K() & 1) != 0 ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN;
                                        int iK6 = bn0Var.K();
                                        i32 = i32;
                                        int iB9 = i32 == 1768973165 ? zr0.b(iK6, byteOrder) : i32 == 1718641517 ? zr0.c(iK6, byteOrder) : i39;
                                        if (iB9 == 0) {
                                            iB9 = -1;
                                        }
                                        i39 = iB9;
                                        if (iB9 != -1) {
                                            str2 = "audio/raw";
                                        }
                                        listJ2 = listJ2;
                                    } else {
                                        i32 = i32;
                                        iL2 = iL2;
                                        i38 = i38;
                                        str4 = str2;
                                    }
                                    iL2 = iL2;
                                    listJ2 = listJ;
                                }
                                str2 = str4;
                                i38 = i38;
                                listJ2 = listJ2;
                            } else {
                                if (iB <= 0) {
                                    StringBuilder sb6 = new StringBuilder(String.valueOf(iB).length() + 49);
                                    sb6.append("Invalid sample rate for Dolby TrueHD MLP stream: ");
                                    sb6.append(iB);
                                    throw ra.a(null, sb6.toString());
                                }
                                i38 = iB;
                                listJ2 = listJ2;
                                iL2 = 2;
                            }
                        }
                    }
                    str2 = str4;
                    i38 = i38;
                    listJ2 = listJ2;
                }
                if (i15 != i16) {
                    e6 e6VarI = i(i15, bn0Var2);
                    str4 = (String) e6VarI.f7565c;
                    byte[] bArr10 = (byte[]) e6VarI.f7566d;
                    if (bArr10 == null) {
                        e6Var2 = e6VarI;
                    } else if ("audio/vorbis".equals(str4)) {
                        s81 s81Var = n3.f10751a;
                        bn0 bn0Var5 = new bn0(bArr10);
                        int i75 = 1;
                        bn0Var5.G(1);
                        int i76 = 0;
                        while (true) {
                            e6Var = e6VarI;
                            if (bn0Var5.B() > 0 && bn0Var5.I() == 255) {
                                bn0Var5.G(i75);
                                i76 += 255;
                                e6VarI = e6Var;
                                i75 = 1;
                            }
                        }
                        int iK7 = bn0Var5.K() + i76;
                        int i77 = 0;
                        while (bn0Var5.B() > 0 && bn0Var5.I() == 255) {
                            bn0Var5.G(1);
                            i77 += 255;
                        }
                        int iK8 = bn0Var5.K() + i77;
                        byte[] bArr11 = new byte[iK7];
                        int i78 = bn0Var5.f6618b;
                        System.arraycopy(bArr10, i78, bArr11, 0, iK7);
                        int i79 = i78 + iK7 + iK8;
                        int length2 = bArr10.length - i79;
                        byte[] bArr12 = new byte[length2];
                        System.arraycopy(bArr10, i79, bArr12, 0, length2);
                        listJ2 = v61.k(bArr11, bArr12);
                        e6Var2 = e6Var;
                        str2 = str4;
                        i38 = i38;
                    } else {
                        if ("audio/mp4a-latm".equals(str4)) {
                            t5 t5VarQ = tt.q(new gl0(bArr10, bArr10.length), false);
                            i38 = t5VarQ.f13112a;
                            iL2 = t5VarQ.f13113b;
                            str5 = (String) t5VarQ.f13114c;
                        } else {
                            str5 = strJ;
                        }
                        e6Var2 = e6VarI;
                        str2 = str4;
                        i38 = i38;
                        strJ = str5;
                        listJ2 = v61.j(bArr10);
                    }
                }
                str2 = str4;
                i38 = i38;
                listJ2 = listJ2;
            }
            i37 += iB2;
            i34 = 2;
            bn0Var2 = bn0Var;
            i33 = i11;
            i32 = i32;
            str8 = str3;
            str9 = str9;
            str2 = str2;
        }
        String str16 = str2;
        List list = listJ2;
        int i80 = i38;
        if (((jy1) bVar.f2895e) != null || str16 == null) {
            return;
        }
        nx1 nx1Var6 = new nx1();
        nx1Var6.c(i12);
        nx1Var6.e(str16);
        nx1Var6.j = strJ;
        nx1Var6.G = iL2;
        nx1Var6.I = i80;
        nx1Var6.J = i39;
        nx1Var6.f11040q = list;
        nx1Var6.f11041r = kw1VarA;
        nx1Var6.f11028d = str;
        e6 e6Var3 = e6Var2;
        if (e6Var3 != null) {
            nx1Var6.f11032h = bp1.u(e6Var3.f7563a);
            nx1Var6.f11033i = bp1.u(e6Var3.f7564b);
        } else {
            j1 j1Var2 = j1Var;
            if (j1Var2 != null) {
                nx1Var6.f11032h = bp1.u(j1Var2.f9240a);
                nx1Var6.f11033i = bp1.u(j1Var2.f9241b);
            }
        }
        bVar.f2895e = new jy1(nx1Var6);
    }

    public static e6 i(int i4, bn0 bn0Var) {
        bn0Var.E(i4 + 12);
        bn0Var.G(1);
        k(bn0Var);
        bn0Var.G(2);
        int iK = bn0Var.K();
        if ((iK & 128) != 0) {
            bn0Var.G(2);
        }
        if ((iK & 64) != 0) {
            bn0Var.G(bn0Var.K());
        }
        if ((iK & 32) != 0) {
            bn0Var.G(2);
        }
        bn0Var.G(1);
        k(bn0Var);
        String strE = ea.e(bn0Var.K());
        if ("audio/mpeg".equals(strE) || "audio/vnd.dts".equals(strE) || "audio/vnd.dts.hd".equals(strE)) {
            return new e6(strE, null, -1L, -1L);
        }
        bn0Var.G(4);
        long jP = bn0Var.P();
        long jP2 = bn0Var.P();
        bn0Var.G(1);
        int iK2 = k(bn0Var);
        long j = jP2;
        byte[] bArr = new byte[iK2];
        bn0Var.H(bArr, 0, iK2);
        if (j <= 0) {
            j = -1;
        }
        return new e6(strE, bArr, j, jP > 0 ? jP : -1L);
    }

    public static Pair j(bn0 bn0Var, int i4, int i10) throws ra {
        y6 y6Var;
        Pair pairCreate;
        int i11;
        int i12;
        int i13 = bn0Var.f6618b;
        while (i13 - i4 < i10) {
            bn0Var.E(i13);
            int iB = bn0Var.b();
            tt.l("childAtomSize must be positive", iB > 0);
            if (bn0Var.b() == 1936289382) {
                int i14 = i13 + 8;
                int i15 = 0;
                int i16 = -1;
                Integer numValueOf = null;
                String strK = null;
                while (i14 - i13 < iB) {
                    bn0Var.E(i14);
                    int iB2 = bn0Var.b();
                    int iB3 = bn0Var.b();
                    if (iB3 == 1718775137) {
                        numValueOf = Integer.valueOf(bn0Var.b());
                    } else if (iB3 == 1935894637) {
                        bn0Var.G(4);
                        strK = bn0Var.k(4, StandardCharsets.UTF_8);
                    } else if (iB3 == 1935894633) {
                        i16 = i14;
                        i15 = iB2;
                    }
                    i14 += iB2;
                }
                byte[] bArr = null;
                if ("cenc".equals(strK) || "cbc1".equals(strK) || "cens".equals(strK) || "cbcs".equals(strK)) {
                    tt.l("frma atom is mandatory", numValueOf != null);
                    tt.l("schi atom is mandatory", i16 != -1);
                    int i17 = i16 + 8;
                    while (true) {
                        if (i17 - i16 >= i15) {
                            y6Var = null;
                            break;
                        }
                        bn0Var.E(i17);
                        int iB4 = bn0Var.b();
                        if (bn0Var.b() == 1952804451) {
                            int iB5 = bn0Var.b() >> 24;
                            bn0Var.G(1);
                            if ((iB5 & 255) == 0) {
                                bn0Var.G(1);
                                i12 = 0;
                                i11 = 0;
                            } else {
                                int iK = bn0Var.K();
                                i11 = iK & 15;
                                i12 = (iK & 240) >> 4;
                            }
                            boolean z2 = bn0Var.K() == 1;
                            int iK2 = bn0Var.K();
                            byte[] bArr2 = new byte[16];
                            bn0Var.H(bArr2, 0, 16);
                            if (z2 && iK2 == 0) {
                                int iK3 = bn0Var.K();
                                byte[] bArr3 = new byte[iK3];
                                bn0Var.H(bArr3, 0, iK3);
                                bArr = bArr3;
                            }
                            y6Var = new y6(z2, strK, iK2, bArr2, i12, i11, bArr);
                            break;
                        }
                        i17 += iB4;
                    }
                    tt.l("tenc atom is mandatory", y6Var != null);
                    String str = zr0.f15760a;
                    pairCreate = Pair.create(numValueOf, y6Var);
                } else {
                    pairCreate = null;
                }
                if (pairCreate != null) {
                    return pairCreate;
                }
            }
            i13 += iB;
        }
        return null;
    }

    public static int k(bn0 bn0Var) {
        int iK = bn0Var.K();
        int i4 = iK & 127;
        while ((iK & 128) == 128) {
            iK = bn0Var.K();
            i4 = (i4 << 7) | (iK & 127);
        }
        return i4;
    }
}
