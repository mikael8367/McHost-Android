package df;

import cf.a5;
import java.util.Iterator;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class f {
    public static String a(String xml) {
        kotlin.jvm.internal.m.f(xml, "xml");
        String strD = d(xml, "manufacturer");
        String strD2 = d(xml, "modelName");
        if (strD2 == null) {
            strD2 = d(xml, "friendlyName");
        }
        String strT0 = sg.k.T0(80, wf.m.s0(wf.m.f0(wf.l.H(new String[]{strD, strD2})), " ", null, null, null, 62));
        return sg.k.s0(strT0) ? "unknown device" : strT0;
    }

    public static r b(String str) {
        String strC = c(str, "LOCATION");
        if (!sg.r.Y(strC, "http://", true)) {
            strC = null;
        }
        if (strC == null) {
            return null;
        }
        return new r(strC, c(str, "ST"), c(str, "USN"));
    }

    public static final String c(String str, String str2) {
        Object next;
        Iterator it = sg.k.w0(str).iterator();
        do {
            sg.e eVar = (sg.e) it;
            if (!eVar.hasNext()) {
                next = null;
                break;
            }
            next = eVar.next();
        } while (!sg.r.Y((String) next, str2.concat(":"), true));
        String str3 = (String) next;
        String string = str3 != null ? sg.k.V0(sg.k.L0(str3, ":", str3)).toString() : null;
        return string == null ? "" : string;
    }

    public static String d(String input, String str) {
        String str2;
        String string;
        String pattern = "<(?:[A-Za-z0-9_]+:)?" + str + "\\b[^>]*>\\s*(.*?)\\s*</(?:[A-Za-z0-9_]+:)?" + str + '>';
        Set setW = wf.l.W(new sg.j[]{sg.j.DOT_MATCHES_ALL, sg.j.IGNORE_CASE});
        kotlin.jvm.internal.m.f(pattern, "pattern");
        Iterator it = setW.iterator();
        int i4 = 0;
        while (it.hasNext()) {
            i4 |= ((sg.j) ((sg.d) it.next())).f32201a;
        }
        if ((i4 & 2) != 0) {
            i4 |= 64;
        }
        Pattern patternCompile = Pattern.compile(pattern, i4);
        kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
        kotlin.jvm.internal.m.f(input, "input");
        Matcher matcher = patternCompile.matcher(input);
        kotlin.jvm.internal.m.e(matcher, "matcher(...)");
        sg.g gVarB = a5.b(matcher, 0, input);
        if (gVarB == null || (str2 = (String) wf.m.n0(1, gVarB.a())) == null || (string = sg.k.V0(str2).toString()) == null || sg.k.s0(string)) {
            return null;
        }
        return string;
    }
}
