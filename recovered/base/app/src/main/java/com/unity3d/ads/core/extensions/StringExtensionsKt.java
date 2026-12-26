package com.unity3d.ads.core.extensions;

import java.net.URLConnection;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.m;
import sg.a;
import sg.i;
import sg.k;
import sg.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class StringExtensionsKt {
    private static final i VERSION_REGEX = new i("[0-9.]+");

    public static final int compareVersion(String str, String other) {
        Integer numA0;
        Integer numA1;
        m.f(str, "<this>");
        m.f(other, "other");
        if (str.length() == 0 || other.length() == 0) {
            return -1;
        }
        String strB0 = k.B0(k.B0(str, "v"), "V");
        String strB1 = k.B0(k.B0(other, "v"), "V");
        i iVar = VERSION_REGEX;
        if (!iVar.e(strB0) || !iVar.e(strB1) || k.e0(strB0, "..", false) || k.e0(strB1, "..", false)) {
            return -1;
        }
        List listH0 = k.H0(strB0, new String[]{"."});
        List listH1 = k.H0(strB1, new String[]{"."});
        int iMax = Math.max(listH0.size(), listH1.size());
        for (int i4 = 0; i4 < iMax; i4++) {
            String str2 = (String) wf.m.n0(i4, listH0);
            int iIntValue = (str2 == null || (numA1 = r.a0(str2)) == null) ? 0 : numA1.intValue();
            String str3 = (String) wf.m.n0(i4, listH1);
            int iIntValue2 = (str3 == null || (numA0 = r.a0(str3)) == null) ? 0 : numA0.intValue();
            if (iIntValue != iIntValue2) {
                return m.g(iIntValue, iIntValue2);
            }
        }
        return 0;
    }

    public static final String getSHA256Hash(String str) {
        m.f(str, "<this>");
        byte[] bytes = str.getBytes(a.f32172a);
        m.e(bytes, "getBytes(...)");
        byte[] data = Arrays.copyOf(bytes, bytes.length);
        ph.k kVar = ph.k.f30008d;
        m.f(data, "data");
        byte[] bArrCopyOf = Arrays.copyOf(data, data.length);
        m.e(bArrCopyOf, "copyOf(...)");
        String strE = new ph.k(bArrCopyOf).c("SHA-256").e();
        m.e(strE, "hex(...)");
        return strE;
    }

    public static final String guessMimeType(String str) {
        m.f(str, "<this>");
        return URLConnection.guessContentTypeFromName(str);
    }
}
