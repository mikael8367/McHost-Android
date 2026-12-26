package qh;

import java.io.EOFException;
import kotlin.jvm.internal.m;
import ph.c0;
import ph.h;
import ph.x;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f31183a;

    static {
        byte[] bytes = "0123456789abcdef".getBytes(sg.a.f32172a);
        m.e(bytes, "getBytes(...)");
        f31183a = bytes;
    }

    public static final String a(long j, h hVar) throws EOFException {
        if (j > 0) {
            long j10 = j - 1;
            if (hVar.n0(j10) == 13) {
                String strU0 = hVar.u0(j10, sg.a.f32172a);
                hVar.skip(2L);
                return strU0;
            }
        }
        String strU1 = hVar.u0(j, sg.a.f32172a);
        hVar.skip(1L);
        return strU1;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00a3 A[LOOP:0: B:8:0x001e->B:49:0x00a3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:55:0x00a2 A[SYNTHETIC] */
    public static final int b(h hVar, x options, boolean z2) {
        int i4;
        int i10;
        int i11;
        c0 c0Var;
        int i12;
        m.f(options, "options");
        c0 c0Var2 = hVar.f30002a;
        if (c0Var2 == null) {
            return z2 ? -2 : -1;
        }
        byte[] bArr = c0Var2.f29973a;
        int i13 = c0Var2.f29974b;
        int i14 = c0Var2.f29975c;
        int[] iArr = options.f30041b;
        c0 c0Var3 = c0Var2;
        int i15 = -1;
        int i16 = 0;
        loop0: while (true) {
            int i17 = i16 + 1;
            int i18 = iArr[i16];
            int i19 = i16 + 2;
            int i20 = iArr[i17];
            if (i20 != -1) {
                i15 = i20;
            }
            if (c0Var3 == null) {
                break;
            }
            if (i18 >= 0) {
                int i21 = i13 + 1;
                int i22 = bArr[i13] & 255;
                int i23 = i19 + i18;
                while (i19 != i23) {
                    if (i22 == iArr[i19]) {
                        i4 = iArr[i19 + i18];
                        if (i21 == i14) {
                            c0Var3 = c0Var3.f29978f;
                            m.c(c0Var3);
                            int i24 = c0Var3.f29974b;
                            byte[] bArr2 = c0Var3.f29973a;
                            i10 = c0Var3.f29975c;
                            if (c0Var3 == c0Var2) {
                                i11 = i24;
                                bArr = bArr2;
                                c0Var3 = null;
                            } else {
                                i11 = i24;
                                bArr = bArr2;
                            }
                        } else {
                            i10 = i14;
                            i11 = i21;
                        }
                        if (i4 >= 0) {
                            return i4;
                        }
                        int i25 = i10;
                        i16 = -i4;
                        i13 = i11;
                        i14 = i25;
                    } else {
                        i19++;
                    }
                }
                return i15;
            }
            int i26 = (i18 * (-1)) + i19;
            while (true) {
                int i27 = i13 + 1;
                int i28 = i19 + 1;
                if ((bArr[i13] & 255) == iArr[i19]) {
                    boolean z8 = i28 == i26;
                    if (i27 == i14) {
                        m.c(c0Var3);
                        c0 c0Var4 = c0Var3.f29978f;
                        m.c(c0Var4);
                        i11 = c0Var4.f29974b;
                        byte[] bArr3 = c0Var4.f29973a;
                        i12 = c0Var4.f29975c;
                        if (c0Var4 != c0Var2) {
                            c0Var = c0Var4;
                            bArr = bArr3;
                        } else {
                            if (!z8) {
                                break loop0;
                            }
                            bArr = bArr3;
                            c0Var = null;
                        }
                    } else {
                        c0Var = c0Var3;
                        i12 = i14;
                        i11 = i27;
                    }
                    if (z8) {
                        i4 = iArr[i28];
                        int i29 = i12;
                        c0Var3 = c0Var;
                        i10 = i29;
                        break;
                    }
                    i13 = i11;
                    i14 = i12;
                    c0Var3 = c0Var;
                    i19 = i28;
                }
                return i15;
            }
            if (i4 >= 0) {
                return i4;
            }
            int i210 = i10;
            i16 = -i4;
            i13 = i11;
            i14 = i210;
        }
        if (z2) {
            return -2;
        }
        return i15;
    }
}
