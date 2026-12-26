package x8;

import java.util.Locale;
import java.util.regex.Pattern;
import kotlin.jvm.internal.m;
import l0.o;
import x.f;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class b {
    public static String a(StringBuilder sb2, String str, int i4, String str2) {
        sb2.append(str);
        sb2.append(i4);
        sb2.append(str2);
        return sb2.toString();
    }

    public static String b(StringBuilder sb2, String str, int i4, String str2, int i10) {
        sb2.append(str);
        sb2.append(i4);
        sb2.append(str2);
        sb2.append(i10);
        return sb2.toString();
    }

    public static String c(Locale locale, String str, String str2, Locale locale2, String str3) {
        m.e(locale, str);
        String lowerCase = str2.toLowerCase(locale2);
        m.e(lowerCase, str3);
        return lowerCase;
    }

    public static StringBuilder d(String str, int i4, String str2) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(i4);
        sb2.append(str2);
        return sb2;
    }

    public static f e(float f10, o oVar, int i4) {
        f fVar = new f(f10);
        oVar.W(i4);
        return fVar;
    }

    public static boolean f(String str, String str2, String str3) {
        Pattern patternCompile = Pattern.compile(str);
        m.e(patternCompile, str2);
        return patternCompile.matcher(str3).matches();
    }

    public static boolean g(String str, String str2, String str3, String str4, String str5) {
        Pattern patternCompile = Pattern.compile(str);
        m.e(patternCompile, str2);
        m.f(str3, str4);
        return patternCompile.matcher(str5).matches();
    }

    public static /* synthetic */ String h(int i4) {
        if (i4 == 1) {
            return "BLANK_LINE";
        }
        if (i4 != 2) {
            return i4 != 3 ? "null" : "IN_LINE";
        }
        return "BLOCK";
    }
}
