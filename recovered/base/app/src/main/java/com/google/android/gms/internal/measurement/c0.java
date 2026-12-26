package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class c0 extends b1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f17072b;

    static {
        String property;
        try {
            property = System.getProperty("line.separator");
            if (!property.matches("\\n|\\r(?:\\n)?")) {
                property = "\n";
            }
        } catch (SecurityException unused) {
        }
        f17072b = property;
    }

    public static int g(int i4, String str) {
        while (i4 < str.length()) {
            int i10 = i4 + 1;
            if (str.charAt(i4) != '%') {
                i4 = i10;
            } else {
                if (i10 >= str.length()) {
                    throw new bb.m(bb.m.c("trailing unquoted '%' character", i4, -1, str), 10);
                }
                char cCharAt = str.charAt(i10);
                if (cCharAt != '%' && cCharAt != 'n') {
                    return i4;
                }
                i4 += 2;
            }
        }
        return -1;
    }

    public final void f(int i4, int i10, String str, StringBuilder sb2) {
        int i11 = i4;
        while (i4 < i10) {
            int i12 = i4 + 1;
            if (str.charAt(i4) == '%') {
                if (i12 == i10) {
                    break;
                }
                char cCharAt = str.charAt(i12);
                if (cCharAt == '%') {
                    sb2.append((CharSequence) str, i11, i12);
                } else if (cCharAt == 'n') {
                    sb2.append((CharSequence) str, i11, i4);
                    sb2.append(f17072b);
                }
                i11 = i4 + 2;
                i4 = i11;
            }
            i4 = i12;
        }
        if (i11 < i10) {
            sb2.append((CharSequence) str, i11, i10);
        }
    }
}
