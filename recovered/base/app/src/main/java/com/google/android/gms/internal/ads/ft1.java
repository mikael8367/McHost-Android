package com.google.android.gms.internal.ads;

import android.util.Log;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ft1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Boolean f8083c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8084a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f8085b;

    public ft1(String str, int i4) {
        this.f8084a = i4;
        switch (i4) {
            case 1:
                this.f8085b = Logger.getLogger(str);
                break;
            default:
                this.f8085b = str;
                break;
        }
    }

    public static int a(byte[] bArr, int i4, ko1 ko1Var) {
        int i10 = i4 + 1;
        byte b10 = bArr[i4];
        if (b10 < 0) {
            return d(b10, i10, ko1Var, bArr);
        }
        ko1Var.f9895a = b10;
        return i10;
    }

    public static byte[] c(String str) {
        if ((str.length() & 1) != 0) {
            throw new IllegalArgumentException("Expected a string of even length");
        }
        int length = str.length() >> 1;
        byte[] bArr = new byte[length];
        for (int i4 = 0; i4 < length; i4++) {
            int i10 = i4 + i4;
            int iDigit = Character.digit(str.charAt(i10), 16);
            int iDigit2 = Character.digit(str.charAt(i10 + 1), 16);
            if (iDigit == -1 || iDigit2 == -1) {
                throw new IllegalArgumentException("input is not hexadecimal");
            }
            bArr[i4] = (byte) ((iDigit * 16) + iDigit2);
        }
        return bArr;
    }

    public static int d(int i4, int i10, ko1 ko1Var, byte[] bArr) {
        byte b10 = bArr[i10];
        int i11 = i10 + 1;
        int i12 = i4 & 127;
        if (b10 >= 0) {
            ko1Var.f9895a = i12 | (b10 << 7);
            return i11;
        }
        int i13 = i12 | ((b10 & 127) << 7);
        int i14 = i10 + 2;
        byte b11 = bArr[i11];
        if (b11 >= 0) {
            ko1Var.f9895a = i13 | (b11 << 14);
            return i14;
        }
        int i15 = i13 | ((b11 & 127) << 14);
        int i16 = i10 + 3;
        byte b12 = bArr[i14];
        if (b12 >= 0) {
            ko1Var.f9895a = i15 | (b12 << 21);
            return i16;
        }
        int i17 = i15 | ((b12 & 127) << 21);
        int i18 = i10 + 4;
        byte b13 = bArr[i16];
        if (b13 >= 0) {
            ko1Var.f9895a = i17 | (b13 << 28);
            return i18;
        }
        int i19 = i17 | ((b13 & 127) << 28);
        while (true) {
            int i20 = i18 + 1;
            if (bArr[i18] >= 0) {
                ko1Var.f9895a = i19;
                return i20;
            }
            i18 = i20;
        }
    }

    public static ft1 e(Class cls) {
        return System.getProperty("java.vm.name").equalsIgnoreCase("Dalvik") ? new ft1(cls.getSimpleName(), 0) : new ft1(cls.getSimpleName(), 1);
    }

    public static int f(int i4, int i10, ko1 ko1Var, byte[] bArr) throws qp1 {
        int iA = a(bArr, i4, ko1Var);
        int i11 = ko1Var.f9895a;
        if (i11 < 0) {
            throw new qp1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i11 <= i10 - iA) {
            return iA;
        }
        throw new qp1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static int g(byte[] bArr, int i4, ko1 ko1Var) {
        long j = bArr[i4];
        int i10 = i4 + 1;
        if (j >= 0) {
            ko1Var.f9896b = j;
            return i10;
        }
        int i11 = i4 + 2;
        byte b10 = bArr[i10];
        long j10 = (j & 127) | (((long) (b10 & 127)) << 7);
        int i12 = 7;
        while (b10 < 0) {
            int i13 = i11 + 1;
            byte b11 = bArr[i11];
            i12 += 7;
            j10 |= ((long) (b11 & 127)) << i12;
            b10 = b11;
            i11 = i13;
        }
        ko1Var.f9896b = j10;
        return i11;
    }

    public static int h(int i4, byte[] bArr) {
        int i10 = bArr[i4] & 255;
        int i11 = bArr[i4 + 1] & 255;
        int i12 = bArr[i4 + 2] & 255;
        return ((bArr[i4 + 3] & 255) << 24) | (i11 << 8) | i10 | (i12 << 16);
    }

    public static long i(int i4, byte[] bArr) {
        return (((long) bArr[i4]) & 255) | ((((long) bArr[i4 + 1]) & 255) << 8) | ((((long) bArr[i4 + 2]) & 255) << 16) | ((((long) bArr[i4 + 3]) & 255) << 24) | ((((long) bArr[i4 + 4]) & 255) << 32) | ((((long) bArr[i4 + 5]) & 255) << 40) | ((((long) bArr[i4 + 6]) & 255) << 48) | ((((long) bArr[i4 + 7]) & 255) << 56);
    }

    public static int j(byte[] bArr, int i4, ko1 ko1Var) throws qp1 {
        int iF = f(i4, bArr.length, ko1Var, bArr);
        int i10 = ko1Var.f9895a;
        if (i10 == 0) {
            ko1Var.f9897c = qo1.f12119b;
            return iF;
        }
        ko1Var.f9897c = qo1.t(bArr, iF, i10);
        return iF + i10;
    }

    public static int k(Object obj, jq1 jq1Var, byte[] bArr, int i4, int i10, ko1 ko1Var) throws qp1 {
        int iF = f(i4, i10, ko1Var, bArr);
        int i11 = ko1Var.f9895a;
        int i12 = ko1Var.f9898d + 1;
        ko1Var.f9898d = i12;
        r(i12);
        int i13 = i11 + iF;
        jq1Var.d(obj, bArr, iF, i13, ko1Var);
        ko1Var.f9898d--;
        ko1Var.f9897c = obj;
        return i13;
    }

    public static int l(Object obj, jq1 jq1Var, byte[] bArr, int i4, int i10, int i11, ko1 ko1Var) throws qp1 {
        int i12 = ko1Var.f9898d + 1;
        ko1Var.f9898d = i12;
        r(i12);
        int iV = ((zp1) jq1Var).v(obj, bArr, i4, i10, i11, ko1Var);
        ko1Var.f9898d--;
        ko1Var.f9897c = obj;
        return iV;
    }

    public static int m(int i4, byte[] bArr, int i10, int i11, mp1 mp1Var, ko1 ko1Var) {
        gp1 gp1Var = (gp1) mp1Var;
        int iA = a(bArr, i10, ko1Var);
        gp1Var.e(ko1Var.f9895a);
        while (iA < i11) {
            int iA2 = a(bArr, iA, ko1Var);
            if (i4 != ko1Var.f9895a) {
                break;
            }
            iA = a(bArr, iA2, ko1Var);
            gp1Var.e(ko1Var.f9895a);
        }
        return iA;
    }

    public static int n(byte[] bArr, int i4, mp1 mp1Var, ko1 ko1Var) throws qp1 {
        gp1 gp1Var = (gp1) mp1Var;
        int iF = f(i4, bArr.length, ko1Var, bArr);
        int i10 = ko1Var.f9895a + iF;
        while (iF < i10) {
            iF = a(bArr, iF, ko1Var);
            gp1Var.e(ko1Var.f9895a);
        }
        if (iF == i10) {
            return iF;
        }
        throw new qp1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static int o(jq1 jq1Var, int i4, byte[] bArr, int i10, int i11, mp1 mp1Var, ko1 ko1Var) throws qp1 {
        fp1 fp1VarZza = jq1Var.zza();
        jq1 jq1Var2 = jq1Var;
        byte[] bArr2 = bArr;
        int i12 = i11;
        ko1 ko1Var2 = ko1Var;
        int iK = k(fp1VarZza, jq1Var2, bArr2, i10, i12, ko1Var2);
        jq1Var2.a(fp1VarZza);
        ko1Var2.f9897c = fp1VarZza;
        mp1Var.add(fp1VarZza);
        while (iK < i12) {
            ko1 ko1Var3 = ko1Var2;
            int i13 = i12;
            int iA = a(bArr2, iK, ko1Var3);
            if (i4 != ko1Var3.f9895a) {
                break;
            }
            byte[] bArr3 = bArr2;
            jq1 jq1Var3 = jq1Var2;
            fp1 fp1VarZza2 = jq1Var3.zza();
            iK = k(fp1VarZza2, jq1Var3, bArr3, iA, i13, ko1Var3);
            jq1Var2 = jq1Var3;
            bArr2 = bArr3;
            i12 = i13;
            ko1Var2 = ko1Var3;
            jq1Var2.a(fp1VarZza2);
            ko1Var2.f9897c = fp1VarZza2;
            mp1Var.add(fp1VarZza2);
        }
        return iK;
    }

    public static int p(int i4, byte[] bArr, int i10, int i11, qq1 qq1Var, ko1 ko1Var) throws qp1 {
        if ((i4 >>> 3) == 0) {
            throw new qp1("Protocol message contained an invalid tag (zero).");
        }
        int i12 = i4 & 7;
        if (i12 == 0) {
            int iG = g(bArr, i10, ko1Var);
            qq1Var.d(i4, Long.valueOf(ko1Var.f9896b));
            return iG;
        }
        if (i12 == 1) {
            qq1Var.d(i4, Long.valueOf(i(i10, bArr)));
            return i10 + 8;
        }
        if (i12 == 2) {
            int iF = f(i10, bArr.length, ko1Var, bArr);
            int i13 = ko1Var.f9895a;
            if (i13 == 0) {
                qq1Var.d(i4, qo1.f12119b);
            } else {
                qq1Var.d(i4, qo1.t(bArr, iF, i13));
            }
            return iF + i13;
        }
        if (i12 != 3) {
            if (i12 != 5) {
                throw new qp1("Protocol message contained an invalid tag (zero).");
            }
            qq1Var.d(i4, Integer.valueOf(h(i10, bArr)));
            return i10 + 4;
        }
        int i14 = (i4 & (-8)) | 4;
        qq1 qq1VarA = qq1.a();
        int i15 = ko1Var.f9898d + 1;
        ko1Var.f9898d = i15;
        r(i15);
        int i16 = 0;
        while (i10 < i11) {
            int iA = a(bArr, i10, ko1Var);
            int i17 = ko1Var.f9895a;
            if (i17 == i14) {
                i16 = i17;
                i10 = iA;
                break;
            }
            i10 = p(i17, bArr, iA, i11, qq1VarA, ko1Var);
            i16 = i17;
        }
        ko1Var.f9898d--;
        if (i10 > i11 || i16 != i14) {
            throw new qp1("Failed to parse the message.");
        }
        qq1Var.d(i4, qq1VarA);
        return i10;
    }

    public static int q(int i4, byte[] bArr, int i10, int i11, ko1 ko1Var) throws qp1 {
        if ((i4 >>> 3) == 0) {
            throw new qp1("Protocol message contained an invalid tag (zero).");
        }
        int i12 = i4 & 7;
        if (i12 == 0) {
            return g(bArr, i10, ko1Var);
        }
        if (i12 == 1) {
            return i10 + 8;
        }
        if (i12 == 2) {
            return f(i10, bArr.length, ko1Var, bArr) + ko1Var.f9895a;
        }
        if (i12 != 3) {
            if (i12 == 5) {
                return i10 + 4;
            }
            throw new qp1("Protocol message contained an invalid tag (zero).");
        }
        int i13 = (i4 & (-8)) | 4;
        int i14 = ko1Var.f9898d + 1;
        ko1Var.f9898d = i14;
        r(i14);
        int i15 = 0;
        while (i10 < i11) {
            i10 = a(bArr, i10, ko1Var);
            i15 = ko1Var.f9895a;
            if (i15 == i13) {
                break;
            }
            i10 = q(i15, bArr, i10, i11, ko1Var);
        }
        ko1Var.f9898d--;
        if (i10 > i11 || i15 != i13) {
            throw new qp1("Failed to parse the message.");
        }
        return i10;
    }

    public static void r(int i4) throws qp1 {
        if (i4 >= 100) {
            throw new qp1("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
    }

    public final void b(String str) {
        switch (this.f8084a) {
            case 0:
                String str2 = (String) this.f8085b;
                StringBuilder sb2 = new StringBuilder(s.f0.h(s.f0.h(1, str2), str));
                sb2.append(str2);
                sb2.append(":");
                sb2.append(str);
                Log.d("isoparser", sb2.toString());
                break;
            default:
                ((Logger) this.f8085b).logp(Level.FINE, "com.googlecode.mp4parser.util.JuliLogger", "logDebug", str);
                break;
        }
    }
}
