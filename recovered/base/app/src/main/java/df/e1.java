package df;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final sg.i f19825a = new sg.i("(25[0-5]|2[0-4]\\d|1\\d\\d|[1-9]?\\d)(\\.(25[0-5]|2[0-4]\\d|1\\d\\d|[1-9]?\\d)){3}");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final sg.i f19826b = new sg.i("^(0|10|127)\\.|^100\\.(6[4-9]|[7-9]\\d|1[01]\\d|12[0-7])\\.|^169\\.254\\.|^172\\.(1[6-9]|2\\d|3[01])\\.|^192\\.168\\.|^(22[4-9]|2[3-5]\\d)\\.");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final sg.i f19827c = new sg.i("([a-z0-9]([a-z0-9-]{0,61}[a-z0-9])?\\.)+mchostapp\\.com");

    public static String a(String host) {
        kotlin.jvm.internal.m.f(host, "host");
        String lowerCase = sg.k.V0(host).toString().toLowerCase(Locale.ROOT);
        kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
        String strC0 = sg.k.C0(lowerCase, ".");
        if (strC0.length() > 253) {
            return null;
        }
        if ((!f19825a.e(strC0) || f19826b.a(strC0)) && !f19827c.e(strC0)) {
            return null;
        }
        return strC0;
    }
}
