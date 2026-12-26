package cf;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class o5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f4487a = wf.z.p0(new vf.g("1.18", 38), new vf.g("1.18.1", 39), new vf.g("1.18.2", 40), new vf.g("1.19", 41), new vf.g("1.19.1", 42), new vf.g("1.19.2", 43), new vf.g("1.19.3", 44), new vf.g("1.19.4", 45), new vf.g("1.20", 46), new vf.g("1.20.1", 47));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f4488b = wf.z.p0(new vf.g("1.7.10", new sg.i("10\\.13\\.[0-9]\\.[0-9]{4}")), new vf.g("1.8.9", new sg.i("11\\.15\\.[0-9]\\.[0-9]{4}")), new vf.g("1.9.4", new sg.i("12\\.17\\.[0-9]\\.[0-9]{4}")), new vf.g("1.10.2", new sg.i("12\\.18\\.[0-9]\\.[0-9]{4}")), new vf.g("1.11.2", new sg.i("13\\.20\\.[0-9]\\.[0-9]{4}")));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f4489c = wf.z.p0(new vf.g("1.13.2", 25), new vf.g("1.14.4", 28), new vf.g("1.15.2", 31), new vf.g("1.16.1", 32), new vf.g("1.16.2", 33), new vf.g("1.16.3", 34), new vf.g("1.16.4", 35));

    public static boolean a(String mc2, String str) {
        kotlin.jvm.internal.m.f(mc2, "mc");
        if (b(mc2, str) || e(mc2, str) || d(mc2, str)) {
            return true;
        }
        q0 q0Var = q0.f4646a;
        if (q0.a(q7.f4673b, mc2, str)) {
            return true;
        }
        if (mc2.equals("26.1.2")) {
            return str == null || x8.b.f("64\\.[0-9]+\\.[0-9]+", "compile(...)", str);
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map] */
    public static boolean b(String mc2, String str) {
        kotlin.jvm.internal.m.f(mc2, "mc");
        Integer num = (Integer) f4487a.get(mc2);
        if (num == null) {
            return false;
        }
        int iIntValue = num.intValue();
        if (str == null) {
            return true;
        }
        String pattern = iIntValue + "\\.[0-9]+\\.[0-9]+";
        kotlin.jvm.internal.m.f(pattern, "pattern");
        Pattern patternCompile = Pattern.compile(pattern);
        kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
        return patternCompile.matcher(str).matches();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, java.util.Map] */
    public static boolean c(String mc2, String str) {
        kotlin.jvm.internal.m.f(mc2, "mc");
        if (mc2.equals("1.12.2") && (str == null || q0.b(str))) {
            return true;
        }
        sg.i iVar = (sg.i) f4488b.get(mc2);
        if (iVar != null) {
            return str == null || iVar.e(str);
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, java.util.Map] */
    public static boolean d(String mc2, String str) {
        kotlin.jvm.internal.m.f(mc2, "mc");
        if ((mc2.equals("1.16.5") && (str == null || x8.b.f("36\\.[0-9]+\\.[0-9]+", "compile(...)", str))) || c(mc2, str)) {
            return true;
        }
        Integer num = (Integer) f4489c.get(mc2);
        if (num == null) {
            return false;
        }
        int iIntValue = num.intValue();
        if (str == null) {
            return true;
        }
        String pattern = iIntValue + "\\.[0-9]+\\.[0-9]+";
        kotlin.jvm.internal.m.f(pattern, "pattern");
        Pattern patternCompile = Pattern.compile(pattern);
        kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
        return patternCompile.matcher(str).matches();
    }

    public static boolean e(String mc2, String str) {
        kotlin.jvm.internal.m.f(mc2, "mc");
        if (mc2.equals("1.20.2")) {
            return str == null || x8.b.f("48\\.1\\.[0-9]+", "compile(...)", str);
        }
        return false;
    }

    public static q7 f(q7 loader, String mc2, String str) {
        kotlin.jvm.internal.m.f(loader, "loader");
        kotlin.jvm.internal.m.f(mc2, "mc");
        return (loader == q7.f4672a && str != null && k(mc2, str)) ? q7.f4673b : loader;
    }

    public static boolean g(String mc2, String str) {
        String str2;
        kotlin.jvm.internal.m.f(mc2, "mc");
        if (k(mc2, str) || h(mc2, str) || j(mc2, str)) {
            return true;
        }
        if (mc2.equals("1.21")) {
            str2 = "21.0";
        } else {
            if (!mc2.equals("1.21.1")) {
                return false;
            }
            str2 = "21.1";
        }
        if (str == null) {
            return true;
        }
        String strQuote = Pattern.quote(str2);
        kotlin.jvm.internal.m.e(strQuote, "quote(...)");
        String pattern = strQuote.concat("\\.[0-9]+");
        kotlin.jvm.internal.m.f(pattern, "pattern");
        Pattern patternCompile = Pattern.compile(pattern);
        kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
        return patternCompile.matcher(str).matches();
    }

    public static boolean h(String mc2, String str) {
        kotlin.jvm.internal.m.f(mc2, "mc");
        if (wf.l.W(new String[]{"26.1.2", "26.2"}).contains(mc2)) {
            return str == null || kotlin.jvm.internal.m.a(i(str), mc2);
        }
        return false;
    }

    public static String i(String version) {
        Integer numA0;
        kotlin.jvm.internal.m.f(version, "version");
        if (version.equals("26.2.0.37-beta") || x8.b.f("26\\.2\\.0\\.[0-9]+", "compile(...)", version)) {
            return "26.2";
        }
        Pattern patternCompile = Pattern.compile("26\\.1\\.2\\.([0-9]+)(?:-beta)?");
        kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
        Matcher matcher = patternCompile.matcher(version);
        kotlin.jvm.internal.m.e(matcher, "matcher(...)");
        sg.g gVar = !matcher.matches() ? null : new sg.g(matcher, version);
        if (gVar == null || (numA0 = sg.r.a0((String) ((sg.f) gVar.a()).get(1))) == null || numA0.intValue() < 29) {
            return null;
        }
        return "26.1.2";
    }

    public static boolean j(String mc2, String str) {
        kotlin.jvm.internal.m.f(mc2, "mc");
        if (mc2.equals("1.21.4")) {
            return str == null || str.equals("21.4.156");
        }
        return false;
    }

    public static boolean k(String mc2, String str) {
        kotlin.jvm.internal.m.f(mc2, "mc");
        if (mc2.equals("1.20.1")) {
            return str == null || x8.b.f("47\\.1\\.[0-9]+", "compile(...)", str);
        }
        return false;
    }
}
