package qf;

import android.net.Uri;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final sg.i f30762a = new sg.i("MC[A-Z0-9]{6}");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final sg.i f30763b = new sg.i("GIFT[A-Z0-9]{8}");

    public static boolean a(String raw) {
        kotlin.jvm.internal.m.f(raw, "raw");
        StringBuilder sb2 = new StringBuilder();
        for (int i4 = 0; i4 < raw.length(); i4++) {
            char cCharAt = raw.charAt(i4);
            if (!cf.l3.F(cCharAt)) {
                sb2.append(cCharAt);
            }
        }
        String string = sb2.toString();
        Locale ROOT = Locale.ROOT;
        kotlin.jvm.internal.m.e(ROOT, "ROOT");
        String upperCase = string.toUpperCase(ROOT);
        kotlin.jvm.internal.m.e(upperCase, "toUpperCase(...)");
        return f30762a.e(upperCase);
    }

    public static String b(String str) {
        String str2;
        if (str != null) {
            Iterator it = sg.k.G0(str, new char[]{'&'}, 6).iterator();
            do {
                if (!it.hasNext()) {
                    str2 = null;
                    break;
                }
                List listG0 = sg.k.G0((String) it.next(), new char[]{'='}, 2);
                if (listG0.size() != 2 || !kotlin.jvm.internal.m.a(listG0.get(0), "mchost_ref")) {
                    listG0 = null;
                }
                str2 = listG0 != null ? (String) listG0.get(1) : null;
            } while (str2 == null);
            if (str2 != null) {
                String strDecode = Uri.decode(str2);
                kotlin.jvm.internal.m.e(strDecode, "decode(...)");
                Locale ROOT = Locale.ROOT;
                kotlin.jvm.internal.m.e(ROOT, "ROOT");
                String upperCase = strDecode.toUpperCase(ROOT);
                kotlin.jvm.internal.m.e(upperCase, "toUpperCase(...)");
                StringBuilder sb2 = new StringBuilder();
                int length = upperCase.length();
                for (int i4 = 0; i4 < length; i4++) {
                    char cCharAt = upperCase.charAt(i4);
                    if (Character.isLetterOrDigit(cCharAt)) {
                        sb2.append(cCharAt);
                    }
                }
                String string = sb2.toString();
                if (string != null && (f30762a.e(string) || f30763b.e(string))) {
                    return string;
                }
            }
        }
        return null;
    }
}
