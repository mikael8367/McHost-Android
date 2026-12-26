package com.google.android.gms.internal.ads;

import java.util.Locale;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b2 implements f6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6411a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6412b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6413c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6414d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6415e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f6416f;

    /* JADX WARN: Code duplicated, block: B:82:0x020c A[Catch: RuntimeException -> 0x0251, TryCatch #0 {RuntimeException -> 0x0251, blocks: (B:3:0x0008, B:6:0x001b, B:8:0x0039, B:14:0x005f, B:18:0x0083, B:20:0x00c9, B:22:0x00d7, B:24:0x00e5, B:26:0x010d, B:28:0x0113, B:30:0x0124, B:32:0x012d, B:34:0x0135, B:36:0x0146, B:38:0x0153, B:40:0x0164, B:42:0x016a, B:44:0x017b, B:46:0x0181, B:48:0x0192, B:50:0x019a, B:52:0x01a4, B:53:0x01a7, B:54:0x01aa, B:56:0x01c0, B:58:0x01c6, B:60:0x01cf, B:61:0x01d2, B:66:0x01df, B:68:0x01e5, B:70:0x01ea, B:71:0x01ed, B:74:0x01f8, B:77:0x01ff, B:80:0x0206, B:82:0x020c, B:84:0x0218, B:96:0x023c, B:100:0x0247, B:95:0x0238, B:64:0x01d9), top: B:105:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x0218 A[Catch: RuntimeException -> 0x0251, TryCatch #0 {RuntimeException -> 0x0251, blocks: (B:3:0x0008, B:6:0x001b, B:8:0x0039, B:14:0x005f, B:18:0x0083, B:20:0x00c9, B:22:0x00d7, B:24:0x00e5, B:26:0x010d, B:28:0x0113, B:30:0x0124, B:32:0x012d, B:34:0x0135, B:36:0x0146, B:38:0x0153, B:40:0x0164, B:42:0x016a, B:44:0x017b, B:46:0x0181, B:48:0x0192, B:50:0x019a, B:52:0x01a4, B:53:0x01a7, B:54:0x01aa, B:56:0x01c0, B:58:0x01c6, B:60:0x01cf, B:61:0x01d2, B:66:0x01df, B:68:0x01e5, B:70:0x01ea, B:71:0x01ed, B:74:0x01f8, B:77:0x01ff, B:80:0x0206, B:82:0x020c, B:84:0x0218, B:96:0x023c, B:100:0x0247, B:95:0x0238, B:64:0x01d9), top: B:105:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x0237  */
    /* JADX WARN: Code duplicated, block: B:98:0x0242  */
    /* JADX WARN: Code duplicated, block: B:99:0x0245  */
    public static b2 i(byte[] bArr) throws ra {
        int i4;
        int iH;
        int i10;
        int iH2;
        int i11;
        try {
            gl0 gl0Var = new gl0(bArr, bArr.length);
            gl0Var.e();
            int iH3 = gl0Var.h(7);
            if (iH3 != 1) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(iH3).length() + 26);
                sb2.append("Unsupported av1C version: ");
                sb2.append(iH3);
                yv0.A("Av1Config", sb2.toString());
                return null;
            }
            int iH4 = gl0Var.h(3);
            int iH5 = gl0Var.h(5);
            boolean zG = gl0Var.g();
            int i12 = gl0Var.g() ? true != gl0Var.g() ? 10 : 12 : 8;
            gl0Var.f(13);
            Object[] objArr = {Integer.valueOf(iH5)};
            String str = zr0.f15760a;
            Locale locale = Locale.US;
            String str2 = String.format(locale, "%02d", objArr);
            String str3 = true != zG ? "M" : "H";
            String str4 = String.format(locale, "%02d", Integer.valueOf(i12));
            StringBuilder sb3 = new StringBuilder(String.valueOf(iH4).length() + 6 + str2.length() + 2 + str4.length());
            sb3.append("av01.");
            sb3.append(iH4);
            sb3.append(".");
            sb3.append(str2);
            sb3.append(str3);
            sb3.append(".");
            sb3.append(str4);
            String string = sb3.toString();
            if (gl0Var.b() <= 0) {
                return new b2(i12, string, -1, -1, -1);
            }
            gl0Var.e();
            int iH6 = gl0Var.h(4);
            if (iH6 != 1) {
                StringBuilder sb4 = new StringBuilder(String.valueOf(iH6).length() + 22);
                sb4.append("Unsupported obu_type: ");
                sb4.append(iH6);
                yv0.y("Av1Config", sb4.toString());
                return new b2(i12, string, -1, -1, -1);
            }
            if (gl0Var.g()) {
                yv0.y("Av1Config", "Unsupported obu_extension_flag");
                return new b2(i12, string, -1, -1, -1);
            }
            boolean zG2 = gl0Var.g();
            gl0Var.e();
            if (zG2 && gl0Var.h(8) > 127) {
                yv0.y("Av1Config", "Excessive obu_size");
                return new b2(i12, string, -1, -1, -1);
            }
            int iH7 = gl0Var.h(3);
            gl0Var.e();
            if (gl0Var.g()) {
                yv0.y("Av1Config", "Unsupported reduced_still_picture_header");
                return new b2(i12, string, -1, -1, -1);
            }
            if (gl0Var.g()) {
                yv0.y("Av1Config", "Unsupported timing_info_present_flag");
                return new b2(i12, string, -1, -1, -1);
            }
            if (gl0Var.g()) {
                yv0.y("Av1Config", "Unsupported initial_display_delay_present_flag");
                return new b2(i12, string, -1, -1, -1);
            }
            int iH8 = gl0Var.h(5);
            boolean z2 = false;
            for (int i13 = 0; i13 <= iH8; i13++) {
                gl0Var.f(12);
                if (gl0Var.h(5) > 7) {
                    gl0Var.e();
                }
            }
            int iH9 = gl0Var.h(4);
            int iH10 = gl0Var.h(4);
            gl0Var.f(iH9 + 1);
            gl0Var.f(iH10 + 1);
            if (gl0Var.g()) {
                i4 = 7;
                gl0Var.f(7);
            } else {
                i4 = 7;
            }
            gl0Var.f(i4);
            boolean zG3 = gl0Var.g();
            if (zG3) {
                gl0Var.f(2);
            }
            if (gl0Var.g() || gl0Var.h(1) > 0) {
                if (!gl0Var.g()) {
                    gl0Var.f(1);
                }
            }
            if (zG3) {
                gl0Var.f(3);
            }
            gl0Var.f(3);
            boolean zG4 = gl0Var.g();
            if (iH7 != 2) {
                if (iH7 == 1) {
                }
                if (!gl0Var.g()) {
                    return new b2(i12, string, -1, -1, -1);
                }
                int iH11 = gl0Var.h(8);
                iH = gl0Var.h(8);
                int iH12 = gl0Var.h(8);
                if (z2 && iH11 == 1) {
                    if (iH == 13) {
                        if (iH12 == 0) {
                            i10 = 13;
                            iH11 = 1;
                            iH2 = 1;
                        } else {
                            i10 = 13;
                        }
                        int iB = bm1.b(iH11);
                        if (iH2 == 1) {
                            i11 = 1;
                        } else {
                            i11 = 2;
                        }
                        return new b2(i12, string, iB, i11, bm1.c(i10));
                    }
                    i10 = iH;
                    iH11 = 1;
                } else {
                    i10 = iH;
                }
                iH2 = gl0Var.h(1);
                int iB2 = bm1.b(iH11);
                if (iH2 == 1) {
                    i11 = 1;
                } else {
                    i11 = 2;
                }
                return new b2(i12, string, iB2, i11, bm1.c(i10));
            }
            if (zG4) {
                gl0Var.e();
            }
            if (gl0Var.g()) {
                z2 = true;
            }
            if (!gl0Var.g()) {
                return new b2(i12, string, -1, -1, -1);
            }
            int iH13 = gl0Var.h(8);
            iH = gl0Var.h(8);
            int iH14 = gl0Var.h(8);
            if (z2) {
                i10 = iH;
                iH2 = gl0Var.h(1);
            } else {
                i10 = iH;
                iH2 = gl0Var.h(1);
            }
            int iB3 = bm1.b(iH13);
            if (iH2 == 1) {
                i11 = 1;
            } else {
                i11 = 2;
            }
            return new b2(i12, string, iB3, i11, bm1.c(i10));
        } catch (RuntimeException e10) {
            throw ra.a(e10, "Error parsing AV1 config");
        }
    }

    public void a(int i4, int i10) {
        long jB = cf.e1.b(i4, i10);
        ((bi.b) this.f6416f).j(i4, i10, "");
        long jD = cf.jg.D(cf.e1.b(this.f6412b, this.f6413c), jB);
        h(a2.a0.e(jD));
        g(a2.a0.d(jD));
        int i11 = this.f6414d;
        if (i11 != -1) {
            long jD2 = cf.jg.D(cf.e1.b(i11, this.f6415e), jB);
            if (a2.a0.b(jD2)) {
                this.f6414d = -1;
                this.f6415e = -1;
            } else {
                this.f6414d = a2.a0.e(jD2);
                this.f6415e = a2.a0.d(jD2);
            }
        }
    }

    public char b(int i4) {
        bi.b bVar = (bi.b) this.f6416f;
        androidx.datastore.preferences.protobuf.k kVar = (androidx.datastore.preferences.protobuf.k) bVar.f2895e;
        if (kVar == null) {
            return ((String) bVar.f2894d).charAt(i4);
        }
        if (i4 < bVar.f2892b) {
            return ((String) bVar.f2894d).charAt(i4);
        }
        int iC = kVar.f1323b - kVar.c();
        int i10 = bVar.f2892b;
        if (i4 >= iC + i10) {
            return ((String) bVar.f2894d).charAt(i4 - ((iC - bVar.f2893c) + i10));
        }
        int i11 = i4 - i10;
        int i12 = kVar.f1324c;
        return i11 < i12 ? ((char[]) kVar.f1326e)[i11] : ((char[]) kVar.f1326e)[(i11 - i12) + kVar.f1325d];
    }

    public a2.a0 c() {
        int i4 = this.f6414d;
        if (i4 != -1) {
            return new a2.a0(cf.e1.b(i4, this.f6415e));
        }
        return null;
    }

    public void d(int i4, int i10, String str) {
        bi.b bVar = (bi.b) this.f6416f;
        if (i4 < 0 || i4 > bVar.c()) {
            StringBuilder sbD = x8.b.d("start (", i4, ") offset is outside of text region ");
            sbD.append(bVar.c());
            throw new IndexOutOfBoundsException(sbD.toString());
        }
        if (i10 < 0 || i10 > bVar.c()) {
            StringBuilder sbD2 = x8.b.d("end (", i10, ") offset is outside of text region ");
            sbD2.append(bVar.c());
            throw new IndexOutOfBoundsException(sbD2.toString());
        }
        if (i4 > i10) {
            throw new IllegalArgumentException(com.google.android.recaptcha.internal.a.k("Do not set reversed range: ", i4, i10, " > "));
        }
        bVar.j(i4, i10, str);
        h(str.length() + i4);
        g(str.length() + i4);
        this.f6414d = -1;
        this.f6415e = -1;
    }

    public void e(int i4, int i10) {
        bi.b bVar = (bi.b) this.f6416f;
        if (i4 < 0 || i4 > bVar.c()) {
            StringBuilder sbD = x8.b.d("start (", i4, ") offset is outside of text region ");
            sbD.append(bVar.c());
            throw new IndexOutOfBoundsException(sbD.toString());
        }
        if (i10 < 0 || i10 > bVar.c()) {
            StringBuilder sbD2 = x8.b.d("end (", i10, ") offset is outside of text region ");
            sbD2.append(bVar.c());
            throw new IndexOutOfBoundsException(sbD2.toString());
        }
        if (i4 >= i10) {
            throw new IllegalArgumentException(com.google.android.recaptcha.internal.a.k("Do not set reversed or empty range: ", i4, i10, " > "));
        }
        this.f6414d = i4;
        this.f6415e = i10;
    }

    public void f(int i4, int i10) {
        bi.b bVar = (bi.b) this.f6416f;
        if (i4 < 0 || i4 > bVar.c()) {
            StringBuilder sbD = x8.b.d("start (", i4, ") offset is outside of text region ");
            sbD.append(bVar.c());
            throw new IndexOutOfBoundsException(sbD.toString());
        }
        if (i10 < 0 || i10 > bVar.c()) {
            StringBuilder sbD2 = x8.b.d("end (", i10, ") offset is outside of text region ");
            sbD2.append(bVar.c());
            throw new IndexOutOfBoundsException(sbD2.toString());
        }
        if (i4 > i10) {
            throw new IllegalArgumentException(com.google.android.recaptcha.internal.a.k("Do not set reversed range: ", i4, i10, " > "));
        }
        h(i4);
        g(i10);
    }

    public void g(int i4) {
        if (i4 < 0) {
            throw new IllegalArgumentException(l.c.e(i4, "Cannot set selectionEnd to a negative value: ").toString());
        }
        this.f6413c = i4;
    }

    public void h(int i4) {
        if (i4 < 0) {
            throw new IllegalArgumentException(l.c.e(i4, "Cannot set selectionStart to a negative value: ").toString());
        }
        this.f6412b = i4;
    }

    public void j() {
        int i4 = this.f6415e + 1;
        this.f6415e = i4;
        if (i4 == 8) {
            this.f6415e = 0;
            int i10 = this.f6414d;
            this.f6414d = i10 + (true == r(i10 + 1) ? 2 : 1);
        }
        s();
    }

    public long k() {
        int i4 = this.f6414d;
        if (i4 == 0) {
            throw new NoSuchElementException();
        }
        long[] jArr = (long[]) this.f6416f;
        int i10 = this.f6412b;
        long j = jArr[i10];
        this.f6412b = this.f6415e & (i10 + 1);
        this.f6414d = i4 - 1;
        return j;
    }

    public void l(int i4) {
        int i10 = this.f6414d;
        int i11 = i4 / 8;
        int i12 = i10 + i11;
        this.f6414d = i12;
        int i13 = (i4 - (i11 * 8)) + this.f6415e;
        this.f6415e = i13;
        if (i13 > 7) {
            this.f6414d = i12 + 1;
            this.f6415e = i13 - 8;
        }
        while (true) {
            i10++;
            if (i10 > this.f6414d) {
                s();
                return;
            } else if (r(i10)) {
                this.f6414d++;
                i10 += 2;
            }
        }
    }

    public boolean m(int i4) {
        int i10 = this.f6412b;
        int i11 = this.f6414d;
        int i12 = i4 / 8;
        int i13 = i11 + i12;
        int i14 = (this.f6415e + i4) - (i12 * 8);
        if (i14 > 7) {
            i13++;
            i14 -= 8;
        }
        while (true) {
            i11++;
            if (i11 > i13 || i13 > i10) {
                break;
            }
            if (r(i11)) {
                i13++;
                i11 += 2;
            }
        }
        if (i13 >= i10) {
            return i13 == i10 && i14 == 0;
        }
        return true;
    }

    public boolean n() {
        int i4 = ((byte[]) this.f6416f)[this.f6414d] & (128 >> this.f6415e);
        j();
        return i4 != 0;
    }

    public int o(int i4) {
        int i10;
        byte[] bArr = (byte[]) this.f6416f;
        this.f6415e += i4;
        int i11 = 0;
        while (true) {
            i10 = this.f6415e;
            int i12 = 2;
            if (i10 <= 8) {
                break;
            }
            int i13 = i10 - 8;
            this.f6415e = i13;
            int i14 = this.f6414d;
            i11 |= (bArr[i14] & 255) << i13;
            if (true != r(i14 + 1)) {
                i12 = 1;
            }
            this.f6414d = i14 + i12;
        }
        int i15 = this.f6414d;
        int i16 = ((bArr[i15] & 255) >> (8 - i10)) | i11;
        int i17 = 32 - i4;
        if (i10 == 8) {
            this.f6415e = 0;
            this.f6414d = i15 + (true != r(i15 + 1) ? 1 : 2);
        }
        int i18 = ((-1) >>> i17) & i16;
        s();
        return i18;
    }

    public int p() {
        int iQ = q();
        int i4 = iQ % 2;
        return ((iQ + 1) / 2) * (i4 == 0 ? -1 : 1);
    }

    public int q() {
        int i4 = 0;
        while (!n()) {
            i4++;
        }
        return ((1 << i4) - 1) + (i4 > 0 ? o(i4) : 0);
    }

    public boolean r(int i4) {
        int i10 = i4 - 2;
        if (this.f6413c > i10 || i4 >= this.f6412b) {
            return false;
        }
        byte[] bArr = (byte[]) this.f6416f;
        return bArr[i4] == 3 && bArr[i10] == 0 && bArr[i4 + (-1)] == 0;
    }

    public void s() {
        int i4;
        int i10 = this.f6414d;
        boolean z2 = false;
        if (i10 >= 0 && (i10 < (i4 = this.f6412b) || (i10 == i4 && this.f6415e == 0))) {
            z2 = true;
        }
        iz.N(z2);
    }

    public String toString() {
        switch (this.f6411a) {
            case 4:
                return ((bi.b) this.f6416f).toString();
            default:
                return super.toString();
        }
    }

    @Override // com.google.android.gms.internal.ads.f6
    public int zza() {
        return this.f6412b;
    }

    @Override // com.google.android.gms.internal.ads.f6
    public int zzb() {
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.f6
    public int zzc() {
        bn0 bn0Var = (bn0) this.f6416f;
        int i4 = this.f6413c;
        if (i4 == 8) {
            return bn0Var.K();
        }
        if (i4 == 16) {
            return bn0Var.L();
        }
        int i10 = this.f6414d;
        this.f6414d = i10 + 1;
        if (i10 % 2 != 0) {
            return this.f6415e & 15;
        }
        int iK = bn0Var.K();
        this.f6415e = iK;
        return (iK & 240) >> 4;
    }

    public b2(int i4, String str, int i10, int i11, int i12) {
        this.f6411a = 0;
        this.f6412b = i4;
        this.f6416f = str;
        this.f6413c = i10;
        this.f6414d = i11;
        this.f6415e = i12;
    }

    public b2(by0 by0Var) {
        this.f6411a = 1;
        bn0 bn0Var = by0Var.f6695c;
        this.f6416f = bn0Var;
        bn0Var.E(12);
        this.f6413c = bn0Var.h() & 255;
        this.f6412b = bn0Var.h();
    }

    public b2(byte[] bArr, int i4, int i10) {
        this.f6411a = 3;
        this.f6416f = bArr;
        this.f6413c = i4;
        this.f6414d = i4;
        this.f6412b = i10;
        this.f6415e = 0;
        s();
    }

    public b2(a2.g gVar, long j) {
        this.f6411a = 4;
        String str = gVar.f79a;
        bi.b bVar = new bi.b(7, (byte) 0);
        bVar.f2894d = str;
        bVar.f2892b = -1;
        bVar.f2893c = -1;
        this.f6416f = bVar;
        this.f6412b = a2.a0.e(j);
        this.f6413c = a2.a0.d(j);
        this.f6414d = -1;
        this.f6415e = -1;
        int iE = a2.a0.e(j);
        int iD = a2.a0.d(j);
        if (iE >= 0 && iE <= str.length()) {
            if (iD < 0 || iD > str.length()) {
                StringBuilder sbD = x8.b.d("end (", iD, ") offset is outside of text region ");
                sbD.append(str.length());
                throw new IndexOutOfBoundsException(sbD.toString());
            }
            if (iE > iD) {
                throw new IllegalArgumentException(com.google.android.recaptcha.internal.a.k("Do not set reversed range: ", iE, iD, " > "));
            }
            return;
        }
        StringBuilder sbD2 = x8.b.d("start (", iE, ") offset is outside of text region ");
        sbD2.append(str.length());
        throw new IndexOutOfBoundsException(sbD2.toString());
    }
}
