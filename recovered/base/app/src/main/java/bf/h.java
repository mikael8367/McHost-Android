package bf;

import cf.n5;
import java.net.URLDecoder;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final sg.i f2464a = new sg.i("[A-Za-z0-9_-]{43}");

    public static String a(String str) {
        String str2;
        Object objI;
        if (str != null) {
            Iterator it = sg.k.G0(str, new char[]{'&'}, 6).iterator();
            do {
                if (!it.hasNext()) {
                    str2 = null;
                    break;
                }
                List listG0 = sg.k.G0((String) it.next(), new char[]{'='}, 2);
                if (listG0.size() != 2 || !kotlin.jvm.internal.m.a(listG0.get(0), "mchost_remote")) {
                    listG0 = null;
                }
                str2 = listG0 != null ? (String) listG0.get(1) : null;
            } while (str2 == null);
            if (str2 != null) {
                try {
                    objI = URLDecoder.decode(str2, "UTF-8");
                } catch (Throwable th2) {
                    objI = n5.i(th2);
                }
                if (objI instanceof vf.h) {
                    objI = null;
                }
                String str3 = (String) objI;
                if (str3 != null && f2464a.e(str3)) {
                    return str3;
                }
            }
        }
        return null;
    }
}
