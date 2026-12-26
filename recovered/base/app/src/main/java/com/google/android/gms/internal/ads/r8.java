package com.google.android.gms.internal.ads;

import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r8 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pattern f12349c = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Pattern f12350d = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final bn0 f12351a = new bn0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final StringBuilder f12352b = new StringBuilder();

    public static void a(bn0 bn0Var) {
        while (true) {
            for (boolean z2 = true; bn0Var.B() > 0 && z2; z2 = false) {
                int i4 = bn0Var.f6618b;
                byte[] bArr = bn0Var.f6617a;
                byte b10 = bArr[i4];
                char c10 = (char) b10;
                if (c10 == '\t' || c10 == '\n' || c10 == '\f' || c10 == '\r' || c10 == ' ') {
                    bn0Var.G(1);
                } else {
                    int i10 = bn0Var.f6619c;
                    if (i4 + 2 <= i10) {
                        int i11 = i4 + 1;
                        if (b10 == 47) {
                            int i12 = i4 + 2;
                            if (bArr[i11] == 42) {
                                while (true) {
                                    int i13 = i12 + 1;
                                    if (i13 >= i10) {
                                        break;
                                    }
                                    if (((char) bArr[i12]) == '*' && ((char) bArr[i13]) == '/') {
                                        i10 = i12 + 2;
                                        i12 = i10;
                                    } else {
                                        i12 = i13;
                                    }
                                }
                                bn0Var.G(i10 - bn0Var.f6618b);
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
            return;
        }
    }

    public static String b(bn0 bn0Var, StringBuilder sb2) {
        a(bn0Var);
        if (bn0Var.B() == 0) {
            return null;
        }
        String strC = c(bn0Var, sb2);
        if (!strC.isEmpty()) {
            return strC;
        }
        char cK = (char) bn0Var.K();
        StringBuilder sb3 = new StringBuilder(String.valueOf(cK).length());
        sb3.append(cK);
        return sb3.toString();
    }

    public static String c(bn0 bn0Var, StringBuilder sb2) {
        char c10;
        sb2.setLength(0);
        int i4 = bn0Var.f6618b;
        int i10 = bn0Var.f6619c;
        loop0: while (true) {
            boolean z2 = false;
            while (true) {
                if (i4 < i10 && !z2) {
                    c10 = (char) bn0Var.f6617a[i4];
                    if ((c10 >= 'A' && c10 <= 'Z') || ((c10 >= 'a' && c10 <= 'z') || ((c10 >= '0' && c10 <= '9') || c10 == '#' || c10 == '-' || c10 == '.' || c10 == '_'))) {
                        break;
                    }
                    z2 = true;
                } else {
                    break loop0;
                }
            }
            sb2.append(c10);
            i4++;
        }
        bn0Var.G(i4 - bn0Var.f6618b);
        return sb2.toString();
    }
}
