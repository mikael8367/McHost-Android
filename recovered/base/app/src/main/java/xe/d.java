package xe;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f35942a = new d();

    public static boolean a(g config) {
        kotlin.jvm.internal.m.f(config, "config");
        if (config.f35958e != k.f35995a || config.E != null) {
            return false;
        }
        String str = config.L;
        if (str == null || !str.equals("purpur")) {
            str = null;
        }
        return kotlin.jvm.internal.m.a(str, "purpur");
    }

    public static g b(g parent, String str, String str2, int i4) {
        kotlin.jvm.internal.m.f(parent, "parent");
        k kVar = k.f35995a;
        String str3 = parent.f35973u;
        Integer num = parent.A;
        String str4 = parent.B;
        Integer num2 = parent.C;
        String str5 = parent.L;
        if (str5 == null || !str5.equals("purpur")) {
            str5 = null;
        }
        return new g(null, str, kVar, 0, 0, 0, i4, null, null, null, false, false, false, str2, str3, num, str4, num2, null, null, str5, -521667091, 31);
    }

    public static String c(g config) {
        kotlin.jvm.internal.m.f(config, "config");
        return a(config) ? "PURPUR" : config.f35958e.name();
    }

    public static String d(g config) {
        kotlin.jvm.internal.m.f(config, "config");
        if (a(config)) {
            return "Purpur";
        }
        String strName = config.f35958e.name();
        Locale locale = Locale.ROOT;
        String lowerCase = strName.toLowerCase(locale);
        kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
        if (lowerCase.length() <= 0) {
            return lowerCase;
        }
        StringBuilder sb2 = new StringBuilder();
        String strValueOf = String.valueOf(lowerCase.charAt(0));
        kotlin.jvm.internal.m.d(strValueOf, "null cannot be cast to non-null type java.lang.String");
        String upperCase = strValueOf.toUpperCase(locale);
        kotlin.jvm.internal.m.e(upperCase, "toUpperCase(...)");
        sb2.append((Object) upperCase);
        String strSubstring = lowerCase.substring(1);
        kotlin.jvm.internal.m.e(strSubstring, "substring(...)");
        sb2.append(strSubstring);
        return sb2.toString();
    }
}
